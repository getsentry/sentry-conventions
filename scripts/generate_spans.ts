import { execFileSync } from 'node:child_process';
import * as fs from 'node:fs';
import * as os from 'node:os';
import * as path from 'node:path';
import { compile } from 'json-schema-to-typescript';
import { TS_BANNER_COMMENT, stripRootReferenceComments } from './generate_attributes';

interface GenerateSpansOptions {
  spansDir: string;
  schemasDir: string;
  jsOutputDir: string;
  pythonOutputDir: string;
}

type Schemas = Record<string, { properties?: Record<string, { $ref?: string; contentSchema?: { $ref?: string } }> }>;

/** A value type a span type references, e.g. ToolCallArguments in _schemas/gen_ai_tool_call_arguments. */
interface ValueTypeRef {
  ref: string;
  name: string;
  /** Module path relative to _schemas/, e.g. `gen_ai_tool_call_arguments` or `shared/gen_ai_parts`. */
  modulePath: string;
}

export async function generateSpans(options?: Partial<GenerateSpansOptions>) {
  const repositoryRoot = path.join(__dirname, '..');
  const spansDir = options?.spansDir ?? path.join(repositoryRoot, 'model', 'spans');
  const schemasDir = options?.schemasDir ?? path.join(repositoryRoot, 'schemas');
  const jsOutputDir =
    options?.jsOutputDir ?? path.join(repositoryRoot, 'javascript', 'sentry-conventions', 'src', '_schemas', 'spans');
  const pythonOutputDir =
    options?.pythonOutputDir ?? path.join(repositoryRoot, 'python', 'src', 'sentry_conventions', '_schemas', 'spans');
  const pythonDir = path.join(repositoryRoot, 'python');

  fs.mkdirSync(jsOutputDir, { recursive: true });
  fs.mkdirSync(pythonOutputDir, { recursive: true });

  const files = (await Array.fromAsync(fs.promises.glob('**/*.openapi.json', { cwd: spansDir }))).sort();
  for (const file of files) {
    const openapiFile = path.join(spansDir, file);
    const moduleName = path.basename(file, '.openapi.json').replaceAll('__', '_');
    const document = JSON.parse(fs.readFileSync(openapiFile, 'utf-8')) as { components?: { schemas?: Schemas } };
    const schemas = document.components?.schemas;
    if (!schemas) continue;

    // Types describe values as SDKs set them, before serialization: JSON-valued attributes use their value types.
    const { clientSchemas, valueTypes } = toClientSchemas(schemas, path.dirname(openapiFile), schemasDir);
    fs.writeFileSync(
      path.join(jsOutputDir, `${moduleName}.ts`),
      await compileTypeScript(clientSchemas, openapiFile, valueTypes),
    );

    // datamodel-codegen reads its input from disk, so write the transformed specification to a temporary file.
    const temporaryDirectory = fs.mkdtempSync(path.join(os.tmpdir(), 'sentry-conventions-spans-'));
    try {
      const clientFile = path.join(temporaryDirectory, path.basename(openapiFile));
      fs.writeFileSync(clientFile, JSON.stringify({ ...document, components: { schemas: clientSchemas } }));
      compilePython(pythonDir, clientFile, path.join(pythonOutputDir, `${moduleName}.py`), valueTypes);
    } finally {
      fs.rmSync(temporaryDirectory, { recursive: true });
    }
  }
}

/** Replaces each `contentSchema`-linked property with a direct reference to its value type. */
function toClientSchemas(schemas: Schemas, specDir: string, schemasDir: string) {
  const valueTypes: ValueTypeRef[] = [];
  const clientSchemas = structuredClone(schemas);
  for (const schema of Object.values(clientSchemas)) {
    for (const [key, property] of Object.entries(schema.properties ?? {})) {
      const relativeRef = property.contentSchema?.$ref;
      if (!relativeRef) continue;
      const [refFile, pointer] = relativeRef.split('#');
      // Absolute refs resolve from both the original spec location and the temporary file.
      const ref = `${path.resolve(specDir, refFile!)}#${pointer}`;
      valueTypes.push({
        ref,
        name: pointer!.split('/').pop()!,
        modulePath: path
          .relative(schemasDir, path.resolve(specDir, refFile!))
          .replace(/\.openapi\.json$/, '')
          .replaceAll('__', '_'),
      });
      schema.properties![key] = { $ref: ref };
    }
  }
  return { clientSchemas, valueTypes };
}

async function compileTypeScript(schemas: Schemas, openapiFile: string, valueTypes: ValueTypeRef[]) {
  const tsSource = stripRootReferenceComments(
    await compile({ definitions: schemas } as Parameters<typeof compile>[0], '', {
      bannerComment: TS_BANNER_COMMENT,
      cwd: path.dirname(openapiFile),
      declareExternallyReferenced: false,
      unreachableDefinitions: true,
      unknownAny: true,
    }),
  );
  // Value types declared with `tsType` (e.g. `unknown`) are inlined, so only import names the output uses.
  const imports = valueTypes
    .filter(({ name }) => new RegExp(String.raw`\b${name}\b`).test(tsSource))
    .map(({ name, modulePath }) => `import type { ${name} } from '../${modulePath}';\n`);
  return imports.length > 0
    ? tsSource.replace(TS_BANNER_COMMENT, `${TS_BANNER_COMMENT}\n\n${imports.join('')}`)
    : tsSource;
}

function compilePython(pythonDir: string, inputFile: string, outputFile: string, valueTypes: ValueTypeRef[]) {
  // Span modules live in _schemas/spans/, one package below _schemas/.
  const refMappings = valueTypes.map(
    ({ ref, modulePath }) => `${ref.split('#')[0]}=..${modulePath.replaceAll('/', '.')}`,
  );
  execFileSync(
    'uv',
    [
      'run',
      '--group',
      'schema-codegen',
      'datamodel-codegen',
      '--input-file-type',
      'openapi',
      '--output-model-type',
      'typing.TypedDict',
      '--no-use-closed-typed-dict',
      '--disable-timestamp',
      '--input',
      inputFile,
      '--output',
      outputFile,
      ...(refMappings.length > 0 ? ['--external-ref-mapping', ...refMappings] : []),
    ],
    { cwd: pythonDir, stdio: 'pipe' },
  );
}
