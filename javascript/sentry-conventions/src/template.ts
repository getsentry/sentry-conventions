/**
 * The span name or description templates of a group of span operations.
 */
export interface SpanTemplates {
  /** The span operations the templates apply to. */
  readonly ops: readonly string[];
  /**
   * Templates in order of preference. `{{key}}` stands for the value of the attribute `key`.
   * A template without placeholders is a static fallback.
   */
  readonly templates: readonly string[];
}

/** Span attributes by attribute key. */
export type TemplateAttributes = Readonly<Record<string, unknown>>;

const PLACEHOLDER = /\{\{([A-Za-z0-9._]+)\}\}/g;

/**
 * Returns the first template for `op` whose placeholders all have a value in `attributes`,
 * with the placeholders replaced by those values, or `undefined` if no template applies.
 *
 * This matches how Relay derives span names and descriptions:
 * - strings, booleans and numbers are inserted as they are
 * - arrays are inserted as their non-null items, joined with `", "`
 * - any other value, including `null` and objects, counts as missing
 */
export function renderSpanTemplate(
  conventions: readonly SpanTemplates[],
  op: string,
  attributes: TemplateAttributes,
): string | undefined {
  const convention = conventions.find((candidate) => candidate.ops.includes(op));
  if (!convention) {
    return undefined;
  }

  for (const template of convention.templates) {
    const rendered = renderTemplate(template, attributes);
    if (rendered !== undefined) {
      return rendered;
    }
  }

  return undefined;
}

function renderTemplate(template: string, attributes: TemplateAttributes): string | undefined {
  let complete = true;
  const rendered = template.replace(PLACEHOLDER, (_, key: string) => {
    const value = attributes[key];
    if (!isRenderable(value)) {
      complete = false;
      return '';
    }
    return formatValue(value);
  });

  return complete ? rendered : undefined;
}

function isRenderable(value: unknown): boolean {
  return (
    typeof value === 'string' ||
    typeof value === 'boolean' ||
    typeof value === 'number' ||
    typeof value === 'bigint' ||
    Array.isArray(value)
  );
}

function formatValue(value: unknown): string {
  if (Array.isArray(value)) {
    return value
      .filter((item) => item !== null && item !== undefined)
      .map(formatValue)
      .join(', ');
  }

  // Relay inserts nested objects as an empty string.
  return isRenderable(value) ? String(value) : '';
}
