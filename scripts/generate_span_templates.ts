import * as fs from 'node:fs';
import * as path from 'node:path';
import type { DescriptionJson, NameJson } from './types';

interface GenerateSpanTemplatesOptions {
  nameDir: string;
  descriptionDir: string;
  jsNameOutputFilePath: string;
  jsDescriptionOutputFilePath: string;
}

interface TemplateKind {
  /** The model directory, e.g. `name`. */
  dir: string;
  /** The generated constant holding the templates. */
  constantName: string;
  /** The generated function rendering the templates. */
  functionName: string;
  /** What the templates produce, e.g. `span name`. */
  noun: string;
}

const NAME: TemplateKind = {
  dir: 'name',
  constantName: 'SPAN_NAME_TEMPLATES',
  functionName: 'getSpanName',
  noun: 'span name',
};

const DESCRIPTION: TemplateKind = {
  dir: 'description',
  constantName: 'SPAN_DESCRIPTION_TEMPLATES',
  functionName: 'getSpanDescription',
  noun: 'span description',
};

export async function generateSpanTemplates(options?: Partial<GenerateSpanTemplatesOptions>) {
  const repositoryRoot = path.join(__dirname, '..');
  const jsSourceDir = path.join(repositoryRoot, 'javascript', 'sentry-conventions', 'src');

  writeToJs(
    NAME,
    options?.nameDir ?? path.join(repositoryRoot, 'model', 'name'),
    options?.jsNameOutputFilePath ?? path.join(jsSourceDir, 'name.ts'),
  );
  writeToJs(
    DESCRIPTION,
    options?.descriptionDir ?? path.join(repositoryRoot, 'model', 'description'),
    options?.jsDescriptionOutputFilePath ?? path.join(jsSourceDir, 'description.ts'),
  );
}

function writeToJs(kind: TemplateKind, modelDir: string, outputFilePath: string) {
  // Sort for deterministic output, since readdir order depends on the file system.
  const files = fs
    .readdirSync(modelDir)
    .filter((file) => file.endsWith('.json'))
    .sort();

  const seenOps = new Map<string, string>();
  let entries = '';

  for (const file of files) {
    const content = JSON.parse(fs.readFileSync(path.join(modelDir, file), 'utf-8')) as NameJson | DescriptionJson;

    entries += `  // Path: model/${kind.dir}/${file}\n`;
    for (const operation of content.operations) {
      // Each op must resolve to exactly one list of templates, like the match arms Relay generates.
      for (const op of operation.ops) {
        const previous = seenOps.get(op);
        if (previous) {
          throw new Error(`op "${op}" is defined in both model/${kind.dir}/${previous} and model/${kind.dir}/${file}`);
        }
        seenOps.set(op, file);
      }

      entries += `  {\n    ops: ${JSON.stringify(operation.ops)},\n    templates: ${JSON.stringify(operation.templates)},\n  },\n`;
    }
  }

  const content = `// This is an auto-generated file. Do not edit!

import { renderSpanTemplate } from './template';
import type { SpanTemplates, TemplateAttributes } from './template';

export type { SpanTemplates, TemplateAttributes } from './template';

/**
 * The ${kind.noun} templates of each group of span operations, as defined in \`model/${kind.dir}\`.
 */
export const ${kind.constantName}: readonly SpanTemplates[] = [
${entries}];

/**
 * Builds the ${kind.noun} of a span with operation \`op\` from its attributes, the same way Relay does.
 *
 * Returns \`undefined\` if there are no templates for \`op\`, or none of them can be filled from \`attributes\`.
 */
export function ${kind.functionName}(op: string, attributes: TemplateAttributes): string | undefined {
  return renderSpanTemplate(${kind.constantName}, op, attributes);
}
`;

  fs.writeFileSync(outputFilePath, content);
}
