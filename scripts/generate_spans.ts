import { execFileSync } from 'node:child_process';
import * as fs from 'node:fs';
import * as path from 'node:path';
import { fileURLToPath, pathToFileURL } from 'node:url';
import { compile } from 'json-schema-to-typescript';
import { TS_BANNER_COMMENT, stripRootReferenceComments } from './generate_attributes';

type SpanSchema = {
  $ref?: string;
  allOf?: SpanSchema[];
  properties?: Record<string, { $ref?: string; tsType?: string; contentSchema?: { $ref: string } }>;
};
type Schemas = Record<string, SpanSchema>;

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
    const spanRefs: { schema: SpanSchema; refUrl: URL }[] = [];
    for (const schema of Object.values(schemas).flatMap((schema) => [schema, ...(schema.allOf ?? [])])) {
      if (schema.$ref) {
        const refUrl = new URL(schema.$ref, pathToFileURL(openapiFile));
        const refFile = fileURLToPath(refUrl);
        schema.$ref = `${refFile}${refUrl.hash}`;
        spanRefs.push({ schema, refUrl });
        spanTypes.set(path.basename(refUrl.hash), path.basename(refFile, '.openapi.json').replaceAll('__', '_'));
      }
      const properties = schema.properties ?? {};
      for (const [key, { contentSchema }] of Object.entries(properties)) {
        if (!contentSchema) continue;
        const refUrl = new URL(contentSchema.$ref, pathToFileURL(openapiFile));
        const refFile = fileURLToPath(refUrl);
        properties[key] = { $ref: `${refFile}${refUrl.hash}`, tsType: path.basename(refUrl.hash) };
        valueTypes.set(path.basename(refUrl.hash), {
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

    for (const { schema, refUrl } of spanRefs) {
      const { components } = JSON.parse(fs.readFileSync(refUrl, 'utf-8')) as { components: { schemas: Schemas } };
      Object.assign(schema, components.schemas[path.basename(refUrl.hash)]);
      delete schema.$ref;
    }

    const refMappings = [...valueTypes.values()].map(
      (valueType) => `${valueType.refFile}=..${valueType.modulePath.replaceAll('/', '.')}`,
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
        input: JSON.stringify(document),
      },
    );
  }
}
