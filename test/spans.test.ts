import fs from 'node:fs';
import path from 'node:path';

import { describe, expect, it } from 'vitest';

import type { AttributeJson } from '../scripts/types';
import { attributeKeyToFileName } from '../scripts/utils';

const spansFolder = path.resolve(__dirname, '../model/spans');
const attributesFolder = path.resolve(__dirname, '../model/attributes');
const schemasFolder = path.resolve(__dirname, '../schemas');
const opsFolder = path.resolve(__dirname, '../model/op');

// Span specifications are OpenAPI documents with a single schema describing the
// attributes a span carries. Each property is keyed by an attribute key and either
// declares the attribute's (possibly narrowed) type or, for attributes with an
// OpenAPI value schema in schemas/, links to that schema via `contentSchema`.
// Attributes listed in `required` must be set; all others must be set if available.
interface SpanProperty {
  type?: string;
  const?: unknown;
  enum?: unknown[];
  items?: { type?: string };
  contentMediaType?: string;
  contentSchema?: { $ref?: string };
}

interface SpanSchema {
  description?: string;
  'x-sentry-ops'?: string[];
  properties: Record<string, SpanProperty>;
  required?: string[];
  additionalProperties?: boolean;
  type: string;
}

interface SpanDocument {
  openapi: string;
  info: { title: string; description: string; version: string };
  components: { schemas: Record<string, SpanSchema> };
}

const declaredTypeToSchema: Record<Exclude<AttributeJson['type'], 'any'>, { type: string; items?: string }> = {
  string: { type: 'string' },
  boolean: { type: 'boolean' },
  integer: { type: 'integer' },
  double: { type: 'number' },
  'string[]': { type: 'array', items: 'string' },
  'boolean[]': { type: 'array', items: 'boolean' },
  'integer[]': { type: 'array', items: 'integer' },
  'double[]': { type: 'array', items: 'number' },
};

const opFiles = await Array.fromAsync(fs.promises.glob(`${opsFolder}/*.json`));
const opFields = (await Promise.all(opFiles.map((file) => fs.promises.readFile(file, 'utf-8')))).flatMap(
  (source) => (JSON.parse(source) as { fields: { name: string; deprecation?: unknown }[] }).fields,
);
const opNames = new Set(opFields.map((field) => field.name));
const deprecatedOpNames = new Set(opFields.filter((field) => field.deprecation).map((field) => field.name));

function readAttribute(key: string): AttributeJson | undefined {
  const namespace = key.includes('.') ? key.split('.')[0]! : '';
  const attributeFile = path.join(attributesFolder, namespace, attributeKeyToFileName(key));
  if (!fs.existsSync(attributeFile)) {
    return undefined;
  }
  return JSON.parse(fs.readFileSync(attributeFile, 'utf-8')) as AttributeJson;
}

function attributeValueSchemaFile(key: string): string {
  return attributeKeyToFileName(key).replace('.json', '.openapi.json');
}

const files = await Array.fromAsync(fs.promises.glob(`${spansFolder}/**/*.openapi.json`));

