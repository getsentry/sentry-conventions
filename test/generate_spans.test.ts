import fs from 'node:fs';
import os from 'node:os';
import path from 'node:path';

import { describe, expect, it } from 'vitest';

import { generateSpans } from '../scripts/generate_spans';

describe('generateSpans', () => {
  it('generates TypeScript and Python types for each span specification', async () => {
    const temporaryDirectory = fs.mkdtempSync(path.join(os.tmpdir(), 'sentry-conventions-'));
    const spansDir = path.join(temporaryDirectory, 'spans');
    const jsOutputDir = path.join(temporaryDirectory, 'js');
    const pythonOutputDir = path.join(temporaryDirectory, 'python');
    const schemasDir = path.resolve(__dirname, '../schemas');
    const argumentsSchema = path.join(schemasDir, 'gen_ai__tool__call__arguments.openapi.json');
    fs.mkdirSync(path.join(spansDir, 'example'), { recursive: true });
    fs.writeFileSync(
      path.join(spansDir, 'example', 'example__client.openapi.json'),
      JSON.stringify({
        openapi: '3.2.1',
        info: { title: 'Example Client Span', description: 'An example span.', version: '0.1.0' },
        components: {
          schemas: {
            ExampleSpanAttributes: {
              description: 'Attributes of an example.client span.',
              properties: {
                'example.operation.name': { type: 'string', const: 'request' },
                'example.request.count': { type: 'integer', minimum: 0 },
                'example.request.arguments': {
                  type: 'string',
                  contentMediaType: 'application/json',
                  contentSchema: { $ref: `${argumentsSchema}#/components/schemas/ToolCallArguments` },
                },
              },
              required: ['example.operation.name'],
              type: 'object',
            },
          },
        },
      }),
    );

    try {
      await generateSpans({ spansDir, schemasDir, jsOutputDir, pythonOutputDir });

      const typescript = fs.readFileSync(path.join(jsOutputDir, 'example_client.ts'), 'utf8');
      expect(typescript).toContain('export interface ExampleSpanAttributes {');
      expect(typescript).toMatch(/["']example\.operation\.name["']: ["']request["'];/);
      expect(typescript).toMatch(/["']example\.request\.count["']\?: number;/);
      expect(typescript).not.toContain('referenced by `undefined`');

      const python = fs.readFileSync(path.join(pythonOutputDir, 'example_client.py'), 'utf8');
      expect(python).toMatch(/ExampleSpanAttributes = TypedDict\(/);
      expect(python).toMatch(/["']example\.operation\.name["']: Literal\[["']request["']\],/);
      expect(python).toMatch(/["']example\.request\.count["']: NotRequired\[int\],/);
      expect(typescript).toContain("import type { ToolCallArguments } from '../gen_ai_tool_call_arguments';");
      expect(typescript).toMatch(/["']example\.request\.arguments["']\?: ToolCallArguments;/);
      expect(python).toContain('from ..gen_ai_tool_call_arguments import ToolCallArguments');
      expect(python).toMatch(/["']example\.request\.arguments["']: NotRequired\[ToolCallArguments\],/);
    } finally {
      fs.rmSync(temporaryDirectory, { recursive: true });
    }
  });
});
