export type AttributeValue = string | boolean | number | string[] | boolean[] | number[];

export interface AttributeJson {
  key: string;
  brief: string;
  has_dynamic_suffix?: boolean;
  type: 'string' | 'boolean' | 'integer' | 'double' | 'string[]' | 'boolean[]' | 'integer[]' | 'double[]' | 'any';
  apply_scrubbing: {
    key: 'auto' | 'manual' | 'never';
    reason?: string;
  };
  is_in_otel: boolean;
  visibility?: 'public' | 'internal';
  example?: AttributeValue;
  examples?: AttributeValue[];
  enum_values?: { value: string; brief?: string }[];
  deprecation?: {
    replacement?: string;
    reason?: string;
    _status: 'backfill' | 'normalize' | 'transform' | null;
    transformation?: string;
  };
  alias?: string[];
  search_alias?: {
    name: string;
    type?: 'byte' | 'currency' | 'millisecond' | 'percentage' | 'second';
    deprecated_aliases?: string[];
  };
  additional_context?: string[];
  changelog?: { version: string; prs?: number[]; description?: string }[];
}

/** The YAML frontmatter of a namespace README (model/attributes/<namespace>/README.md). */
export interface NamespaceJson {
  namespace: string;
  brief: string;
  includes?: string[];
  excludes?: { description: string; see: string }[];
}

export interface NameJson {
  brief: string;
  operations: {
    name?: string;
    brief: string;
    is_in_otel: boolean;
    otel_notes?: string;
    ops: string[];
    templates: string[];
    examples?: string[];
  }[];
}

export interface DescriptionJson {
  brief: string;
  operations: {
    name?: string;
    brief: string;
    ops: string[];
    templates: string[];
    examples?: string[];
  }[];
}

export interface MeasurementJson {
  key: string;
  full_name: string;
  brief?: string;
  unit: string;
  platform: 'web' | 'mobile';
  attribute?: string;
}

export interface OpFieldJson {
  name: string;
  description?: string;
  deprecation?: {
    replacement?: string;
    note?: string;
  };
}

export interface MetricJson {
  key: string;
  brief: string;
  instrument: 'gauge' | 'counter' | 'distribution';
  unit: string;
  is_in_otel: boolean;
  requirement_level: 'required' | 'recommended' | 'opt_in';
  attributes?: string[];
}

export interface OpJson {
  name: string;
  description?: string;
  fields: OpFieldJson[];
}

export interface AttributeTransformationJson {
  id: string;
  brief: string;
  inputs: AttributeTransformationAttributeReference[];
  outputs: AttributeTransformationAttributeReference[];
  actions: string[];
  examples: AttributeTransformationExample[];
}

export interface AttributeTransformationAttributeReference {
  attribute: string;
  brief?: string;
}

export interface AttributeTransformationExample {
  name: string;
  input: Record<string, unknown>;
  output: Record<string, unknown>;
}
