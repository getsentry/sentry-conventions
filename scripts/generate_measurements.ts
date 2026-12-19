import * as fs from 'node:fs';
import * as path from 'node:path';
import type { MeasurementJson } from './types';

interface GenerateMeasurementsOptions {
  measurementsDir: string;
  jsOutputFilePath: string;
}

export async function generateMeasurements(options?: Partial<GenerateMeasurementsOptions>) {
  const repositoryRoot = path.join(__dirname, '..');
  const measurementsDir = options?.measurementsDir ?? path.join(repositoryRoot, 'model', 'measurements');
  const jsOutputFilePath =
    options?.jsOutputFilePath ??
    path.join(repositoryRoot, 'javascript', 'sentry-conventions', 'src', 'measurements.ts');

  // Sort for deterministic output, since readdir order depends on the file system.
  const measurements = fs
    .readdirSync(measurementsDir)
    .filter((file) => file.endsWith('.json'))
    .sort()
    .map((file) => JSON.parse(fs.readFileSync(path.join(measurementsDir, file), 'utf-8')) as MeasurementJson);

  let entries = '';
  for (const { key, attribute } of measurements) {
    if (attribute) {
      entries += `  ${JSON.stringify(key)}: ${JSON.stringify(attribute)},\n`;
    }
  }

  const content = `// This is an auto-generated file. Do not edit!

/**
 * The attribute that replaces each legacy span measurement, by measurement key, as defined in
 * \`model/measurements\`. Measurements without a replacement attribute are left out.
 */
export const MEASUREMENT_ATTRIBUTES: Readonly<Record<string, string>> = {
${entries}};
`;

  fs.writeFileSync(jsOutputFilePath, content);
}
