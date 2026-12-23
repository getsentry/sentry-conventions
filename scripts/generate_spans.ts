import { execFileSync } from 'node:child_process';
import * as fs from 'node:fs';
import * as path from 'node:path';
import { compile } from 'json-schema-to-typescript';
import { TS_BANNER_COMMENT, stripRootReferenceComments } from './generate_attributes';

type SpanSchema = {
  $ref?: string;
  allOf?: SpanSchema[];
  type?: string;
  properties?: Record<string, { $ref?: string; contentSchema?: { $ref: string } }>;
  required?: string[];
};
type Schemas = Record<string, SpanSchema>;

function mergeAllOf({ allOf, ...schema }: SpanSchema): SpanSchema {
  if (!allOf) return schema;
  const parts = [...allOf.map(resolveSpanRef), schema];
  return {
    ...schema,
    type: 'object',
    properties: Object.assign({}, ...parts.map((part) => part.properties)),
    required: [...new Set(parts.flatMap((part) => part.required ?? []))],
  };
}

function resolveSpanRef(schema: SpanSchema): SpanSchema {
  if (!schema.$ref) return schema;
  const [refFile, pointer] = schema.$ref.split('#');
  const document = JSON.parse(fs.readFileSync(refFile!, 'utf-8')) as { components: { schemas: Schemas } };
  return document.components.schemas[pointer!.split('/').pop()!]!;
}

export async function generateSpans() {
  const repositoryRoot = path.join(__dirname, '..');
  const spansDir = path.join(repositoryRoot, 'model', 'spans');
  const jsOutputDir = path.join(repositoryRoot, 'javascript', 'sentry-conventions', 'src', '_schemas', 'spans');
  const pythonOutputDir = path.join(repositoryRoot, 'python', 'src', 'sentry_conventions', '_schemas', 'spans');

  for await (const file of fs.promises.glob('**/*.openapi.json', { cwd: spansDir })) {
    const openapiFile = path.join(spansDir, file);
    const modulePath = path.basename(file, '.openapi.json').replaceAll('__', '_');
    const document = JSON.parse(fs.readFileSync(openapiFile, 'utf-8')) as { components?: { schemas?: Schemas } };
    const schemas = document.components?.schemas;
    if (!schemas) continue;

    const valueTypes = new Map<string, { refFile: string; modulePath: string }>();
    const spanTypes = new Map<string, string>();
    for (const schema of Object.values(schemas).flatMap((schema) => [schema, ...(schema.allOf ?? [])])) {
      if (schema.$ref) {
        const [relativeRefFile, pointer] = schema.$ref.split('#');
        const refFile = path.resolve(path.dirname(openapiFile), relativeRefFile!);
        schema.$ref = `${refFile}#${pointer}`;
        spanTypes.set(pointer!.split('/').pop()!, path.basename(refFile, '.openapi.json').replaceAll('__', '_'));
      }
      for (const [key, { contentSchema }] of Object.entries(schema.properties ?? {})) {
        if (!contentSchema) continue;
        const [relativeRefFile, pointer] = contentSchema.$ref.split('#');
        const refFile = path.resolve(path.dirname(openapiFile), relativeRefFile!);
        schema.properties![key] = { $ref: `${refFile}#${pointer}` };
        valueTypes.set(pointer!.split('/').pop()!, {
          refFile,
          modulePath: path
            .relative(path.join(repositoryRoot, 'schemas'), refFile)
            .replace(/\.openapi\.json$/, '')
            .replaceAll('__', '_'),
        });
      }
    }

    const jsonSchema = { definitions: schemas } as Parameters<typeof compile>[0];
    const tsSource = stripRootReferenceComments(
      await compile(jsonSchema, '', {
        bannerComment: TS_BANNER_COMMENT,
        declareExternallyReferenced: false,
        unreachableDefinitions: true,
        unknownAny: true,
        additionalProperties: false,
      }),
    );
    const tsImports = [
      ...[...spanTypes].map(([name, spanModulePath]) => [name, `./${spanModulePath}`] as const),
      ...[...valueTypes].map(([name, valueType]) => [name, `../${valueType.modulePath}`] as const),
    ]
      .filter(([name]) => new RegExp(String.raw`\b${name}\b`).test(tsSource))
      .map(([name, importPath]) => `import type { ${name} } from '${importPath}';\n`);
    fs.writeFileSync(
      path.join(jsOutputDir, `${modulePath}.ts`),
      tsSource.replace(TS_BANNER_COMMENT, `${TS_BANNER_COMMENT}\n\n${tsImports.join('')}`),
    );

    const refMappings = [...valueTypes.values()].map(
      (valueType) => `${valueType.refFile}=..${valueType.modulePath.replaceAll('/', '.')}`,
    );
    const pythonSchemas = Object.fromEntries(
      Object.entries(schemas).map(([name, schema]) => [name, mergeAllOf(schema)]),
    );
    execFileSync(
      'uv',
      [
        'run',
        '--project',
        'python',
        '--group',
        'schema-codegen',
        'datamodel-codegen',
        '--input-file-type',
        'openapi',
        '--output-model-type',
        'typing.TypedDict',
        '--no-use-closed-typed-dict',
        '--disable-timestamp',
        '--output',
        path.join(pythonOutputDir, `${modulePath}.py`),
        ...(refMappings.length > 0 ? ['--external-ref-mapping', ...refMappings] : []),
      ],
      {
        cwd: repositoryRoot,
        stdio: 'pipe',
        input: JSON.stringify({ ...document, components: { schemas: pythonSchemas } }),
      },
    );
  }
}