describe('span specifications', () => {
  it('should only contain OpenAPI span specifications', async () => {
    const allFiles = await Array.fromAsync(fs.promises.glob(`${spansFolder}/**/*.*`));
    expect(allFiles.filter((file) => !file.endsWith('.openapi.json'))).toEqual([]);
  });

  for (const file of files) {
    describe(path.relative(spansFolder, file), () => {
      const document = JSON.parse(fs.readFileSync(file, 'utf-8')) as SpanDocument;
      const schemas = Object.values(document.components?.schemas ?? {});
      const schema = schemas[0]!;
      const spanName = path.basename(file, '.openapi.json').replaceAll('__', '.');

      it('should be an OpenAPI document with a single span schema', () => {
        expect(document.openapi).toBe('3.2.1');
        expect(document.info.title).toBeTruthy();
        expect(document.info.description).toBeTruthy();
        expect(document.info.version).toMatch(/^\d+\.\d+\.\d+$/);
        expect(schemas).toHaveLength(1);
        expect(schema.type).toBe('object');
        expect(schema.additionalProperties, 'span schemas must not allow unlisted attributes').toBe(false);
      });

      it('should live in the directory of its namespace', () => {
        expect(path.basename(path.dirname(file))).toBe(spanName.split('.')[0]);
      });

      it('should reference existing, non-deprecated ops', () => {
        const ops = schema['x-sentry-ops'] ?? [];
        expect(ops.length, 'x-sentry-ops must list at least one op').toBeGreaterThan(0);
        for (const op of ops) {
          expect(opNames, `op "${op}" is not defined in model/op/`).toContain(op);
          expect(
            deprecatedOpNames,
            `op "${op}" is deprecated; specifications must target the replacement op`,
          ).not.toContain(op);
        }
      });

      it('should reference existing, non-replaced attributes', () => {
        for (const key of Object.keys(schema.properties)) {
          const definition = readAttribute(key);
          expect(definition, `attribute "${key}" is not defined in model/attributes/`).toBeDefined();
          const replacement = definition?.deprecation?.replacement;
          expect(
            replacement,
            `attribute "${key}" is deprecated in favour of "${replacement}"; specifications must reference the replacement`,
          ).toBeUndefined();
        }
      });

      it('should only require attributes the span defines', () => {
        for (const key of schema.required ?? []) {
          expect(Object.keys(schema.properties), `required attribute "${key}" is not a property`).toContain(key);
        }
      });

      it('should declare attribute types compatible with the declared type', () => {
        for (const [key, property] of Object.entries(schema.properties)) {
          const definition = readAttribute(key);
          if (definition === undefined || definition.type === 'any') {
            continue;
          }
          const expected = declaredTypeToSchema[definition.type];
          expect(property.type, `attribute "${key}" is declared as "${definition.type}" in model/attributes/`).toBe(
            expected.type,
          );
          if (expected.items) {
            expect(property.items?.type, `attribute "${key}" is declared as "${definition.type}"`).toBe(expected.items);
          }
          const narrowedValues = [...(property.const !== undefined ? [property.const] : []), ...(property.enum ?? [])];
          for (const value of narrowedValues) {
            const valueType = expected.type === 'integer' && Number.isInteger(value) ? 'integer' : typeof value;
            expect(valueType, `attribute "${key}" is narrowed to ${JSON.stringify(value)}`).toBe(expected.type);
          }
        }
      });

      it('should link attributes with an OpenAPI value schema to that schema', () => {
        for (const [key, property] of Object.entries(schema.properties)) {
          const valueSchemaFile = attributeValueSchemaFile(key);
          const hasValueSchema = fs.existsSync(path.join(schemasFolder, valueSchemaFile));
          if (!hasValueSchema) {
            expect(property.contentSchema, `attribute "${key}" has no value schema in schemas/`).toBeUndefined();
            continue;
          }

          expect(property.contentMediaType, `attribute "${key}" must be JSON-encoded`).toBe('application/json');
          const ref = property.contentSchema?.$ref ?? '';
          const [refFile, pointer] = ref.split('#');
          const resolvedFile = path.resolve(path.dirname(file), refFile!);
          expect(resolvedFile, `attribute "${key}" must link to schemas/${valueSchemaFile}`).toBe(
            path.join(schemasFolder, valueSchemaFile),
          );

          const target = JSON.parse(fs.readFileSync(resolvedFile, 'utf-8')) as SpanDocument;
          const schemaName = pointer?.replace(/^\/components\/schemas\//, '') ?? '';
          expect(Object.keys(target.components.schemas), `"${ref}" does not resolve`).toContain(schemaName);
        }
      });

      it('should require gen_ai.operation.name on gen_ai spans, narrowed to the span ops', () => {
        const ops = schema['x-sentry-ops'] ?? [];
        const isGenAiSpan = spanName.startsWith('gen_ai.') || ops.some((op) => op.startsWith('gen_ai.'));
        if (!isGenAiSpan) {
          return;
        }
        expect(schema.required, `${spanName} targets a gen_ai.* op and must require gen_ai.operation.name`).toContain(
          'gen_ai.operation.name',
        );
        const property = schema.properties['gen_ai.operation.name']!;
        const operationNames = property.const !== undefined ? [property.const] : (property.enum ?? []);
        expect(operationNames, 'gen_ai.operation.name must be narrowed with const or enum').not.toEqual([]);
        expect(operationNames).toEqual(ops.map((op) => op.replace(/^gen_ai\./, '')));
      });
    });
  }
});
