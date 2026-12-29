import { describe, expect, it } from 'vitest';

import { SPAN_DESCRIPTION_TEMPLATES, getSpanDescription } from '../javascript/sentry-conventions/src/description';
import { SPAN_NAME_TEMPLATES, getSpanName } from '../javascript/sentry-conventions/src/name';
import { renderSpanTemplate } from '../javascript/sentry-conventions/src/template';
import type { SpanTemplates } from '../javascript/sentry-conventions/src/template';

// The canned conventions Relay's `relay-conventions` build script generates for its own tests.
const relayTestConventions: SpanTemplates[] = [
  { ops: ['op_with_literal_name'], templates: ['literal name'] },
  {
    ops: ['op_with_attributes_1', 'op_with_attributes_2'],
    templates: ['{{attr1}}', '{{attr2}} {{attr3}}', 'prefix {{attr3}} suffix', 'fallback literal'],
  },
  { ops: ['op_in_second_name_file'], templates: ['second file literal name'] },
];

function render(op: string, attributes: Record<string, unknown>): string | undefined {
  return renderSpanTemplate(relayTestConventions, op, attributes);
}

describe('renderSpanTemplate', () => {
  it('renders a template without attributes', () => {
    expect(render('op_with_literal_name', {})).toBe('literal name');
  });

  it('uses the same templates for every op of a group', () => {
    expect(render('op_with_attributes_1', { attr1: 'foo' })).toBe('foo');
    expect(render('op_with_attributes_2', { attr1: 'foo' })).toBe('foo');
  });

  it('skips templates with missing attributes', () => {
    expect(render('op_with_attributes_1', { attr2: 'bar', attr3: 'baz' })).toBe('bar baz');
  });

  it('keeps literal prefixes and suffixes', () => {
    expect(render('op_with_attributes_1', { attr3: 'baz' })).toBe('prefix baz suffix');
  });

  it('falls back to the literal template', () => {
    expect(render('op_with_attributes_1', {})).toBe('fallback literal');
  });

  it('considers every group', () => {
    expect(render('op_in_second_name_file', {})).toBe('second file literal name');
  });

  it('returns undefined for unknown ops', () => {
    expect(render('unknown_op', {})).toBeUndefined();
  });

  it('renders booleans and numbers', () => {
    expect(render('op_with_attributes_1', { attr1: true })).toBe('true');
    expect(render('op_with_attributes_1', { attr1: 123 })).toBe('123');
    expect(render('op_with_attributes_1', { attr1: BigInt(123) })).toBe('123');
    expect(render('op_with_attributes_1', { attr1: 1.23 })).toBe('1.23');
  });

  it('joins array items with a comma', () => {
    expect(render('op_with_attributes_1', { attr2: ['posts:123', null, 'posts:456'], attr3: 789 })).toBe(
      'posts:123, posts:456 789',
    );
  });

  it('treats null and objects as missing', () => {
    expect(render('op_with_attributes_1', { attr1: null, attr3: 'baz' })).toBe('prefix baz suffix');
    expect(render('op_with_attributes_1', { attr1: { nested: true }, attr3: 'baz' })).toBe('prefix baz suffix');
  });

  it('renders an empty string as a value', () => {
    expect(render('op_with_attributes_1', { attr1: '' })).toBe('');
  });
});

describe('span templates in the model', () => {
  const placeholder = /\{\{[A-Za-z0-9._]+\}\}/g;

  // Relay fails its build on templates its parser cannot read.
  it.each([
    ['name', SPAN_NAME_TEMPLATES],
    ['description', SPAN_DESCRIPTION_TEMPLATES],
  ])('only uses placeholders Relay can parse in %s templates', (_, conventions) => {
    for (const template of conventions.flatMap((convention) => convention.templates)) {
      expect(template, 'templates must not be empty').not.toBe('');
      expect(template.replace(placeholder, ''), `bad placeholder in "${template}"`).not.toContain('{{');
    }
  });
});

describe('getSpanName', () => {
  it('uses the most preferred template that can be filled', () => {
    expect(getSpanName('db', { 'db.query.summary': 'SELECT users', 'db.operation.name': 'SELECT' })).toBe(
      'SELECT users',
    );
    expect(getSpanName('db.query', { 'db.operation.name': 'findAndModify', 'db.collection.name': 'products' })).toBe(
      'findAndModify products',
    );
    expect(getSpanName('db', { 'server.address': 'localhost', 'server.port': 5432 })).toBe('localhost:5432');
  });

  it('falls back to the static name', () => {
    expect(getSpanName('db', {})).toBe('Database operation');
  });

  it('returns undefined for ops without a convention', () => {
    expect(getSpanName('unknown.op', {})).toBeUndefined();
  });
});

describe('getSpanDescription', () => {
  it('uses the most preferred template that can be filled', () => {
    expect(
      getSpanDescription('http.client', { 'http.request.method': 'GET', 'url.full': 'https://example.com/users' }),
    ).toBe('GET https://example.com/users');
    expect(
      getSpanDescription('db', {
        'rpc.service': 'DynamoDB',
        'rpc.method': 'BatchGetItem',
        'aws.dynamodb.table_names': ['customers', 'orders'],
      }),
    ).toBe('DynamoDB.BatchGetItem customers, orders');
  });

  it('returns undefined when no template can be filled', () => {
    expect(getSpanDescription('http.client', {})).toBeUndefined();
  });
});
