// This is an auto-generated file. Do not edit!

import type * as attributes from './attributes';

export type AttributeSearchType = attributes.AttributeType | attributes.SearchAliasType;

export interface AttributeSearchMetadata {
  /** The original attribute key before it is exposed under its search name */
  canonicalName: attributes.AttributeName;
  /** The type exposed by Sentry search */
  type: AttributeSearchType;
  /** A description of the attribute */
  brief: string;
  /** Whether the attribute is internal to Sentry */
  internal?: true;
  /**
   * Present when the attribute is deprecated but does not join a replacement's
   * deprecation chain. `backfill` and `normalize` deprecations are omitted
   * because those keys already appear in that chain.
   */
  deprecated?: true;
  /**
   * Names that resolve to this search field, preferred search name first.
   *
   * Unlike attribute key chains, this also lists deprecated attributes whose
   * status is not `backfill` or `normalize`. Their values stay on the old
   * key, but the chain still leads search users to the preferred name.
   */
  deprecationChain: readonly string[];
}

/**
 * Search name for {@link attributes.ADDRESS}. `address`
 *
 * @deprecated Use {@link SEARCH_SERVER__ADDRESS} (`server.address`) instead
 */
export const SEARCH_ADDRESS = 'address';

/**
 * Search name for {@link attributes.AI_CITATIONS}. `ai.citations`
 *
 * @deprecated
 */
export const SEARCH_AI__CITATIONS = 'ai.citations';

/**
 * Search name for {@link attributes.AI_COMPLETION_TOKENS_USED}. `ai.completion_tokens.used`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__OUTPUT_TOKENS} (`gen_ai.usage.output_tokens`) instead
 */
export const SEARCH_AI__COMPLETION_TOKENS__USED = 'ai.completion_tokens.used';

/**
 * Search name for {@link attributes.AI_DOCUMENTS}. `ai.documents`
 *
 * @deprecated
 */
export const SEARCH_AI__DOCUMENTS = 'ai.documents';

/**
 * Search name for {@link attributes.AI_FINISH_REASON}. `ai.finish_reason`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__RESPONSE__FINISH_REASONS} (`gen_ai.response.finish_reasons`) instead
 */
export const SEARCH_AI__FINISH_REASON = 'ai.finish_reason';

/**
 * Search name for {@link attributes.AI_FREQUENCY_PENALTY}. `ai.frequency_penalty`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__REQUEST__FREQUENCY_PENALTY} (`gen_ai.request.frequency_penalty`) instead
 */
export const SEARCH_AI__FREQUENCY_PENALTY = 'ai.frequency_penalty';

/**
 * Search name for {@link attributes.AI_FUNCTION_CALL}. `ai.function_call`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__NAME} (`gen_ai.tool.name`) instead
 */
export const SEARCH_AI__FUNCTION_CALL = 'ai.function_call';

/**
 * Search name for {@link attributes.AI_GENERATION_ID}. `ai.generation_id`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__RESPONSE__ID} (`gen_ai.response.id`) instead
 */
export const SEARCH_AI__GENERATION_ID = 'ai.generation_id';

/**
 * Search name for {@link attributes.AI_INPUT_MESSAGES}. `ai.input_messages`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__INPUT__MESSAGES} (`gen_ai.input.messages`) instead
 */
export const SEARCH_AI__INPUT_MESSAGES = 'ai.input_messages';

/**
 * Search name for {@link attributes.AI_IS_SEARCH_REQUIRED}. `ai.is_search_required`
 *
 * @deprecated
 */
export const SEARCH_AI__IS_SEARCH_REQUIRED = 'ai.is_search_required';

/**
 * Search name for {@link attributes.AI_METADATA}. `ai.metadata`
 *
 * @deprecated
 */
export const SEARCH_AI__METADATA = 'ai.metadata';

/**
 * Search name for {@link attributes.AI_MODEL_ID}. `ai.model.id`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__REQUEST__MODEL} (`gen_ai.request.model`) instead
 */
export const SEARCH_AI__MODEL__ID = 'ai.model.id';

/**
 * Search name for {@link attributes.AI_MODEL_PROVIDER}. `ai.model.provider`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__PROVIDER__NAME} (`gen_ai.provider.name`) instead
 */
export const SEARCH_AI__MODEL__PROVIDER = 'ai.model.provider';

/**
 * Search name for {@link attributes._AI_MODEL_ID}. `ai.model_id`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__REQUEST__MODEL} (`gen_ai.request.model`) instead
 */
export const SEARCH_AI__MODEL_ID = 'ai.model_id';

/**
 * Search name for {@link attributes.AI_PIPELINE_NAME}. `ai.pipeline.name`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__PIPELINE__NAME} (`gen_ai.pipeline.name`) instead
 */
export const SEARCH_AI__PIPELINE__NAME = 'ai.pipeline.name';

/**
 * Search name for {@link attributes.AI_PREAMBLE}. `ai.preamble`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__SYSTEM_INSTRUCTIONS} (`gen_ai.system_instructions`) instead
 */
export const SEARCH_AI__PREAMBLE = 'ai.preamble';

/**
 * Search name for {@link attributes.AI_PRESENCE_PENALTY}. `ai.presence_penalty`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__REQUEST__PRESENCE_PENALTY} (`gen_ai.request.presence_penalty`) instead
 */
export const SEARCH_AI__PRESENCE_PENALTY = 'ai.presence_penalty';

/**
 * Search name for {@link attributes.AI_PROMPT}. `ai.prompt`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__INPUT__MESSAGES} (`gen_ai.input.messages`) instead
 */
export const SEARCH_AI__PROMPT = 'ai.prompt';

/**
 * Search name for {@link attributes.AI_PROMPT_MESSAGES}. `ai.prompt.messages`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__INPUT__MESSAGES} (`gen_ai.input.messages`) instead
 */
export const SEARCH_AI__PROMPT__MESSAGES = 'ai.prompt.messages';

/**
 * Search name for {@link attributes.AI_PROMPT_TOOLS}. `ai.prompt.tools`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__DEFINITIONS} (`gen_ai.tool.definitions`) instead
 */
export const SEARCH_AI__PROMPT__TOOLS = 'ai.prompt.tools';

/**
 * Search name for {@link attributes.AI_PROMPT_TOKENS_USED}. `ai.prompt_tokens.used`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__INPUT_TOKENS} (`gen_ai.usage.input_tokens`) instead
 */
export const SEARCH_AI__PROMPT_TOKENS__USED = 'ai.prompt_tokens.used';

/**
 * Search name for {@link attributes.AI_RAW_PROMPTING}. `ai.raw_prompting`
 *
 * @deprecated
 */
export const SEARCH_AI__RAW_PROMPTING = 'ai.raw_prompting';

/**
 * Search name for {@link attributes.AI_RESPONSE_ID}. `ai.response.id`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__RESPONSE__ID} (`gen_ai.response.id`) instead
 */
export const SEARCH_AI__RESPONSE__ID = 'ai.response.id';

/**
 * Search name for {@link attributes.AI_RESPONSE_MODEL}. `ai.response.model`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__RESPONSE__MODEL} (`gen_ai.response.model`) instead
 */
export const SEARCH_AI__RESPONSE__MODEL = 'ai.response.model';

/**
 * Search name for {@link attributes.AI_RESPONSE_OBJECT}. `ai.response.object`
 *
 * @deprecated
 */
export const SEARCH_AI__RESPONSE__OBJECT = 'ai.response.object';

/**
 * Search name for {@link attributes.AI_RESPONSE_TEXT}. `ai.response.text`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__OUTPUT__MESSAGES} (`gen_ai.output.messages`) instead
 */
export const SEARCH_AI__RESPONSE__TEXT = 'ai.response.text';

/**
 * Search name for {@link attributes.AI_RESPONSE_TIMESTAMP}. `ai.response.timestamp`
 *
 * @deprecated
 */
export const SEARCH_AI__RESPONSE__TIMESTAMP = 'ai.response.timestamp';

/**
 * Search name for {@link attributes.AI_RESPONSE_TOOLCALLS}. `ai.response.toolCalls`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__OUTPUT__MESSAGES} (`gen_ai.output.messages`) instead
 */
export const SEARCH_AI__RESPONSE__TOOLCALLS = 'ai.response.toolCalls';

/**
 * Search name for {@link attributes.AI_RESPONSE_FORMAT}. `ai.response_format`
 *
 * @deprecated
 */
export const SEARCH_AI__RESPONSE_FORMAT = 'ai.response_format';

/**
 * Search name for {@link attributes.AI_RESPONSES}. `ai.responses`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__OUTPUT__MESSAGES} (`gen_ai.output.messages`) instead
 */
export const SEARCH_AI__RESPONSES = 'ai.responses';

/**
 * Search name for {@link attributes.AI_SCHEMA}. `ai.schema`
 *
 * @deprecated
 */
export const SEARCH_AI__SCHEMA = 'ai.schema';

/**
 * Search name for {@link attributes.AI_SEARCH_QUERIES}. `ai.search_queries`
 *
 * @deprecated
 */
export const SEARCH_AI__SEARCH_QUERIES = 'ai.search_queries';

/**
 * Search name for {@link attributes.AI_SEARCH_RESULTS}. `ai.search_results`
 *
 * @deprecated
 */
export const SEARCH_AI__SEARCH_RESULTS = 'ai.search_results';

/**
 * Search name for {@link attributes.AI_SEED}. `ai.seed`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__REQUEST__SEED} (`gen_ai.request.seed`) instead
 */
export const SEARCH_AI__SEED = 'ai.seed';

/**
 * Search name for {@link attributes.AI_STREAMING}. `ai.streaming`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__RESPONSE__STREAMING} (`gen_ai.response.streaming`) instead
 */
export const SEARCH_AI__STREAMING = 'ai.streaming';

/**
 * Search name for {@link attributes.AI_TAGS}. `ai.tags`
 *
 * @deprecated
 */
export const SEARCH_AI__TAGS = 'ai.tags';

/**
 * Search name for {@link attributes.AI_TEMPERATURE}. `ai.temperature`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__REQUEST__TEMPERATURE} (`gen_ai.request.temperature`) instead
 */
export const SEARCH_AI__TEMPERATURE = 'ai.temperature';

/**
 * Search name for {@link attributes.AI_TEXTS}. `ai.texts`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__INPUT__MESSAGES} (`gen_ai.input.messages`) instead
 */
export const SEARCH_AI__TEXTS = 'ai.texts';

/**
 * Search name for {@link attributes.AI_TOOLCALL_ARGS}. `ai.toolCall.args`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__CALL__ARGUMENTS} (`gen_ai.tool.call.arguments`) instead
 */
export const SEARCH_AI__TOOLCALL__ARGS = 'ai.toolCall.args';

/**
 * Search name for {@link attributes.AI_TOOLCALL_RESULT}. `ai.toolCall.result`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__CALL__RESULT} (`gen_ai.tool.call.result`) instead
 */
export const SEARCH_AI__TOOLCALL__RESULT = 'ai.toolCall.result';

/**
 * Search name for {@link attributes.AI_TOOL_CALLS}. `ai.tool_calls`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__OUTPUT__MESSAGES} (`gen_ai.output.messages`) instead
 */
export const SEARCH_AI__TOOL_CALLS = 'ai.tool_calls';

/**
 * Search name for {@link attributes.AI_TOOLS}. `ai.tools`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__DEFINITIONS} (`gen_ai.tool.definitions`) instead
 */
export const SEARCH_AI__TOOLS = 'ai.tools';

/**
 * Search name for {@link attributes.AI_TOP_K}. `ai.top_k`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__REQUEST__TOP_K} (`gen_ai.request.top_k`) instead
 */
export const SEARCH_AI__TOP_K = 'ai.top_k';

/**
 * Search name for {@link attributes.AI_TOP_P}. `ai.top_p`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__REQUEST__TOP_P} (`gen_ai.request.top_p`) instead
 */
export const SEARCH_AI__TOP_P = 'ai.top_p';

/**
 * Search name for {@link attributes.AI_TOTAL_COST}. `ai.total_cost`
 */
export const SEARCH_AI__TOTAL_COST = 'ai.total_cost';

/**
 * Search name for {@link attributes.AI_TOTAL_TOKENS_USED}. `ai.total_tokens.used`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__TOTAL_TOKENS} (`gen_ai.usage.total_tokens`) instead
 */
export const SEARCH_AI__TOTAL_TOKENS__USED = 'ai.total_tokens.used';

/**
 * Search name for {@link attributes.AI_USAGE_TOKENS}. `ai.usage.tokens`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__TOTAL_TOKENS} (`gen_ai.usage.total_tokens`) instead
 */
export const SEARCH_AI__USAGE__TOKENS = 'ai.usage.tokens';

/**
 * Search name for {@link attributes.AI_VALUES}. `ai.values`
 *
 * @deprecated
 */
export const SEARCH_AI__VALUES = 'ai.values';

/**
 * Search name for {@link attributes.AI_WARNINGS}. `ai.warnings`
 *
 * @deprecated
 */
export const SEARCH_AI__WARNINGS = 'ai.warnings';

/**
 * Search name for {@link attributes.ANGULAR_VERSION}. `angular.version`
 */
export const SEARCH_ANGULAR__VERSION = 'angular.version';

/**
 * Search name for {@link attributes.ANTHROPIC_TOOL_RESULT_CONTENT}. `anthropic.tool_result.content`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__CALL__RESULT} (`gen_ai.tool.call.result`) instead
 */
export const SEARCH_ANTHROPIC__TOOL_RESULT__CONTENT = 'anthropic.tool_result.content';

/**
 * Search name for {@link attributes.APP_APP_BUILD}. `app.app_build`
 *
 * @deprecated Use {@link SEARCH_APP__BUILD} (`app.build`) instead
 */
export const SEARCH_APP__APP_BUILD = 'app.app_build';

/**
 * Search name for {@link attributes.APP_APP_IDENTIFIER}. `app.app_identifier`
 *
 * @deprecated Use {@link SEARCH_APP__IDENTIFIER} (`app.identifier`) instead
 */
export const SEARCH_APP__APP_IDENTIFIER = 'app.app_identifier';

/**
 * Search name for {@link attributes.APP_APP_NAME}. `app.app_name`
 *
 * @deprecated Use {@link SEARCH_APP__NAME} (`app.name`) instead
 */
export const SEARCH_APP__APP_NAME = 'app.app_name';

/**
 * Search name for {@link attributes.APP_APP_START_TIME}. `app.app_start_time`
 *
 * @deprecated Use {@link SEARCH_APP__START_TIME} (`app.start_time`) instead
 */
export const SEARCH_APP__APP_START_TIME = 'app.app_start_time';

/**
 * Search name for {@link attributes.APP_APP_VERSION}. `app.app_version`
 *
 * @deprecated Use {@link SEARCH_APP__VERSION} (`app.version`) instead
 */
export const SEARCH_APP__APP_VERSION = 'app.app_version';

/**
 * Search name for {@link attributes.APP_BUILD}. `app.build`
 */
export const SEARCH_APP__BUILD = 'app.build';

/**
 * Search name for {@link attributes.APP_IDENTIFIER}. `app.identifier`
 */
export const SEARCH_APP__IDENTIFIER = 'app.identifier';

/**
 * Search name for {@link attributes.APP_IN_FOREGROUND}. `app.in_foreground`
 */
export const SEARCH_APP__IN_FOREGROUND = 'app.in_foreground';

/**
 * Search name for {@link attributes.APP_NAME}. `app.name`
 */
export const SEARCH_APP__NAME = 'app.name';

/**
 * Search name for {@link attributes.APP_START_PHASE}. `app.start_phase`
 */
export const SEARCH_APP__START_PHASE = 'app.start_phase';

/**
 * Search name for {@link attributes.APP_START_TIME}. `app.start_time`
 */
export const SEARCH_APP__START_TIME = 'app.start_time';

/**
 * Search name for {@link attributes.APP_VERSION}. `app.version`
 */
export const SEARCH_APP__VERSION = 'app.version';

/**
 * Search name for {@link attributes.APP_VITALS_FRAMES_DELAY_VALUE}. `app.vitals.frames.delay.value`
 */
export const SEARCH_APP__VITALS__FRAMES__DELAY__VALUE = 'app.vitals.frames.delay.value';

/**
 * Search name for {@link attributes.APP_VITALS_FRAMES_FROZEN_COUNT}. `app.vitals.frames.frozen.count`
 */
export const SEARCH_APP__VITALS__FRAMES__FROZEN__COUNT = 'app.vitals.frames.frozen.count';

/**
 * Search name for {@link attributes.APP_VITALS_FRAMES_FROZEN_RATE}. `app.vitals.frames.frozen.rate`
 */
export const SEARCH_APP__VITALS__FRAMES__FROZEN__RATE = 'app.vitals.frames.frozen.rate';

/**
 * Search name for {@link attributes.APP_VITALS_FRAMES_SLOW_COUNT}. `app.vitals.frames.slow.count`
 */
export const SEARCH_APP__VITALS__FRAMES__SLOW__COUNT = 'app.vitals.frames.slow.count';

/**
 * Search name for {@link attributes.APP_VITALS_FRAMES_SLOW_RATE}. `app.vitals.frames.slow.rate`
 */
export const SEARCH_APP__VITALS__FRAMES__SLOW__RATE = 'app.vitals.frames.slow.rate';

/**
 * Search name for {@link attributes.APP_VITALS_FRAMES_TOTAL_COUNT}. `app.vitals.frames.total.count`
 */
export const SEARCH_APP__VITALS__FRAMES__TOTAL__COUNT = 'app.vitals.frames.total.count';

/**
 * Search name for {@link attributes.APP_VITALS_STALL_DURATION}. `app.vitals.stall.duration`
 */
export const SEARCH_APP__VITALS__STALL__DURATION = 'app.vitals.stall.duration';

/**
 * Search name for {@link attributes.APP_VITALS_STALL_PERCENTAGE}. `app.vitals.stall.percentage`
 */
export const SEARCH_APP__VITALS__STALL__PERCENTAGE = 'app.vitals.stall.percentage';

/**
 * Search name for {@link attributes.APP_VITALS_START_COLD_VALUE}. `app.vitals.start.cold.value`
 */
export const SEARCH_APP__VITALS__START__COLD__VALUE = 'app.vitals.start.cold.value';

/**
 * Search name for {@link attributes.APP_VITALS_START_PREWARMED}. `app.vitals.start.prewarmed`
 */
export const SEARCH_APP__VITALS__START__PREWARMED = 'app.vitals.start.prewarmed';

/**
 * Search name for {@link attributes.APP_VITALS_START_REASON}. `app.vitals.start.reason`
 */
export const SEARCH_APP__VITALS__START__REASON = 'app.vitals.start.reason';

/**
 * Search name for {@link attributes.APP_VITALS_START_SCREEN}. `app.vitals.start.screen`
 */
export const SEARCH_APP__VITALS__START__SCREEN = 'app.vitals.start.screen';

/**
 * Search name for {@link attributes.APP_VITALS_START_TYPE}. `app.vitals.start.type`
 */
export const SEARCH_APP__VITALS__START__TYPE = 'app.vitals.start.type';

/**
 * Search name for {@link attributes.APP_VITALS_START_WARM_VALUE}. `app.vitals.start.warm.value`
 */
export const SEARCH_APP__VITALS__START__WARM__VALUE = 'app.vitals.start.warm.value';

/**
 * Search name for {@link attributes.APP_VITALS_TTFD_VALUE}. `app.vitals.ttfd.value`
 */
export const SEARCH_APP__VITALS__TTFD__VALUE = 'app.vitals.ttfd.value';

/**
 * Search name for {@link attributes.APP_VITALS_TTID_VALUE}. `app.vitals.ttid.value`
 */
export const SEARCH_APP__VITALS__TTID__VALUE = 'app.vitals.ttid.value';

/**
 * Search name for {@link attributes.APP_VITALS_START_COLD_VALUE}. `app_start_cold`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__START__COLD__VALUE} (`app.vitals.start.cold.value`) instead
 */
export const SEARCH_APP_START_COLD = 'app_start_cold';

/**
 * Search name for {@link attributes.APP_START_TYPE}. `app_start_type`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__START__TYPE} (`app.vitals.start.type`) instead
 */
export const SEARCH_APP_START_TYPE = 'app_start_type';

/**
 * Search name for {@link attributes.APP_VITALS_START_WARM_VALUE}. `app_start_warm`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__START__WARM__VALUE} (`app.vitals.start.warm.value`) instead
 */
export const SEARCH_APP_START_WARM = 'app_start_warm';

/**
 * Search name for {@link attributes.ART_GC_BLOCKING_COUNT}. `art.gc.blocking_count`
 */
export const SEARCH_ART__GC__BLOCKING_COUNT = 'art.gc.blocking_count';

/**
 * Search name for {@link attributes.ART_GC_BLOCKING_TIME}. `art.gc.blocking_time`
 */
export const SEARCH_ART__GC__BLOCKING_TIME = 'art.gc.blocking_time';

/**
 * Search name for {@link attributes.ART_GC_PRE_OOME_COUNT}. `art.gc.pre_oome_count`
 */
export const SEARCH_ART__GC__PRE_OOME_COUNT = 'art.gc.pre_oome_count';

/**
 * Search name for {@link attributes.ART_GC_TOTAL_COUNT}. `art.gc.total_count`
 */
export const SEARCH_ART__GC__TOTAL_COUNT = 'art.gc.total_count';

/**
 * Search name for {@link attributes.ART_GC_TOTAL_TIME}. `art.gc.total_time`
 */
export const SEARCH_ART__GC__TOTAL_TIME = 'art.gc.total_time';

/**
 * Search name for {@link attributes.ART_GC_WAITING_TIME}. `art.gc.waiting_time`
 */
export const SEARCH_ART__GC__WAITING_TIME = 'art.gc.waiting_time';

/**
 * Search name for {@link attributes.ART_MEMORY_FREE}. `art.memory.free`
 */
export const SEARCH_ART__MEMORY__FREE = 'art.memory.free';

/**
 * Search name for {@link attributes.ART_MEMORY_FREE_UNTIL_GC}. `art.memory.free_until_gc`
 */
export const SEARCH_ART__MEMORY__FREE_UNTIL_GC = 'art.memory.free_until_gc';

/**
 * Search name for {@link attributes.ART_MEMORY_FREE_UNTIL_OOME}. `art.memory.free_until_oome`
 */
export const SEARCH_ART__MEMORY__FREE_UNTIL_OOME = 'art.memory.free_until_oome';

/**
 * Search name for {@link attributes.ART_MEMORY_MAX}. `art.memory.max`
 */
export const SEARCH_ART__MEMORY__MAX = 'art.memory.max';

/**
 * Search name for {@link attributes.ART_MEMORY_TOTAL}. `art.memory.total`
 */
export const SEARCH_ART__MEMORY__TOTAL = 'art.memory.total';

/**
 * Search name for {@link attributes.AWS_CLOUDWATCH_LOGS_LOG_GROUP}. `aws.cloudwatch.logs.log_group`
 */
export const SEARCH_AWS__CLOUDWATCH__LOGS__LOG_GROUP = 'aws.cloudwatch.logs.log_group';

/**
 * Search name for {@link attributes.AWS_CLOUDWATCH_LOGS_LOG_STREAM}. `aws.cloudwatch.logs.log_stream`
 */
export const SEARCH_AWS__CLOUDWATCH__LOGS__LOG_STREAM = 'aws.cloudwatch.logs.log_stream';

/**
 * Search name for {@link attributes.AWS_CLOUDWATCH_LOGS_URL}. `aws.cloudwatch.logs.url`
 */
export const SEARCH_AWS__CLOUDWATCH__LOGS__URL = 'aws.cloudwatch.logs.url';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_ATTRIBUTE_DEFINITIONS}. `aws.dynamodb.attribute_definitions`
 */
export const SEARCH_AWS__DYNAMODB__ATTRIBUTE_DEFINITIONS = 'aws.dynamodb.attribute_definitions';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_ATTRIBUTES_TO_GET}. `aws.dynamodb.attributes_to_get`
 */
export const SEARCH_AWS__DYNAMODB__ATTRIBUTES_TO_GET = 'aws.dynamodb.attributes_to_get';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_CONSISTENT_READ}. `aws.dynamodb.consistent_read`
 */
export const SEARCH_AWS__DYNAMODB__CONSISTENT_READ = 'aws.dynamodb.consistent_read';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_CONSUMED_CAPACITY}. `aws.dynamodb.consumed_capacity`
 */
export const SEARCH_AWS__DYNAMODB__CONSUMED_CAPACITY = 'aws.dynamodb.consumed_capacity';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_COUNT}. `aws.dynamodb.count`
 */
export const SEARCH_AWS__DYNAMODB__COUNT = 'aws.dynamodb.count';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_EXCLUSIVE_START_TABLE}. `aws.dynamodb.exclusive_start_table`
 */
export const SEARCH_AWS__DYNAMODB__EXCLUSIVE_START_TABLE = 'aws.dynamodb.exclusive_start_table';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_GLOBAL_SECONDARY_INDEX_UPDATES}. `aws.dynamodb.global_secondary_index_updates`
 */
export const SEARCH_AWS__DYNAMODB__GLOBAL_SECONDARY_INDEX_UPDATES = 'aws.dynamodb.global_secondary_index_updates';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_GLOBAL_SECONDARY_INDEXES}. `aws.dynamodb.global_secondary_indexes`
 */
export const SEARCH_AWS__DYNAMODB__GLOBAL_SECONDARY_INDEXES = 'aws.dynamodb.global_secondary_indexes';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_INDEX_NAME}. `aws.dynamodb.index_name`
 */
export const SEARCH_AWS__DYNAMODB__INDEX_NAME = 'aws.dynamodb.index_name';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_ITEM_COLLECTION_METRICS}. `aws.dynamodb.item_collection_metrics`
 */
export const SEARCH_AWS__DYNAMODB__ITEM_COLLECTION_METRICS = 'aws.dynamodb.item_collection_metrics';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_LIMIT}. `aws.dynamodb.limit`
 */
export const SEARCH_AWS__DYNAMODB__LIMIT = 'aws.dynamodb.limit';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_LOCAL_SECONDARY_INDEXES}. `aws.dynamodb.local_secondary_indexes`
 */
export const SEARCH_AWS__DYNAMODB__LOCAL_SECONDARY_INDEXES = 'aws.dynamodb.local_secondary_indexes';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_PROJECTION}. `aws.dynamodb.projection`
 */
export const SEARCH_AWS__DYNAMODB__PROJECTION = 'aws.dynamodb.projection';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_PROVISIONED_READ_CAPACITY}. `aws.dynamodb.provisioned_read_capacity`
 */
export const SEARCH_AWS__DYNAMODB__PROVISIONED_READ_CAPACITY = 'aws.dynamodb.provisioned_read_capacity';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_PROVISIONED_WRITE_CAPACITY}. `aws.dynamodb.provisioned_write_capacity`
 */
export const SEARCH_AWS__DYNAMODB__PROVISIONED_WRITE_CAPACITY = 'aws.dynamodb.provisioned_write_capacity';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_SCAN_FORWARD}. `aws.dynamodb.scan_forward`
 */
export const SEARCH_AWS__DYNAMODB__SCAN_FORWARD = 'aws.dynamodb.scan_forward';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_SCANNED_COUNT}. `aws.dynamodb.scanned_count`
 */
export const SEARCH_AWS__DYNAMODB__SCANNED_COUNT = 'aws.dynamodb.scanned_count';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_SEGMENT}. `aws.dynamodb.segment`
 */
export const SEARCH_AWS__DYNAMODB__SEGMENT = 'aws.dynamodb.segment';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_SELECT}. `aws.dynamodb.select`
 */
export const SEARCH_AWS__DYNAMODB__SELECT = 'aws.dynamodb.select';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_TABLE_COUNT}. `aws.dynamodb.table_count`
 */
export const SEARCH_AWS__DYNAMODB__TABLE_COUNT = 'aws.dynamodb.table_count';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_TABLE_NAMES}. `aws.dynamodb.table_names`
 */
export const SEARCH_AWS__DYNAMODB__TABLE_NAMES = 'aws.dynamodb.table_names';

/**
 * Search name for {@link attributes.AWS_DYNAMODB_TOTAL_SEGMENTS}. `aws.dynamodb.total_segments`
 */
export const SEARCH_AWS__DYNAMODB__TOTAL_SEGMENTS = 'aws.dynamodb.total_segments';

/**
 * Search name for {@link attributes.AWS_EXTENDED_REQUEST_ID}. `aws.extended_request_id`
 */
export const SEARCH_AWS__EXTENDED_REQUEST_ID = 'aws.extended_request_id';

/**
 * Search name for {@link attributes._AWS_KINESIS_STREAM_NAME}. `aws.kinesis.stream.name`
 *
 * @deprecated Use {@link SEARCH_AWS__KINESIS__STREAM_NAME} (`aws.kinesis.stream_name`) instead
 */
export const SEARCH_AWS__KINESIS__STREAM__NAME = 'aws.kinesis.stream.name';

/**
 * Search name for {@link attributes.AWS_KINESIS_STREAM_NAME}. `aws.kinesis.stream_name`
 */
export const SEARCH_AWS__KINESIS__STREAM_NAME = 'aws.kinesis.stream_name';

/**
 * Search name for {@link attributes.AWS_LAMBDA_AWS_REQUEST_ID}. `aws.lambda.aws_request_id`
 *
 * @deprecated Use {@link SEARCH_FAAS__INVOCATION_ID} (`faas.invocation_id`) instead
 */
export const SEARCH_AWS__LAMBDA__AWS_REQUEST_ID = 'aws.lambda.aws_request_id';

/**
 * Search name for {@link attributes.AWS_LAMBDA_EXECUTION_DURATION_IN_MILLIS}. `aws.lambda.execution_duration_in_millis`
 */
export const SEARCH_AWS__LAMBDA__EXECUTION_DURATION_IN_MILLIS = 'aws.lambda.execution_duration_in_millis';

/**
 * Search name for {@link attributes.AWS_LAMBDA_FUNCTION_NAME}. `aws.lambda.function_name`
 *
 * @deprecated Use {@link SEARCH_FAAS__NAME} (`faas.name`) instead
 */
export const SEARCH_AWS__LAMBDA__FUNCTION_NAME = 'aws.lambda.function_name';

/**
 * Search name for {@link attributes.AWS_LAMBDA_FUNCTION_VERSION}. `aws.lambda.function_version`
 *
 * @deprecated Use {@link SEARCH_FAAS__VERSION} (`faas.version`) instead
 */
export const SEARCH_AWS__LAMBDA__FUNCTION_VERSION = 'aws.lambda.function_version';

/**
 * Search name for {@link attributes.AWS_LAMBDA_INITIALIZATION_TYPE}. `aws.lambda.initialization_type`
 */
export const SEARCH_AWS__LAMBDA__INITIALIZATION_TYPE = 'aws.lambda.initialization_type';

/**
 * Search name for {@link attributes.AWS_LAMBDA_INVOKED_ARN}. `aws.lambda.invoked_arn`
 */
export const SEARCH_AWS__LAMBDA__INVOKED_ARN = 'aws.lambda.invoked_arn';

/**
 * Search name for {@link attributes.AWS_LAMBDA_INVOKED_FUNCTION_ARN}. `aws.lambda.invoked_function_arn`
 *
 * @deprecated Use {@link SEARCH_AWS__LAMBDA__INVOKED_ARN} (`aws.lambda.invoked_arn`) instead
 */
export const SEARCH_AWS__LAMBDA__INVOKED_FUNCTION_ARN = 'aws.lambda.invoked_function_arn';

/**
 * Search name for {@link attributes.AWS_LAMBDA_REMAINING_TIME_IN_MILLIS}. `aws.lambda.remaining_time_in_millis`
 */
export const SEARCH_AWS__LAMBDA__REMAINING_TIME_IN_MILLIS = 'aws.lambda.remaining_time_in_millis';

/**
 * Search name for {@link attributes.AWS_LAMBDA_RESOURCE_MAPPING_ID}. `aws.lambda.resource_mapping.id`
 */
export const SEARCH_AWS__LAMBDA__RESOURCE_MAPPING__ID = 'aws.lambda.resource_mapping.id';

/**
 * Search name for {@link attributes.AWS_LAMBDA_TARGET_FUNCTION_NAME}. `aws.lambda.target_function.name`
 */
export const SEARCH_AWS__LAMBDA__TARGET_FUNCTION__NAME = 'aws.lambda.target_function.name';

/**
 * Search name for {@link attributes.AWS_LAMBDA_WEB_ENDPOINT_NAME}. `aws.lambda.web.endpoint_name`
 */
export const SEARCH_AWS__LAMBDA__WEB__ENDPOINT_NAME = 'aws.lambda.web.endpoint_name';

/**
 * Search name for {@link attributes.AWS_LOG_GROUP_NAMES}. `aws.log.group.names`
 */
export const SEARCH_AWS__LOG__GROUP__NAMES = 'aws.log.group.names';

/**
 * Search name for {@link attributes.AWS_LOG_STREAM_NAMES}. `aws.log.stream.names`
 */
export const SEARCH_AWS__LOG__STREAM__NAMES = 'aws.log.stream.names';

/**
 * Search name for {@link attributes.AWS_OPERATION_NAME}. `aws.operation_name`
 *
 * @deprecated Use {@link SEARCH_RPC__METHOD} (`rpc.method`) instead
 */
export const SEARCH_AWS__OPERATION_NAME = 'aws.operation_name';

/**
 * Search name for {@link attributes.AWS_REQUEST_EXTENDED_ID}. `aws.request.extended_id`
 *
 * @deprecated Use {@link SEARCH_AWS__EXTENDED_REQUEST_ID} (`aws.extended_request_id`) instead
 */
export const SEARCH_AWS__REQUEST__EXTENDED_ID = 'aws.request.extended_id';

/**
 * Search name for {@link attributes._AWS_REQUEST_ID}. `aws.request.id`
 *
 * @deprecated Use {@link SEARCH_AWS__REQUEST_ID} (`aws.request_id`) instead
 */
export const SEARCH_AWS__REQUEST__ID = 'aws.request.id';

/**
 * Search name for {@link attributes.AWS_REQUEST_URL}. `aws.request.url`
 *
 * @deprecated Use {@link SEARCH_URL__FULL} (`url.full`) instead
 */
export const SEARCH_AWS__REQUEST__URL = 'aws.request.url';

/**
 * Search name for {@link attributes.AWS_REQUEST_ID}. `aws.request_id`
 */
export const SEARCH_AWS__REQUEST_ID = 'aws.request_id';

/**
 * Search name for {@link attributes.AWS_S3_BUCKET}. `aws.s3.bucket`
 */
export const SEARCH_AWS__S3__BUCKET = 'aws.s3.bucket';

/**
 * Search name for {@link attributes.AWS_S3_COPY_SOURCE}. `aws.s3.copy_source`
 */
export const SEARCH_AWS__S3__COPY_SOURCE = 'aws.s3.copy_source';

/**
 * Search name for {@link attributes.AWS_S3_DELETE}. `aws.s3.delete`
 */
export const SEARCH_AWS__S3__DELETE = 'aws.s3.delete';

/**
 * Search name for {@link attributes.AWS_S3_KEY}. `aws.s3.key`
 */
export const SEARCH_AWS__S3__KEY = 'aws.s3.key';

/**
 * Search name for {@link attributes.AWS_S3_PART_NUMBER}. `aws.s3.part_number`
 */
export const SEARCH_AWS__S3__PART_NUMBER = 'aws.s3.part_number';

/**
 * Search name for {@link attributes.AWS_S3_UPLOAD_ID}. `aws.s3.upload_id`
 */
export const SEARCH_AWS__S3__UPLOAD_ID = 'aws.s3.upload_id';

/**
 * Search name for {@link attributes.AWS_SECRETSMANAGER_SECRET_ARN}. `aws.secretsmanager.secret.arn`
 */
export const SEARCH_AWS__SECRETSMANAGER__SECRET__ARN = 'aws.secretsmanager.secret.arn';

/**
 * Search name for {@link attributes.AWS_SECRETSMANAGER_SECRET_NAME}. `aws.secretsmanager.secret.name`
 */
export const SEARCH_AWS__SECRETSMANAGER__SECRET__NAME = 'aws.secretsmanager.secret.name';

/**
 * Search name for {@link attributes.AWS_SNS_TOPIC_ARN}. `aws.sns.topic.arn`
 */
export const SEARCH_AWS__SNS__TOPIC__ARN = 'aws.sns.topic.arn';

/**
 * Search name for {@link attributes.AWS_SQS_QUEUE_URL}. `aws.sqs.queue.url`
 */
export const SEARCH_AWS__SQS__QUEUE__URL = 'aws.sqs.queue.url';

/**
 * Search name for {@link attributes.AWS_STEP_FUNCTIONS_ACTIVITY_ARN}. `aws.step_functions.activity.arn`
 */
export const SEARCH_AWS__STEP_FUNCTIONS__ACTIVITY__ARN = 'aws.step_functions.activity.arn';

/**
 * Search name for {@link attributes.AWS_STEP_FUNCTIONS_ACTIVITY_NAME}. `aws.step_functions.activity.name`
 */
export const SEARCH_AWS__STEP_FUNCTIONS__ACTIVITY__NAME = 'aws.step_functions.activity.name';

/**
 * Search name for {@link attributes.AWS_STEP_FUNCTIONS_EXECUTION_ARN}. `aws.step_functions.execution.arn`
 */
export const SEARCH_AWS__STEP_FUNCTIONS__EXECUTION__ARN = 'aws.step_functions.execution.arn';

/**
 * Search name for {@link attributes.AWS_STEP_FUNCTIONS_STATE_MACHINE_ARN}. `aws.step_functions.state_machine.arn`
 */
export const SEARCH_AWS__STEP_FUNCTIONS__STATE_MACHINE__ARN = 'aws.step_functions.state_machine.arn';

/**
 * Search name for {@link attributes.AWS_STEP_FUNCTIONS_STATE_MACHINE_NAME}. `aws.step_functions.state_machine.name`
 */
export const SEARCH_AWS__STEP_FUNCTIONS__STATE_MACHINE__NAME = 'aws.step_functions.state_machine.name';

/**
 * Search name for {@link attributes.AWS_REGION}. `aws_region`
 *
 * @deprecated Use {@link SEARCH_CLOUD__REGION} (`cloud.region`) instead
 */
export const SEARCH_AWS_REGION = 'aws_region';

/**
 * Search name for {@link attributes.BLOCKED_MAIN_THREAD}. `blocked_main_thread`
 */
export const SEARCH_BLOCKED_MAIN_THREAD = 'blocked_main_thread';

/**
 * Search name for {@link attributes.BROWSER_BFCACHE_FRAME}. `browser.bfcache.frame`
 */
export const SEARCH_BROWSER__BFCACHE__FRAME = 'browser.bfcache.frame';

/**
 * Search name for {@link attributes.BROWSER_BFCACHE_NOT_RESTORED_REASON_COUNT}. `browser.bfcache.not_restored_reason_count`
 */
export const SEARCH_BROWSER__BFCACHE__NOT_RESTORED_REASON_COUNT = 'browser.bfcache.not_restored_reason_count';

/**
 * Search name for {@link attributes.BROWSER_BFCACHE_OUTCOME}. `browser.bfcache.outcome`
 */
export const SEARCH_BROWSER__BFCACHE__OUTCOME = 'browser.bfcache.outcome';

/**
 * Search name for {@link attributes.BROWSER_BFCACHE_REASON}. `browser.bfcache.reason`
 */
export const SEARCH_BROWSER__BFCACHE__REASON = 'browser.bfcache.reason';

/**
 * Search name for {@link attributes.BROWSER_NAME}. `browser.name`
 */
export const SEARCH_BROWSER__NAME = 'browser.name';

/**
 * Search name for {@link attributes.BROWSER_NAVIGATION_ID}. `browser.navigation.id`
 */
export const SEARCH_BROWSER__NAVIGATION__ID = 'browser.navigation.id';

/**
 * Search name for {@link attributes.BROWSER_NAVIGATION_TYPE}. `browser.navigation.type`
 */
export const SEARCH_BROWSER__NAVIGATION__TYPE = 'browser.navigation.type';

/**
 * Search name for {@link attributes.BROWSER_PAINT_TYPE}. `browser.paint.type`
 */
export const SEARCH_BROWSER__PAINT__TYPE = 'browser.paint.type';

/**
 * Search name for {@link attributes.BROWSER_PERFORMANCE_NAVIGATION_ACTIVATION_START}. `browser.performance.navigation.activation_start`
 */
export const SEARCH_BROWSER__PERFORMANCE__NAVIGATION__ACTIVATION_START =
  'browser.performance.navigation.activation_start';

/**
 * Search name for {@link attributes.BROWSER_PERFORMANCE_TIME_ORIGIN}. `browser.performance.time_origin`
 */
export const SEARCH_BROWSER__PERFORMANCE__TIME_ORIGIN = 'browser.performance.time_origin';

/**
 * Search name for {@link attributes.BROWSER_REPORT_BLOCKED_URL}. `browser.report.blocked_url`
 */
export const SEARCH_BROWSER__REPORT__BLOCKED_URL = 'browser.report.blocked_url';

/**
 * Search name for {@link attributes.BROWSER_REPORT_COOP_EFFECTIVE_POLICY}. `browser.report.coop.effective_policy`
 */
export const SEARCH_BROWSER__REPORT__COOP__EFFECTIVE_POLICY = 'browser.report.coop.effective_policy';

/**
 * Search name for {@link attributes.BROWSER_REPORT_COOP_INITIAL_POPUP_URL}. `browser.report.coop.initial_popup_url`
 */
export const SEARCH_BROWSER__REPORT__COOP__INITIAL_POPUP_URL = 'browser.report.coop.initial_popup_url';

/**
 * Search name for {@link attributes.BROWSER_REPORT_COOP_NEXT_RESPONSE_URL}. `browser.report.coop.next_response_url`
 */
export const SEARCH_BROWSER__REPORT__COOP__NEXT_RESPONSE_URL = 'browser.report.coop.next_response_url';

/**
 * Search name for {@link attributes.BROWSER_REPORT_COOP_OPENEE_URL}. `browser.report.coop.openee_url`
 */
export const SEARCH_BROWSER__REPORT__COOP__OPENEE_URL = 'browser.report.coop.openee_url';

/**
 * Search name for {@link attributes.BROWSER_REPORT_COOP_OPENER_URL}. `browser.report.coop.opener_url`
 */
export const SEARCH_BROWSER__REPORT__COOP__OPENER_URL = 'browser.report.coop.opener_url';

/**
 * Search name for {@link attributes.BROWSER_REPORT_COOP_OTHER_DOCUMENT_URL}. `browser.report.coop.other_document_url`
 */
export const SEARCH_BROWSER__REPORT__COOP__OTHER_DOCUMENT_URL = 'browser.report.coop.other_document_url';

/**
 * Search name for {@link attributes.BROWSER_REPORT_COOP_PREVIOUS_RESPONSE_URL}. `browser.report.coop.previous_response_url`
 */
export const SEARCH_BROWSER__REPORT__COOP__PREVIOUS_RESPONSE_URL = 'browser.report.coop.previous_response_url';

/**
 * Search name for {@link attributes.BROWSER_REPORT_COOP_PROPERTY}. `browser.report.coop.property`
 */
export const SEARCH_BROWSER__REPORT__COOP__PROPERTY = 'browser.report.coop.property';

/**
 * Search name for {@link attributes.BROWSER_REPORT_CSP_EFFECTIVE_DIRECTIVE}. `browser.report.csp.effective_directive`
 */
export const SEARCH_BROWSER__REPORT__CSP__EFFECTIVE_DIRECTIVE = 'browser.report.csp.effective_directive';

/**
 * Search name for {@link attributes.BROWSER_REPORT_CSP_ORIGINAL_POLICY}. `browser.report.csp.original_policy`
 */
export const SEARCH_BROWSER__REPORT__CSP__ORIGINAL_POLICY = 'browser.report.csp.original_policy';

/**
 * Search name for {@link attributes.BROWSER_REPORT_CSP_SAMPLE}. `browser.report.csp.sample`
 */
export const SEARCH_BROWSER__REPORT__CSP__SAMPLE = 'browser.report.csp.sample';

/**
 * Search name for {@link attributes.BROWSER_REPORT_DESTINATION}. `browser.report.destination`
 */
export const SEARCH_BROWSER__REPORT__DESTINATION = 'browser.report.destination';

/**
 * Search name for {@link attributes.BROWSER_REPORT_NEL_PHASE}. `browser.report.nel.phase`
 */
export const SEARCH_BROWSER__REPORT__NEL__PHASE = 'browser.report.nel.phase';

/**
 * Search name for {@link attributes.BROWSER_REPORT_NEL_SAMPLING_FRACTION}. `browser.report.nel.sampling_fraction`
 */
export const SEARCH_BROWSER__REPORT__NEL__SAMPLING_FRACTION = 'browser.report.nel.sampling_fraction';

/**
 * Search name for {@link attributes.BROWSER_REPORT_REPORT_ONLY}. `browser.report.report_only`
 */
export const SEARCH_BROWSER__REPORT__REPORT_ONLY = 'browser.report.report_only';

/**
 * Search name for {@link attributes.BROWSER_REPORT_SUBTYPE}. `browser.report.subtype`
 */
export const SEARCH_BROWSER__REPORT__SUBTYPE = 'browser.report.subtype';

/**
 * Search name for {@link attributes.BROWSER_REPORT_TYPE}. `browser.report.type`
 */
export const SEARCH_BROWSER__REPORT__TYPE = 'browser.report.type';

/**
 * Search name for {@link attributes.BROWSER_SCRIPT_INVOKER}. `browser.script.invoker`
 */
export const SEARCH_BROWSER__SCRIPT__INVOKER = 'browser.script.invoker';

/**
 * Search name for {@link attributes.BROWSER_SCRIPT_INVOKER_TYPE}. `browser.script.invoker_type`
 */
export const SEARCH_BROWSER__SCRIPT__INVOKER_TYPE = 'browser.script.invoker_type';

/**
 * Search name for {@link attributes.BROWSER_SCRIPT_SOURCE_CHAR_POSITION}. `browser.script.source_char_position`
 */
export const SEARCH_BROWSER__SCRIPT__SOURCE_CHAR_POSITION = 'browser.script.source_char_position';

/**
 * Search name for {@link attributes.BROWSER_VERSION}. `browser.version`
 */
export const SEARCH_BROWSER__VERSION = 'browser.version';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_CLS_REPORT_EVENT}. `browser.web_vital.cls.report_event`
 *
 * @deprecated
 */
export const SEARCH_BROWSER__WEB_VITAL__CLS__REPORT_EVENT = 'browser.web_vital.cls.report_event';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_CLS_SOURCE_KEY}. `browser.web_vital.cls.source.<key>`
 */
export const SEARCH_BROWSER__WEB_VITAL__CLS__SOURCE__KEY = 'browser.web_vital.cls.source.<key>';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_CLS_VALUE}. `browser.web_vital.cls.value`
 */
export const SEARCH_BROWSER__WEB_VITAL__CLS__VALUE = 'browser.web_vital.cls.value';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_FCP_VALUE}. `browser.web_vital.fcp.value`
 */
export const SEARCH_BROWSER__WEB_VITAL__FCP__VALUE = 'browser.web_vital.fcp.value';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_FP_VALUE}. `browser.web_vital.fp.value`
 */
export const SEARCH_BROWSER__WEB_VITAL__FP__VALUE = 'browser.web_vital.fp.value';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_INP_INPUT_DELAY}. `browser.web_vital.inp.input_delay`
 */
export const SEARCH_BROWSER__WEB_VITAL__INP__INPUT_DELAY = 'browser.web_vital.inp.input_delay';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_INP_INTERACTION_TYPE}. `browser.web_vital.inp.interaction_type`
 */
export const SEARCH_BROWSER__WEB_VITAL__INP__INTERACTION_TYPE = 'browser.web_vital.inp.interaction_type';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_INP_PRESENTATION_DELAY}. `browser.web_vital.inp.presentation_delay`
 */
export const SEARCH_BROWSER__WEB_VITAL__INP__PRESENTATION_DELAY = 'browser.web_vital.inp.presentation_delay';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_INP_PROCESSING_DURATION}. `browser.web_vital.inp.processing_duration`
 */
export const SEARCH_BROWSER__WEB_VITAL__INP__PROCESSING_DURATION = 'browser.web_vital.inp.processing_duration';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_INP_TARGET}. `browser.web_vital.inp.target`
 */
export const SEARCH_BROWSER__WEB_VITAL__INP__TARGET = 'browser.web_vital.inp.target';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_INP_VALUE}. `browser.web_vital.inp.value`
 */
export const SEARCH_BROWSER__WEB_VITAL__INP__VALUE = 'browser.web_vital.inp.value';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_ELEMENT}. `browser.web_vital.lcp.element`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__ELEMENT = 'browser.web_vital.lcp.element';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_ELEMENT_RENDER_DELAY}. `browser.web_vital.lcp.element_render_delay`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__ELEMENT_RENDER_DELAY = 'browser.web_vital.lcp.element_render_delay';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_ID}. `browser.web_vital.lcp.id`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__ID = 'browser.web_vital.lcp.id';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_LOAD_TIME}. `browser.web_vital.lcp.load_time`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__LOAD_TIME = 'browser.web_vital.lcp.load_time';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_RENDER_TIME}. `browser.web_vital.lcp.render_time`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__RENDER_TIME = 'browser.web_vital.lcp.render_time';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_REPORT_EVENT}. `browser.web_vital.lcp.report_event`
 *
 * @deprecated
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__REPORT_EVENT = 'browser.web_vital.lcp.report_event';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_RESOURCE_LOAD_DELAY}. `browser.web_vital.lcp.resource_load_delay`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__RESOURCE_LOAD_DELAY = 'browser.web_vital.lcp.resource_load_delay';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_RESOURCE_LOAD_DURATION}. `browser.web_vital.lcp.resource_load_duration`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__RESOURCE_LOAD_DURATION = 'browser.web_vital.lcp.resource_load_duration';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_SIZE}. `browser.web_vital.lcp.size`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__SIZE = 'browser.web_vital.lcp.size';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_URL}. `browser.web_vital.lcp.url`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__URL = 'browser.web_vital.lcp.url';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_VALUE}. `browser.web_vital.lcp.value`
 */
export const SEARCH_BROWSER__WEB_VITAL__LCP__VALUE = 'browser.web_vital.lcp.value';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_TTFB_REQUEST_TIME}. `browser.web_vital.ttfb.request_time`
 */
export const SEARCH_BROWSER__WEB_VITAL__TTFB__REQUEST_TIME = 'browser.web_vital.ttfb.request_time';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_TTFB_VALUE}. `browser.web_vital.ttfb.value`
 */
export const SEARCH_BROWSER__WEB_VITAL__TTFB__VALUE = 'browser.web_vital.ttfb.value';

/**
 * Search name for {@link attributes.CACHE_HIT}. `cache.hit`
 */
export const SEARCH_CACHE__HIT = 'cache.hit';

/**
 * Search name for {@link attributes.CACHE_ITEM_AGE}. `cache.item_age`
 */
export const SEARCH_CACHE__ITEM_AGE = 'cache.item_age';

/**
 * Search name for {@link attributes.CACHE_ITEM_SIZE}. `cache.item_size`
 */
export const SEARCH_CACHE__ITEM_SIZE = 'cache.item_size';

/**
 * Search name for {@link attributes.CACHE_KEY}. `cache.key`
 */
export const SEARCH_CACHE__KEY = 'cache.key';

/**
 * Search name for {@link attributes.CACHE_OPERATION}. `cache.operation`
 */
export const SEARCH_CACHE__OPERATION = 'cache.operation';

/**
 * Search name for {@link attributes.CACHE_TAGS}. `cache.tags`
 */
export const SEARCH_CACHE__TAGS = 'cache.tags';

/**
 * Search name for {@link attributes.CACHE_TTL}. `cache.ttl`
 */
export const SEARCH_CACHE__TTL = 'cache.ttl';

/**
 * Search name for {@link attributes.CACHE_WRITE}. `cache.write`
 */
export const SEARCH_CACHE__WRITE = 'cache.write';

/**
 * Search name for {@link attributes.CHANNEL}. `channel`
 */
export const SEARCH_CHANNEL = 'channel';

/**
 * Search name for {@link attributes.CLIENT_ADDRESS}. `client.address`
 */
export const SEARCH_CLIENT__ADDRESS = 'client.address';

/**
 * Search name for {@link attributes.CLIENT_AS_NUMBER}. `client.as.number`
 */
export const SEARCH_CLIENT__AS__NUMBER = 'client.as.number';

/**
 * Search name for {@link attributes.CLIENT_AS_ORGANIZATION}. `client.as.organization`
 */
export const SEARCH_CLIENT__AS__ORGANIZATION = 'client.as.organization';

/**
 * Search name for {@link attributes.CLIENT_PORT}. `client.port`
 */
export const SEARCH_CLIENT__PORT = 'client.port';

/**
 * Search name for {@link attributes.SENTRY_CLIENT_SAMPLE_RATE}. `client_sample_rate`
 */
export const SEARCH_CLIENT_SAMPLE_RATE = 'client_sample_rate';

/**
 * Search name for {@link attributes.CLOUD_ACCOUNT_ID}. `cloud.account.id`
 */
export const SEARCH_CLOUD__ACCOUNT__ID = 'cloud.account.id';

/**
 * Search name for {@link attributes.CLOUD_AVAILABILITY_ZONE}. `cloud.availability_zone`
 */
export const SEARCH_CLOUD__AVAILABILITY_ZONE = 'cloud.availability_zone';

/**
 * Search name for {@link attributes.CLOUD_PLATFORM}. `cloud.platform`
 */
export const SEARCH_CLOUD__PLATFORM = 'cloud.platform';

/**
 * Search name for {@link attributes.CLOUD_PROVIDER}. `cloud.provider`
 */
export const SEARCH_CLOUD__PROVIDER = 'cloud.provider';

/**
 * Search name for {@link attributes.CLOUD_REGION}. `cloud.region`
 */
export const SEARCH_CLOUD__REGION = 'cloud.region';

/**
 * Search name for {@link attributes.CLOUD_RESOURCE_ID}. `cloud.resource_id`
 */
export const SEARCH_CLOUD__RESOURCE_ID = 'cloud.resource_id';

/**
 * Search name for {@link attributes.CLOUDFLARE_D1_DURATION}. `cloudflare.d1.duration`
 */
export const SEARCH_CLOUDFLARE__D1__DURATION = 'cloudflare.d1.duration';

/**
 * Search name for {@link attributes.CLOUDFLARE_D1_QUERY_TYPE}. `cloudflare.d1.query_type`
 *
 * @deprecated Use {@link SEARCH_DB__OPERATION__NAME} (`db.operation.name`) instead
 */
export const SEARCH_CLOUDFLARE__D1__QUERY_TYPE = 'cloudflare.d1.query_type';

/**
 * Search name for {@link attributes.CLOUDFLARE_D1_ROWS_READ}. `cloudflare.d1.rows_read`
 */
export const SEARCH_CLOUDFLARE__D1__ROWS_READ = 'cloudflare.d1.rows_read';

/**
 * Search name for {@link attributes.CLOUDFLARE_D1_ROWS_WRITTEN}. `cloudflare.d1.rows_written`
 */
export const SEARCH_CLOUDFLARE__D1__ROWS_WRITTEN = 'cloudflare.d1.rows_written';

/**
 * Search name for {@link attributes.CLOUDFLARE_DURABLE_OBJECT_QUERY_BINDINGS}. `cloudflare.durable_object.query.bindings`
 */
export const SEARCH_CLOUDFLARE__DURABLE_OBJECT__QUERY__BINDINGS = 'cloudflare.durable_object.query.bindings';

/**
 * Search name for {@link attributes.CLOUDFLARE_DURABLE_OBJECT_RESPONSE_ROWS_READ}. `cloudflare.durable_object.response.rows_read`
 */
export const SEARCH_CLOUDFLARE__DURABLE_OBJECT__RESPONSE__ROWS_READ = 'cloudflare.durable_object.response.rows_read';

/**
 * Search name for {@link attributes.CLOUDFLARE_DURABLE_OBJECT_RESPONSE_ROWS_WRITTEN}. `cloudflare.durable_object.response.rows_written`
 */
export const SEARCH_CLOUDFLARE__DURABLE_OBJECT__RESPONSE__ROWS_WRITTEN =
  'cloudflare.durable_object.response.rows_written';

/**
 * Search name for {@link attributes.CLOUDFLARE_R2_BUCKET}. `cloudflare.r2.bucket`
 */
export const SEARCH_CLOUDFLARE__R2__BUCKET = 'cloudflare.r2.bucket';

/**
 * Search name for {@link attributes.CLOUDFLARE_R2_OPERATION}. `cloudflare.r2.operation`
 */
export const SEARCH_CLOUDFLARE__R2__OPERATION = 'cloudflare.r2.operation';

/**
 * Search name for {@link attributes.CLOUDFLARE_R2_REQUEST_DELIMITER}. `cloudflare.r2.request.delimiter`
 */
export const SEARCH_CLOUDFLARE__R2__REQUEST__DELIMITER = 'cloudflare.r2.request.delimiter';

/**
 * Search name for {@link attributes.CLOUDFLARE_R2_REQUEST_KEY}. `cloudflare.r2.request.key`
 */
export const SEARCH_CLOUDFLARE__R2__REQUEST__KEY = 'cloudflare.r2.request.key';

/**
 * Search name for {@link attributes.CLOUDFLARE_R2_REQUEST_PART_NUMBER}. `cloudflare.r2.request.part_number`
 */
export const SEARCH_CLOUDFLARE__R2__REQUEST__PART_NUMBER = 'cloudflare.r2.request.part_number';

/**
 * Search name for {@link attributes.CLOUDFLARE_R2_REQUEST_PREFIX}. `cloudflare.r2.request.prefix`
 */
export const SEARCH_CLOUDFLARE__R2__REQUEST__PREFIX = 'cloudflare.r2.request.prefix';

/**
 * Search name for {@link attributes.CLOUDFLARE_WORKFLOW_ATTEMPT}. `cloudflare.workflow.attempt`
 */
export const SEARCH_CLOUDFLARE__WORKFLOW__ATTEMPT = 'cloudflare.workflow.attempt';

/**
 * Search name for {@link attributes.CLOUDFLARE_WORKFLOW_RETRIES_BACKOFF}. `cloudflare.workflow.retries.backoff`
 */
export const SEARCH_CLOUDFLARE__WORKFLOW__RETRIES__BACKOFF = 'cloudflare.workflow.retries.backoff';

/**
 * Search name for {@link attributes.CLOUDFLARE_WORKFLOW_RETRIES_DELAY}. `cloudflare.workflow.retries.delay`
 */
export const SEARCH_CLOUDFLARE__WORKFLOW__RETRIES__DELAY = 'cloudflare.workflow.retries.delay';

/**
 * Search name for {@link attributes.CLOUDFLARE_WORKFLOW_RETRIES_LIMIT}. `cloudflare.workflow.retries.limit`
 */
export const SEARCH_CLOUDFLARE__WORKFLOW__RETRIES__LIMIT = 'cloudflare.workflow.retries.limit';

/**
 * Search name for {@link attributes.CLOUDFLARE_WORKFLOW_TIMEOUT}. `cloudflare.workflow.timeout`
 */
export const SEARCH_CLOUDFLARE__WORKFLOW__TIMEOUT = 'cloudflare.workflow.timeout';

/**
 * Search name for {@link attributes.CLS}. `cls`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__CLS__VALUE} (`browser.web_vital.cls.value`) instead
 */
export const SEARCH_CLS = 'cls';

/**
 * Search name for {@link attributes.CLS_SOURCE_KEY}. `cls.source.<key>`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__CLS__SOURCE__KEY} (`browser.web_vital.cls.source.<key>`) instead
 */
export const SEARCH_CLS__SOURCE__KEY = 'cls.source.<key>';

/**
 * Search name for {@link attributes.CODE}. `code`
 *
 * @deprecated Use {@link SEARCH_RPC__RESPONSE__STATUS_CODE} (`rpc.response.status_code`) instead
 */
export const SEARCH_CODE = 'code';

/**
 * Search name for {@link attributes.CODE_FILE_PATH}. `code.file.path`
 */
export const SEARCH_CODE__FILE__PATH = 'code.file.path';

/**
 * Search name for {@link attributes.CODE_FILEPATH}. `code.filepath`
 *
 * @deprecated Use {@link SEARCH_CODE__FILE__PATH} (`code.file.path`) instead
 */
export const SEARCH_CODE__FILEPATH = 'code.filepath';

/**
 * Search name for {@link attributes.CODE_FUNCTION}. `code.function`
 */
export const SEARCH_CODE__FUNCTION = 'code.function';

/**
 * Search name for {@link attributes.CODE_FUNCTION_NAME}. `code.function.name`
 */
export const SEARCH_CODE__FUNCTION__NAME = 'code.function.name';

/**
 * Search name for {@link attributes.CODE_LINE_NUMBER}. `code.line.number`
 */
export const SEARCH_CODE__LINE__NUMBER = 'code.line.number';

/**
 * Search name for {@link attributes.CODE_LINENO}. `code.lineno`
 *
 * @deprecated Use {@link SEARCH_CODE__LINE__NUMBER} (`code.line.number`) instead
 */
export const SEARCH_CODE__LINENO = 'code.lineno';

/**
 * Search name for {@link attributes.CODE_NAMESPACE}. `code.namespace`
 */
export const SEARCH_CODE__NAMESPACE = 'code.namespace';

/**
 * Search name for {@link attributes.CONNECTION_RTT}. `connection.rtt`
 *
 * @deprecated Use {@link SEARCH_NETWORK__CONNECTION__RTT} (`network.connection.rtt`) instead
 */
export const SEARCH_CONNECTION__RTT = 'connection.rtt';

/**
 * Search name for {@link attributes.CONNECTIONTYPE}. `connectionType`
 *
 * @deprecated Use {@link SEARCH_NETWORK__CONNECTION__TYPE} (`network.connection.type`) instead
 */
export const SEARCH_CONNECTIONTYPE = 'connectionType';

/**
 * Search name for {@link attributes.CULTURE_CALENDAR}. `culture.calendar`
 */
export const SEARCH_CULTURE__CALENDAR = 'culture.calendar';

/**
 * Search name for {@link attributes.CULTURE_DISPLAY_NAME}. `culture.display_name`
 */
export const SEARCH_CULTURE__DISPLAY_NAME = 'culture.display_name';

/**
 * Search name for {@link attributes.CULTURE_IS_24_HOUR_FORMAT}. `culture.is_24_hour_format`
 */
export const SEARCH_CULTURE__IS_24_HOUR_FORMAT = 'culture.is_24_hour_format';

/**
 * Search name for {@link attributes.CULTURE_LOCALE}. `culture.locale`
 */
export const SEARCH_CULTURE__LOCALE = 'culture.locale';

/**
 * Search name for {@link attributes.CULTURE_TIMEZONE}. `culture.timezone`
 */
export const SEARCH_CULTURE__TIMEZONE = 'culture.timezone';

/**
 * Search name for {@link attributes.DB_COLLECTION_NAME}. `db.collection.name`
 */
export const SEARCH_DB__COLLECTION__NAME = 'db.collection.name';

/**
 * Search name for {@link attributes.DB_CONNECTION_STRING}. `db.connection_string`
 *
 * @deprecated
 */
export const SEARCH_DB__CONNECTION_STRING = 'db.connection_string';

/**
 * Search name for {@link attributes.DB_DRIVER_NAME}. `db.driver.name`
 */
export const SEARCH_DB__DRIVER__NAME = 'db.driver.name';

/**
 * Search name for {@link attributes.DB_MONGODB_COLLECTION}. `db.mongodb.collection`
 *
 * @deprecated Use {@link SEARCH_DB__COLLECTION__NAME} (`db.collection.name`) instead
 */
export const SEARCH_DB__MONGODB__COLLECTION = 'db.mongodb.collection';

/**
 * Search name for {@link attributes.DB_NAME}. `db.name`
 *
 * @deprecated Use {@link SEARCH_DB__NAMESPACE} (`db.namespace`) instead
 */
export const SEARCH_DB__NAME = 'db.name';

/**
 * Search name for {@link attributes.DB_NAMESPACE}. `db.namespace`
 */
export const SEARCH_DB__NAMESPACE = 'db.namespace';

/**
 * Search name for {@link attributes.DB_OPERATION}. `db.operation`
 *
 * @deprecated Use {@link SEARCH_DB__OPERATION__NAME} (`db.operation.name`) instead
 */
export const SEARCH_DB__OPERATION = 'db.operation';

/**
 * Search name for {@link attributes.DB_OPERATION_BATCH_SIZE}. `db.operation.batch.size`
 */
export const SEARCH_DB__OPERATION__BATCH__SIZE = 'db.operation.batch.size';

/**
 * Search name for {@link attributes.DB_OPERATION_NAME}. `db.operation.name`
 */
export const SEARCH_DB__OPERATION__NAME = 'db.operation.name';

/**
 * Search name for {@link attributes.DB_PARAMS}. `db.params`
 *
 * @deprecated Use {@link SEARCH_DB__QUERY__PARAMETER__KEY} (`db.query.parameter.<key>`) instead
 */
export const SEARCH_DB__PARAMS = 'db.params';

/**
 * Search name for {@link attributes.DB_QUERY_PARAMETER_KEY}. `db.query.parameter.<key>`
 */
export const SEARCH_DB__QUERY__PARAMETER__KEY = 'db.query.parameter.<key>';

/**
 * Search name for {@link attributes.DB_QUERY_SUMMARY}. `db.query.summary`
 */
export const SEARCH_DB__QUERY__SUMMARY = 'db.query.summary';

/**
 * Search name for {@link attributes.DB_QUERY_TEXT}. `db.query.text`
 */
export const SEARCH_DB__QUERY__TEXT = 'db.query.text';

/**
 * Search name for {@link attributes.DB_REDIS_CONNECTION}. `db.redis.connection`
 */
export const SEARCH_DB__REDIS__CONNECTION = 'db.redis.connection';

/**
 * Search name for {@link attributes.DB_REDIS_KEY}. `db.redis.key`
 */
export const SEARCH_DB__REDIS__KEY = 'db.redis.key';

/**
 * Search name for {@link attributes.DB_REDIS_PARAMETERS}. `db.redis.parameters`
 */
export const SEARCH_DB__REDIS__PARAMETERS = 'db.redis.parameters';

/**
 * Search name for {@link attributes.DB_RESPONSE_RETURNED_ROWS}. `db.response.returned_rows`
 */
export const SEARCH_DB__RESPONSE__RETURNED_ROWS = 'db.response.returned_rows';

/**
 * Search name for {@link attributes.DB_RESPONSE_STATUS_CODE}. `db.response.status_code`
 */
export const SEARCH_DB__RESPONSE__STATUS_CODE = 'db.response.status_code';

/**
 * Search name for {@link attributes.DB_SQL_BINDINGS}. `db.sql.bindings`
 *
 * @deprecated Use {@link SEARCH_DB__QUERY__PARAMETER__KEY} (`db.query.parameter.<key>`) instead
 */
export const SEARCH_DB__SQL__BINDINGS = 'db.sql.bindings';

/**
 * Search name for {@link attributes.DB_STATEMENT}. `db.statement`
 *
 * @deprecated Use {@link SEARCH_DB__QUERY__TEXT} (`db.query.text`) instead
 */
export const SEARCH_DB__STATEMENT = 'db.statement';

/**
 * Search name for {@link attributes.DB_STORED_PROCEDURE_NAME}. `db.stored_procedure.name`
 */
export const SEARCH_DB__STORED_PROCEDURE__NAME = 'db.stored_procedure.name';

/**
 * Search name for {@link attributes.DB_SYSTEM}. `db.system`
 */
export const SEARCH_DB__SYSTEM = 'db.system';

/**
 * Search name for {@link attributes.DB_SYSTEM_NAME}. `db.system.name`
 */
export const SEARCH_DB__SYSTEM__NAME = 'db.system.name';

/**
 * Search name for {@link attributes.DB_USER}. `db.user`
 */
export const SEARCH_DB__USER = 'db.user';

/**
 * Search name for {@link attributes.DEVICE_ARCHS}. `device.archs`
 */
export const SEARCH_DEVICE__ARCHS = 'device.archs';

/**
 * Search name for {@link attributes.DEVICE_BATTERY_LEVEL}. `device.battery_level`
 */
export const SEARCH_DEVICE__BATTERY_LEVEL = 'device.battery_level';

/**
 * Search name for {@link attributes.DEVICE_BATTERY_TEMPERATURE}. `device.battery_temperature`
 */
export const SEARCH_DEVICE__BATTERY_TEMPERATURE = 'device.battery_temperature';

/**
 * Search name for {@link attributes.DEVICE_BOOT_TIME}. `device.boot_time`
 */
export const SEARCH_DEVICE__BOOT_TIME = 'device.boot_time';

/**
 * Search name for {@link attributes.DEVICE_BRAND}. `device.brand`
 */
export const SEARCH_DEVICE__BRAND = 'device.brand';

/**
 * Search name for {@link attributes.DEVICE_CHARGING}. `device.charging`
 */
export const SEARCH_DEVICE__CHARGING = 'device.charging';

/**
 * Search name for {@link attributes.DEVICE_CHIPSET}. `device.chipset`
 */
export const SEARCH_DEVICE__CHIPSET = 'device.chipset';

/**
 * Search name for {@link attributes.DEVICE_CLASS}. `device.class`
 */
export const SEARCH_DEVICE__CLASS = 'device.class';

/**
 * Search name for {@link attributes.DEVICE_CONNECTION_TYPE}. `device.connection_type`
 *
 * @deprecated Use {@link SEARCH_NETWORK__CONNECTION__TYPE} (`network.connection.type`) instead
 */
export const SEARCH_DEVICE__CONNECTION_TYPE = 'device.connection_type';

/**
 * Search name for {@link attributes.DEVICE_CPU_DESCRIPTION}. `device.cpu_description`
 */
export const SEARCH_DEVICE__CPU_DESCRIPTION = 'device.cpu_description';

/**
 * Search name for {@link attributes.DEVICE_EXTERNAL_FREE_STORAGE}. `device.external_free_storage`
 */
export const SEARCH_DEVICE__EXTERNAL_FREE_STORAGE = 'device.external_free_storage';

/**
 * Search name for {@link attributes.DEVICE_EXTERNAL_STORAGE_SIZE}. `device.external_storage_size`
 */
export const SEARCH_DEVICE__EXTERNAL_STORAGE_SIZE = 'device.external_storage_size';

/**
 * Search name for {@link attributes.DEVICE_FAMILY}. `device.family`
 */
export const SEARCH_DEVICE__FAMILY = 'device.family';

/**
 * Search name for {@link attributes.DEVICE_FREE_MEMORY}. `device.free_memory`
 */
export const SEARCH_DEVICE__FREE_MEMORY = 'device.free_memory';

/**
 * Search name for {@link attributes.DEVICE_FREE_STORAGE}. `device.free_storage`
 */
export const SEARCH_DEVICE__FREE_STORAGE = 'device.free_storage';

/**
 * Search name for {@link attributes.DEVICE_ID}. `device.id`
 */
export const SEARCH_DEVICE__ID = 'device.id';

/**
 * Search name for {@link attributes.DEVICE_LOCALE}. `device.locale`
 */
export const SEARCH_DEVICE__LOCALE = 'device.locale';

/**
 * Search name for {@link attributes.DEVICE_LOW_MEMORY}. `device.low_memory`
 */
export const SEARCH_DEVICE__LOW_MEMORY = 'device.low_memory';

/**
 * Search name for {@link attributes.DEVICE_LOW_POWER_MODE}. `device.low_power_mode`
 */
export const SEARCH_DEVICE__LOW_POWER_MODE = 'device.low_power_mode';

/**
 * Search name for {@link attributes.DEVICE_MANUFACTURER}. `device.manufacturer`
 */
export const SEARCH_DEVICE__MANUFACTURER = 'device.manufacturer';

/**
 * Search name for {@link attributes.DEVICE_MEMORY_ESTIMATED_CAPACITY}. `device.memory.estimated_capacity`
 */
export const SEARCH_DEVICE__MEMORY__ESTIMATED_CAPACITY = 'device.memory.estimated_capacity';

/**
 * Search name for {@link attributes.DEVICE_MEMORY_SIZE}. `device.memory_size`
 */
export const SEARCH_DEVICE__MEMORY_SIZE = 'device.memory_size';

/**
 * Search name for {@link attributes.DEVICE_MODEL}. `device.model`
 */
export const SEARCH_DEVICE__MODEL = 'device.model';

/**
 * Search name for {@link attributes.DEVICE_MODEL_ID}. `device.model_id`
 */
export const SEARCH_DEVICE__MODEL_ID = 'device.model_id';

/**
 * Search name for {@link attributes.DEVICE_NAME}. `device.name`
 */
export const SEARCH_DEVICE__NAME = 'device.name';

/**
 * Search name for {@link attributes.DEVICE_ONLINE}. `device.online`
 */
export const SEARCH_DEVICE__ONLINE = 'device.online';

/**
 * Search name for {@link attributes.DEVICE_ORIENTATION}. `device.orientation`
 */
export const SEARCH_DEVICE__ORIENTATION = 'device.orientation';

/**
 * Search name for {@link attributes.DEVICE_PROCESSOR_COUNT}. `device.processor_count`
 */
export const SEARCH_DEVICE__PROCESSOR_COUNT = 'device.processor_count';

/**
 * Search name for {@link attributes.DEVICE_PROCESSOR_FREQUENCY}. `device.processor_frequency`
 */
export const SEARCH_DEVICE__PROCESSOR_FREQUENCY = 'device.processor_frequency';

/**
 * Search name for {@link attributes.DEVICE_SCREEN_DENSITY}. `device.screen_density`
 */
export const SEARCH_DEVICE__SCREEN_DENSITY = 'device.screen_density';

/**
 * Search name for {@link attributes.DEVICE_SCREEN_DPI}. `device.screen_dpi`
 */
export const SEARCH_DEVICE__SCREEN_DPI = 'device.screen_dpi';

/**
 * Search name for {@link attributes.DEVICE_SCREEN_HEIGHT_PIXELS}. `device.screen_height_pixels`
 */
export const SEARCH_DEVICE__SCREEN_HEIGHT_PIXELS = 'device.screen_height_pixels';

/**
 * Search name for {@link attributes.DEVICE_SCREEN_WIDTH_PIXELS}. `device.screen_width_pixels`
 */
export const SEARCH_DEVICE__SCREEN_WIDTH_PIXELS = 'device.screen_width_pixels';

/**
 * Search name for {@link attributes.DEVICE_SIMULATOR}. `device.simulator`
 */
export const SEARCH_DEVICE__SIMULATOR = 'device.simulator';

/**
 * Search name for {@link attributes.DEVICE_STORAGE_SIZE}. `device.storage_size`
 */
export const SEARCH_DEVICE__STORAGE_SIZE = 'device.storage_size';

/**
 * Search name for {@link attributes.DEVICE_THERMAL_STATE}. `device.thermal_state`
 */
export const SEARCH_DEVICE__THERMAL_STATE = 'device.thermal_state';

/**
 * Search name for {@link attributes.DEVICE_TIMEZONE}. `device.timezone`
 */
export const SEARCH_DEVICE__TIMEZONE = 'device.timezone';

/**
 * Search name for {@link attributes.DEVICE_USABLE_MEMORY}. `device.usable_memory`
 */
export const SEARCH_DEVICE__USABLE_MEMORY = 'device.usable_memory';

/**
 * Search name for {@link attributes.DEVICEMEMORY}. `deviceMemory`
 *
 * @deprecated Use {@link SEARCH_DEVICE__MEMORY__ESTIMATED_CAPACITY} (`device.memory.estimated_capacity`) instead
 */
export const SEARCH_DEVICEMEMORY = 'deviceMemory';

/**
 * Search name for {@link attributes.DIST}. `dist`
 *
 * @deprecated Use {@link SEARCH_SENTRY__DIST} (`sentry.dist`) instead
 */
export const SEARCH_DIST = 'dist';

/**
 * Search name for {@link attributes.DJANGO_FUNCTION_NAME}. `django.function_name`
 *
 * @deprecated Use {@link SEARCH_CODE__FUNCTION__NAME} (`code.function.name`) instead
 */
export const SEARCH_DJANGO__FUNCTION_NAME = 'django.function_name';

/**
 * Search name for {@link attributes.DJANGO_MIDDLEWARE_NAME}. `django.middleware_name`
 *
 * @deprecated Use {@link SEARCH_MIDDLEWARE__NAME} (`middleware.name`) instead
 */
export const SEARCH_DJANGO__MIDDLEWARE_NAME = 'django.middleware_name';

/**
 * Search name for {@link attributes.EFFECTIVECONNECTIONTYPE}. `effectiveConnectionType`
 *
 * @deprecated Use {@link SEARCH_NETWORK__CONNECTION__EFFECTIVE_TYPE} (`network.connection.effective_type`) instead
 */
export const SEARCH_EFFECTIVECONNECTIONTYPE = 'effectiveConnectionType';

/**
 * Search name for {@link attributes.SENTRY_ENVIRONMENT}. `environment`
 */
export const SEARCH_ENVIRONMENT = 'environment';

/**
 * Search name for {@link attributes.ERROR_TYPE}. `error.type`
 */
export const SEARCH_ERROR__TYPE = 'error.type';

/**
 * Search name for {@link attributes.EVENT_ID}. `event.id`
 */
export const SEARCH_EVENT__ID = 'event.id';

/**
 * Search name for {@link attributes.EVENT_NAME}. `event.name`
 */
export const SEARCH_EVENT__NAME = 'event.name';

/**
 * Search name for {@link attributes.EXCEPTION_ESCAPED}. `exception.escaped`
 */
export const SEARCH_EXCEPTION__ESCAPED = 'exception.escaped';

/**
 * Search name for {@link attributes.EXCEPTION_MESSAGE}. `exception.message`
 */
export const SEARCH_EXCEPTION__MESSAGE = 'exception.message';

/**
 * Search name for {@link attributes.EXCEPTION_STACKTRACE}. `exception.stacktrace`
 */
export const SEARCH_EXCEPTION__STACKTRACE = 'exception.stacktrace';

/**
 * Search name for {@link attributes.EXCEPTION_TYPE}. `exception.type`
 */
export const SEARCH_EXCEPTION__TYPE = 'exception.type';

/**
 * Search name for {@link attributes.FAAS_COLDSTART}. `faas.coldstart`
 */
export const SEARCH_FAAS__COLDSTART = 'faas.coldstart';

/**
 * Search name for {@link attributes.FAAS_CRON}. `faas.cron`
 */
export const SEARCH_FAAS__CRON = 'faas.cron';

/**
 * Search name for {@link attributes.FAAS_DOCUMENT_COLLECTION}. `faas.document.collection`
 */
export const SEARCH_FAAS__DOCUMENT__COLLECTION = 'faas.document.collection';

/**
 * Search name for {@link attributes.FAAS_DOCUMENT_NAME}. `faas.document.name`
 */
export const SEARCH_FAAS__DOCUMENT__NAME = 'faas.document.name';

/**
 * Search name for {@link attributes.FAAS_DOCUMENT_OPERATION}. `faas.document.operation`
 */
export const SEARCH_FAAS__DOCUMENT__OPERATION = 'faas.document.operation';

/**
 * Search name for {@link attributes.FAAS_DOCUMENT_TIME}. `faas.document.time`
 */
export const SEARCH_FAAS__DOCUMENT__TIME = 'faas.document.time';

/**
 * Search name for {@link attributes.FAAS_DURATION_IN_MS}. `faas.duration_in_ms`
 */
export const SEARCH_FAAS__DURATION_IN_MS = 'faas.duration_in_ms';

/**
 * Search name for {@link attributes.FAAS_ENTRY_POINT}. `faas.entry_point`
 */
export const SEARCH_FAAS__ENTRY_POINT = 'faas.entry_point';

/**
 * Search name for {@link attributes.FAAS_EXECUTION}. `faas.execution`
 *
 * @deprecated Use {@link SEARCH_FAAS__INVOCATION_ID} (`faas.invocation_id`) instead
 */
export const SEARCH_FAAS__EXECUTION = 'faas.execution';

/**
 * Search name for {@link attributes.FAAS_ID}. `faas.id`
 *
 * @deprecated Use {@link SEARCH_CLOUD__RESOURCE_ID} (`cloud.resource_id`) instead
 */
export const SEARCH_FAAS__ID = 'faas.id';

/**
 * Search name for {@link attributes.FAAS_IDENTITY}. `faas.identity`
 */
export const SEARCH_FAAS__IDENTITY = 'faas.identity';

/**
 * Search name for {@link attributes.FAAS_INSTANCE}. `faas.instance`
 */
export const SEARCH_FAAS__INSTANCE = 'faas.instance';

/**
 * Search name for {@link attributes.FAAS_INVOCATION_ID}. `faas.invocation_id`
 */
export const SEARCH_FAAS__INVOCATION_ID = 'faas.invocation_id';

/**
 * Search name for {@link attributes.FAAS_INVOKED_NAME}. `faas.invoked_name`
 */
export const SEARCH_FAAS__INVOKED_NAME = 'faas.invoked_name';

/**
 * Search name for {@link attributes.FAAS_INVOKED_PROVIDER}. `faas.invoked_provider`
 */
export const SEARCH_FAAS__INVOKED_PROVIDER = 'faas.invoked_provider';

/**
 * Search name for {@link attributes.FAAS_INVOKED_REGION}. `faas.invoked_region`
 */
export const SEARCH_FAAS__INVOKED_REGION = 'faas.invoked_region';

/**
 * Search name for {@link attributes.FAAS_MAX_MEMORY}. `faas.max_memory`
 */
export const SEARCH_FAAS__MAX_MEMORY = 'faas.max_memory';

/**
 * Search name for {@link attributes.FAAS_NAME}. `faas.name`
 */
export const SEARCH_FAAS__NAME = 'faas.name';

/**
 * Search name for {@link attributes.FAAS_TIME}. `faas.time`
 */
export const SEARCH_FAAS__TIME = 'faas.time';

/**
 * Search name for {@link attributes.FAAS_TRIGGER}. `faas.trigger`
 */
export const SEARCH_FAAS__TRIGGER = 'faas.trigger';

/**
 * Search name for {@link attributes.FAAS_VERSION}. `faas.version`
 */
export const SEARCH_FAAS__VERSION = 'faas.version';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_FCP_VALUE}. `fcp`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__FCP__VALUE} (`browser.web_vital.fcp.value`) instead
 */
export const SEARCH_FCP = 'fcp';

/**
 * Search name for {@link attributes.FILE_PATH}. `file.path`
 */
export const SEARCH_FILE__PATH = 'file.path';

/**
 * Search name for {@link attributes.FILE_SIZE}. `file.size`
 */
export const SEARCH_FILE__SIZE = 'file.size';

/**
 * Search name for {@link attributes.FLAG_EVALUATION_KEY}. `flag.evaluation.<key>`
 */
export const SEARCH_FLAG__EVALUATION__KEY = 'flag.evaluation.<key>';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_FP_VALUE}. `fp`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__FP__VALUE} (`browser.web_vital.fp.value`) instead
 */
export const SEARCH_FP = 'fp';

/**
 * Search name for {@link attributes.APP_VITALS_FRAMES_DELAY_VALUE}. `frames.delay`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__FRAMES__DELAY__VALUE} (`app.vitals.frames.delay.value`) instead
 */
export const SEARCH_FRAMES__DELAY = 'frames.delay';

/**
 * Search name for {@link attributes.FRAMES_FROZEN}. `frames.frozen`
 *
 * @deprecated Use {@link SEARCH_MOBILE__FROZEN_FRAMES} (`mobile.frozen_frames`) instead
 */
export const SEARCH_FRAMES__FROZEN = 'frames.frozen';

/**
 * Search name for {@link attributes.FRAMES_SLOW}. `frames.slow`
 *
 * @deprecated Use {@link SEARCH_MOBILE__SLOW_FRAMES} (`mobile.slow_frames`) instead
 */
export const SEARCH_FRAMES__SLOW = 'frames.slow';

/**
 * Search name for {@link attributes.FRAMES_TOTAL}. `frames.total`
 *
 * @deprecated Use {@link SEARCH_MOBILE__TOTAL_FRAMES} (`mobile.total_frames`) instead
 */
export const SEARCH_FRAMES__TOTAL = 'frames.total';

/**
 * Search name for {@link attributes.APP_VITALS_FRAMES_FROZEN_RATE}. `frames_frozen_rate`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__FRAMES__FROZEN__RATE} (`app.vitals.frames.frozen.rate`) instead
 */
export const SEARCH_FRAMES_FROZEN_RATE = 'frames_frozen_rate';

/**
 * Search name for {@link attributes.APP_VITALS_FRAMES_SLOW_RATE}. `frames_slow_rate`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__FRAMES__SLOW__RATE} (`app.vitals.frames.slow.rate`) instead
 */
export const SEARCH_FRAMES_SLOW_RATE = 'frames_slow_rate';

/**
 * Search name for {@link attributes.FS_ERROR}. `fs_error`
 *
 * @deprecated Use {@link SEARCH_ERROR__TYPE} (`error.type`) instead
 */
export const SEARCH_FS_ERROR = 'fs_error';

/**
 * Search name for {@link attributes.GCP_FUNCTION_CONTEXT_EVENT_ID}. `gcp.function.context.event_id`
 */
export const SEARCH_GCP__FUNCTION__CONTEXT__EVENT_ID = 'gcp.function.context.event_id';

/**
 * Search name for {@link attributes.GCP_FUNCTION_CONTEXT_EVENT_TYPE}. `gcp.function.context.event_type`
 */
export const SEARCH_GCP__FUNCTION__CONTEXT__EVENT_TYPE = 'gcp.function.context.event_type';

/**
 * Search name for {@link attributes.GCP_FUNCTION_CONTEXT_ID}. `gcp.function.context.id`
 */
export const SEARCH_GCP__FUNCTION__CONTEXT__ID = 'gcp.function.context.id';

/**
 * Search name for {@link attributes.GCP_FUNCTION_CONTEXT_RESOURCE}. `gcp.function.context.resource`
 */
export const SEARCH_GCP__FUNCTION__CONTEXT__RESOURCE = 'gcp.function.context.resource';

/**
 * Search name for {@link attributes.GCP_FUNCTION_CONTEXT_SOURCE}. `gcp.function.context.source`
 */
export const SEARCH_GCP__FUNCTION__CONTEXT__SOURCE = 'gcp.function.context.source';

/**
 * Search name for {@link attributes.GCP_FUNCTION_CONTEXT_SPECVERSION}. `gcp.function.context.specversion`
 */
export const SEARCH_GCP__FUNCTION__CONTEXT__SPECVERSION = 'gcp.function.context.specversion';

/**
 * Search name for {@link attributes.GCP_FUNCTION_CONTEXT_TIME}. `gcp.function.context.time`
 */
export const SEARCH_GCP__FUNCTION__CONTEXT__TIME = 'gcp.function.context.time';

/**
 * Search name for {@link attributes.GCP_FUNCTION_CONTEXT_TIMESTAMP}. `gcp.function.context.timestamp`
 */
export const SEARCH_GCP__FUNCTION__CONTEXT__TIMESTAMP = 'gcp.function.context.timestamp';

/**
 * Search name for {@link attributes.GCP_FUNCTION_CONTEXT_TYPE}. `gcp.function.context.type`
 */
export const SEARCH_GCP__FUNCTION__CONTEXT__TYPE = 'gcp.function.context.type';

/**
 * Search name for {@link attributes.GCP_PROJECT_ID}. `gcp.project.id`
 */
export const SEARCH_GCP__PROJECT__ID = 'gcp.project.id';

/**
 * Search name for {@link attributes.GCP_REGION}. `gcp_region`
 *
 * @deprecated Use {@link SEARCH_CLOUD__REGION} (`cloud.region`) instead
 */
export const SEARCH_GCP_REGION = 'gcp_region';

/**
 * Search name for {@link attributes.GEN_AI_AGENT_NAME}. `gen_ai.agent.name`
 */
export const SEARCH_GEN_AI__AGENT__NAME = 'gen_ai.agent.name';

/**
 * Search name for {@link attributes.GEN_AI_CONTEXT_UTILIZATION}. `gen_ai.context.utilization`
 */
export const SEARCH_GEN_AI__CONTEXT__UTILIZATION = 'gen_ai.context.utilization';

/**
 * Search name for {@link attributes.GEN_AI_CONTEXT_WINDOW_SIZE}. `gen_ai.context.window_size`
 */
export const SEARCH_GEN_AI__CONTEXT__WINDOW_SIZE = 'gen_ai.context.window_size';

/**
 * Search name for {@link attributes.GEN_AI_CONVERSATION_ID}. `gen_ai.conversation.id`
 */
export const SEARCH_GEN_AI__CONVERSATION__ID = 'gen_ai.conversation.id';

/**
 * Search name for {@link attributes.GEN_AI_CONVERSATION_TITLE}. `gen_ai.conversation.title`
 */
export const SEARCH_GEN_AI__CONVERSATION__TITLE = 'gen_ai.conversation.title';

/**
 * Search name for {@link attributes.GEN_AI_COST_CACHE_CREATION_INPUT_TOKENS}. `gen_ai.cost.cache_creation.input_tokens`
 */
export const SEARCH_GEN_AI__COST__CACHE_CREATION__INPUT_TOKENS = 'gen_ai.cost.cache_creation.input_tokens';

/**
 * Search name for {@link attributes.GEN_AI_COST_CACHE_READ_INPUT_TOKENS}. `gen_ai.cost.cache_read.input_tokens`
 */
export const SEARCH_GEN_AI__COST__CACHE_READ__INPUT_TOKENS = 'gen_ai.cost.cache_read.input_tokens';

/**
 * Search name for {@link attributes.GEN_AI_COST_INPUT_TOKENS}. `gen_ai.cost.input_tokens`
 */
export const SEARCH_GEN_AI__COST__INPUT_TOKENS = 'gen_ai.cost.input_tokens';

/**
 * Search name for {@link attributes.GEN_AI_COST_OUTPUT_TOKENS}. `gen_ai.cost.output_tokens`
 */
export const SEARCH_GEN_AI__COST__OUTPUT_TOKENS = 'gen_ai.cost.output_tokens';

/**
 * Search name for {@link attributes.GEN_AI_COST_REASONING_OUTPUT_TOKENS}. `gen_ai.cost.reasoning.output_tokens`
 */
export const SEARCH_GEN_AI__COST__REASONING__OUTPUT_TOKENS = 'gen_ai.cost.reasoning.output_tokens';

/**
 * Search name for {@link attributes.GEN_AI_COST_TOTAL_TOKENS}. `gen_ai.cost.total_tokens`
 */
export const SEARCH_GEN_AI__COST__TOTAL_TOKENS = 'gen_ai.cost.total_tokens';

/**
 * Search name for {@link attributes.GEN_AI_EMBEDDINGS_INPUT}. `gen_ai.embeddings.input`
 */
export const SEARCH_GEN_AI__EMBEDDINGS__INPUT = 'gen_ai.embeddings.input';

/**
 * Search name for {@link attributes.GEN_AI_FUNCTION_ID}. `gen_ai.function_id`
 */
export const SEARCH_GEN_AI__FUNCTION_ID = 'gen_ai.function_id';

/**
 * Search name for {@link attributes.GEN_AI_INPUT_MESSAGES}. `gen_ai.input.messages`
 */
export const SEARCH_GEN_AI__INPUT__MESSAGES = 'gen_ai.input.messages';

/**
 * Search name for {@link attributes.GEN_AI_MEMORY_QUERY_TEXT}. `gen_ai.memory.query.text`
 */
export const SEARCH_GEN_AI__MEMORY__QUERY__TEXT = 'gen_ai.memory.query.text';

/**
 * Search name for {@link attributes.GEN_AI_MEMORY_RECORD_COUNT}. `gen_ai.memory.record.count`
 */
export const SEARCH_GEN_AI__MEMORY__RECORD__COUNT = 'gen_ai.memory.record.count';

/**
 * Search name for {@link attributes.GEN_AI_MEMORY_RECORD_ID}. `gen_ai.memory.record.id`
 */
export const SEARCH_GEN_AI__MEMORY__RECORD__ID = 'gen_ai.memory.record.id';

/**
 * Search name for {@link attributes.GEN_AI_MEMORY_RECORDS}. `gen_ai.memory.records`
 */
export const SEARCH_GEN_AI__MEMORY__RECORDS = 'gen_ai.memory.records';

/**
 * Search name for {@link attributes.GEN_AI_MEMORY_STORE_ID}. `gen_ai.memory.store.id`
 */
export const SEARCH_GEN_AI__MEMORY__STORE__ID = 'gen_ai.memory.store.id';

/**
 * Search name for {@link attributes.GEN_AI_OPERATION_NAME}. `gen_ai.operation.name`
 */
export const SEARCH_GEN_AI__OPERATION__NAME = 'gen_ai.operation.name';

/**
 * Search name for {@link attributes.GEN_AI_OPERATION_TYPE}. `gen_ai.operation.type`
 */
export const SEARCH_GEN_AI__OPERATION__TYPE = 'gen_ai.operation.type';

/**
 * Search name for {@link attributes.GEN_AI_OUTPUT_MESSAGES}. `gen_ai.output.messages`
 */
export const SEARCH_GEN_AI__OUTPUT__MESSAGES = 'gen_ai.output.messages';

/**
 * Search name for {@link attributes.GEN_AI_PIPELINE_NAME}. `gen_ai.pipeline.name`
 */
export const SEARCH_GEN_AI__PIPELINE__NAME = 'gen_ai.pipeline.name';

/**
 * Search name for {@link attributes.GEN_AI_PROMPT}. `gen_ai.prompt`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__INPUT__MESSAGES} (`gen_ai.input.messages`) instead
 */
export const SEARCH_GEN_AI__PROMPT = 'gen_ai.prompt';

/**
 * Search name for {@link attributes.GEN_AI_PROMPT_NAME}. `gen_ai.prompt.name`
 */
export const SEARCH_GEN_AI__PROMPT__NAME = 'gen_ai.prompt.name';

/**
 * Search name for {@link attributes.GEN_AI_PROMPT_VARIABLE_KEY}. `gen_ai.prompt.variable.<key>`
 */
export const SEARCH_GEN_AI__PROMPT__VARIABLE__KEY = 'gen_ai.prompt.variable.<key>';

/**
 * Search name for {@link attributes.GEN_AI_PROVIDER_NAME}. `gen_ai.provider.name`
 */
export const SEARCH_GEN_AI__PROVIDER__NAME = 'gen_ai.provider.name';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_AVAILABLE_TOOLS}. `gen_ai.request.available_tools`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__DEFINITIONS} (`gen_ai.tool.definitions`) instead
 */
export const SEARCH_GEN_AI__REQUEST__AVAILABLE_TOOLS = 'gen_ai.request.available_tools';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_FREQUENCY_PENALTY}. `gen_ai.request.frequency_penalty`
 */
export const SEARCH_GEN_AI__REQUEST__FREQUENCY_PENALTY = 'gen_ai.request.frequency_penalty';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_MAX_TOKENS}. `gen_ai.request.max_tokens`
 */
export const SEARCH_GEN_AI__REQUEST__MAX_TOKENS = 'gen_ai.request.max_tokens';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_MESSAGES}. `gen_ai.request.messages`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__INPUT__MESSAGES} (`gen_ai.input.messages`) instead
 */
export const SEARCH_GEN_AI__REQUEST__MESSAGES = 'gen_ai.request.messages';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_MODEL}. `gen_ai.request.model`
 */
export const SEARCH_GEN_AI__REQUEST__MODEL = 'gen_ai.request.model';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_PRESENCE_PENALTY}. `gen_ai.request.presence_penalty`
 */
export const SEARCH_GEN_AI__REQUEST__PRESENCE_PENALTY = 'gen_ai.request.presence_penalty';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_REASONING_LEVEL}. `gen_ai.request.reasoning.level`
 */
export const SEARCH_GEN_AI__REQUEST__REASONING__LEVEL = 'gen_ai.request.reasoning.level';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_SCHEMA}. `gen_ai.request.schema`
 *
 * @deprecated
 */
export const SEARCH_GEN_AI__REQUEST__SCHEMA = 'gen_ai.request.schema';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_SEED}. `gen_ai.request.seed`
 */
export const SEARCH_GEN_AI__REQUEST__SEED = 'gen_ai.request.seed';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_STOP_SEQUENCES}. `gen_ai.request.stop_sequences`
 */
export const SEARCH_GEN_AI__REQUEST__STOP_SEQUENCES = 'gen_ai.request.stop_sequences';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_TEMPERATURE}. `gen_ai.request.temperature`
 */
export const SEARCH_GEN_AI__REQUEST__TEMPERATURE = 'gen_ai.request.temperature';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_TOP_K}. `gen_ai.request.top_k`
 */
export const SEARCH_GEN_AI__REQUEST__TOP_K = 'gen_ai.request.top_k';

/**
 * Search name for {@link attributes.GEN_AI_REQUEST_TOP_P}. `gen_ai.request.top_p`
 */
export const SEARCH_GEN_AI__REQUEST__TOP_P = 'gen_ai.request.top_p';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_FINISH_REASON}. `gen_ai.response.finish_reason`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__RESPONSE__FINISH_REASONS} (`gen_ai.response.finish_reasons`) instead
 */
export const SEARCH_GEN_AI__RESPONSE__FINISH_REASON = 'gen_ai.response.finish_reason';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_FINISH_REASONS}. `gen_ai.response.finish_reasons`
 */
export const SEARCH_GEN_AI__RESPONSE__FINISH_REASONS = 'gen_ai.response.finish_reasons';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_ID}. `gen_ai.response.id`
 */
export const SEARCH_GEN_AI__RESPONSE__ID = 'gen_ai.response.id';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_MODEL}. `gen_ai.response.model`
 */
export const SEARCH_GEN_AI__RESPONSE__MODEL = 'gen_ai.response.model';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_OBJECT}. `gen_ai.response.object`
 *
 * @deprecated
 */
export const SEARCH_GEN_AI__RESPONSE__OBJECT = 'gen_ai.response.object';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_STREAMING}. `gen_ai.response.streaming`
 */
export const SEARCH_GEN_AI__RESPONSE__STREAMING = 'gen_ai.response.streaming';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_TEXT}. `gen_ai.response.text`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__OUTPUT__MESSAGES} (`gen_ai.output.messages`) instead
 */
export const SEARCH_GEN_AI__RESPONSE__TEXT = 'gen_ai.response.text';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_TIME_TO_FIRST_CHUNK}. `gen_ai.response.time_to_first_chunk`
 */
export const SEARCH_GEN_AI__RESPONSE__TIME_TO_FIRST_CHUNK = 'gen_ai.response.time_to_first_chunk';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_TIME_TO_FIRST_TOKEN}. `gen_ai.response.time_to_first_token`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__RESPONSE__TIME_TO_FIRST_CHUNK} (`gen_ai.response.time_to_first_chunk`) instead
 */
export const SEARCH_GEN_AI__RESPONSE__TIME_TO_FIRST_TOKEN = 'gen_ai.response.time_to_first_token';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_TOKENS_PER_SECOND}. `gen_ai.response.tokens_per_second`
 */
export const SEARCH_GEN_AI__RESPONSE__TOKENS_PER_SECOND = 'gen_ai.response.tokens_per_second';

/**
 * Search name for {@link attributes.GEN_AI_RESPONSE_TOOL_CALLS}. `gen_ai.response.tool_calls`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__OUTPUT__MESSAGES} (`gen_ai.output.messages`) instead
 */
export const SEARCH_GEN_AI__RESPONSE__TOOL_CALLS = 'gen_ai.response.tool_calls';

/**
 * Search name for {@link attributes.GEN_AI_SYSTEM}. `gen_ai.system`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__PROVIDER__NAME} (`gen_ai.provider.name`) instead
 */
export const SEARCH_GEN_AI__SYSTEM = 'gen_ai.system';

/**
 * Search name for {@link attributes.GEN_AI_SYSTEM_MESSAGE}. `gen_ai.system.message`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__SYSTEM_INSTRUCTIONS} (`gen_ai.system_instructions`) instead
 */
export const SEARCH_GEN_AI__SYSTEM__MESSAGE = 'gen_ai.system.message';

/**
 * Search name for {@link attributes.GEN_AI_SYSTEM_INSTRUCTIONS}. `gen_ai.system_instructions`
 */
export const SEARCH_GEN_AI__SYSTEM_INSTRUCTIONS = 'gen_ai.system_instructions';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_CALL_ARGUMENTS}. `gen_ai.tool.call.arguments`
 */
export const SEARCH_GEN_AI__TOOL__CALL__ARGUMENTS = 'gen_ai.tool.call.arguments';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_CALL_RESULT}. `gen_ai.tool.call.result`
 */
export const SEARCH_GEN_AI__TOOL__CALL__RESULT = 'gen_ai.tool.call.result';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_CALL_RESULT_SIZE}. `gen_ai.tool.call.result.size`
 */
export const SEARCH_GEN_AI__TOOL__CALL__RESULT__SIZE = 'gen_ai.tool.call.result.size';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_DEFINITIONS}. `gen_ai.tool.definitions`
 */
export const SEARCH_GEN_AI__TOOL__DEFINITIONS = 'gen_ai.tool.definitions';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_DESCRIPTION}. `gen_ai.tool.description`
 */
export const SEARCH_GEN_AI__TOOL__DESCRIPTION = 'gen_ai.tool.description';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_INPUT}. `gen_ai.tool.input`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__CALL__ARGUMENTS} (`gen_ai.tool.call.arguments`) instead
 */
export const SEARCH_GEN_AI__TOOL__INPUT = 'gen_ai.tool.input';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_MESSAGE}. `gen_ai.tool.message`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__CALL__RESULT} (`gen_ai.tool.call.result`) instead
 */
export const SEARCH_GEN_AI__TOOL__MESSAGE = 'gen_ai.tool.message';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_NAME}. `gen_ai.tool.name`
 */
export const SEARCH_GEN_AI__TOOL__NAME = 'gen_ai.tool.name';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_OUTPUT}. `gen_ai.tool.output`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__CALL__RESULT} (`gen_ai.tool.call.result`) instead
 */
export const SEARCH_GEN_AI__TOOL__OUTPUT = 'gen_ai.tool.output';

/**
 * Search name for {@link attributes.GEN_AI_TOOL_TYPE}. `gen_ai.tool.type`
 *
 * @deprecated
 */
export const SEARCH_GEN_AI__TOOL__TYPE = 'gen_ai.tool.type';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS}. `gen_ai.usage.cache_creation.input_tokens`
 */
export const SEARCH_GEN_AI__USAGE__CACHE_CREATION__INPUT_TOKENS = 'gen_ai.usage.cache_creation.input_tokens';

/**
 * Search name for {@link attributes._GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS}. `gen_ai.usage.cache_creation_input_tokens`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__CACHE_CREATION__INPUT_TOKENS} (`gen_ai.usage.cache_creation.input_tokens`) instead
 */
export const SEARCH_GEN_AI__USAGE__CACHE_CREATION_INPUT_TOKENS = 'gen_ai.usage.cache_creation_input_tokens';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS}. `gen_ai.usage.cache_read.input_tokens`
 */
export const SEARCH_GEN_AI__USAGE__CACHE_READ__INPUT_TOKENS = 'gen_ai.usage.cache_read.input_tokens';

/**
 * Search name for {@link attributes._GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS}. `gen_ai.usage.cache_read_input_tokens`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__CACHE_READ__INPUT_TOKENS} (`gen_ai.usage.cache_read.input_tokens`) instead
 */
export const SEARCH_GEN_AI__USAGE__CACHE_READ_INPUT_TOKENS = 'gen_ai.usage.cache_read_input_tokens';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_COMPLETION_TOKENS}. `gen_ai.usage.completion_tokens`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__OUTPUT_TOKENS} (`gen_ai.usage.output_tokens`) instead
 */
export const SEARCH_GEN_AI__USAGE__COMPLETION_TOKENS = 'gen_ai.usage.completion_tokens';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_INPUT_TOKENS}. `gen_ai.usage.input_tokens`
 */
export const SEARCH_GEN_AI__USAGE__INPUT_TOKENS = 'gen_ai.usage.input_tokens';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_INPUT_TOKENS_CACHE_WRITE}. `gen_ai.usage.input_tokens.cache_write`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__CACHE_CREATION__INPUT_TOKENS} (`gen_ai.usage.cache_creation.input_tokens`) instead
 */
export const SEARCH_GEN_AI__USAGE__INPUT_TOKENS__CACHE_WRITE = 'gen_ai.usage.input_tokens.cache_write';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_INPUT_TOKENS_CACHED}. `gen_ai.usage.input_tokens.cached`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__CACHE_READ__INPUT_TOKENS} (`gen_ai.usage.cache_read.input_tokens`) instead
 */
export const SEARCH_GEN_AI__USAGE__INPUT_TOKENS__CACHED = 'gen_ai.usage.input_tokens.cached';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_OUTPUT_TOKENS}. `gen_ai.usage.output_tokens`
 */
export const SEARCH_GEN_AI__USAGE__OUTPUT_TOKENS = 'gen_ai.usage.output_tokens';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_OUTPUT_TOKENS_REASONING}. `gen_ai.usage.output_tokens.reasoning`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__REASONING__OUTPUT_TOKENS} (`gen_ai.usage.reasoning.output_tokens`) instead
 */
export const SEARCH_GEN_AI__USAGE__OUTPUT_TOKENS__REASONING = 'gen_ai.usage.output_tokens.reasoning';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_PROMPT_TOKENS}. `gen_ai.usage.prompt_tokens`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__USAGE__INPUT_TOKENS} (`gen_ai.usage.input_tokens`) instead
 */
export const SEARCH_GEN_AI__USAGE__PROMPT_TOKENS = 'gen_ai.usage.prompt_tokens';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_REASONING_OUTPUT_TOKENS}. `gen_ai.usage.reasoning.output_tokens`
 */
export const SEARCH_GEN_AI__USAGE__REASONING__OUTPUT_TOKENS = 'gen_ai.usage.reasoning.output_tokens';

/**
 * Search name for {@link attributes.GEN_AI_USAGE_TOTAL_TOKENS}. `gen_ai.usage.total_tokens`
 */
export const SEARCH_GEN_AI__USAGE__TOTAL_TOKENS = 'gen_ai.usage.total_tokens';

/**
 * Search name for {@link attributes.GRAPHQL_DOCUMENT}. `graphql.document`
 */
export const SEARCH_GRAPHQL__DOCUMENT = 'graphql.document';

/**
 * Search name for {@link attributes.GRAPHQL_OPERATION_NAME}. `graphql.operation.name`
 */
export const SEARCH_GRAPHQL__OPERATION__NAME = 'graphql.operation.name';

/**
 * Search name for {@link attributes.GRAPHQL_OPERATION_TYPE}. `graphql.operation.type`
 */
export const SEARCH_GRAPHQL__OPERATION__TYPE = 'graphql.operation.type';

/**
 * Search name for {@link attributes.GRAPHQL_PROCESSING_TYPE}. `graphql.processing.type`
 */
export const SEARCH_GRAPHQL__PROCESSING__TYPE = 'graphql.processing.type';

/**
 * Search name for {@link attributes.GRAPHQL_SOURCE}. `graphql.source`
 *
 * @deprecated Use {@link SEARCH_GRAPHQL__DOCUMENT} (`graphql.document`) instead
 */
export const SEARCH_GRAPHQL__SOURCE = 'graphql.source';

/**
 * Search name for {@link attributes.GRPC_ERROR_BAD_REQUEST_FIELD_VIOLATIONS}. `grpc.error.bad_request.field_violations`
 */
export const SEARCH_GRPC__ERROR__BAD_REQUEST__FIELD_VIOLATIONS = 'grpc.error.bad_request.field_violations';

/**
 * Search name for {@link attributes.GRPC_ERROR_DEBUG_INFO_DETAIL}. `grpc.error.debug_info.detail`
 */
export const SEARCH_GRPC__ERROR__DEBUG_INFO__DETAIL = 'grpc.error.debug_info.detail';

/**
 * Search name for {@link attributes.GRPC_ERROR_DEBUG_INFO_STACK_ENTRIES}. `grpc.error.debug_info.stack_entries`
 */
export const SEARCH_GRPC__ERROR__DEBUG_INFO__STACK_ENTRIES = 'grpc.error.debug_info.stack_entries';

/**
 * Search name for {@link attributes.GRPC_ERROR_ERROR_INFO_DOMAIN}. `grpc.error.error_info.domain`
 */
export const SEARCH_GRPC__ERROR__ERROR_INFO__DOMAIN = 'grpc.error.error_info.domain';

/**
 * Search name for {@link attributes.GRPC_ERROR_ERROR_INFO_METADATA_KEY}. `grpc.error.error_info.metadata.<key>`
 */
export const SEARCH_GRPC__ERROR__ERROR_INFO__METADATA__KEY = 'grpc.error.error_info.metadata.<key>';

/**
 * Search name for {@link attributes.GRPC_ERROR_ERROR_INFO_REASON}. `grpc.error.error_info.reason`
 */
export const SEARCH_GRPC__ERROR__ERROR_INFO__REASON = 'grpc.error.error_info.reason';

/**
 * Search name for {@link attributes.GRPC_ERROR_PRECONDITION_FAILURE_VIOLATIONS}. `grpc.error.precondition_failure.violations`
 */
export const SEARCH_GRPC__ERROR__PRECONDITION_FAILURE__VIOLATIONS = 'grpc.error.precondition_failure.violations';

/**
 * Search name for {@link attributes.GRPC_ERROR_QUOTA_FAILURE_VIOLATIONS}. `grpc.error.quota_failure.violations`
 */
export const SEARCH_GRPC__ERROR__QUOTA_FAILURE__VIOLATIONS = 'grpc.error.quota_failure.violations';

/**
 * Search name for {@link attributes.GRPC_ERROR_RESOURCE_INFO_DESCRIPTION}. `grpc.error.resource_info.description`
 */
export const SEARCH_GRPC__ERROR__RESOURCE_INFO__DESCRIPTION = 'grpc.error.resource_info.description';

/**
 * Search name for {@link attributes.GRPC_ERROR_RESOURCE_INFO_OWNER}. `grpc.error.resource_info.owner`
 */
export const SEARCH_GRPC__ERROR__RESOURCE_INFO__OWNER = 'grpc.error.resource_info.owner';

/**
 * Search name for {@link attributes.GRPC_ERROR_RESOURCE_INFO_RESOURCE_NAME}. `grpc.error.resource_info.resource_name`
 */
export const SEARCH_GRPC__ERROR__RESOURCE_INFO__RESOURCE_NAME = 'grpc.error.resource_info.resource_name';

/**
 * Search name for {@link attributes.GRPC_ERROR_RESOURCE_INFO_RESOURCE_TYPE}. `grpc.error.resource_info.resource_type`
 */
export const SEARCH_GRPC__ERROR__RESOURCE_INFO__RESOURCE_TYPE = 'grpc.error.resource_info.resource_type';

/**
 * Search name for {@link attributes.GRPC_ERROR_RETRY_INFO_RETRY_DELAY_MS}. `grpc.error.retry_info.retry_delay_ms`
 */
export const SEARCH_GRPC__ERROR__RETRY_INFO__RETRY_DELAY_MS = 'grpc.error.retry_info.retry_delay_ms';

/**
 * Search name for {@link attributes.HAPI_EXT_TYPE}. `hapi.ext.type`
 */
export const SEARCH_HAPI__EXT__TYPE = 'hapi.ext.type';

/**
 * Search name for {@link attributes.HAPI_PLUGIN_NAME}. `hapi.plugin.name`
 */
export const SEARCH_HAPI__PLUGIN__NAME = 'hapi.plugin.name';

/**
 * Search name for {@link attributes.HAPI_TYPE}. `hapi.type`
 */
export const SEARCH_HAPI__TYPE = 'hapi.type';

/**
 * Search name for {@link attributes.HARDWARECONCURRENCY}. `hardwareConcurrency`
 *
 * @deprecated Use {@link SEARCH_DEVICE__PROCESSOR_COUNT} (`device.processor_count`) instead
 */
export const SEARCH_HARDWARECONCURRENCY = 'hardwareConcurrency';

/**
 * Search name for {@link attributes.HEROKU_DYNO_NAME}. `heroku.dyno.name`
 */
export const SEARCH_HEROKU__DYNO__NAME = 'heroku.dyno.name';

/**
 * Search name for {@link attributes.HEROKU_ERROR_CODE}. `heroku.error.code`
 */
export const SEARCH_HEROKU__ERROR__CODE = 'heroku.error.code';

/**
 * Search name for {@link attributes.HEROKU_ERROR_DESCRIPTION}. `heroku.error.description`
 */
export const SEARCH_HEROKU__ERROR__DESCRIPTION = 'heroku.error.description';

/**
 * Search name for {@link attributes.HEROKU_LOGPLEX_DRAIN_TOKEN}. `heroku.logplex.drain_token`
 */
export const SEARCH_HEROKU__LOGPLEX__DRAIN_TOKEN = 'heroku.logplex.drain_token';

/**
 * Search name for {@link attributes.HEROKU_ROUTER_CONNECT}. `heroku.router.connect`
 */
export const SEARCH_HEROKU__ROUTER__CONNECT = 'heroku.router.connect';

/**
 * Search name for {@link attributes.HEROKU_ROUTER_REQUEST_ID}. `heroku.router.request_id`
 */
export const SEARCH_HEROKU__ROUTER__REQUEST_ID = 'heroku.router.request_id';

/**
 * Search name for {@link attributes.HEROKU_ROUTER_SERVICE}. `heroku.router.service`
 */
export const SEARCH_HEROKU__ROUTER__SERVICE = 'heroku.router.service';

/**
 * Search name for {@link attributes.HEROKU_SOURCE}. `heroku.source`
 */
export const SEARCH_HEROKU__SOURCE = 'heroku.source';

/**
 * Search name for {@link attributes.HTTP_CLIENT_IP}. `http.client_ip`
 *
 * @deprecated Use {@link SEARCH_CLIENT__ADDRESS} (`client.address`) instead
 */
export const SEARCH_HTTP__CLIENT_IP = 'http.client_ip';

/**
 * Search name for {@link attributes.HTTP_DECODED_RESPONSE_CONTENT_LENGTH}. `http.decoded_response_content_length`
 */
export const SEARCH_HTTP__DECODED_RESPONSE_CONTENT_LENGTH = 'http.decoded_response_content_length';

/**
 * Search name for {@link attributes.HTTP_FLAVOR}. `http.flavor`
 *
 * @deprecated Use {@link SEARCH_NETWORK__PROTOCOL__VERSION} (`network.protocol.version`) instead
 */
export const SEARCH_HTTP__FLAVOR = 'http.flavor';

/**
 * Search name for {@link attributes.HTTP_FRAGMENT}. `http.fragment`
 */
export const SEARCH_HTTP__FRAGMENT = 'http.fragment';

/**
 * Search name for {@link attributes.HTTP_HOST}. `http.host`
 *
 * @deprecated Use {@link SEARCH_SERVER__ADDRESS} (`server.address`) instead
 */
export const SEARCH_HTTP__HOST = 'http.host';

/**
 * Search name for {@link attributes.HTTP_METHOD}. `http.method`
 *
 * @deprecated Use {@link SEARCH_HTTP__REQUEST__METHOD} (`http.request.method`) instead
 */
export const SEARCH_HTTP__METHOD = 'http.method';

/**
 * Search name for {@link attributes.HTTP_QUERY}. `http.query`
 */
export const SEARCH_HTTP__QUERY = 'http.query';

/**
 * Search name for {@link attributes.HTTP_REQUEST_BODY_DATA}. `http.request.body.data`
 */
export const SEARCH_HTTP__REQUEST__BODY__DATA = 'http.request.body.data';

/**
 * Search name for {@link attributes.HTTP_REQUEST_BODY_DECODED_SIZE}. `http.request.body.decoded_size`
 */
export const SEARCH_HTTP__REQUEST__BODY__DECODED_SIZE = 'http.request.body.decoded_size';

/**
 * Search name for {@link attributes.HTTP_REQUEST_BODY_SIZE}. `http.request.body.size`
 */
export const SEARCH_HTTP__REQUEST__BODY__SIZE = 'http.request.body.size';

/**
 * Search name for {@link attributes.HTTP_REQUEST_CONNECT_START}. `http.request.connect_start`
 */
export const SEARCH_HTTP__REQUEST__CONNECT_START = 'http.request.connect_start';

/**
 * Search name for {@link attributes.HTTP_REQUEST_CONNECTION_END}. `http.request.connection_end`
 */
export const SEARCH_HTTP__REQUEST__CONNECTION_END = 'http.request.connection_end';

/**
 * Search name for {@link attributes.HTTP_REQUEST_DOMAIN_LOOKUP_END}. `http.request.domain_lookup_end`
 */
export const SEARCH_HTTP__REQUEST__DOMAIN_LOOKUP_END = 'http.request.domain_lookup_end';

/**
 * Search name for {@link attributes.HTTP_REQUEST_DOMAIN_LOOKUP_START}. `http.request.domain_lookup_start`
 */
export const SEARCH_HTTP__REQUEST__DOMAIN_LOOKUP_START = 'http.request.domain_lookup_start';

/**
 * Search name for {@link attributes.HTTP_REQUEST_DURATION}. `http.request.duration`
 */
export const SEARCH_HTTP__REQUEST__DURATION = 'http.request.duration';

/**
 * Search name for {@link attributes.HTTP_REQUEST_FETCH_START}. `http.request.fetch_start`
 */
export const SEARCH_HTTP__REQUEST__FETCH_START = 'http.request.fetch_start';

/**
 * Search name for {@link attributes.HTTP_REQUEST_HEADER_KEY}. `http.request.header.<key>`
 */
export const SEARCH_HTTP__REQUEST__HEADER__KEY = 'http.request.header.<key>';

/**
 * Search name for {@link attributes.HTTP_REQUEST_METHOD}. `http.request.method`
 */
export const SEARCH_HTTP__REQUEST__METHOD = 'http.request.method';

/**
 * Search name for {@link attributes.HTTP_REQUEST_REDIRECT_END}. `http.request.redirect_end`
 */
export const SEARCH_HTTP__REQUEST__REDIRECT_END = 'http.request.redirect_end';

/**
 * Search name for {@link attributes.HTTP_REQUEST_REDIRECT_START}. `http.request.redirect_start`
 */
export const SEARCH_HTTP__REQUEST__REDIRECT_START = 'http.request.redirect_start';

/**
 * Search name for {@link attributes.HTTP_REQUEST_REQUEST_START}. `http.request.request_start`
 */
export const SEARCH_HTTP__REQUEST__REQUEST_START = 'http.request.request_start';

/**
 * Search name for {@link attributes.HTTP_REQUEST_RESEND_COUNT}. `http.request.resend_count`
 */
export const SEARCH_HTTP__REQUEST__RESEND_COUNT = 'http.request.resend_count';

/**
 * Search name for {@link attributes.HTTP_REQUEST_RESPONSE_END}. `http.request.response_end`
 */
export const SEARCH_HTTP__REQUEST__RESPONSE_END = 'http.request.response_end';

/**
 * Search name for {@link attributes.HTTP_REQUEST_RESPONSE_START}. `http.request.response_start`
 */
export const SEARCH_HTTP__REQUEST__RESPONSE_START = 'http.request.response_start';

/**
 * Search name for {@link attributes.HTTP_REQUEST_SAME_ORIGIN}. `http.request.same_origin`
 */
export const SEARCH_HTTP__REQUEST__SAME_ORIGIN = 'http.request.same_origin';

/**
 * Search name for {@link attributes.HTTP_REQUEST_SECURE_CONNECTION_START}. `http.request.secure_connection_start`
 */
export const SEARCH_HTTP__REQUEST__SECURE_CONNECTION_START = 'http.request.secure_connection_start';

/**
 * Search name for {@link attributes.HTTP_REQUEST_TIME_TO_FIRST_BYTE}. `http.request.time_to_first_byte`
 */
export const SEARCH_HTTP__REQUEST__TIME_TO_FIRST_BYTE = 'http.request.time_to_first_byte';

/**
 * Search name for {@link attributes.HTTP_REQUEST_WORKER_START}. `http.request.worker_start`
 */
export const SEARCH_HTTP__REQUEST__WORKER_START = 'http.request.worker_start';

/**
 * Search name for {@link attributes.HTTP_REQUEST_CONTENT_LENGTH}. `http.request_content_length`
 *
 * @deprecated Use {@link SEARCH_HTTP__REQUEST__BODY__SIZE} (`http.request.body.size`) instead
 */
export const SEARCH_HTTP__REQUEST_CONTENT_LENGTH = 'http.request_content_length';

/**
 * Search name for {@link attributes.HTTP_REQUEST_CONTENT_LENGTH_UNCOMPRESSED}. `http.request_content_length_uncompressed`
 *
 * @deprecated Use {@link SEARCH_HTTP__REQUEST__BODY__DECODED_SIZE} (`http.request.body.decoded_size`) instead
 */
export const SEARCH_HTTP__REQUEST_CONTENT_LENGTH_UNCOMPRESSED = 'http.request_content_length_uncompressed';

/**
 * Search name for {@link attributes._HTTP_REQUEST_METHOD}. `http.request_method`
 *
 * @deprecated Use {@link SEARCH_HTTP__REQUEST__METHOD} (`http.request.method`) instead
 */
export const SEARCH_HTTP__REQUEST_METHOD = 'http.request_method';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_BODY_DECODED_SIZE}. `http.response.body.decoded_size`
 */
export const SEARCH_HTTP__RESPONSE__BODY__DECODED_SIZE = 'http.response.body.decoded_size';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_BODY_SIZE}. `http.response.body.size`
 */
export const SEARCH_HTTP__RESPONSE__BODY__SIZE = 'http.response.body.size';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_DELIVERY_TYPE}. `http.response.delivery_type`
 */
export const SEARCH_HTTP__RESPONSE__DELIVERY_TYPE = 'http.response.delivery_type';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_HEADER_KEY}. `http.response.header.<key>`
 */
export const SEARCH_HTTP__RESPONSE__HEADER__KEY = 'http.response.header.<key>';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_BODY_SIZE}. `http.response.header.content-length`
 *
 * @deprecated Use {@link SEARCH_HTTP__RESPONSE__BODY__SIZE} (`http.response.body.size`) instead
 */
export const SEARCH_HTTP__RESPONSE__HEADER__CONTENT_LENGTH = 'http.response.header.content-length';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_SIZE}. `http.response.size`
 */
export const SEARCH_HTTP__RESPONSE__SIZE = 'http.response.size';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_STATUS_CODE}. `http.response.status_code`
 *
 * @deprecated Use {@link SEARCH_HTTP__RESPONSE_STATUS_CODE} (`http.response_status_code`) instead
 */
export const SEARCH_HTTP__RESPONSE__STATUS_CODE = 'http.response.status_code';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_STATUS_TEXT}. `http.response.status_text`
 */
export const SEARCH_HTTP__RESPONSE__STATUS_TEXT = 'http.response.status_text';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_CONTENT_LENGTH}. `http.response_content_length`
 */
export const SEARCH_HTTP__RESPONSE_CONTENT_LENGTH = 'http.response_content_length';

/**
 * Search name for {@link attributes.HTTP_DECODED_RESPONSE_CONTENT_LENGTH}. `http.response_content_length_uncompressed`
 *
 * @deprecated Use {@link SEARCH_HTTP__DECODED_RESPONSE_CONTENT_LENGTH} (`http.decoded_response_content_length`) instead
 */
export const SEARCH_HTTP__RESPONSE_CONTENT_LENGTH_UNCOMPRESSED = 'http.response_content_length_uncompressed';

/**
 * Search name for {@link attributes._HTTP_RESPONSE_DELIVERY_TYPE}. `http.response_delivery_type`
 *
 * @deprecated Use {@link SEARCH_HTTP__RESPONSE__DELIVERY_TYPE} (`http.response.delivery_type`) instead
 */
export const SEARCH_HTTP__RESPONSE_DELIVERY_TYPE = 'http.response_delivery_type';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_STATUS_CODE}. `http.response_status_code`
 */
export const SEARCH_HTTP__RESPONSE_STATUS_CODE = 'http.response_status_code';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_TRANSFER_SIZE}. `http.response_transfer_size`
 */
export const SEARCH_HTTP__RESPONSE_TRANSFER_SIZE = 'http.response_transfer_size';

/**
 * Search name for {@link attributes.HTTP_ROUTE}. `http.route`
 */
export const SEARCH_HTTP__ROUTE = 'http.route';

/**
 * Search name for {@link attributes.HTTP_SCHEME}. `http.scheme`
 *
 * @deprecated Use {@link SEARCH_URL__SCHEME} (`url.scheme`) instead
 */
export const SEARCH_HTTP__SCHEME = 'http.scheme';

/**
 * Search name for {@link attributes.HTTP_SERVER_REQUEST_TIME_IN_QUEUE}. `http.server.request.time_in_queue`
 */
export const SEARCH_HTTP__SERVER__REQUEST__TIME_IN_QUEUE = 'http.server.request.time_in_queue';

/**
 * Search name for {@link attributes.HTTP_SERVER_NAME}. `http.server_name`
 *
 * @deprecated Use {@link SEARCH_SERVER__ADDRESS} (`server.address`) instead
 */
export const SEARCH_HTTP__SERVER_NAME = 'http.server_name';

/**
 * Search name for {@link attributes.HTTP_RESPONSE_STATUS_CODE}. `http.status_code`
 *
 * @deprecated Use {@link SEARCH_HTTP__RESPONSE_STATUS_CODE} (`http.response_status_code`) instead
 */
export const SEARCH_HTTP__STATUS_CODE = 'http.status_code';

/**
 * Search name for {@link attributes.HTTP_STATUS_TEXT}. `http.status_text`
 *
 * @deprecated Use {@link SEARCH_HTTP__RESPONSE__STATUS_TEXT} (`http.response.status_text`) instead
 */
export const SEARCH_HTTP__STATUS_TEXT = 'http.status_text';

/**
 * Search name for {@link attributes.HTTP_TARGET}. `http.target`
 *
 * @deprecated
 */
export const SEARCH_HTTP__TARGET = 'http.target';

/**
 * Search name for {@link attributes.HTTP_URL}. `http.url`
 *
 * @deprecated Use {@link SEARCH_URL__FULL} (`url.full`) instead
 */
export const SEARCH_HTTP__URL = 'http.url';

/**
 * Search name for {@link attributes.HTTP_USER_AGENT}. `http.user_agent`
 *
 * @deprecated Use {@link SEARCH_USER_AGENT__ORIGINAL} (`user_agent.original`) instead
 */
export const SEARCH_HTTP__USER_AGENT = 'http.user_agent';

/**
 * Search name for {@link attributes.ID}. `id`
 */
export const SEARCH_ID = 'id';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_INP_VALUE}. `inp`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__INP__VALUE} (`browser.web_vital.inp.value`) instead
 */
export const SEARCH_INP = 'inp';

/**
 * Search name for {@link attributes.INTEGRITY_BLOCKED_URL}. `integrity.blocked_url`
 *
 * @deprecated Use {@link SEARCH_BROWSER__REPORT__BLOCKED_URL} (`browser.report.blocked_url`) instead
 */
export const SEARCH_INTEGRITY__BLOCKED_URL = 'integrity.blocked_url';

/**
 * Search name for {@link attributes.INTEGRITY_DESTINATION}. `integrity.destination`
 *
 * @deprecated Use {@link SEARCH_BROWSER__REPORT__DESTINATION} (`browser.report.destination`) instead
 */
export const SEARCH_INTEGRITY__DESTINATION = 'integrity.destination';

/**
 * Search name for {@link attributes.INTEGRITY_DOCUMENT_URL}. `integrity.document_url`
 *
 * @deprecated Use {@link SEARCH_URL__FULL} (`url.full`) instead
 */
export const SEARCH_INTEGRITY__DOCUMENT_URL = 'integrity.document_url';

/**
 * Search name for {@link attributes.INTEGRITY_REPORT_ONLY}. `integrity.report_only`
 *
 * @deprecated Use {@link SEARCH_BROWSER__REPORT__REPORT_ONLY} (`browser.report.report_only`) instead
 */
export const SEARCH_INTEGRITY__REPORT_ONLY = 'integrity.report_only';

/**
 * Search name for {@link attributes.JSONRPC_PROTOCOL_VERSION}. `jsonrpc.protocol.version`
 */
export const SEARCH_JSONRPC__PROTOCOL__VERSION = 'jsonrpc.protocol.version';

/**
 * Search name for {@link attributes.JSONRPC_REQUEST_ID}. `jsonrpc.request.id`
 */
export const SEARCH_JSONRPC__REQUEST__ID = 'jsonrpc.request.id';

/**
 * Search name for {@link attributes.JVM_GC_ACTION}. `jvm.gc.action`
 */
export const SEARCH_JVM__GC__ACTION = 'jvm.gc.action';

/**
 * Search name for {@link attributes.JVM_GC_NAME}. `jvm.gc.name`
 */
export const SEARCH_JVM__GC__NAME = 'jvm.gc.name';

/**
 * Search name for {@link attributes.JVM_MEMORY_POOL_NAME}. `jvm.memory.pool.name`
 */
export const SEARCH_JVM__MEMORY__POOL__NAME = 'jvm.memory.pool.name';

/**
 * Search name for {@link attributes.JVM_MEMORY_TYPE}. `jvm.memory.type`
 */
export const SEARCH_JVM__MEMORY__TYPE = 'jvm.memory.type';

/**
 * Search name for {@link attributes.JVM_THREAD_DAEMON}. `jvm.thread.daemon`
 */
export const SEARCH_JVM__THREAD__DAEMON = 'jvm.thread.daemon';

/**
 * Search name for {@link attributes.JVM_THREAD_STATE}. `jvm.thread.state`
 */
export const SEARCH_JVM__THREAD__STATE = 'jvm.thread.state';

/**
 * Search name for {@link attributes.KOA_NAME}. `koa.name`
 *
 * @deprecated
 */
export const SEARCH_KOA__NAME = 'koa.name';

/**
 * Search name for {@link attributes.KOA_TYPE}. `koa.type`
 */
export const SEARCH_KOA__TYPE = 'koa.type';

/**
 * Search name for {@link attributes.LANGCHAIN_CHAIN_NAME}. `langchain.chain.name`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__PIPELINE__NAME} (`gen_ai.pipeline.name`) instead
 */
export const SEARCH_LANGCHAIN__CHAIN__NAME = 'langchain.chain.name';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_LCP_VALUE}. `lcp`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__LCP__VALUE} (`browser.web_vital.lcp.value`) instead
 */
export const SEARCH_LCP = 'lcp';

/**
 * Search name for {@link attributes.LCP_ELEMENT}. `lcp.element`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__LCP__ELEMENT} (`browser.web_vital.lcp.element`) instead
 */
export const SEARCH_LCP__ELEMENT = 'lcp.element';

/**
 * Search name for {@link attributes.LCP_ID}. `lcp.id`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__LCP__ID} (`browser.web_vital.lcp.id`) instead
 */
export const SEARCH_LCP__ID = 'lcp.id';

/**
 * Search name for {@link attributes.LCP_LOADTIME}. `lcp.loadTime`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__LCP__LOAD_TIME} (`browser.web_vital.lcp.load_time`) instead
 */
export const SEARCH_LCP__LOADTIME = 'lcp.loadTime';

/**
 * Search name for {@link attributes.LCP_RENDERTIME}. `lcp.renderTime`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__LCP__RENDER_TIME} (`browser.web_vital.lcp.render_time`) instead
 */
export const SEARCH_LCP__RENDERTIME = 'lcp.renderTime';

/**
 * Search name for {@link attributes.LCP_SIZE}. `lcp.size`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__LCP__SIZE} (`browser.web_vital.lcp.size`) instead
 */
export const SEARCH_LCP__SIZE = 'lcp.size';

/**
 * Search name for {@link attributes.LCP_URL}. `lcp.url`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__LCP__URL} (`browser.web_vital.lcp.url`) instead
 */
export const SEARCH_LCP__URL = 'lcp.url';

/**
 * Search name for {@link attributes.SENTRY_LINK_TYPE}. `link.type`
 */
export const SEARCH_LINK__TYPE = 'link.type';

/**
 * Search name for {@link attributes.LITESTAR_MIDDLEWARE_NAME}. `litestar.middleware_name`
 *
 * @deprecated Use {@link SEARCH_MIDDLEWARE__NAME} (`middleware.name`) instead
 */
export const SEARCH_LITESTAR__MIDDLEWARE_NAME = 'litestar.middleware_name';

/**
 * Search name for {@link attributes.SENTRY_SEVERITY_NUMBER}. `log.severity_number`
 *
 * @deprecated Use {@link SEARCH_SEVERITY_NUMBER} (`severity_number`) instead
 */
export const SEARCH_LOG__SEVERITY_NUMBER = 'log.severity_number';

/**
 * Search name for {@link attributes.SENTRY_SEVERITY_TEXT}. `log.severity_text`
 *
 * @deprecated Use {@link SEARCH_SEVERITY} (`severity`) instead
 */
export const SEARCH_LOG__SEVERITY_TEXT = 'log.severity_text';

/**
 * Search name for {@link attributes.LOGGER_NAME}. `logger.name`
 */
export const SEARCH_LOGGER__NAME = 'logger.name';

/**
 * Search name for {@link attributes.MCP_AUTH_CLIENT_NAME}. `mcp.auth.client.name`
 */
export const SEARCH_MCP__AUTH__CLIENT__NAME = 'mcp.auth.client.name';

/**
 * Search name for {@link attributes.MCP_CANCELLED_REASON}. `mcp.cancelled.reason`
 */
export const SEARCH_MCP__CANCELLED__REASON = 'mcp.cancelled.reason';

/**
 * Search name for {@link attributes.MCP_CANCELLED_REQUEST_ID}. `mcp.cancelled.request_id`
 */
export const SEARCH_MCP__CANCELLED__REQUEST_ID = 'mcp.cancelled.request_id';

/**
 * Search name for {@link attributes.MCP_CLIENT_NAME}. `mcp.client.name`
 */
export const SEARCH_MCP__CLIENT__NAME = 'mcp.client.name';

/**
 * Search name for {@link attributes.MCP_CLIENT_TITLE}. `mcp.client.title`
 */
export const SEARCH_MCP__CLIENT__TITLE = 'mcp.client.title';

/**
 * Search name for {@link attributes.MCP_CLIENT_VERSION}. `mcp.client.version`
 */
export const SEARCH_MCP__CLIENT__VERSION = 'mcp.client.version';

/**
 * Search name for {@link attributes.MCP_LIFECYCLE_PHASE}. `mcp.lifecycle.phase`
 */
export const SEARCH_MCP__LIFECYCLE__PHASE = 'mcp.lifecycle.phase';

/**
 * Search name for {@link attributes.MCP_LOGGING_DATA_TYPE}. `mcp.logging.data_type`
 */
export const SEARCH_MCP__LOGGING__DATA_TYPE = 'mcp.logging.data_type';

/**
 * Search name for {@link attributes.MCP_LOGGING_LEVEL}. `mcp.logging.level`
 */
export const SEARCH_MCP__LOGGING__LEVEL = 'mcp.logging.level';

/**
 * Search name for {@link attributes.MCP_LOGGING_LOGGER}. `mcp.logging.logger`
 */
export const SEARCH_MCP__LOGGING__LOGGER = 'mcp.logging.logger';

/**
 * Search name for {@link attributes.MCP_LOGGING_MESSAGE}. `mcp.logging.message`
 */
export const SEARCH_MCP__LOGGING__MESSAGE = 'mcp.logging.message';

/**
 * Search name for {@link attributes.MCP_METHOD_NAME}. `mcp.method.name`
 */
export const SEARCH_MCP__METHOD__NAME = 'mcp.method.name';

/**
 * Search name for {@link attributes.MCP_PROGRESS_CURRENT}. `mcp.progress.current`
 */
export const SEARCH_MCP__PROGRESS__CURRENT = 'mcp.progress.current';

/**
 * Search name for {@link attributes.MCP_PROGRESS_MESSAGE}. `mcp.progress.message`
 */
export const SEARCH_MCP__PROGRESS__MESSAGE = 'mcp.progress.message';

/**
 * Search name for {@link attributes.MCP_PROGRESS_PERCENTAGE}. `mcp.progress.percentage`
 */
export const SEARCH_MCP__PROGRESS__PERCENTAGE = 'mcp.progress.percentage';

/**
 * Search name for {@link attributes.MCP_PROGRESS_TOKEN}. `mcp.progress.token`
 */
export const SEARCH_MCP__PROGRESS__TOKEN = 'mcp.progress.token';

/**
 * Search name for {@link attributes.MCP_PROGRESS_TOTAL}. `mcp.progress.total`
 */
export const SEARCH_MCP__PROGRESS__TOTAL = 'mcp.progress.total';

/**
 * Search name for {@link attributes.MCP_PROMPT_NAME}. `mcp.prompt.name`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__PROMPT__NAME} (`gen_ai.prompt.name`) instead
 */
export const SEARCH_MCP__PROMPT__NAME = 'mcp.prompt.name';

/**
 * Search name for {@link attributes.MCP_PROMPT_RESULT_KEY_CONTENT}. `mcp.prompt.result.<key>.content`
 */
export const SEARCH_MCP__PROMPT__RESULT__KEY__CONTENT = 'mcp.prompt.result.<key>.content';

/**
 * Search name for {@link attributes.MCP_PROMPT_RESULT_KEY_ROLE}. `mcp.prompt.result.<key>.role`
 */
export const SEARCH_MCP__PROMPT__RESULT__KEY__ROLE = 'mcp.prompt.result.<key>.role';

/**
 * Search name for {@link attributes.MCP_PROMPT_RESULT_DESCRIPTION}. `mcp.prompt.result.description`
 */
export const SEARCH_MCP__PROMPT__RESULT__DESCRIPTION = 'mcp.prompt.result.description';

/**
 * Search name for {@link attributes.MCP_PROMPT_RESULT_MESSAGE_CONTENT}. `mcp.prompt.result.message_content`
 */
export const SEARCH_MCP__PROMPT__RESULT__MESSAGE_CONTENT = 'mcp.prompt.result.message_content';

/**
 * Search name for {@link attributes.MCP_PROMPT_RESULT_MESSAGE_COUNT}. `mcp.prompt.result.message_count`
 */
export const SEARCH_MCP__PROMPT__RESULT__MESSAGE_COUNT = 'mcp.prompt.result.message_count';

/**
 * Search name for {@link attributes.MCP_PROMPT_RESULT_MESSAGE_ROLE}. `mcp.prompt.result.message_role`
 */
export const SEARCH_MCP__PROMPT__RESULT__MESSAGE_ROLE = 'mcp.prompt.result.message_role';

/**
 * Search name for {@link attributes.MCP_PROTOCOL_READY}. `mcp.protocol.ready`
 */
export const SEARCH_MCP__PROTOCOL__READY = 'mcp.protocol.ready';

/**
 * Search name for {@link attributes.MCP_PROTOCOL_VERSION}. `mcp.protocol.version`
 */
export const SEARCH_MCP__PROTOCOL__VERSION = 'mcp.protocol.version';

/**
 * Search name for {@link attributes.MCP_REQUEST_ARGUMENT_KEY}. `mcp.request.argument.<key>`
 */
export const SEARCH_MCP__REQUEST__ARGUMENT__KEY = 'mcp.request.argument.<key>';

/**
 * Search name for {@link attributes.MCP_REQUEST_ARGUMENT_NAME}. `mcp.request.argument.name`
 */
export const SEARCH_MCP__REQUEST__ARGUMENT__NAME = 'mcp.request.argument.name';

/**
 * Search name for {@link attributes.MCP_REQUEST_ARGUMENT_URI}. `mcp.request.argument.uri`
 */
export const SEARCH_MCP__REQUEST__ARGUMENT__URI = 'mcp.request.argument.uri';

/**
 * Search name for {@link attributes.MCP_REQUEST_ID}. `mcp.request.id`
 *
 * @deprecated Use {@link SEARCH_JSONRPC__REQUEST__ID} (`jsonrpc.request.id`) instead
 */
export const SEARCH_MCP__REQUEST__ID = 'mcp.request.id';

/**
 * Search name for {@link attributes.MCP_RESOURCE_PROTOCOL}. `mcp.resource.protocol`
 */
export const SEARCH_MCP__RESOURCE__PROTOCOL = 'mcp.resource.protocol';

/**
 * Search name for {@link attributes.MCP_RESOURCE_URI}. `mcp.resource.uri`
 */
export const SEARCH_MCP__RESOURCE__URI = 'mcp.resource.uri';

/**
 * Search name for {@link attributes.MCP_SERVER_NAME}. `mcp.server.name`
 */
export const SEARCH_MCP__SERVER__NAME = 'mcp.server.name';

/**
 * Search name for {@link attributes.MCP_SERVER_TITLE}. `mcp.server.title`
 */
export const SEARCH_MCP__SERVER__TITLE = 'mcp.server.title';

/**
 * Search name for {@link attributes.MCP_SERVER_VERSION}. `mcp.server.version`
 */
export const SEARCH_MCP__SERVER__VERSION = 'mcp.server.version';

/**
 * Search name for {@link attributes.MCP_SESSION_ID}. `mcp.session.id`
 */
export const SEARCH_MCP__SESSION__ID = 'mcp.session.id';

/**
 * Search name for {@link attributes.MCP_TOOL_NAME}. `mcp.tool.name`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__NAME} (`gen_ai.tool.name`) instead
 */
export const SEARCH_MCP__TOOL__NAME = 'mcp.tool.name';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_KEY_CONTENT}. `mcp.tool.result.<key>.content`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__KEY__CONTENT = 'mcp.tool.result.<key>.content';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_KEY_CONTENT_TYPE}. `mcp.tool.result.<key>.content_type`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__KEY__CONTENT_TYPE = 'mcp.tool.result.<key>.content_type';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_KEY_DATA_SIZE}. `mcp.tool.result.<key>.data_size`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__KEY__DATA_SIZE = 'mcp.tool.result.<key>.data_size';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_KEY_MIME_TYPE}. `mcp.tool.result.<key>.mime_type`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__KEY__MIME_TYPE = 'mcp.tool.result.<key>.mime_type';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_KEY_NAME}. `mcp.tool.result.<key>.name`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__KEY__NAME = 'mcp.tool.result.<key>.name';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_KEY_RESOURCE_MIME_TYPE}. `mcp.tool.result.<key>.resource_mime_type`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__KEY__RESOURCE_MIME_TYPE = 'mcp.tool.result.<key>.resource_mime_type';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_KEY_RESOURCE_URI}. `mcp.tool.result.<key>.resource_uri`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__KEY__RESOURCE_URI = 'mcp.tool.result.<key>.resource_uri';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_KEY_URI}. `mcp.tool.result.<key>.uri`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__KEY__URI = 'mcp.tool.result.<key>.uri';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_CONTENT}. `mcp.tool.result.content`
 *
 * @deprecated Use {@link SEARCH_GEN_AI__TOOL__CALL__RESULT} (`gen_ai.tool.call.result`) instead
 */
export const SEARCH_MCP__TOOL__RESULT__CONTENT = 'mcp.tool.result.content';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_CONTENT_COUNT}. `mcp.tool.result.content_count`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__CONTENT_COUNT = 'mcp.tool.result.content_count';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_CONTENT_TYPE}. `mcp.tool.result.content_type`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__CONTENT_TYPE = 'mcp.tool.result.content_type';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_DATA_SIZE}. `mcp.tool.result.data_size`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__DATA_SIZE = 'mcp.tool.result.data_size';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_IS_ERROR}. `mcp.tool.result.is_error`
 *
 * @deprecated Use {@link SEARCH_ERROR__TYPE} (`error.type`) instead
 */
export const SEARCH_MCP__TOOL__RESULT__IS_ERROR = 'mcp.tool.result.is_error';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_MIME_TYPE}. `mcp.tool.result.mime_type`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__MIME_TYPE = 'mcp.tool.result.mime_type';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_NAME}. `mcp.tool.result.name`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__NAME = 'mcp.tool.result.name';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_RESOURCE_MIME_TYPE}. `mcp.tool.result.resource_mime_type`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__RESOURCE_MIME_TYPE = 'mcp.tool.result.resource_mime_type';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_RESOURCE_URI}. `mcp.tool.result.resource_uri`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__RESOURCE_URI = 'mcp.tool.result.resource_uri';

/**
 * Search name for {@link attributes.MCP_TOOL_RESULT_URI}. `mcp.tool.result.uri`
 *
 * @deprecated
 */
export const SEARCH_MCP__TOOL__RESULT__URI = 'mcp.tool.result.uri';

/**
 * Search name for {@link attributes.MCP_TRANSPORT}. `mcp.transport`
 */
export const SEARCH_MCP__TRANSPORT = 'mcp.transport';

/**
 * Search name for {@link attributes.MDC_KEY}. `mdc.<key>`
 */
export const SEARCH_MDC__KEY = 'mdc.<key>';

/**
 * Search name for {@link attributes.MESSAGING_BATCH_MESSAGE_COUNT}. `messaging.batch.message_count`
 */
export const SEARCH_MESSAGING__BATCH__MESSAGE_COUNT = 'messaging.batch.message_count';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_FLOW_NAME}. `messaging.bullmq.flow.name`
 */
export const SEARCH_MESSAGING__BULLMQ__FLOW__NAME = 'messaging.bullmq.flow.name';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_ATTEMPT_FINISHED_TIMESTAMP}. `messaging.bullmq.job.attempt_finished_timestamp`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__ATTEMPT_FINISHED_TIMESTAMP =
  'messaging.bullmq.job.attempt_finished_timestamp';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_BULK_NAMES}. `messaging.bullmq.job.bulk.names`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__BULK__NAMES = 'messaging.bullmq.job.bulk.names';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_DEDUPLICATION_KEY}. `messaging.bullmq.job.deduplication.key`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__DEDUPLICATION__KEY = 'messaging.bullmq.job.deduplication.key';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_IDS}. `messaging.bullmq.job.ids`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__IDS = 'messaging.bullmq.job.ids';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_KEY}. `messaging.bullmq.job.key`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__KEY = 'messaging.bullmq.job.key';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_NAME}. `messaging.bullmq.job.name`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__NAME = 'messaging.bullmq.job.name';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_PROCESSED_TIMESTAMP}. `messaging.bullmq.job.processed_timestamp`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__PROCESSED_TIMESTAMP = 'messaging.bullmq.job.processed_timestamp';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_SCHEDULER_ID}. `messaging.bullmq.job.scheduler.id`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__SCHEDULER__ID = 'messaging.bullmq.job.scheduler.id';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_STATE}. `messaging.bullmq.job.state`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__STATE = 'messaging.bullmq.job.state';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_JOB_TYPE}. `messaging.bullmq.job.type`
 */
export const SEARCH_MESSAGING__BULLMQ__JOB__TYPE = 'messaging.bullmq.job.type';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_QUEUE_CLEAN_COUNT}. `messaging.bullmq.queue.clean.count`
 */
export const SEARCH_MESSAGING__BULLMQ__QUEUE__CLEAN__COUNT = 'messaging.bullmq.queue.clean.count';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_QUEUE_CLEAN_LIMIT}. `messaging.bullmq.queue.clean.limit`
 */
export const SEARCH_MESSAGING__BULLMQ__QUEUE__CLEAN__LIMIT = 'messaging.bullmq.queue.clean.limit';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_QUEUE_DRAIN_DELAY}. `messaging.bullmq.queue.drain.delay`
 */
export const SEARCH_MESSAGING__BULLMQ__QUEUE__DRAIN__DELAY = 'messaging.bullmq.queue.drain.delay';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_QUEUE_EVENT_MAX_LENGTH}. `messaging.bullmq.queue.event.max_length`
 */
export const SEARCH_MESSAGING__BULLMQ__QUEUE__EVENT__MAX_LENGTH = 'messaging.bullmq.queue.event.max_length';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_QUEUE_GRACE}. `messaging.bullmq.queue.grace`
 */
export const SEARCH_MESSAGING__BULLMQ__QUEUE__GRACE = 'messaging.bullmq.queue.grace';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_QUEUE_JOBS_STATE}. `messaging.bullmq.queue.jobs.state`
 */
export const SEARCH_MESSAGING__BULLMQ__QUEUE__JOBS__STATE = 'messaging.bullmq.queue.jobs.state';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_QUEUE_RATE_LIMIT}. `messaging.bullmq.queue.rate_limit`
 */
export const SEARCH_MESSAGING__BULLMQ__QUEUE__RATE_LIMIT = 'messaging.bullmq.queue.rate_limit';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_WORKER_DO_NOT_WAIT_ACTIVE}. `messaging.bullmq.worker.do_not_wait_active`
 */
export const SEARCH_MESSAGING__BULLMQ__WORKER__DO_NOT_WAIT_ACTIVE = 'messaging.bullmq.worker.do_not_wait_active';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_WORKER_FORCE_CLOSE}. `messaging.bullmq.worker.force_close`
 */
export const SEARCH_MESSAGING__BULLMQ__WORKER__FORCE_CLOSE = 'messaging.bullmq.worker.force_close';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_WORKER_JOBS_TO_EXTEND_LOCKS}. `messaging.bullmq.worker.jobs_to_extend_locks`
 */
export const SEARCH_MESSAGING__BULLMQ__WORKER__JOBS_TO_EXTEND_LOCKS = 'messaging.bullmq.worker.jobs_to_extend_locks';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_WORKER_NAME}. `messaging.bullmq.worker.name`
 */
export const SEARCH_MESSAGING__BULLMQ__WORKER__NAME = 'messaging.bullmq.worker.name';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_WORKER_RATE_LIMIT}. `messaging.bullmq.worker.rate_limit`
 */
export const SEARCH_MESSAGING__BULLMQ__WORKER__RATE_LIMIT = 'messaging.bullmq.worker.rate_limit';

/**
 * Search name for {@link attributes.MESSAGING_BULLMQ_WORKER_STALLED_JOBS}. `messaging.bullmq.worker.stalled_jobs`
 */
export const SEARCH_MESSAGING__BULLMQ__WORKER__STALLED_JOBS = 'messaging.bullmq.worker.stalled_jobs';

/**
 * Search name for {@link attributes.MESSAGING_CLIENT_ID}. `messaging.client.id`
 */
export const SEARCH_MESSAGING__CLIENT__ID = 'messaging.client.id';

/**
 * Search name for {@link attributes.MESSAGING_CONVERSATION_ID}. `messaging.conversation_id`
 *
 * @deprecated Use {@link SEARCH_MESSAGING__MESSAGE__CONVERSATION_ID} (`messaging.message.conversation_id`) instead
 */
export const SEARCH_MESSAGING__CONVERSATION_ID = 'messaging.conversation_id';

/**
 * Search name for {@link attributes.MESSAGING_DESTINATION}. `messaging.destination`
 *
 * @deprecated Use {@link SEARCH_MESSAGING__DESTINATION__NAME} (`messaging.destination.name`) instead
 */
export const SEARCH_MESSAGING__DESTINATION = 'messaging.destination';

/**
 * Search name for {@link attributes.MESSAGING_DESTINATION_CONNECTION}. `messaging.destination.connection`
 */
export const SEARCH_MESSAGING__DESTINATION__CONNECTION = 'messaging.destination.connection';

/**
 * Search name for {@link attributes.MESSAGING_DESTINATION_NAME}. `messaging.destination.name`
 */
export const SEARCH_MESSAGING__DESTINATION__NAME = 'messaging.destination.name';

/**
 * Search name for {@link attributes.MESSAGING_DESTINATION_PARTITION_ID}. `messaging.destination.partition.id`
 */
export const SEARCH_MESSAGING__DESTINATION__PARTITION__ID = 'messaging.destination.partition.id';

/**
 * Search name for {@link attributes.MESSAGING_DESTINATION_KIND}. `messaging.destination_kind`
 *
 * @deprecated
 */
export const SEARCH_MESSAGING__DESTINATION_KIND = 'messaging.destination_kind';

/**
 * Search name for {@link attributes.MESSAGING_KAFKA_MESSAGE_KEY}. `messaging.kafka.message.key`
 */
export const SEARCH_MESSAGING__KAFKA__MESSAGE__KEY = 'messaging.kafka.message.key';

/**
 * Search name for {@link attributes.MESSAGING_KAFKA_MESSAGE_TOMBSTONE}. `messaging.kafka.message.tombstone`
 */
export const SEARCH_MESSAGING__KAFKA__MESSAGE__TOMBSTONE = 'messaging.kafka.message.tombstone';

/**
 * Search name for {@link attributes.MESSAGING_KAFKA_OFFSET}. `messaging.kafka.offset`
 */
export const SEARCH_MESSAGING__KAFKA__OFFSET = 'messaging.kafka.offset';

/**
 * Search name for {@link attributes.MESSAGING_MESSAGE_BODY_SIZE}. `messaging.message.body.size`
 */
export const SEARCH_MESSAGING__MESSAGE__BODY__SIZE = 'messaging.message.body.size';

/**
 * Search name for {@link attributes.MESSAGING_MESSAGE_CONVERSATION_ID}. `messaging.message.conversation_id`
 */
export const SEARCH_MESSAGING__MESSAGE__CONVERSATION_ID = 'messaging.message.conversation_id';

/**
 * Search name for {@link attributes.MESSAGING_MESSAGE_ENVELOPE_SIZE}. `messaging.message.envelope.size`
 */
export const SEARCH_MESSAGING__MESSAGE__ENVELOPE__SIZE = 'messaging.message.envelope.size';

/**
 * Search name for {@link attributes.MESSAGING_MESSAGE_ID}. `messaging.message.id`
 */
export const SEARCH_MESSAGING__MESSAGE__ID = 'messaging.message.id';

/**
 * Search name for {@link attributes.MESSAGING_MESSAGE_RECEIVE_LATENCY}. `messaging.message.receive.latency`
 */
export const SEARCH_MESSAGING__MESSAGE__RECEIVE__LATENCY = 'messaging.message.receive.latency';

/**
 * Search name for {@link attributes.MESSAGING_MESSAGE_RETRY_COUNT}. `messaging.message.retry.count`
 */
export const SEARCH_MESSAGING__MESSAGE__RETRY__COUNT = 'messaging.message.retry.count';

/**
 * Search name for {@link attributes.MESSAGING_MESSAGE_SYSTEM}. `messaging.message.system`
 *
 * @deprecated Use {@link SEARCH_MESSAGING__SYSTEM} (`messaging.system`) instead
 */
export const SEARCH_MESSAGING__MESSAGE__SYSTEM = 'messaging.message.system';

/**
 * Search name for {@link attributes._MESSAGING_MESSAGE_ID}. `messaging.message_id`
 *
 * @deprecated Use {@link SEARCH_MESSAGING__MESSAGE__ID} (`messaging.message.id`) instead
 */
export const SEARCH_MESSAGING__MESSAGE_ID = 'messaging.message_id';

/**
 * Search name for {@link attributes.MESSAGING_OPERATION}. `messaging.operation`
 *
 * @deprecated Use {@link SEARCH_MESSAGING__OPERATION__NAME} (`messaging.operation.name`) instead
 */
export const SEARCH_MESSAGING__OPERATION = 'messaging.operation';

/**
 * Search name for {@link attributes.MESSAGING_OPERATION_NAME}. `messaging.operation.name`
 */
export const SEARCH_MESSAGING__OPERATION__NAME = 'messaging.operation.name';

/**
 * Search name for {@link attributes.MESSAGING_OPERATION_TYPE}. `messaging.operation.type`
 */
export const SEARCH_MESSAGING__OPERATION__TYPE = 'messaging.operation.type';

/**
 * Search name for {@link attributes.MESSAGING_PROTOCOL}. `messaging.protocol`
 *
 * @deprecated Use {@link SEARCH_NETWORK__PROTOCOL__NAME} (`network.protocol.name`) instead
 */
export const SEARCH_MESSAGING__PROTOCOL = 'messaging.protocol';

/**
 * Search name for {@link attributes.MESSAGING_PROTOCOL_VERSION}. `messaging.protocol_version`
 *
 * @deprecated Use {@link SEARCH_NETWORK__PROTOCOL__VERSION} (`network.protocol.version`) instead
 */
export const SEARCH_MESSAGING__PROTOCOL_VERSION = 'messaging.protocol_version';

/**
 * Search name for {@link attributes.MESSAGING_RABBITMQ_DESTINATION_ROUTING_KEY}. `messaging.rabbitmq.destination.routing_key`
 */
export const SEARCH_MESSAGING__RABBITMQ__DESTINATION__ROUTING_KEY = 'messaging.rabbitmq.destination.routing_key';

/**
 * Search name for {@link attributes.MESSAGING_RABBITMQ_ROUTING_KEY}. `messaging.rabbitmq.routing_key`
 *
 * @deprecated Use {@link SEARCH_MESSAGING__RABBITMQ__DESTINATION__ROUTING_KEY} (`messaging.rabbitmq.destination.routing_key`) instead
 */
export const SEARCH_MESSAGING__RABBITMQ__ROUTING_KEY = 'messaging.rabbitmq.routing_key';

/**
 * Search name for {@link attributes.MESSAGING_SYSTEM}. `messaging.system`
 */
export const SEARCH_MESSAGING__SYSTEM = 'messaging.system';

/**
 * Search name for {@link attributes.MESSAGING_URL}. `messaging.url`
 *
 * @deprecated Use {@link SEARCH_URL__FULL} (`url.full`) instead
 */
export const SEARCH_MESSAGING__URL = 'messaging.url';

/**
 * Search name for {@link attributes.METHOD}. `method`
 *
 * @deprecated Use {@link SEARCH_HTTP__REQUEST__METHOD} (`http.request.method`) instead
 */
export const SEARCH_METHOD = 'method';

/**
 * Search name for {@link attributes.MIDDLEWARE_NAME}. `middleware.name`
 */
export const SEARCH_MIDDLEWARE__NAME = 'middleware.name';

/**
 * Search name for {@link attributes.FRAMES_DELAY}. `mobile.frames_delay`
 */
export const SEARCH_MOBILE__FRAMES_DELAY = 'mobile.frames_delay';

/**
 * Search name for {@link attributes.FRAMES_FROZEN}. `mobile.frozen_frames`
 */
export const SEARCH_MOBILE__FROZEN_FRAMES = 'mobile.frozen_frames';

/**
 * Search name for {@link attributes.FRAMES_SLOW}. `mobile.slow_frames`
 */
export const SEARCH_MOBILE__SLOW_FRAMES = 'mobile.slow_frames';

/**
 * Search name for {@link attributes.FRAMES_TOTAL}. `mobile.total_frames`
 */
export const SEARCH_MOBILE__TOTAL_FRAMES = 'mobile.total_frames';

/**
 * Search name for {@link attributes.NAVIGATION_ORIGIN}. `navigation.origin`
 *
 * @deprecated Use {@link SEARCH_ROUTER__NAVIGATION__ORIGIN} (`router.navigation.origin`) instead
 */
export const SEARCH_NAVIGATION__ORIGIN = 'navigation.origin';

/**
 * Search name for {@link attributes.NAVIGATION_ROUTE_ID}. `navigation.route.id`
 *
 * @deprecated Use {@link SEARCH_ROUTER__NAVIGATION__ROUTE__ID} (`router.navigation.route.id`) instead
 */
export const SEARCH_NAVIGATION__ROUTE__ID = 'navigation.route.id';

/**
 * Search name for {@link attributes.NAVIGATION_TYPE}. `navigation.type`
 *
 * @deprecated Use {@link SEARCH_ROUTER__NAVIGATION__TYPE} (`router.navigation.type`) instead
 */
export const SEARCH_NAVIGATION__TYPE = 'navigation.type';

/**
 * Search name for {@link attributes.NEL_ELAPSED_TIME}. `nel.elapsed_time`
 *
 * @deprecated Use {@link SEARCH_HTTP__REQUEST__DURATION} (`http.request.duration`) instead
 */
export const SEARCH_NEL__ELAPSED_TIME = 'nel.elapsed_time';

/**
 * Search name for {@link attributes.NEL_PHASE}. `nel.phase`
 *
 * @deprecated Use {@link SEARCH_BROWSER__REPORT__NEL__PHASE} (`browser.report.nel.phase`) instead
 */
export const SEARCH_NEL__PHASE = 'nel.phase';

/**
 * Search name for {@link attributes.NEL_REFERRER}. `nel.referrer`
 *
 * @deprecated
 */
export const SEARCH_NEL__REFERRER = 'nel.referrer';

/**
 * Search name for {@link attributes.NEL_SAMPLING_FRACTION}. `nel.sampling_fraction`
 *
 * @deprecated Use {@link SEARCH_BROWSER__REPORT__NEL__SAMPLING_FRACTION} (`browser.report.nel.sampling_fraction`) instead
 */
export const SEARCH_NEL__SAMPLING_FRACTION = 'nel.sampling_fraction';

/**
 * Search name for {@link attributes.NEL_SAMPLING_FUNCTION}. `nel.sampling_function`
 *
 * @deprecated Use {@link SEARCH_BROWSER__REPORT__NEL__SAMPLING_FRACTION} (`browser.report.nel.sampling_fraction`) instead
 */
export const SEARCH_NEL__SAMPLING_FUNCTION = 'nel.sampling_function';

/**
 * Search name for {@link attributes.NEL_TYPE}. `nel.type`
 *
 * @deprecated Use {@link SEARCH_BROWSER__REPORT__SUBTYPE} (`browser.report.subtype`) instead
 */
export const SEARCH_NEL__TYPE = 'nel.type';

/**
 * Search name for {@link attributes.NET_HOST_IP}. `net.host.ip`
 *
 * @deprecated Use {@link SEARCH_NETWORK__LOCAL__ADDRESS} (`network.local.address`) instead
 */
export const SEARCH_NET__HOST__IP = 'net.host.ip';

/**
 * Search name for {@link attributes.NET_HOST_NAME}. `net.host.name`
 *
 * @deprecated Use {@link SEARCH_SERVER__ADDRESS} (`server.address`) instead
 */
export const SEARCH_NET__HOST__NAME = 'net.host.name';

/**
 * Search name for {@link attributes.NET_HOST_PORT}. `net.host.port`
 *
 * @deprecated Use {@link SEARCH_SERVER__PORT} (`server.port`) instead
 */
export const SEARCH_NET__HOST__PORT = 'net.host.port';

/**
 * Search name for {@link attributes.NET_PEER_IP}. `net.peer.ip`
 *
 * @deprecated Use {@link SEARCH_NETWORK__PEER__ADDRESS} (`network.peer.address`) instead
 */
export const SEARCH_NET__PEER__IP = 'net.peer.ip';

/**
 * Search name for {@link attributes.NET_PEER_NAME}. `net.peer.name`
 *
 * @deprecated Use {@link SEARCH_SERVER__ADDRESS} (`server.address`) instead
 */
export const SEARCH_NET__PEER__NAME = 'net.peer.name';

/**
 * Search name for {@link attributes.NET_PEER_PORT}. `net.peer.port`
 *
 * @deprecated Use {@link SEARCH_SERVER__PORT} (`server.port`) instead
 */
export const SEARCH_NET__PEER__PORT = 'net.peer.port';

/**
 * Search name for {@link attributes.NET_PROTOCOL_NAME}. `net.protocol.name`
 *
 * @deprecated Use {@link SEARCH_NETWORK__PROTOCOL__NAME} (`network.protocol.name`) instead
 */
export const SEARCH_NET__PROTOCOL__NAME = 'net.protocol.name';

/**
 * Search name for {@link attributes.NET_PROTOCOL_VERSION}. `net.protocol.version`
 *
 * @deprecated Use {@link SEARCH_NETWORK__PROTOCOL__VERSION} (`network.protocol.version`) instead
 */
export const SEARCH_NET__PROTOCOL__VERSION = 'net.protocol.version';

/**
 * Search name for {@link attributes.NET_SOCK_FAMILY}. `net.sock.family`
 *
 * @deprecated Use {@link SEARCH_NETWORK__TRANSPORT} (`network.transport`) instead
 */
export const SEARCH_NET__SOCK__FAMILY = 'net.sock.family';

/**
 * Search name for {@link attributes.NET_SOCK_HOST_ADDR}. `net.sock.host.addr`
 *
 * @deprecated Use {@link SEARCH_NETWORK__LOCAL__ADDRESS} (`network.local.address`) instead
 */
export const SEARCH_NET__SOCK__HOST__ADDR = 'net.sock.host.addr';

/**
 * Search name for {@link attributes.NET_SOCK_HOST_PORT}. `net.sock.host.port`
 *
 * @deprecated Use {@link SEARCH_NETWORK__LOCAL__PORT} (`network.local.port`) instead
 */
export const SEARCH_NET__SOCK__HOST__PORT = 'net.sock.host.port';

/**
 * Search name for {@link attributes.NET_SOCK_PEER_ADDR}. `net.sock.peer.addr`
 *
 * @deprecated Use {@link SEARCH_NETWORK__PEER__ADDRESS} (`network.peer.address`) instead
 */
export const SEARCH_NET__SOCK__PEER__ADDR = 'net.sock.peer.addr';

/**
 * Search name for {@link attributes.NET_SOCK_PEER_NAME}. `net.sock.peer.name`
 *
 * @deprecated
 */
export const SEARCH_NET__SOCK__PEER__NAME = 'net.sock.peer.name';

/**
 * Search name for {@link attributes.NET_SOCK_PEER_PORT}. `net.sock.peer.port`
 *
 * @deprecated Use {@link SEARCH_NETWORK__PEER__PORT} (`network.peer.port`) instead
 */
export const SEARCH_NET__SOCK__PEER__PORT = 'net.sock.peer.port';

/**
 * Search name for {@link attributes.NET_TRANSPORT}. `net.transport`
 *
 * @deprecated Use {@link SEARCH_NETWORK__TRANSPORT} (`network.transport`) instead
 */
export const SEARCH_NET__TRANSPORT = 'net.transport';

/**
 * Search name for {@link attributes.NETWORK_CONNECTION_EFFECTIVE_TYPE}. `network.connection.effective_type`
 */
export const SEARCH_NETWORK__CONNECTION__EFFECTIVE_TYPE = 'network.connection.effective_type';

/**
 * Search name for {@link attributes.NETWORK_CONNECTION_RTT}. `network.connection.rtt`
 */
export const SEARCH_NETWORK__CONNECTION__RTT = 'network.connection.rtt';

/**
 * Search name for {@link attributes.NETWORK_CONNECTION_TYPE}. `network.connection.type`
 */
export const SEARCH_NETWORK__CONNECTION__TYPE = 'network.connection.type';

/**
 * Search name for {@link attributes.NETWORK_LOCAL_ADDRESS}. `network.local.address`
 */
export const SEARCH_NETWORK__LOCAL__ADDRESS = 'network.local.address';

/**
 * Search name for {@link attributes.NETWORK_LOCAL_PORT}. `network.local.port`
 */
export const SEARCH_NETWORK__LOCAL__PORT = 'network.local.port';

/**
 * Search name for {@link attributes.NETWORK_PEER_ADDRESS}. `network.peer.address`
 */
export const SEARCH_NETWORK__PEER__ADDRESS = 'network.peer.address';

/**
 * Search name for {@link attributes.NETWORK_PEER_PORT}. `network.peer.port`
 */
export const SEARCH_NETWORK__PEER__PORT = 'network.peer.port';

/**
 * Search name for {@link attributes.NETWORK_PROTOCOL_NAME}. `network.protocol.name`
 */
export const SEARCH_NETWORK__PROTOCOL__NAME = 'network.protocol.name';

/**
 * Search name for {@link attributes.NETWORK_PROTOCOL_VERSION}. `network.protocol.version`
 */
export const SEARCH_NETWORK__PROTOCOL__VERSION = 'network.protocol.version';

/**
 * Search name for {@link attributes.NETWORK_TRANSPORT}. `network.transport`
 */
export const SEARCH_NETWORK__TRANSPORT = 'network.transport';

/**
 * Search name for {@link attributes.NETWORK_TYPE}. `network.type`
 */
export const SEARCH_NETWORK__TYPE = 'network.type';

/**
 * Search name for {@link attributes.SENTRY_ORIGIN}. `origin`
 */
export const SEARCH_ORIGIN = 'origin';

/**
 * Search name for {@link attributes.OS_BUILD}. `os.build`
 *
 * @deprecated Use {@link SEARCH_OS__BUILD_ID} (`os.build_id`) instead
 */
export const SEARCH_OS__BUILD = 'os.build';

/**
 * Search name for {@link attributes.OS_BUILD_ID}. `os.build_id`
 */
export const SEARCH_OS__BUILD_ID = 'os.build_id';

/**
 * Search name for {@link attributes.OS_DESCRIPTION}. `os.description`
 */
export const SEARCH_OS__DESCRIPTION = 'os.description';

/**
 * Search name for {@link attributes.OS_KERNEL_VERSION}. `os.kernel_version`
 */
export const SEARCH_OS__KERNEL_VERSION = 'os.kernel_version';

/**
 * Search name for {@link attributes.OS_NAME}. `os.name`
 */
export const SEARCH_OS__NAME = 'os.name';

/**
 * Search name for {@link attributes.OS_RAW_DESCRIPTION}. `os.raw_description`
 */
export const SEARCH_OS__RAW_DESCRIPTION = 'os.raw_description';

/**
 * Search name for {@link attributes.OS_ROOTED}. `os.rooted`
 */
export const SEARCH_OS__ROOTED = 'os.rooted';

/**
 * Search name for {@link attributes.OS_THEME}. `os.theme`
 */
export const SEARCH_OS__THEME = 'os.theme';

/**
 * Search name for {@link attributes.OS_TYPE}. `os.type`
 */
export const SEARCH_OS__TYPE = 'os.type';

/**
 * Search name for {@link attributes.OS_VERSION}. `os.version`
 */
export const SEARCH_OS__VERSION = 'os.version';

/**
 * Search name for {@link attributes.SENTRY_KIND}. `otel.kind`
 *
 * @deprecated Use {@link SEARCH_SPAN__KIND} (`span.kind`) instead
 */
export const SEARCH_OTEL__KIND = 'otel.kind';

/**
 * Search name for {@link attributes.OTEL_SCOPE_NAME}. `otel.scope.name`
 */
export const SEARCH_OTEL__SCOPE__NAME = 'otel.scope.name';

/**
 * Search name for {@link attributes.OTEL_SCOPE_VERSION}. `otel.scope.version`
 */
export const SEARCH_OTEL__SCOPE__VERSION = 'otel.scope.version';

/**
 * Search name for {@link attributes.OTEL_STATUS_CODE}. `otel.status_code`
 */
export const SEARCH_OTEL__STATUS_CODE = 'otel.status_code';

/**
 * Search name for {@link attributes.OTEL_STATUS_DESCRIPTION}. `otel.status_description`
 */
export const SEARCH_OTEL__STATUS_DESCRIPTION = 'otel.status_description';

/**
 * Search name for {@link attributes.PAGE_SERVER_RENDERING_AGE}. `page.server_rendering.age`
 */
export const SEARCH_PAGE__SERVER_RENDERING__AGE = 'page.server_rendering.age';

/**
 * Search name for {@link attributes.PAGE_SERVER_RENDERING_TYPE}. `page.server_rendering.type`
 */
export const SEARCH_PAGE__SERVER_RENDERING__TYPE = 'page.server_rendering.type';

/**
 * Search name for {@link attributes.PARAMS_KEY}. `params.<key>`
 */
export const SEARCH_PARAMS__KEY = 'params.<key>';

/**
 * Search name for {@link attributes.PERFORMANCE_ACTIVATIONSTART}. `performance.activationStart`
 *
 * @deprecated Use {@link SEARCH_BROWSER__PERFORMANCE__NAVIGATION__ACTIVATION_START} (`browser.performance.navigation.activation_start`) instead
 */
export const SEARCH_PERFORMANCE__ACTIVATIONSTART = 'performance.activationStart';

/**
 * Search name for {@link attributes.PERFORMANCE_TIMEORIGIN}. `performance.timeOrigin`
 *
 * @deprecated Use {@link SEARCH_BROWSER__PERFORMANCE__TIME_ORIGIN} (`browser.performance.time_origin`) instead
 */
export const SEARCH_PERFORMANCE__TIMEORIGIN = 'performance.timeOrigin';

/**
 * Search name for {@link attributes.SENTRY_PLATFORM}. `platform`
 */
export const SEARCH_PLATFORM = 'platform';

/**
 * Search name for {@link attributes.PORT}. `port`
 *
 * @deprecated Use {@link SEARCH_SERVER__PORT} (`server.port`) instead
 */
export const SEARCH_PORT = 'port';

/**
 * Search name for {@link attributes.PREVIOUS_ROUTE}. `previous_route`
 */
export const SEARCH_PREVIOUS_ROUTE = 'previous_route';

/**
 * Search name for {@link attributes.PROCESS_COMMAND_ARGS}. `process.command_args`
 */
export const SEARCH_PROCESS__COMMAND_ARGS = 'process.command_args';

/**
 * Search name for {@link attributes.PROCESS_EXECUTABLE_NAME}. `process.executable.name`
 */
export const SEARCH_PROCESS__EXECUTABLE__NAME = 'process.executable.name';

/**
 * Search name for {@link attributes.PROCESS_PID}. `process.pid`
 */
export const SEARCH_PROCESS__PID = 'process.pid';

/**
 * Search name for {@link attributes.PROCESS_RUNTIME_DESCRIPTION}. `process.runtime.description`
 */
export const SEARCH_PROCESS__RUNTIME__DESCRIPTION = 'process.runtime.description';

/**
 * Search name for {@link attributes.PROCESS_RUNTIME_ELIXIR_MEMORY_TYPE}. `process.runtime.elixir.memory.type`
 */
export const SEARCH_PROCESS__RUNTIME__ELIXIR__MEMORY__TYPE = 'process.runtime.elixir.memory.type';

/**
 * Search name for {@link attributes.PROCESS_RUNTIME_ELIXIR_RUN_QUEUE_TYPE}. `process.runtime.elixir.run_queue.type`
 */
export const SEARCH_PROCESS__RUNTIME__ELIXIR__RUN_QUEUE__TYPE = 'process.runtime.elixir.run_queue.type';

/**
 * Search name for {@link attributes.PROCESS_RUNTIME_ENGINE_NAME}. `process.runtime.engine.name`
 */
export const SEARCH_PROCESS__RUNTIME__ENGINE__NAME = 'process.runtime.engine.name';

/**
 * Search name for {@link attributes.PROCESS_RUNTIME_ENGINE_VERSION}. `process.runtime.engine.version`
 */
export const SEARCH_PROCESS__RUNTIME__ENGINE__VERSION = 'process.runtime.engine.version';

/**
 * Search name for {@link attributes.PROCESS_RUNTIME_NAME}. `process.runtime.name`
 */
export const SEARCH_PROCESS__RUNTIME__NAME = 'process.runtime.name';

/**
 * Search name for {@link attributes.PROCESS_RUNTIME_VERSION}. `process.runtime.version`
 */
export const SEARCH_PROCESS__RUNTIME__VERSION = 'process.runtime.version';

/**
 * Search name for {@link attributes.SENTRY_PROFILE_ID}. `profile.id`
 */
export const SEARCH_PROFILE__ID = 'profile.id';

/**
 * Search name for {@link attributes.SENTRY_PROFILE_ID}. `profile_id`
 *
 * @deprecated Use {@link SEARCH_PROFILE__ID} (`profile.id`) instead
 */
export const SEARCH_PROFILE_ID = 'profile_id';

/**
 * Search name for {@link attributes.SENTRY_PROFILER_ID}. `profiler.id`
 */
export const SEARCH_PROFILER__ID = 'profiler.id';

/**
 * Search name for {@link attributes.QUERY}. `query`
 *
 * @deprecated Use {@link SEARCH_DB__QUERY__TEXT} (`db.query.text`) instead
 */
export const SEARCH_QUERY = 'query';

/**
 * Search name for {@link attributes.QUERY_KEY}. `query.<key>`
 *
 * @deprecated Use {@link SEARCH_URL__QUERY} (`url.query`) instead
 */
export const SEARCH_QUERY__KEY = 'query.<key>';

/**
 * Search name for {@link attributes.REACT_VERSION}. `react.version`
 */
export const SEARCH_REACT__VERSION = 'react.version';

/**
 * Search name for {@link attributes.REACT_NATIVE_ARCHITECTURE}. `react_native.architecture`
 */
export const SEARCH_REACT_NATIVE__ARCHITECTURE = 'react_native.architecture';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_CALL_COUNT}. `react_native.module.call.count`
 */
export const SEARCH_REACT_NATIVE__MODULE__CALL__COUNT = 'react_native.module.call.count';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_CALL_DISTINCT_COUNT}. `react_native.module.call.distinct_count`
 */
export const SEARCH_REACT_NATIVE__MODULE__CALL__DISTINCT_COUNT = 'react_native.module.call.distinct_count';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_DURATION_MAX}. `react_native.module.duration.max`
 */
export const SEARCH_REACT_NATIVE__MODULE__DURATION__MAX = 'react_native.module.duration.max';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_DURATION_TOTAL}. `react_native.module.duration.total`
 */
export const SEARCH_REACT_NATIVE__MODULE__DURATION__TOTAL = 'react_native.module.duration.total';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_ERROR_COUNT}. `react_native.module.error.count`
 */
export const SEARCH_REACT_NATIVE__MODULE__ERROR__COUNT = 'react_native.module.error.count';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_KIND}. `react_native.module.kind`
 */
export const SEARCH_REACT_NATIVE__MODULE__KIND = 'react_native.module.kind';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_METHOD}. `react_native.module.method`
 */
export const SEARCH_REACT_NATIVE__MODULE__METHOD = 'react_native.module.method';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_NAME}. `react_native.module.name`
 */
export const SEARCH_REACT_NATIVE__MODULE__NAME = 'react_native.module.name';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_TOP_DURATION}. `react_native.module.top.duration`
 */
export const SEARCH_REACT_NATIVE__MODULE__TOP__DURATION = 'react_native.module.top.duration';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_TOP_NAME}. `react_native.module.top.name`
 */
export const SEARCH_REACT_NATIVE__MODULE__TOP__NAME = 'react_native.module.top.name';

/**
 * Search name for {@link attributes.REDIS_COMMAND}. `redis.command`
 *
 * @deprecated Use {@link SEARCH_DB__OPERATION__NAME} (`db.operation.name`) instead
 */
export const SEARCH_REDIS__COMMAND = 'redis.command';

/**
 * Search name for {@link attributes.REDIS_KEY}. `redis.key`
 *
 * @deprecated Use {@link SEARCH_DB__REDIS__KEY} (`db.redis.key`) instead
 */
export const SEARCH_REDIS__KEY = 'redis.key';

/**
 * Search name for {@link attributes.SENTRY_RELEASE}. `release`
 */
export const SEARCH_RELEASE = 'release';

/**
 * Search name for {@link attributes.REMIX_ACTION_FORM_DATA_KEY}. `remix.action_form_data.<key>`
 */
export const SEARCH_REMIX__ACTION_FORM_DATA__KEY = 'remix.action_form_data.<key>';

/**
 * Search name for {@link attributes.SENTRY_REPLAY_ID}. `replay.id`
 */
export const SEARCH_REPLAY__ID = 'replay.id';

/**
 * Search name for {@link attributes.SENTRY_REPLAY_ID}. `replayId`
 *
 * @deprecated Use {@link SEARCH_REPLAY__ID} (`replay.id`) instead
 */
export const SEARCH_REPLAYID = 'replayId';

/**
 * Search name for {@link attributes.SENTRY_REPLAY_ID}. `replay_id`
 *
 * @deprecated Use {@link SEARCH_REPLAY__ID} (`replay.id`) instead
 */
export const SEARCH_REPLAY_ID = 'replay_id';

/**
 * Search name for {@link attributes.SENTRY_ENVIRONMENT}. `resource.deployment.environment`
 *
 * @deprecated Use {@link SEARCH_ENVIRONMENT} (`environment`) instead
 */
export const SEARCH_RESOURCE__DEPLOYMENT__ENVIRONMENT = 'resource.deployment.environment';

/**
 * Search name for {@link attributes.SENTRY_ENVIRONMENT}. `resource.deployment.environment.name`
 *
 * @deprecated Use {@link SEARCH_ENVIRONMENT} (`environment`) instead
 */
export const SEARCH_RESOURCE__DEPLOYMENT__ENVIRONMENT__NAME = 'resource.deployment.environment.name';

/**
 * Search name for {@link attributes.RESOURCE_RENDER_BLOCKING_STATUS}. `resource.render_blocking_status`
 */
export const SEARCH_RESOURCE__RENDER_BLOCKING_STATUS = 'resource.render_blocking_status';

/**
 * Search name for {@link attributes.ROUTE}. `route`
 *
 * @deprecated Use {@link SEARCH_HTTP__ROUTE} (`http.route`) instead
 */
export const SEARCH_ROUTE = 'route';

/**
 * Search name for {@link attributes.ROUTER_NAVIGATION_ORIGIN}. `router.navigation.origin`
 */
export const SEARCH_ROUTER__NAVIGATION__ORIGIN = 'router.navigation.origin';

/**
 * Search name for {@link attributes.ROUTER_NAVIGATION_ROUTE_ID}. `router.navigation.route.id`
 */
export const SEARCH_ROUTER__NAVIGATION__ROUTE__ID = 'router.navigation.route.id';

/**
 * Search name for {@link attributes.ROUTER_NAVIGATION_TYPE}. `router.navigation.type`
 */
export const SEARCH_ROUTER__NAVIGATION__TYPE = 'router.navigation.type';

/**
 * Search name for {@link attributes.RPC_GRPC_STATUS_CODE}. `rpc.grpc.status_code`
 *
 * @deprecated Use {@link SEARCH_RPC__RESPONSE__STATUS_CODE} (`rpc.response.status_code`) instead
 */
export const SEARCH_RPC__GRPC__STATUS_CODE = 'rpc.grpc.status_code';

/**
 * Search name for {@link attributes.RPC_METHOD}. `rpc.method`
 */
export const SEARCH_RPC__METHOD = 'rpc.method';

/**
 * Search name for {@link attributes.RPC_RESPONSE_STATUS_CODE}. `rpc.response.status_code`
 */
export const SEARCH_RPC__RESPONSE__STATUS_CODE = 'rpc.response.status_code';

/**
 * Search name for {@link attributes.RPC_SERVICE}. `rpc.service`
 */
export const SEARCH_RPC__SERVICE = 'rpc.service';

/**
 * Search name for {@link attributes.RPC_SYSTEM}. `rpc.system`
 *
 * @deprecated Use {@link SEARCH_RPC__SYSTEM__NAME} (`rpc.system.name`) instead
 */
export const SEARCH_RPC__SYSTEM = 'rpc.system';

/**
 * Search name for {@link attributes.RPC_SYSTEM_NAME}. `rpc.system.name`
 */
export const SEARCH_RPC__SYSTEM__NAME = 'rpc.system.name';

/**
 * Search name for {@link attributes.RUNTIME_BUILD}. `runtime.build`
 *
 * @deprecated
 */
export const SEARCH_RUNTIME__BUILD = 'runtime.build';

/**
 * Search name for {@link attributes.RUNTIME_NAME}. `runtime.name`
 *
 * @deprecated Use {@link SEARCH_PROCESS__RUNTIME__NAME} (`process.runtime.name`) instead
 */
export const SEARCH_RUNTIME__NAME = 'runtime.name';

/**
 * Search name for {@link attributes.RUNTIME_RAW_DESCRIPTION}. `runtime.raw_description`
 *
 * @deprecated Use {@link SEARCH_PROCESS__RUNTIME__DESCRIPTION} (`process.runtime.description`) instead
 */
export const SEARCH_RUNTIME__RAW_DESCRIPTION = 'runtime.raw_description';

/**
 * Search name for {@link attributes.RUNTIME_VERSION}. `runtime.version`
 *
 * @deprecated Use {@link SEARCH_PROCESS__RUNTIME__VERSION} (`process.runtime.version`) instead
 */
export const SEARCH_RUNTIME__VERSION = 'runtime.version';

/**
 * Search name for {@link attributes.SCORE_KEY}. `score.<key>`
 */
export const SEARCH_SCORE__KEY = 'score.<key>';

/**
 * Search name for {@link attributes.SCORE_RATIO_KEY}. `score.ratio.<key>`
 */
export const SEARCH_SCORE__RATIO__KEY = 'score.ratio.<key>';

/**
 * Search name for {@link attributes.SCORE_TOTAL}. `score.total`
 */
export const SEARCH_SCORE__TOTAL = 'score.total';

/**
 * Search name for {@link attributes.SCORE_WEIGHT_KEY}. `score.weight.<key>`
 */
export const SEARCH_SCORE__WEIGHT__KEY = 'score.weight.<key>';

/**
 * Search name for {@link attributes.SENTRY_SDK_NAME}. `sdk.name`
 */
export const SEARCH_SDK__NAME = 'sdk.name';

/**
 * Search name for {@link attributes.SENTRY_SDK_VERSION}. `sdk.version`
 */
export const SEARCH_SDK__VERSION = 'sdk.version';

/**
 * Search name for {@link attributes.SENTRY_ACTION}. `sentry.action`
 *
 * @deprecated Use {@link SEARCH_SPAN__ACTION} (`span.action`) instead
 */
export const SEARCH_SENTRY__ACTION = 'sentry.action';

/**
 * Search name for {@link attributes.SENTRY_BROWSER_VERSION}. `sentry.browser.version`
 *
 * @deprecated Use {@link SEARCH_BROWSER__VERSION} (`browser.version`) instead
 */
export const SEARCH_SENTRY__BROWSER__VERSION = 'sentry.browser.version';

/**
 * Search name for {@link attributes.SENTRY_CANCELLATION_REASON}. `sentry.cancellation_reason`
 */
export const SEARCH_SENTRY__CANCELLATION_REASON = 'sentry.cancellation_reason';

/**
 * Search name for {@link attributes.SENTRY_CATEGORY}. `sentry.category`
 *
 * @deprecated Use {@link SEARCH_SPAN__CATEGORY} (`span.category`) instead
 */
export const SEARCH_SENTRY__CATEGORY = 'sentry.category';

/**
 * Search name for {@link attributes.SENTRY_CLIENT_SAMPLE_RATE}. `sentry.client_sample_rate`
 *
 * @deprecated Use {@link SEARCH_CLIENT_SAMPLE_RATE} (`client_sample_rate`) instead
 */
export const SEARCH_SENTRY__CLIENT_SAMPLE_RATE = 'sentry.client_sample_rate';

/**
 * Search name for {@link attributes.SENTRY_DESCRIPTION}. `sentry.description`
 */
export const SEARCH_SENTRY__DESCRIPTION = 'sentry.description';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_BATTERY_LEVEL}. `sentry.device.battery_level`
 *
 * @deprecated Use {@link SEARCH_DEVICE__BATTERY_LEVEL} (`device.battery_level`) instead
 */
export const SEARCH_SENTRY__DEVICE__BATTERY_LEVEL = 'sentry.device.battery_level';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_BRAND}. `sentry.device.brand`
 *
 * @deprecated Use {@link SEARCH_DEVICE__BRAND} (`device.brand`) instead
 */
export const SEARCH_SENTRY__DEVICE__BRAND = 'sentry.device.brand';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_CHARGING}. `sentry.device.charging`
 *
 * @deprecated Use {@link SEARCH_DEVICE__CHARGING} (`device.charging`) instead
 */
export const SEARCH_SENTRY__DEVICE__CHARGING = 'sentry.device.charging';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_CLASS}. `sentry.device.class`
 *
 * @deprecated Use {@link SEARCH_DEVICE__CLASS} (`device.class`) instead
 */
export const SEARCH_SENTRY__DEVICE__CLASS = 'sentry.device.class';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_FAMILY}. `sentry.device.family`
 *
 * @deprecated Use {@link SEARCH_DEVICE__FAMILY} (`device.family`) instead
 */
export const SEARCH_SENTRY__DEVICE__FAMILY = 'sentry.device.family';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_LOCALE}. `sentry.device.locale`
 *
 * @deprecated Use {@link SEARCH_DEVICE__LOCALE} (`device.locale`) instead
 */
export const SEARCH_SENTRY__DEVICE__LOCALE = 'sentry.device.locale';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_MODEL}. `sentry.device.model`
 *
 * @deprecated Use {@link SEARCH_DEVICE__MODEL} (`device.model`) instead
 */
export const SEARCH_SENTRY__DEVICE__MODEL = 'sentry.device.model';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_MODEL_ID}. `sentry.device.model_id`
 *
 * @deprecated Use {@link SEARCH_DEVICE__MODEL_ID} (`device.model_id`) instead
 */
export const SEARCH_SENTRY__DEVICE__MODEL_ID = 'sentry.device.model_id';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_NAME}. `sentry.device.name`
 *
 * @deprecated Use {@link SEARCH_DEVICE__NAME} (`device.name`) instead
 */
export const SEARCH_SENTRY__DEVICE__NAME = 'sentry.device.name';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_ONLINE}. `sentry.device.online`
 *
 * @deprecated Use {@link SEARCH_DEVICE__ONLINE} (`device.online`) instead
 */
export const SEARCH_SENTRY__DEVICE__ONLINE = 'sentry.device.online';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_ORIENTATION}. `sentry.device.orientation`
 *
 * @deprecated Use {@link SEARCH_DEVICE__ORIENTATION} (`device.orientation`) instead
 */
export const SEARCH_SENTRY__DEVICE__ORIENTATION = 'sentry.device.orientation';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_SCREEN_DENSITY}. `sentry.device.screen_density`
 *
 * @deprecated Use {@link SEARCH_DEVICE__SCREEN_DENSITY} (`device.screen_density`) instead
 */
export const SEARCH_SENTRY__DEVICE__SCREEN_DENSITY = 'sentry.device.screen_density';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_SCREEN_DPI}. `sentry.device.screen_dpi`
 *
 * @deprecated Use {@link SEARCH_DEVICE__SCREEN_DPI} (`device.screen_dpi`) instead
 */
export const SEARCH_SENTRY__DEVICE__SCREEN_DPI = 'sentry.device.screen_dpi';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_SCREEN_HEIGHT_PIXELS}. `sentry.device.screen_height_pixels`
 *
 * @deprecated Use {@link SEARCH_DEVICE__SCREEN_HEIGHT_PIXELS} (`device.screen_height_pixels`) instead
 */
export const SEARCH_SENTRY__DEVICE__SCREEN_HEIGHT_PIXELS = 'sentry.device.screen_height_pixels';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_SCREEN_WIDTH_PIXELS}. `sentry.device.screen_width_pixels`
 *
 * @deprecated Use {@link SEARCH_DEVICE__SCREEN_WIDTH_PIXELS} (`device.screen_width_pixels`) instead
 */
export const SEARCH_SENTRY__DEVICE__SCREEN_WIDTH_PIXELS = 'sentry.device.screen_width_pixels';

/**
 * Search name for {@link attributes.SENTRY_DEVICE_SIMULATOR}. `sentry.device.simulator`
 *
 * @deprecated Use {@link SEARCH_DEVICE__SIMULATOR} (`device.simulator`) instead
 */
export const SEARCH_SENTRY__DEVICE__SIMULATOR = 'sentry.device.simulator';

/**
 * Search name for {@link attributes.SENTRY_DIST}. `sentry.dist`
 */
export const SEARCH_SENTRY__DIST = 'sentry.dist';

/**
 * Search name for {@link attributes.SENTRY_DOMAIN}. `sentry.domain`
 *
 * @deprecated Use {@link SEARCH_SPAN__DOMAIN} (`span.domain`) instead
 */
export const SEARCH_SENTRY__DOMAIN = 'sentry.domain';

/**
 * Search name for {@link attributes.SENTRY_DSC_ENVIRONMENT}. `sentry.dsc.environment`
 */
export const SEARCH_SENTRY__DSC__ENVIRONMENT = 'sentry.dsc.environment';

/**
 * Search name for {@link attributes.SENTRY_DSC_PROJECT_ID}. `sentry.dsc.project_id`
 */
export const SEARCH_SENTRY__DSC__PROJECT_ID = 'sentry.dsc.project_id';

/**
 * Search name for {@link attributes.SENTRY_DSC_PUBLIC_KEY}. `sentry.dsc.public_key`
 */
export const SEARCH_SENTRY__DSC__PUBLIC_KEY = 'sentry.dsc.public_key';

/**
 * Search name for {@link attributes.SENTRY_DSC_RELEASE}. `sentry.dsc.release`
 */
export const SEARCH_SENTRY__DSC__RELEASE = 'sentry.dsc.release';

/**
 * Search name for {@link attributes.SENTRY_DSC_SAMPLE_RATE}. `sentry.dsc.sample_rate`
 */
export const SEARCH_SENTRY__DSC__SAMPLE_RATE = 'sentry.dsc.sample_rate';

/**
 * Search name for {@link attributes.SENTRY_DSC_SAMPLED}. `sentry.dsc.sampled`
 */
export const SEARCH_SENTRY__DSC__SAMPLED = 'sentry.dsc.sampled';

/**
 * Search name for {@link attributes.SENTRY_DSC_TRACE_ID}. `sentry.dsc.trace_id`
 */
export const SEARCH_SENTRY__DSC__TRACE_ID = 'sentry.dsc.trace_id';

/**
 * Search name for {@link attributes.SENTRY_DSC_TRANSACTION}. `sentry.dsc.transaction`
 */
export const SEARCH_SENTRY__DSC__TRANSACTION = 'sentry.dsc.transaction';

/**
 * Search name for {@link attributes.SENTRY_ENVIRONMENT}. `sentry.environment`
 *
 * @deprecated Use {@link SEARCH_ENVIRONMENT} (`environment`) instead
 */
export const SEARCH_SENTRY__ENVIRONMENT = 'sentry.environment';

/**
 * Search name for {@link attributes.SENTRY_EVENT_SERIALIZED_BREADCRUMBS}. `sentry.event.serialized_breadcrumbs`
 */
export const SEARCH_SENTRY__EVENT__SERIALIZED_BREADCRUMBS = 'sentry.event.serialized_breadcrumbs';

/**
 * Search name for {@link attributes.SENTRY_EVENT_SERIALIZED_CONTEXTS}. `sentry.event.serialized_contexts`
 */
export const SEARCH_SENTRY__EVENT__SERIALIZED_CONTEXTS = 'sentry.event.serialized_contexts';

/**
 * Search name for {@link attributes.SENTRY_EVENT_SERIALIZED_EXTRA}. `sentry.event.serialized_extra`
 */
export const SEARCH_SENTRY__EVENT__SERIALIZED_EXTRA = 'sentry.event.serialized_extra';

/**
 * Search name for {@link attributes.SENTRY_EVENT_SERIALIZED_META}. `sentry.event.serialized_meta`
 */
export const SEARCH_SENTRY__EVENT__SERIALIZED_META = 'sentry.event.serialized_meta';

/**
 * Search name for {@link attributes.SENTRY_EXCLUSIVE_TIME}. `sentry.exclusive_time`
 */
export const SEARCH_SENTRY__EXCLUSIVE_TIME = 'sentry.exclusive_time';

/**
 * Search name for {@link attributes.FRAMES_FROZEN}. `sentry.frames.frozen`
 *
 * @deprecated Use {@link SEARCH_MOBILE__FROZEN_FRAMES} (`mobile.frozen_frames`) instead
 */
export const SEARCH_SENTRY__FRAMES__FROZEN = 'sentry.frames.frozen';

/**
 * Search name for {@link attributes.FRAMES_SLOW}. `sentry.frames.slow`
 *
 * @deprecated Use {@link SEARCH_MOBILE__SLOW_FRAMES} (`mobile.slow_frames`) instead
 */
export const SEARCH_SENTRY__FRAMES__SLOW = 'sentry.frames.slow';

/**
 * Search name for {@link attributes.FRAMES_TOTAL}. `sentry.frames.total`
 *
 * @deprecated Use {@link SEARCH_MOBILE__TOTAL_FRAMES} (`mobile.total_frames`) instead
 */
export const SEARCH_SENTRY__FRAMES__TOTAL = 'sentry.frames.total';

/**
 * Search name for {@link attributes.SENTRY_GRAPHQL_OPERATION}. `sentry.graphql.operation`
 */
export const SEARCH_SENTRY__GRAPHQL__OPERATION = 'sentry.graphql.operation';

/**
 * Search name for {@link attributes.SENTRY_GROUP}. `sentry.group`
 *
 * @deprecated Use {@link SEARCH_SPAN__GROUP} (`span.group`) instead
 */
export const SEARCH_SENTRY__GROUP = 'sentry.group';

/**
 * Search name for {@link attributes.SENTRY_HTTP_PREFETCH}. `sentry.http.prefetch`
 */
export const SEARCH_SENTRY__HTTP__PREFETCH = 'sentry.http.prefetch';

/**
 * Search name for {@link attributes.SENTRY_IDLE_SPAN_FINISH_REASON}. `sentry.idle_span_finish_reason`
 */
export const SEARCH_SENTRY__IDLE_SPAN_FINISH_REASON = 'sentry.idle_span_finish_reason';

/**
 * Search name for {@link attributes.SENTRY_IS_LOCALHOST}. `sentry.is_localhost`
 */
export const SEARCH_SENTRY__IS_LOCALHOST = 'sentry.is_localhost';

/**
 * Search name for {@link attributes.SENTRY_IS_REMOTE}. `sentry.is_remote`
 */
export const SEARCH_SENTRY__IS_REMOTE = 'sentry.is_remote';

/**
 * Search name for {@link attributes.SENTRY_KIND}. `sentry.kind`
 *
 * @deprecated Use {@link SEARCH_SPAN__KIND} (`span.kind`) instead
 */
export const SEARCH_SENTRY__KIND = 'sentry.kind';

/**
 * Search name for {@link attributes.SENTRY_LINK_TYPE}. `sentry.link.type`
 *
 * @deprecated Use {@link SEARCH_LINK__TYPE} (`link.type`) instead
 */
export const SEARCH_SENTRY__LINK__TYPE = 'sentry.link.type';

/**
 * Search name for {@link attributes.SENTRY_MAIN_THREAD}. `sentry.main_thread`
 */
export const SEARCH_SENTRY__MAIN_THREAD = 'sentry.main_thread';

/**
 * Search name for {@link attributes.SENTRY_MESSAGE_PARAMETER_KEY}. `sentry.message.parameter.<key>`
 */
export const SEARCH_SENTRY__MESSAGE__PARAMETER__KEY = 'sentry.message.parameter.<key>';

/**
 * Search name for {@link attributes.SENTRY_MESSAGE_TEMPLATE}. `sentry.message.template`
 */
export const SEARCH_SENTRY__MESSAGE__TEMPLATE = 'sentry.message.template';

/**
 * Search name for {@link attributes.SENTRY_MESSAGING_DESTINATION_NAME}. `sentry.messaging.destination.name`
 *
 * @deprecated Use {@link SEARCH_MESSAGING__DESTINATION__NAME} (`messaging.destination.name`) instead
 */
export const SEARCH_SENTRY__MESSAGING__DESTINATION__NAME = 'sentry.messaging.destination.name';

/**
 * Search name for {@link attributes.SENTRY_MESSAGING_MESSAGE_ID}. `sentry.messaging.message.id`
 *
 * @deprecated Use {@link SEARCH_MESSAGING__MESSAGE__ID} (`messaging.message.id`) instead
 */
export const SEARCH_SENTRY__MESSAGING__MESSAGE__ID = 'sentry.messaging.message.id';

/**
 * Search name for {@link attributes.SENTRY_METRIC_SOURCE}. `sentry.metric.source`
 */
export const SEARCH_SENTRY__METRIC__SOURCE = 'sentry.metric.source';

/**
 * Search name for {@link attributes.SENTRY_MOBILE}. `sentry.mobile`
 */
export const SEARCH_SENTRY__MOBILE = 'sentry.mobile';

/**
 * Search name for {@link attributes.SENTRY_MODULE_KEY}. `sentry.module.<key>`
 */
export const SEARCH_SENTRY__MODULE__KEY = 'sentry.module.<key>';

/**
 * Search name for {@link attributes.SENTRY_NEXTJS_SSR_FUNCTION_ROUTE}. `sentry.nextjs.ssr.function.route`
 */
export const SEARCH_SENTRY__NEXTJS__SSR__FUNCTION__ROUTE = 'sentry.nextjs.ssr.function.route';

/**
 * Search name for {@link attributes.SENTRY_NEXTJS_SSR_FUNCTION_TYPE}. `sentry.nextjs.ssr.function.type`
 */
export const SEARCH_SENTRY__NEXTJS__SSR__FUNCTION__TYPE = 'sentry.nextjs.ssr.function.type';

/**
 * Search name for {@link attributes.SENTRY_NORMALIZED_DB_QUERY}. `sentry.normalized_db_query`
 */
export const SEARCH_SENTRY__NORMALIZED_DB_QUERY = 'sentry.normalized_db_query';

/**
 * Search name for {@link attributes.SENTRY_NORMALIZED_DB_QUERY_HASH}. `sentry.normalized_db_query.hash`
 */
export const SEARCH_SENTRY__NORMALIZED_DB_QUERY__HASH = 'sentry.normalized_db_query.hash';

/**
 * Search name for {@link attributes.SENTRY_NORMALIZED_DESCRIPTION}. `sentry.normalized_description`
 */
export const SEARCH_SENTRY__NORMALIZED_DESCRIPTION = 'sentry.normalized_description';

/**
 * Search name for {@link attributes.SENTRY_OBSERVED_TIMESTAMP_NANOS}. `sentry.observed_timestamp_nanos`
 */
export const SEARCH_SENTRY__OBSERVED_TIMESTAMP_NANOS = 'sentry.observed_timestamp_nanos';

/**
 * Search name for {@link attributes.SENTRY_OP}. `sentry.op`
 *
 * @deprecated Use {@link SEARCH_SPAN__OP} (`span.op`) instead
 */
export const SEARCH_SENTRY__OP = 'sentry.op';

/**
 * Search name for {@link attributes.SENTRY_ORIGIN}. `sentry.origin`
 *
 * @deprecated Use {@link SEARCH_ORIGIN} (`origin`) instead
 */
export const SEARCH_SENTRY__ORIGIN = 'sentry.origin';

/**
 * Search name for {@link attributes.SENTRY_OS_NAME}. `sentry.os.name`
 *
 * @deprecated Use {@link SEARCH_OS__NAME} (`os.name`) instead
 */
export const SEARCH_SENTRY__OS__NAME = 'sentry.os.name';

/**
 * Search name for {@link attributes.SENTRY_OS_ROOTED}. `sentry.os.rooted`
 *
 * @deprecated Use {@link SEARCH_OS__ROOTED} (`os.rooted`) instead
 */
export const SEARCH_SENTRY__OS__ROOTED = 'sentry.os.rooted';

/**
 * Search name for {@link attributes.SENTRY_PAGELOAD_SPAN_ID}. `sentry.pageload.span_id`
 */
export const SEARCH_SENTRY__PAGELOAD__SPAN_ID = 'sentry.pageload.span_id';

/**
 * Search name for {@link attributes.SENTRY_PLATFORM}. `sentry.platform`
 *
 * @deprecated Use {@link SEARCH_PLATFORM} (`platform`) instead
 */
export const SEARCH_SENTRY__PLATFORM = 'sentry.platform';

/**
 * Search name for {@link attributes.SENTRY_PROFILE_ID}. `sentry.profile_id`
 *
 * @deprecated Use {@link SEARCH_PROFILE__ID} (`profile.id`) instead
 */
export const SEARCH_SENTRY__PROFILE_ID = 'sentry.profile_id';

/**
 * Search name for {@link attributes.SENTRY_PROFILER_ID}. `sentry.profiler_id`
 *
 * @deprecated Use {@link SEARCH_PROFILER__ID} (`profiler.id`) instead
 */
export const SEARCH_SENTRY__PROFILER_ID = 'sentry.profiler_id';

/**
 * Search name for {@link attributes.SENTRY_RELAY_INGRESS}. `sentry.relay.ingress`
 */
export const SEARCH_SENTRY__RELAY__INGRESS = 'sentry.relay.ingress';

/**
 * Search name for {@link attributes.SENTRY_RELAY_PIPELINE}. `sentry.relay.pipeline`
 */
export const SEARCH_SENTRY__RELAY__PIPELINE = 'sentry.relay.pipeline';

/**
 * Search name for {@link attributes.SENTRY_RELEASE}. `sentry.release`
 *
 * @deprecated Use {@link SEARCH_RELEASE} (`release`) instead
 */
export const SEARCH_SENTRY__RELEASE = 'sentry.release';

/**
 * Search name for {@link attributes.SENTRY_REPLAY_ID}. `sentry.replay_id`
 *
 * @deprecated Use {@link SEARCH_REPLAY__ID} (`replay.id`) instead
 */
export const SEARCH_SENTRY__REPLAY_ID = 'sentry.replay_id';

/**
 * Search name for {@link attributes.SENTRY_REPLAY_IS_BUFFERING}. `sentry.replay_is_buffering`
 */
export const SEARCH_SENTRY__REPLAY_IS_BUFFERING = 'sentry.replay_is_buffering';

/**
 * Search name for {@link attributes.SENTRY_REPORT_EVENT}. `sentry.report_event`
 *
 * @deprecated
 */
export const SEARCH_SENTRY__REPORT_EVENT = 'sentry.report_event';

/**
 * Search name for {@link attributes.SENTRY_REQUEST_METHOD}. `sentry.request.method`
 *
 * @deprecated Use {@link SEARCH_HTTP__REQUEST__METHOD} (`http.request.method`) instead
 */
export const SEARCH_SENTRY__REQUEST__METHOD = 'sentry.request.method';

/**
 * Search name for {@link attributes.SENTRY_REQUEST_URL}. `sentry.request.url`
 *
 * @deprecated Use {@link SEARCH_URL__FULL} (`url.full`) instead
 */
export const SEARCH_SENTRY__REQUEST__URL = 'sentry.request.url';

/**
 * Search name for {@link attributes.SENTRY_RUNTIME_NAME}. `sentry.runtime.name`
 *
 * @deprecated Use {@link SEARCH_PROCESS__RUNTIME__NAME} (`process.runtime.name`) instead
 */
export const SEARCH_SENTRY__RUNTIME__NAME = 'sentry.runtime.name';

/**
 * Search name for {@link attributes.SENTRY_SDK_INTEGRATIONS}. `sentry.sdk.integrations`
 */
export const SEARCH_SENTRY__SDK__INTEGRATIONS = 'sentry.sdk.integrations';

/**
 * Search name for {@link attributes.SENTRY_SDK_NAME}. `sentry.sdk.name`
 *
 * @deprecated Use {@link SEARCH_SDK__NAME} (`sdk.name`) instead
 */
export const SEARCH_SENTRY__SDK__NAME = 'sentry.sdk.name';

/**
 * Search name for {@link attributes.SENTRY_SDK_VERSION}. `sentry.sdk.version`
 *
 * @deprecated Use {@link SEARCH_SDK__VERSION} (`sdk.version`) instead
 */
export const SEARCH_SENTRY__SDK__VERSION = 'sentry.sdk.version';

/**
 * Search name for {@link attributes.SENTRY_SEGMENT_ID}. `sentry.segment.id`
 */
export const SEARCH_SENTRY__SEGMENT__ID = 'sentry.segment.id';

/**
 * Search name for {@link attributes.SENTRY_SEGMENT_NAME}. `sentry.segment.name`
 *
 * @deprecated Use {@link SEARCH_TRANSACTION} (`transaction`) instead
 */
export const SEARCH_SENTRY__SEGMENT__NAME = 'sentry.segment.name';

/**
 * Search name for {@link attributes.SENTRY_SEGMENT_NAME_SOURCE}. `sentry.segment.name.source`
 */
export const SEARCH_SENTRY__SEGMENT__NAME__SOURCE = 'sentry.segment.name.source';

/**
 * Search name for {@link attributes._SENTRY_SEGMENT_ID}. `sentry.segment_id`
 *
 * @deprecated Use {@link SEARCH_TRANSACTION__SPAN_ID} (`transaction.span_id`) instead
 */
export const SEARCH_SENTRY__SEGMENT_ID = 'sentry.segment_id';

/**
 * Search name for {@link attributes.SENTRY_SERVER_SAMPLE_RATE}. `sentry.server_sample_rate`
 *
 * @deprecated Use {@link SEARCH_SERVER_SAMPLE_RATE} (`server_sample_rate`) instead
 */
export const SEARCH_SENTRY__SERVER_SAMPLE_RATE = 'sentry.server_sample_rate';

/**
 * Search name for {@link attributes.SENTRY_SEVERITY_NUMBER}. `sentry.severity_number`
 *
 * @deprecated Use {@link SEARCH_SEVERITY_NUMBER} (`severity_number`) instead
 */
export const SEARCH_SENTRY__SEVERITY_NUMBER = 'sentry.severity_number';

/**
 * Search name for {@link attributes.SENTRY_SEVERITY_TEXT}. `sentry.severity_text`
 *
 * @deprecated Use {@link SEARCH_SEVERITY} (`severity`) instead
 */
export const SEARCH_SENTRY__SEVERITY_TEXT = 'sentry.severity_text';

/**
 * Search name for {@link attributes.SENTRY_SOURCE}. `sentry.source`
 *
 * @deprecated
 */
export const SEARCH_SENTRY__SOURCE = 'sentry.source';

/**
 * Search name for {@link attributes.SENTRY_SPAN_SOURCE}. `sentry.span.source`
 *
 * @deprecated
 */
export const SEARCH_SENTRY__SPAN__SOURCE = 'sentry.span.source';

/**
 * Search name for {@link attributes.SENTRY_STATUS}. `sentry.status`
 *
 * @deprecated Use {@link SEARCH_SPAN__STATUS} (`span.status`) instead
 */
export const SEARCH_SENTRY__STATUS = 'sentry.status';

/**
 * Search name for {@link attributes.SENTRY_STATUS_MESSAGE}. `sentry.status.message`
 *
 * @deprecated Use {@link SEARCH_SPAN__STATUS__MESSAGE} (`span.status.message`) instead
 */
export const SEARCH_SENTRY__STATUS__MESSAGE = 'sentry.status.message';

/**
 * Search name for {@link attributes.SENTRY_STATUS_CODE}. `sentry.status_code`
 *
 * @deprecated Use {@link SEARCH_SPAN__STATUS_CODE} (`span.status_code`) instead
 */
export const SEARCH_SENTRY__STATUS_CODE = 'sentry.status_code';

/**
 * Search name for {@link attributes.SENTRY_SVELTEKIT_NAVIGATION_FROM}. `sentry.sveltekit.navigation.from`
 *
 * @deprecated Use {@link SEARCH_ROUTER__NAVIGATION__ORIGIN} (`router.navigation.origin`) instead
 */
export const SEARCH_SENTRY__SVELTEKIT__NAVIGATION__FROM = 'sentry.sveltekit.navigation.from';

/**
 * Search name for {@link attributes.SENTRY_SVELTEKIT_NAVIGATION_TO}. `sentry.sveltekit.navigation.to`
 *
 * @deprecated
 */
export const SEARCH_SENTRY__SVELTEKIT__NAVIGATION__TO = 'sentry.sveltekit.navigation.to';

/**
 * Search name for {@link attributes.SENTRY_SVELTEKIT_NAVIGATION_TYPE}. `sentry.sveltekit.navigation.type`
 *
 * @deprecated Use {@link SEARCH_ROUTER__NAVIGATION__TYPE} (`router.navigation.type`) instead
 */
export const SEARCH_SENTRY__SVELTEKIT__NAVIGATION__TYPE = 'sentry.sveltekit.navigation.type';

/**
 * Search name for {@link attributes.SENTRY_THREAD_NAME}. `sentry.thread.name`
 *
 * @deprecated Use {@link SEARCH_THREAD__NAME} (`thread.name`) instead
 */
export const SEARCH_SENTRY__THREAD__NAME = 'sentry.thread.name';

/**
 * Search name for {@link attributes.SENTRY_TIMESTAMP_SEQUENCE}. `sentry.timestamp.sequence`
 */
export const SEARCH_SENTRY__TIMESTAMP__SEQUENCE = 'sentry.timestamp.sequence';

/**
 * Search name for {@link attributes.SENTRY_TRACE_PARENT_SPAN_ID}. `sentry.trace.parent_span_id`
 *
 * @deprecated
 */
export const SEARCH_SENTRY__TRACE__PARENT_SPAN_ID = 'sentry.trace.parent_span_id';

/**
 * Search name for {@link attributes.SENTRY_TRACE_STATUS}. `sentry.trace.status`
 *
 * @deprecated Use {@link SEARCH_TRACE__STATUS} (`trace.status`) instead
 */
export const SEARCH_SENTRY__TRACE__STATUS = 'sentry.trace.status';

/**
 * Search name for {@link attributes.SENTRY_TRACE_LIFECYCLE}. `sentry.trace_lifecycle`
 *
 * @deprecated Use {@link SEARCH_TRACE_LIFECYCLE} (`trace_lifecycle`) instead
 */
export const SEARCH_SENTRY__TRACE_LIFECYCLE = 'sentry.trace_lifecycle';

/**
 * Search name for {@link attributes.SENTRY_SEGMENT_NAME}. `sentry.transaction`
 *
 * @deprecated Use {@link SEARCH_TRANSACTION} (`transaction`) instead
 */
export const SEARCH_SENTRY__TRANSACTION = 'sentry.transaction';

/**
 * Search name for {@link attributes.SENTRY_USER}. `sentry.user`
 *
 * @deprecated Use {@link SEARCH_USER} (`user`) instead
 */
export const SEARCH_SENTRY__USER = 'sentry.user';

/**
 * Search name for {@link attributes.SENTRY_USER_IP}. `sentry.user.ip`
 *
 * @deprecated Use {@link SEARCH_USER__IP} (`user.ip`) instead
 */
export const SEARCH_SENTRY__USER__IP = 'sentry.user.ip';

/**
 * Search name for {@link attributes.SENTRY_USER_USERNAME}. `sentry.user.username`
 *
 * @deprecated Use {@link SEARCH_USER__USERNAME} (`user.username`) instead
 */
export const SEARCH_SENTRY__USER__USERNAME = 'sentry.user.username';

/**
 * Search name for {@link attributes.SERVER_ADDRESS}. `server.address`
 */
export const SEARCH_SERVER__ADDRESS = 'server.address';

/**
 * Search name for {@link attributes.SERVER_EXT_TYPE}. `server.ext.type`
 *
 * @deprecated Use {@link SEARCH_HAPI__EXT__TYPE} (`hapi.ext.type`) instead
 */
export const SEARCH_SERVER__EXT__TYPE = 'server.ext.type';

/**
 * Search name for {@link attributes.SERVER_PORT}. `server.port`
 */
export const SEARCH_SERVER__PORT = 'server.port';

/**
 * Search name for {@link attributes.SERVER_SOCKET_ADDRESS}. `server.socket.address`
 *
 * @deprecated Use {@link SEARCH_NETWORK__PEER__ADDRESS} (`network.peer.address`) instead
 */
export const SEARCH_SERVER__SOCKET__ADDRESS = 'server.socket.address';

/**
 * Search name for {@link attributes.SERVER_NAME}. `server_name`
 *
 * @deprecated Use {@link SEARCH_SERVER__ADDRESS} (`server.address`) instead
 */
export const SEARCH_SERVER_NAME = 'server_name';

/**
 * Search name for {@link attributes.SENTRY_SERVER_SAMPLE_RATE}. `server_sample_rate`
 */
export const SEARCH_SERVER_SAMPLE_RATE = 'server_sample_rate';

/**
 * Search name for {@link attributes.SERVICE_NAME}. `service.name`
 */
export const SEARCH_SERVICE__NAME = 'service.name';

/**
 * Search name for {@link attributes.SENTRY_RELEASE}. `service.version`
 *
 * @deprecated Use {@link SEARCH_RELEASE} (`release`) instead
 */
export const SEARCH_SERVICE__VERSION = 'service.version';

/**
 * Search name for {@link attributes.SESSION_ID}. `session.id`
 */
export const SEARCH_SESSION__ID = 'session.id';

/**
 * Search name for {@link attributes.SENTRY_SEVERITY_TEXT}. `severity`
 */
export const SEARCH_SEVERITY = 'severity';

/**
 * Search name for {@link attributes.SENTRY_SEVERITY_NUMBER}. `severity_number`
 */
export const SEARCH_SEVERITY_NUMBER = 'severity_number';

/**
 * Search name for {@link attributes.SENTRY_SEVERITY_TEXT}. `severity_text`
 *
 * @deprecated Use {@link SEARCH_SEVERITY} (`severity`) instead
 */
export const SEARCH_SEVERITY_TEXT = 'severity_text';

/**
 * Search name for {@link attributes.SENTRY_ACTION}. `span.action`
 */
export const SEARCH_SPAN__ACTION = 'span.action';

/**
 * Search name for {@link attributes.SENTRY_CATEGORY}. `span.category`
 */
export const SEARCH_SPAN__CATEGORY = 'span.category';

/**
 * Search name for {@link attributes.SENTRY_DOMAIN}. `span.domain`
 */
export const SEARCH_SPAN__DOMAIN = 'span.domain';

/**
 * Search name for {@link attributes.SENTRY_GROUP}. `span.group`
 */
export const SEARCH_SPAN__GROUP = 'span.group';

/**
 * Search name for {@link attributes.SENTRY_KIND}. `span.kind`
 */
export const SEARCH_SPAN__KIND = 'span.kind';

/**
 * Search name for {@link attributes.SENTRY_OP}. `span.op`
 */
export const SEARCH_SPAN__OP = 'span.op';

/**
 * Search name for {@link attributes.SENTRY_STATUS}. `span.status`
 */
export const SEARCH_SPAN__STATUS = 'span.status';

/**
 * Search name for {@link attributes.SENTRY_STATUS_MESSAGE}. `span.status.message`
 */
export const SEARCH_SPAN__STATUS__MESSAGE = 'span.status.message';

/**
 * Search name for {@link attributes.SENTRY_STATUS_CODE}. `span.status_code`
 */
export const SEARCH_SPAN__STATUS_CODE = 'span.status_code';

/**
 * Search name for {@link attributes.DB_SYSTEM}. `span.system`
 *
 * @deprecated Use {@link SEARCH_DB__SYSTEM} (`db.system`) instead
 */
export const SEARCH_SPAN__SYSTEM = 'span.system';

/**
 * Search name for {@link attributes.APP_VITALS_STALL_PERCENTAGE}. `stall_percentage`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__STALL__PERCENTAGE} (`app.vitals.stall.percentage`) instead
 */
export const SEARCH_STALL_PERCENTAGE = 'stall_percentage';

/**
 * Search name for {@link attributes.STALL_TOTAL_TIME}. `stall_total_time`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__STALL__DURATION} (`app.vitals.stall.duration`) instead
 */
export const SEARCH_STALL_TOTAL_TIME = 'stall_total_time';

/**
 * Search name for {@link attributes.STARLETTE_MIDDLEWARE_NAME}. `starlette.middleware_name`
 *
 * @deprecated Use {@link SEARCH_MIDDLEWARE__NAME} (`middleware.name`) instead
 */
export const SEARCH_STARLETTE__MIDDLEWARE_NAME = 'starlette.middleware_name';

/**
 * Search name for {@link attributes.STARLITE_MIDDLEWARE_NAME}. `starlite.middleware_name`
 *
 * @deprecated Use {@link SEARCH_MIDDLEWARE__NAME} (`middleware.name`) instead
 */
export const SEARCH_STARLITE__MIDDLEWARE_NAME = 'starlite.middleware_name';

/**
 * Search name for {@link attributes.STATE_TYPE}. `state.type`
 */
export const SEARCH_STATE__TYPE = 'state.type';

/**
 * Search name for {@link attributes.SUBPROCESS_PID}. `subprocess.pid`
 *
 * @deprecated Use {@link SEARCH_PROCESS__PID} (`process.pid`) instead
 */
export const SEARCH_SUBPROCESS__PID = 'subprocess.pid';

/**
 * Search name for {@link attributes.SVELTEKIT_LOAD_ENVIRONMENT}. `sveltekit.load.environment`
 */
export const SEARCH_SVELTEKIT__LOAD__ENVIRONMENT = 'sveltekit.load.environment';

/**
 * Search name for {@link attributes.SVELTEKIT_LOAD_NODE_ID}. `sveltekit.load.node_id`
 */
export const SEARCH_SVELTEKIT__LOAD__NODE_ID = 'sveltekit.load.node_id';

/**
 * Search name for {@link attributes.SVELTEKIT_LOAD_NODE_TYPE}. `sveltekit.load.node_type`
 */
export const SEARCH_SVELTEKIT__LOAD__NODE_TYPE = 'sveltekit.load.node_type';

/**
 * Search name for {@link attributes.SVELTEKIT_TRACING_ORIGINAL_NAME}. `sveltekit.tracing.original_name`
 */
export const SEARCH_SVELTEKIT__TRACING__ORIGINAL_NAME = 'sveltekit.tracing.original_name';

/**
 * Search name for {@link attributes.THREAD_ID}. `thread.id`
 */
export const SEARCH_THREAD__ID = 'thread.id';

/**
 * Search name for {@link attributes.THREAD_NAME}. `thread.name`
 */
export const SEARCH_THREAD__NAME = 'thread.name';

/**
 * Search name for {@link attributes.TIMBER_TAG}. `timber.tag`
 */
export const SEARCH_TIMBER__TAG = 'timber.tag';

/**
 * Search name for {@link attributes.APP_VITALS_TTFD_VALUE}. `time_to_full_display`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__TTFD__VALUE} (`app.vitals.ttfd.value`) instead
 */
export const SEARCH_TIME_TO_FULL_DISPLAY = 'time_to_full_display';

/**
 * Search name for {@link attributes.APP_VITALS_TTID_VALUE}. `time_to_initial_display`
 *
 * @deprecated Use {@link SEARCH_APP__VITALS__TTID__VALUE} (`app.vitals.ttid.value`) instead
 */
export const SEARCH_TIME_TO_INITIAL_DISPLAY = 'time_to_initial_display';

/**
 * Search name for {@link attributes.TLS_PROTOCOL_NAME}. `tls.protocol.name`
 */
export const SEARCH_TLS__PROTOCOL__NAME = 'tls.protocol.name';

/**
 * Search name for {@link attributes.TLS_PROTOCOL_VERSION}. `tls.protocol.version`
 */
export const SEARCH_TLS__PROTOCOL__VERSION = 'tls.protocol.version';

/**
 * Search name for {@link attributes.SENTRY_TRACE_STATUS}. `trace.status`
 */
export const SEARCH_TRACE__STATUS = 'trace.status';

/**
 * Search name for {@link attributes.SENTRY_TRACE_LIFECYCLE}. `trace_lifecycle`
 */
export const SEARCH_TRACE_LIFECYCLE = 'trace_lifecycle';

/**
 * Search name for {@link attributes.SENTRY_SEGMENT_NAME}. `transaction`
 */
export const SEARCH_TRANSACTION = 'transaction';

/**
 * Search name for {@link attributes._SENTRY_SEGMENT_ID}. `transaction.span_id`
 */
export const SEARCH_TRANSACTION__SPAN_ID = 'transaction.span_id';

/**
 * Search name for {@link attributes.TRPC_PROCEDURE_PATH}. `trpc.procedure_path`
 */
export const SEARCH_TRPC__PROCEDURE_PATH = 'trpc.procedure_path';

/**
 * Search name for {@link attributes.TRPC_PROCEDURE_TYPE}. `trpc.procedure_type`
 */
export const SEARCH_TRPC__PROCEDURE_TYPE = 'trpc.procedure_type';

/**
 * Search name for {@link attributes.BROWSER_WEB_VITAL_TTFB_VALUE}. `ttfb`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__TTFB__VALUE} (`browser.web_vital.ttfb.value`) instead
 */
export const SEARCH_TTFB = 'ttfb';

/**
 * Search name for {@link attributes.TTFB_REQUESTTIME}. `ttfb.requestTime`
 *
 * @deprecated Use {@link SEARCH_BROWSER__WEB_VITAL__TTFB__REQUEST_TIME} (`browser.web_vital.ttfb.request_time`) instead
 */
export const SEARCH_TTFB__REQUESTTIME = 'ttfb.requestTime';

/**
 * Search name for {@link attributes.TURBO_MODULE_ARCH}. `turbo_module.arch`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__ARCHITECTURE} (`react_native.architecture`) instead
 */
export const SEARCH_TURBO_MODULE__ARCH = 'turbo_module.arch';

/**
 * Search name for {@link attributes.TURBO_MODULE_METHOD}. `turbo_module.method`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__METHOD} (`react_native.module.method`) instead
 */
export const SEARCH_TURBO_MODULE__METHOD = 'turbo_module.method';

/**
 * Search name for {@link attributes.TURBO_MODULE_NAME}. `turbo_module.name`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__NAME} (`react_native.module.name`) instead
 */
export const SEARCH_TURBO_MODULE__NAME = 'turbo_module.name';

/**
 * Search name for {@link attributes.TURBO_MODULE_TOP_MODULE}. `turbo_module.top_module`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__TOP__NAME} (`react_native.module.top.name`) instead
 */
export const SEARCH_TURBO_MODULE__TOP_MODULE = 'turbo_module.top_module';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_TOP_DURATION}. `turbo_module.top_module_duration_ms`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__TOP__DURATION} (`react_native.module.top.duration`) instead
 */
export const SEARCH_TURBO_MODULE__TOP_MODULE_DURATION_MS = 'turbo_module.top_module_duration_ms';

/**
 * Search name for {@link attributes.TURBO_MODULE_TOTAL_CALL_COUNT}. `turbo_module.total_call_count`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__CALL__COUNT} (`react_native.module.call.count`) instead
 */
export const SEARCH_TURBO_MODULE__TOTAL_CALL_COUNT = 'turbo_module.total_call_count';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_DURATION_TOTAL}. `turbo_module.total_duration_ms`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__DURATION__TOTAL} (`react_native.module.duration.total`) instead
 */
export const SEARCH_TURBO_MODULE__TOTAL_DURATION_MS = 'turbo_module.total_duration_ms';

/**
 * Search name for {@link attributes.TURBO_MODULE_TOTAL_ERROR_COUNT}. `turbo_module.total_error_count`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__ERROR__COUNT} (`react_native.module.error.count`) instead
 */
export const SEARCH_TURBO_MODULE__TOTAL_ERROR_COUNT = 'turbo_module.total_error_count';

/**
 * Search name for {@link attributes.TURBO_MODULE_UNIQUE_METHODS}. `turbo_module.unique_methods`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__CALL__DISTINCT_COUNT} (`react_native.module.call.distinct_count`) instead
 */
export const SEARCH_TURBO_MODULE__UNIQUE_METHODS = 'turbo_module.unique_methods';

/**
 * Search name for {@link attributes.TURBO_MODULES_TOTAL_CALL_COUNT}. `turbo_modules.total_call_count`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__CALL__COUNT} (`react_native.module.call.count`) instead
 */
export const SEARCH_TURBO_MODULES__TOTAL_CALL_COUNT = 'turbo_modules.total_call_count';

/**
 * Search name for {@link attributes.REACT_NATIVE_MODULE_DURATION_TOTAL}. `turbo_modules.total_duration_ms`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__DURATION__TOTAL} (`react_native.module.duration.total`) instead
 */
export const SEARCH_TURBO_MODULES__TOTAL_DURATION_MS = 'turbo_modules.total_duration_ms';

/**
 * Search name for {@link attributes.TURBO_MODULES_TOTAL_ERROR_COUNT}. `turbo_modules.total_error_count`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__ERROR__COUNT} (`react_native.module.error.count`) instead
 */
export const SEARCH_TURBO_MODULES__TOTAL_ERROR_COUNT = 'turbo_modules.total_error_count';

/**
 * Search name for {@link attributes.TURBO_MODULES_UNIQUE_METHODS}. `turbo_modules.unique_methods`
 *
 * @deprecated Use {@link SEARCH_REACT_NATIVE__MODULE__CALL__DISTINCT_COUNT} (`react_native.module.call.distinct_count`) instead
 */
export const SEARCH_TURBO_MODULES__UNIQUE_METHODS = 'turbo_modules.unique_methods';

/**
 * Search name for {@link attributes.TYPE}. `type`
 */
export const SEARCH_TYPE = 'type';

/**
 * Search name for {@link attributes.UI_COMPONENT_NAME}. `ui.component_name`
 */
export const SEARCH_UI__COMPONENT_NAME = 'ui.component_name';

/**
 * Search name for {@link attributes.UI_CONTRIBUTES_TO_TTFD}. `ui.contributes_to_ttfd`
 */
export const SEARCH_UI__CONTRIBUTES_TO_TTFD = 'ui.contributes_to_ttfd';

/**
 * Search name for {@link attributes.UI_CONTRIBUTES_TO_TTID}. `ui.contributes_to_ttid`
 */
export const SEARCH_UI__CONTRIBUTES_TO_TTID = 'ui.contributes_to_ttid';

/**
 * Search name for {@link attributes.UI_ELEMENT_HEIGHT}. `ui.element.height`
 */
export const SEARCH_UI__ELEMENT__HEIGHT = 'ui.element.height';

/**
 * Search name for {@link attributes.UI_ELEMENT_ID}. `ui.element.id`
 */
export const SEARCH_UI__ELEMENT__ID = 'ui.element.id';

/**
 * Search name for {@link attributes.UI_ELEMENT_IDENTIFIER}. `ui.element.identifier`
 */
export const SEARCH_UI__ELEMENT__IDENTIFIER = 'ui.element.identifier';

/**
 * Search name for {@link attributes.UI_ELEMENT_LOAD_TIME}. `ui.element.load_time`
 */
export const SEARCH_UI__ELEMENT__LOAD_TIME = 'ui.element.load_time';

/**
 * Search name for {@link attributes.UI_ELEMENT_PAINT_TYPE}. `ui.element.paint_type`
 */
export const SEARCH_UI__ELEMENT__PAINT_TYPE = 'ui.element.paint_type';

/**
 * Search name for {@link attributes.UI_ELEMENT_RENDER_TIME}. `ui.element.render_time`
 */
export const SEARCH_UI__ELEMENT__RENDER_TIME = 'ui.element.render_time';

/**
 * Search name for {@link attributes.UI_ELEMENT_TYPE}. `ui.element.type`
 */
export const SEARCH_UI__ELEMENT__TYPE = 'ui.element.type';

/**
 * Search name for {@link attributes.UI_ELEMENT_URL}. `ui.element.url`
 */
export const SEARCH_UI__ELEMENT__URL = 'ui.element.url';

/**
 * Search name for {@link attributes.UI_ELEMENT_WIDTH}. `ui.element.width`
 */
export const SEARCH_UI__ELEMENT__WIDTH = 'ui.element.width';

/**
 * Search name for {@link attributes.URL}. `url`
 *
 * @deprecated Use {@link SEARCH_URL__FULL} (`url.full`) instead
 */
export const SEARCH_URL = 'url';

/**
 * Search name for {@link attributes.URL_DOMAIN}. `url.domain`
 */
export const SEARCH_URL__DOMAIN = 'url.domain';

/**
 * Search name for {@link attributes.URL_FRAGMENT}. `url.fragment`
 */
export const SEARCH_URL__FRAGMENT = 'url.fragment';

/**
 * Search name for {@link attributes.URL_FULL}. `url.full`
 */
export const SEARCH_URL__FULL = 'url.full';

/**
 * Search name for {@link attributes.URL_PATH}. `url.path`
 */
export const SEARCH_URL__PATH = 'url.path';

/**
 * Search name for {@link attributes.URL_PATH_PARAMETER_KEY}. `url.path.parameter.<key>`
 */
export const SEARCH_URL__PATH__PARAMETER__KEY = 'url.path.parameter.<key>';

/**
 * Search name for {@link attributes.URL_PATH_PARAMS_KEY}. `url.path.params.<key>`
 *
 * @deprecated Use {@link SEARCH_URL__PATH__PARAMETER__KEY} (`url.path.parameter.<key>`) instead
 */
export const SEARCH_URL__PATH__PARAMS__KEY = 'url.path.params.<key>';

/**
 * Search name for {@link attributes.URL_PORT}. `url.port`
 */
export const SEARCH_URL__PORT = 'url.port';

/**
 * Search name for {@link attributes.URL_QUERY}. `url.query`
 */
export const SEARCH_URL__QUERY = 'url.query';

/**
 * Search name for {@link attributes.URL_SAME_ORIGIN}. `url.same_origin`
 *
 * @deprecated Use {@link SEARCH_HTTP__REQUEST__SAME_ORIGIN} (`http.request.same_origin`) instead
 */
export const SEARCH_URL__SAME_ORIGIN = 'url.same_origin';

/**
 * Search name for {@link attributes.URL_SCHEME}. `url.scheme`
 */
export const SEARCH_URL__SCHEME = 'url.scheme';

/**
 * Search name for {@link attributes.URL_TEMPLATE}. `url.template`
 */
export const SEARCH_URL__TEMPLATE = 'url.template';

/**
 * Search name for {@link attributes.SENTRY_USER}. `user`
 */
export const SEARCH_USER = 'user';

/**
 * Search name for {@link attributes.USER_EMAIL}. `user.email`
 */
export const SEARCH_USER__EMAIL = 'user.email';

/**
 * Search name for {@link attributes.USER_FULL_NAME}. `user.full_name`
 */
export const SEARCH_USER__FULL_NAME = 'user.full_name';

/**
 * Search name for {@link attributes.USER_GEO_CITY}. `user.geo.city`
 */
export const SEARCH_USER__GEO__CITY = 'user.geo.city';

/**
 * Search name for {@link attributes.USER_GEO_COUNTRY_CODE}. `user.geo.country_code`
 */
export const SEARCH_USER__GEO__COUNTRY_CODE = 'user.geo.country_code';

/**
 * Search name for {@link attributes.USER_GEO_REGION}. `user.geo.region`
 */
export const SEARCH_USER__GEO__REGION = 'user.geo.region';

/**
 * Search name for {@link attributes.USER_GEO_SUBDIVISION}. `user.geo.subdivision`
 */
export const SEARCH_USER__GEO__SUBDIVISION = 'user.geo.subdivision';

/**
 * Search name for {@link attributes.USER_GEO_SUBREGION}. `user.geo.subregion`
 */
export const SEARCH_USER__GEO__SUBREGION = 'user.geo.subregion';

/**
 * Search name for {@link attributes.USER_HASH}. `user.hash`
 */
export const SEARCH_USER__HASH = 'user.hash';

/**
 * Search name for {@link attributes.USER_ID}. `user.id`
 */
export const SEARCH_USER__ID = 'user.id';

/**
 * Search name for {@link attributes.SENTRY_USER_IP}. `user.ip`
 */
export const SEARCH_USER__IP = 'user.ip';

/**
 * Search name for {@link attributes.USER_IP_ADDRESS}. `user.ip_address`
 */
export const SEARCH_USER__IP_ADDRESS = 'user.ip_address';

/**
 * Search name for {@link attributes.USER_NAME}. `user.name`
 */
export const SEARCH_USER__NAME = 'user.name';

/**
 * Search name for {@link attributes.USER_ROLES}. `user.roles`
 */
export const SEARCH_USER__ROLES = 'user.roles';

/**
 * Search name for {@link attributes.SENTRY_USER_USERNAME}. `user.username`
 */
export const SEARCH_USER__USERNAME = 'user.username';

/**
 * Search name for {@link attributes.USER_AGENT_ORIGINAL}. `user_agent.original`
 */
export const SEARCH_USER_AGENT__ORIGINAL = 'user_agent.original';

/**
 * Search name for {@link attributes.VERCEL_AI_SETTINGS_CONTEXT_KEY}. `vercel.ai.settings.context.<key>`
 */
export const SEARCH_VERCEL__AI__SETTINGS__CONTEXT__KEY = 'vercel.ai.settings.context.<key>';

/**
 * Search name for {@link attributes.VERCEL_AI_TELEMETRY_METADATA_KEY}. `vercel.ai.telemetry.metadata.<key>`
 */
export const SEARCH_VERCEL__AI__TELEMETRY__METADATA__KEY = 'vercel.ai.telemetry.metadata.<key>';

/**
 * Search name for {@link attributes.VERCEL_AI_TOOL_CALL_CONTEXT_KEY}. `vercel.ai.tool_call.context.<key>`
 */
export const SEARCH_VERCEL__AI__TOOL_CALL__CONTEXT__KEY = 'vercel.ai.tool_call.context.<key>';

/**
 * Search name for {@link attributes.VERCEL_BRANCH}. `vercel.branch`
 */
export const SEARCH_VERCEL__BRANCH = 'vercel.branch';

/**
 * Search name for {@link attributes.VERCEL_BUILD_ID}. `vercel.build_id`
 */
export const SEARCH_VERCEL__BUILD_ID = 'vercel.build_id';

/**
 * Search name for {@link attributes.VERCEL_DEPLOYMENT_ID}. `vercel.deployment_id`
 */
export const SEARCH_VERCEL__DEPLOYMENT_ID = 'vercel.deployment_id';

/**
 * Search name for {@link attributes.VERCEL_DESTINATION}. `vercel.destination`
 */
export const SEARCH_VERCEL__DESTINATION = 'vercel.destination';

/**
 * Search name for {@link attributes.VERCEL_EDGE_TYPE}. `vercel.edge_type`
 */
export const SEARCH_VERCEL__EDGE_TYPE = 'vercel.edge_type';

/**
 * Search name for {@link attributes.VERCEL_ENTRYPOINT}. `vercel.entrypoint`
 */
export const SEARCH_VERCEL__ENTRYPOINT = 'vercel.entrypoint';

/**
 * Search name for {@link attributes.VERCEL_EXECUTION_REGION}. `vercel.execution_region`
 */
export const SEARCH_VERCEL__EXECUTION_REGION = 'vercel.execution_region';

/**
 * Search name for {@link attributes.VERCEL_ID}. `vercel.id`
 */
export const SEARCH_VERCEL__ID = 'vercel.id';

/**
 * Search name for {@link attributes.VERCEL_JA3_DIGEST}. `vercel.ja3_digest`
 */
export const SEARCH_VERCEL__JA3_DIGEST = 'vercel.ja3_digest';

/**
 * Search name for {@link attributes.VERCEL_JA4_DIGEST}. `vercel.ja4_digest`
 */
export const SEARCH_VERCEL__JA4_DIGEST = 'vercel.ja4_digest';

/**
 * Search name for {@link attributes.VERCEL_LOG_TYPE}. `vercel.log_type`
 */
export const SEARCH_VERCEL__LOG_TYPE = 'vercel.log_type';

/**
 * Search name for {@link attributes.VERCEL_PATH}. `vercel.path`
 */
export const SEARCH_VERCEL__PATH = 'vercel.path';

/**
 * Search name for {@link attributes.VERCEL_PROJECT_ID}. `vercel.project_id`
 */
export const SEARCH_VERCEL__PROJECT_ID = 'vercel.project_id';

/**
 * Search name for {@link attributes.VERCEL_PROJECT_NAME}. `vercel.project_name`
 */
export const SEARCH_VERCEL__PROJECT_NAME = 'vercel.project_name';

/**
 * Search name for {@link attributes.VERCEL_PROXY_CACHE_ID}. `vercel.proxy.cache_id`
 */
export const SEARCH_VERCEL__PROXY__CACHE_ID = 'vercel.proxy.cache_id';

/**
 * Search name for {@link attributes.VERCEL_PROXY_CLIENT_IP}. `vercel.proxy.client_ip`
 */
export const SEARCH_VERCEL__PROXY__CLIENT_IP = 'vercel.proxy.client_ip';

/**
 * Search name for {@link attributes.VERCEL_PROXY_HOST}. `vercel.proxy.host`
 */
export const SEARCH_VERCEL__PROXY__HOST = 'vercel.proxy.host';

/**
 * Search name for {@link attributes.VERCEL_PROXY_LAMBDA_REGION}. `vercel.proxy.lambda_region`
 */
export const SEARCH_VERCEL__PROXY__LAMBDA_REGION = 'vercel.proxy.lambda_region';

/**
 * Search name for {@link attributes.VERCEL_PROXY_METHOD}. `vercel.proxy.method`
 */
export const SEARCH_VERCEL__PROXY__METHOD = 'vercel.proxy.method';

/**
 * Search name for {@link attributes.VERCEL_PROXY_PATH}. `vercel.proxy.path`
 */
export const SEARCH_VERCEL__PROXY__PATH = 'vercel.proxy.path';

/**
 * Search name for {@link attributes.VERCEL_PROXY_PATH_TYPE}. `vercel.proxy.path_type`
 */
export const SEARCH_VERCEL__PROXY__PATH_TYPE = 'vercel.proxy.path_type';

/**
 * Search name for {@link attributes.VERCEL_PROXY_PATH_TYPE_VARIANT}. `vercel.proxy.path_type_variant`
 */
export const SEARCH_VERCEL__PROXY__PATH_TYPE_VARIANT = 'vercel.proxy.path_type_variant';

/**
 * Search name for {@link attributes.VERCEL_PROXY_REFERER}. `vercel.proxy.referer`
 */
export const SEARCH_VERCEL__PROXY__REFERER = 'vercel.proxy.referer';

/**
 * Search name for {@link attributes.VERCEL_PROXY_REGION}. `vercel.proxy.region`
 */
export const SEARCH_VERCEL__PROXY__REGION = 'vercel.proxy.region';

/**
 * Search name for {@link attributes.VERCEL_PROXY_RESPONSE_BYTE_SIZE}. `vercel.proxy.response_byte_size`
 */
export const SEARCH_VERCEL__PROXY__RESPONSE_BYTE_SIZE = 'vercel.proxy.response_byte_size';

/**
 * Search name for {@link attributes.VERCEL_PROXY_SCHEME}. `vercel.proxy.scheme`
 */
export const SEARCH_VERCEL__PROXY__SCHEME = 'vercel.proxy.scheme';

/**
 * Search name for {@link attributes.VERCEL_PROXY_STATUS_CODE}. `vercel.proxy.status_code`
 */
export const SEARCH_VERCEL__PROXY__STATUS_CODE = 'vercel.proxy.status_code';

/**
 * Search name for {@link attributes.VERCEL_PROXY_TIMESTAMP}. `vercel.proxy.timestamp`
 */
export const SEARCH_VERCEL__PROXY__TIMESTAMP = 'vercel.proxy.timestamp';

/**
 * Search name for {@link attributes.VERCEL_PROXY_USER_AGENT}. `vercel.proxy.user_agent`
 */
export const SEARCH_VERCEL__PROXY__USER_AGENT = 'vercel.proxy.user_agent';

/**
 * Search name for {@link attributes.VERCEL_PROXY_VERCEL_CACHE}. `vercel.proxy.vercel_cache`
 */
export const SEARCH_VERCEL__PROXY__VERCEL_CACHE = 'vercel.proxy.vercel_cache';

/**
 * Search name for {@link attributes.VERCEL_PROXY_VERCEL_ID}. `vercel.proxy.vercel_id`
 */
export const SEARCH_VERCEL__PROXY__VERCEL_ID = 'vercel.proxy.vercel_id';

/**
 * Search name for {@link attributes.VERCEL_PROXY_WAF_ACTION}. `vercel.proxy.waf_action`
 */
export const SEARCH_VERCEL__PROXY__WAF_ACTION = 'vercel.proxy.waf_action';

/**
 * Search name for {@link attributes.VERCEL_PROXY_WAF_RULE_ID}. `vercel.proxy.waf_rule_id`
 */
export const SEARCH_VERCEL__PROXY__WAF_RULE_ID = 'vercel.proxy.waf_rule_id';

/**
 * Search name for {@link attributes.VERCEL_REQUEST_ID}. `vercel.request_id`
 */
export const SEARCH_VERCEL__REQUEST_ID = 'vercel.request_id';

/**
 * Search name for {@link attributes.VERCEL_SOURCE}. `vercel.source`
 */
export const SEARCH_VERCEL__SOURCE = 'vercel.source';

/**
 * Search name for {@link attributes.VERCEL_STATUS_CODE}. `vercel.status_code`
 */
export const SEARCH_VERCEL__STATUS_CODE = 'vercel.status_code';

/**
 * Search name for {@link attributes.WEBSOCKET_EVENT_NAME}. `websocket.event.name`
 */
export const SEARCH_WEBSOCKET__EVENT__NAME = 'websocket.event.name';

/**
 * Search name for {@link attributes.WEBSOCKET_NAMESPACE}. `websocket.namespace`
 */
export const SEARCH_WEBSOCKET__NAMESPACE = 'websocket.namespace';

export type AttributeSearchName =
  | typeof SEARCH_ADDRESS
  | typeof SEARCH_AI__CITATIONS
  | typeof SEARCH_AI__COMPLETION_TOKENS__USED
  | typeof SEARCH_AI__DOCUMENTS
  | typeof SEARCH_AI__FINISH_REASON
  | typeof SEARCH_AI__FREQUENCY_PENALTY
  | typeof SEARCH_AI__FUNCTION_CALL
  | typeof SEARCH_AI__GENERATION_ID
  | typeof SEARCH_AI__INPUT_MESSAGES
  | typeof SEARCH_AI__IS_SEARCH_REQUIRED
  | typeof SEARCH_AI__METADATA
  | typeof SEARCH_AI__MODEL__ID
  | typeof SEARCH_AI__MODEL__PROVIDER
  | typeof SEARCH_AI__MODEL_ID
  | typeof SEARCH_AI__PIPELINE__NAME
  | typeof SEARCH_AI__PREAMBLE
  | typeof SEARCH_AI__PRESENCE_PENALTY
  | typeof SEARCH_AI__PROMPT
  | typeof SEARCH_AI__PROMPT__MESSAGES
  | typeof SEARCH_AI__PROMPT__TOOLS
  | typeof SEARCH_AI__PROMPT_TOKENS__USED
  | typeof SEARCH_AI__RAW_PROMPTING
  | typeof SEARCH_AI__RESPONSE__ID
  | typeof SEARCH_AI__RESPONSE__MODEL
  | typeof SEARCH_AI__RESPONSE__OBJECT
  | typeof SEARCH_AI__RESPONSE__TEXT
  | typeof SEARCH_AI__RESPONSE__TIMESTAMP
  | typeof SEARCH_AI__RESPONSE__TOOLCALLS
  | typeof SEARCH_AI__RESPONSE_FORMAT
  | typeof SEARCH_AI__RESPONSES
  | typeof SEARCH_AI__SCHEMA
  | typeof SEARCH_AI__SEARCH_QUERIES
  | typeof SEARCH_AI__SEARCH_RESULTS
  | typeof SEARCH_AI__SEED
  | typeof SEARCH_AI__STREAMING
  | typeof SEARCH_AI__TAGS
  | typeof SEARCH_AI__TEMPERATURE
  | typeof SEARCH_AI__TEXTS
  | typeof SEARCH_AI__TOOLCALL__ARGS
  | typeof SEARCH_AI__TOOLCALL__RESULT
  | typeof SEARCH_AI__TOOL_CALLS
  | typeof SEARCH_AI__TOOLS
  | typeof SEARCH_AI__TOP_K
  | typeof SEARCH_AI__TOP_P
  | typeof SEARCH_AI__TOTAL_COST
  | typeof SEARCH_AI__TOTAL_TOKENS__USED
  | typeof SEARCH_AI__USAGE__TOKENS
  | typeof SEARCH_AI__VALUES
  | typeof SEARCH_AI__WARNINGS
  | typeof SEARCH_ANGULAR__VERSION
  | typeof SEARCH_ANTHROPIC__TOOL_RESULT__CONTENT
  | typeof SEARCH_APP__APP_BUILD
  | typeof SEARCH_APP__APP_IDENTIFIER
  | typeof SEARCH_APP__APP_NAME
  | typeof SEARCH_APP__APP_START_TIME
  | typeof SEARCH_APP__APP_VERSION
  | typeof SEARCH_APP__BUILD
  | typeof SEARCH_APP__IDENTIFIER
  | typeof SEARCH_APP__IN_FOREGROUND
  | typeof SEARCH_APP__NAME
  | typeof SEARCH_APP__START_PHASE
  | typeof SEARCH_APP__START_TIME
  | typeof SEARCH_APP__VERSION
  | typeof SEARCH_APP__VITALS__FRAMES__DELAY__VALUE
  | typeof SEARCH_APP__VITALS__FRAMES__FROZEN__COUNT
  | typeof SEARCH_APP__VITALS__FRAMES__FROZEN__RATE
  | typeof SEARCH_APP__VITALS__FRAMES__SLOW__COUNT
  | typeof SEARCH_APP__VITALS__FRAMES__SLOW__RATE
  | typeof SEARCH_APP__VITALS__FRAMES__TOTAL__COUNT
  | typeof SEARCH_APP__VITALS__STALL__DURATION
  | typeof SEARCH_APP__VITALS__STALL__PERCENTAGE
  | typeof SEARCH_APP__VITALS__START__COLD__VALUE
  | typeof SEARCH_APP__VITALS__START__PREWARMED
  | typeof SEARCH_APP__VITALS__START__REASON
  | typeof SEARCH_APP__VITALS__START__SCREEN
  | typeof SEARCH_APP__VITALS__START__TYPE
  | typeof SEARCH_APP__VITALS__START__WARM__VALUE
  | typeof SEARCH_APP__VITALS__TTFD__VALUE
  | typeof SEARCH_APP__VITALS__TTID__VALUE
  | typeof SEARCH_APP_START_COLD
  | typeof SEARCH_APP_START_TYPE
  | typeof SEARCH_APP_START_WARM
  | typeof SEARCH_ART__GC__BLOCKING_COUNT
  | typeof SEARCH_ART__GC__BLOCKING_TIME
  | typeof SEARCH_ART__GC__PRE_OOME_COUNT
  | typeof SEARCH_ART__GC__TOTAL_COUNT
  | typeof SEARCH_ART__GC__TOTAL_TIME
  | typeof SEARCH_ART__GC__WAITING_TIME
  | typeof SEARCH_ART__MEMORY__FREE
  | typeof SEARCH_ART__MEMORY__FREE_UNTIL_GC
  | typeof SEARCH_ART__MEMORY__FREE_UNTIL_OOME
  | typeof SEARCH_ART__MEMORY__MAX
  | typeof SEARCH_ART__MEMORY__TOTAL
  | typeof SEARCH_AWS__CLOUDWATCH__LOGS__LOG_GROUP
  | typeof SEARCH_AWS__CLOUDWATCH__LOGS__LOG_STREAM
  | typeof SEARCH_AWS__CLOUDWATCH__LOGS__URL
  | typeof SEARCH_AWS__DYNAMODB__ATTRIBUTE_DEFINITIONS
  | typeof SEARCH_AWS__DYNAMODB__ATTRIBUTES_TO_GET
  | typeof SEARCH_AWS__DYNAMODB__CONSISTENT_READ
  | typeof SEARCH_AWS__DYNAMODB__CONSUMED_CAPACITY
  | typeof SEARCH_AWS__DYNAMODB__COUNT
  | typeof SEARCH_AWS__DYNAMODB__EXCLUSIVE_START_TABLE
  | typeof SEARCH_AWS__DYNAMODB__GLOBAL_SECONDARY_INDEX_UPDATES
  | typeof SEARCH_AWS__DYNAMODB__GLOBAL_SECONDARY_INDEXES
  | typeof SEARCH_AWS__DYNAMODB__INDEX_NAME
  | typeof SEARCH_AWS__DYNAMODB__ITEM_COLLECTION_METRICS
  | typeof SEARCH_AWS__DYNAMODB__LIMIT
  | typeof SEARCH_AWS__DYNAMODB__LOCAL_SECONDARY_INDEXES
  | typeof SEARCH_AWS__DYNAMODB__PROJECTION
  | typeof SEARCH_AWS__DYNAMODB__PROVISIONED_READ_CAPACITY
  | typeof SEARCH_AWS__DYNAMODB__PROVISIONED_WRITE_CAPACITY
  | typeof SEARCH_AWS__DYNAMODB__SCAN_FORWARD
  | typeof SEARCH_AWS__DYNAMODB__SCANNED_COUNT
  | typeof SEARCH_AWS__DYNAMODB__SEGMENT
  | typeof SEARCH_AWS__DYNAMODB__SELECT
  | typeof SEARCH_AWS__DYNAMODB__TABLE_COUNT
  | typeof SEARCH_AWS__DYNAMODB__TABLE_NAMES
  | typeof SEARCH_AWS__DYNAMODB__TOTAL_SEGMENTS
  | typeof SEARCH_AWS__EXTENDED_REQUEST_ID
  | typeof SEARCH_AWS__KINESIS__STREAM__NAME
  | typeof SEARCH_AWS__KINESIS__STREAM_NAME
  | typeof SEARCH_AWS__LAMBDA__AWS_REQUEST_ID
  | typeof SEARCH_AWS__LAMBDA__EXECUTION_DURATION_IN_MILLIS
  | typeof SEARCH_AWS__LAMBDA__FUNCTION_NAME
  | typeof SEARCH_AWS__LAMBDA__FUNCTION_VERSION
  | typeof SEARCH_AWS__LAMBDA__INITIALIZATION_TYPE
  | typeof SEARCH_AWS__LAMBDA__INVOKED_ARN
  | typeof SEARCH_AWS__LAMBDA__INVOKED_FUNCTION_ARN
  | typeof SEARCH_AWS__LAMBDA__REMAINING_TIME_IN_MILLIS
  | typeof SEARCH_AWS__LAMBDA__RESOURCE_MAPPING__ID
  | typeof SEARCH_AWS__LAMBDA__TARGET_FUNCTION__NAME
  | typeof SEARCH_AWS__LAMBDA__WEB__ENDPOINT_NAME
  | typeof SEARCH_AWS__LOG__GROUP__NAMES
  | typeof SEARCH_AWS__LOG__STREAM__NAMES
  | typeof SEARCH_AWS__OPERATION_NAME
  | typeof SEARCH_AWS__REQUEST__EXTENDED_ID
  | typeof SEARCH_AWS__REQUEST__ID
  | typeof SEARCH_AWS__REQUEST__URL
  | typeof SEARCH_AWS__REQUEST_ID
  | typeof SEARCH_AWS__S3__BUCKET
  | typeof SEARCH_AWS__S3__COPY_SOURCE
  | typeof SEARCH_AWS__S3__DELETE
  | typeof SEARCH_AWS__S3__KEY
  | typeof SEARCH_AWS__S3__PART_NUMBER
  | typeof SEARCH_AWS__S3__UPLOAD_ID
  | typeof SEARCH_AWS__SECRETSMANAGER__SECRET__ARN
  | typeof SEARCH_AWS__SECRETSMANAGER__SECRET__NAME
  | typeof SEARCH_AWS__SNS__TOPIC__ARN
  | typeof SEARCH_AWS__SQS__QUEUE__URL
  | typeof SEARCH_AWS__STEP_FUNCTIONS__ACTIVITY__ARN
  | typeof SEARCH_AWS__STEP_FUNCTIONS__ACTIVITY__NAME
  | typeof SEARCH_AWS__STEP_FUNCTIONS__EXECUTION__ARN
  | typeof SEARCH_AWS__STEP_FUNCTIONS__STATE_MACHINE__ARN
  | typeof SEARCH_AWS__STEP_FUNCTIONS__STATE_MACHINE__NAME
  | typeof SEARCH_AWS_REGION
  | typeof SEARCH_BLOCKED_MAIN_THREAD
  | typeof SEARCH_BROWSER__BFCACHE__FRAME
  | typeof SEARCH_BROWSER__BFCACHE__NOT_RESTORED_REASON_COUNT
  | typeof SEARCH_BROWSER__BFCACHE__OUTCOME
  | typeof SEARCH_BROWSER__BFCACHE__REASON
  | typeof SEARCH_BROWSER__NAME
  | typeof SEARCH_BROWSER__NAVIGATION__ID
  | typeof SEARCH_BROWSER__NAVIGATION__TYPE
  | typeof SEARCH_BROWSER__PAINT__TYPE
  | typeof SEARCH_BROWSER__PERFORMANCE__NAVIGATION__ACTIVATION_START
  | typeof SEARCH_BROWSER__PERFORMANCE__TIME_ORIGIN
  | typeof SEARCH_BROWSER__REPORT__BLOCKED_URL
  | typeof SEARCH_BROWSER__REPORT__COOP__EFFECTIVE_POLICY
  | typeof SEARCH_BROWSER__REPORT__COOP__INITIAL_POPUP_URL
  | typeof SEARCH_BROWSER__REPORT__COOP__NEXT_RESPONSE_URL
  | typeof SEARCH_BROWSER__REPORT__COOP__OPENEE_URL
  | typeof SEARCH_BROWSER__REPORT__COOP__OPENER_URL
  | typeof SEARCH_BROWSER__REPORT__COOP__OTHER_DOCUMENT_URL
  | typeof SEARCH_BROWSER__REPORT__COOP__PREVIOUS_RESPONSE_URL
  | typeof SEARCH_BROWSER__REPORT__COOP__PROPERTY
  | typeof SEARCH_BROWSER__REPORT__CSP__EFFECTIVE_DIRECTIVE
  | typeof SEARCH_BROWSER__REPORT__CSP__ORIGINAL_POLICY
  | typeof SEARCH_BROWSER__REPORT__CSP__SAMPLE
  | typeof SEARCH_BROWSER__REPORT__DESTINATION
  | typeof SEARCH_BROWSER__REPORT__NEL__PHASE
  | typeof SEARCH_BROWSER__REPORT__NEL__SAMPLING_FRACTION
  | typeof SEARCH_BROWSER__REPORT__REPORT_ONLY
  | typeof SEARCH_BROWSER__REPORT__SUBTYPE
  | typeof SEARCH_BROWSER__REPORT__TYPE
  | typeof SEARCH_BROWSER__SCRIPT__INVOKER
  | typeof SEARCH_BROWSER__SCRIPT__INVOKER_TYPE
  | typeof SEARCH_BROWSER__SCRIPT__SOURCE_CHAR_POSITION
  | typeof SEARCH_BROWSER__VERSION
  | typeof SEARCH_BROWSER__WEB_VITAL__CLS__REPORT_EVENT
  | typeof SEARCH_BROWSER__WEB_VITAL__CLS__SOURCE__KEY
  | typeof SEARCH_BROWSER__WEB_VITAL__CLS__VALUE
  | typeof SEARCH_BROWSER__WEB_VITAL__FCP__VALUE
  | typeof SEARCH_BROWSER__WEB_VITAL__FP__VALUE
  | typeof SEARCH_BROWSER__WEB_VITAL__INP__INPUT_DELAY
  | typeof SEARCH_BROWSER__WEB_VITAL__INP__INTERACTION_TYPE
  | typeof SEARCH_BROWSER__WEB_VITAL__INP__PRESENTATION_DELAY
  | typeof SEARCH_BROWSER__WEB_VITAL__INP__PROCESSING_DURATION
  | typeof SEARCH_BROWSER__WEB_VITAL__INP__TARGET
  | typeof SEARCH_BROWSER__WEB_VITAL__INP__VALUE
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__ELEMENT
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__ELEMENT_RENDER_DELAY
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__ID
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__LOAD_TIME
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__RENDER_TIME
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__REPORT_EVENT
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__RESOURCE_LOAD_DELAY
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__RESOURCE_LOAD_DURATION
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__SIZE
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__URL
  | typeof SEARCH_BROWSER__WEB_VITAL__LCP__VALUE
  | typeof SEARCH_BROWSER__WEB_VITAL__TTFB__REQUEST_TIME
  | typeof SEARCH_BROWSER__WEB_VITAL__TTFB__VALUE
  | typeof SEARCH_CACHE__HIT
  | typeof SEARCH_CACHE__ITEM_AGE
  | typeof SEARCH_CACHE__ITEM_SIZE
  | typeof SEARCH_CACHE__KEY
  | typeof SEARCH_CACHE__OPERATION
  | typeof SEARCH_CACHE__TAGS
  | typeof SEARCH_CACHE__TTL
  | typeof SEARCH_CACHE__WRITE
  | typeof SEARCH_CHANNEL
  | typeof SEARCH_CLIENT__ADDRESS
  | typeof SEARCH_CLIENT__AS__NUMBER
  | typeof SEARCH_CLIENT__AS__ORGANIZATION
  | typeof SEARCH_CLIENT__PORT
  | typeof SEARCH_CLIENT_SAMPLE_RATE
  | typeof SEARCH_CLOUD__ACCOUNT__ID
  | typeof SEARCH_CLOUD__AVAILABILITY_ZONE
  | typeof SEARCH_CLOUD__PLATFORM
  | typeof SEARCH_CLOUD__PROVIDER
  | typeof SEARCH_CLOUD__REGION
  | typeof SEARCH_CLOUD__RESOURCE_ID
  | typeof SEARCH_CLOUDFLARE__D1__DURATION
  | typeof SEARCH_CLOUDFLARE__D1__QUERY_TYPE
  | typeof SEARCH_CLOUDFLARE__D1__ROWS_READ
  | typeof SEARCH_CLOUDFLARE__D1__ROWS_WRITTEN
  | typeof SEARCH_CLOUDFLARE__DURABLE_OBJECT__QUERY__BINDINGS
  | typeof SEARCH_CLOUDFLARE__DURABLE_OBJECT__RESPONSE__ROWS_READ
  | typeof SEARCH_CLOUDFLARE__DURABLE_OBJECT__RESPONSE__ROWS_WRITTEN
  | typeof SEARCH_CLOUDFLARE__R2__BUCKET
  | typeof SEARCH_CLOUDFLARE__R2__OPERATION
  | typeof SEARCH_CLOUDFLARE__R2__REQUEST__DELIMITER
  | typeof SEARCH_CLOUDFLARE__R2__REQUEST__KEY
  | typeof SEARCH_CLOUDFLARE__R2__REQUEST__PART_NUMBER
  | typeof SEARCH_CLOUDFLARE__R2__REQUEST__PREFIX
  | typeof SEARCH_CLOUDFLARE__WORKFLOW__ATTEMPT
  | typeof SEARCH_CLOUDFLARE__WORKFLOW__RETRIES__BACKOFF
  | typeof SEARCH_CLOUDFLARE__WORKFLOW__RETRIES__DELAY
  | typeof SEARCH_CLOUDFLARE__WORKFLOW__RETRIES__LIMIT
  | typeof SEARCH_CLOUDFLARE__WORKFLOW__TIMEOUT
  | typeof SEARCH_CLS
  | typeof SEARCH_CLS__SOURCE__KEY
  | typeof SEARCH_CODE
  | typeof SEARCH_CODE__FILE__PATH
  | typeof SEARCH_CODE__FILEPATH
  | typeof SEARCH_CODE__FUNCTION
  | typeof SEARCH_CODE__FUNCTION__NAME
  | typeof SEARCH_CODE__LINE__NUMBER
  | typeof SEARCH_CODE__LINENO
  | typeof SEARCH_CODE__NAMESPACE
  | typeof SEARCH_CONNECTION__RTT
  | typeof SEARCH_CONNECTIONTYPE
  | typeof SEARCH_CULTURE__CALENDAR
  | typeof SEARCH_CULTURE__DISPLAY_NAME
  | typeof SEARCH_CULTURE__IS_24_HOUR_FORMAT
  | typeof SEARCH_CULTURE__LOCALE
  | typeof SEARCH_CULTURE__TIMEZONE
  | typeof SEARCH_DB__COLLECTION__NAME
  | typeof SEARCH_DB__CONNECTION_STRING
  | typeof SEARCH_DB__DRIVER__NAME
  | typeof SEARCH_DB__MONGODB__COLLECTION
  | typeof SEARCH_DB__NAME
  | typeof SEARCH_DB__NAMESPACE
  | typeof SEARCH_DB__OPERATION
  | typeof SEARCH_DB__OPERATION__BATCH__SIZE
  | typeof SEARCH_DB__OPERATION__NAME
  | typeof SEARCH_DB__PARAMS
  | typeof SEARCH_DB__QUERY__PARAMETER__KEY
  | typeof SEARCH_DB__QUERY__SUMMARY
  | typeof SEARCH_DB__QUERY__TEXT
  | typeof SEARCH_DB__REDIS__CONNECTION
  | typeof SEARCH_DB__REDIS__KEY
  | typeof SEARCH_DB__REDIS__PARAMETERS
  | typeof SEARCH_DB__RESPONSE__RETURNED_ROWS
  | typeof SEARCH_DB__RESPONSE__STATUS_CODE
  | typeof SEARCH_DB__SQL__BINDINGS
  | typeof SEARCH_DB__STATEMENT
  | typeof SEARCH_DB__STORED_PROCEDURE__NAME
  | typeof SEARCH_DB__SYSTEM
  | typeof SEARCH_DB__SYSTEM__NAME
  | typeof SEARCH_DB__USER
  | typeof SEARCH_DEVICE__ARCHS
  | typeof SEARCH_DEVICE__BATTERY_LEVEL
  | typeof SEARCH_DEVICE__BATTERY_TEMPERATURE
  | typeof SEARCH_DEVICE__BOOT_TIME
  | typeof SEARCH_DEVICE__BRAND
  | typeof SEARCH_DEVICE__CHARGING
  | typeof SEARCH_DEVICE__CHIPSET
  | typeof SEARCH_DEVICE__CLASS
  | typeof SEARCH_DEVICE__CONNECTION_TYPE
  | typeof SEARCH_DEVICE__CPU_DESCRIPTION
  | typeof SEARCH_DEVICE__EXTERNAL_FREE_STORAGE
  | typeof SEARCH_DEVICE__EXTERNAL_STORAGE_SIZE
  | typeof SEARCH_DEVICE__FAMILY
  | typeof SEARCH_DEVICE__FREE_MEMORY
  | typeof SEARCH_DEVICE__FREE_STORAGE
  | typeof SEARCH_DEVICE__ID
  | typeof SEARCH_DEVICE__LOCALE
  | typeof SEARCH_DEVICE__LOW_MEMORY
  | typeof SEARCH_DEVICE__LOW_POWER_MODE
  | typeof SEARCH_DEVICE__MANUFACTURER
  | typeof SEARCH_DEVICE__MEMORY__ESTIMATED_CAPACITY
  | typeof SEARCH_DEVICE__MEMORY_SIZE
  | typeof SEARCH_DEVICE__MODEL
  | typeof SEARCH_DEVICE__MODEL_ID
  | typeof SEARCH_DEVICE__NAME
  | typeof SEARCH_DEVICE__ONLINE
  | typeof SEARCH_DEVICE__ORIENTATION
  | typeof SEARCH_DEVICE__PROCESSOR_COUNT
  | typeof SEARCH_DEVICE__PROCESSOR_FREQUENCY
  | typeof SEARCH_DEVICE__SCREEN_DENSITY
  | typeof SEARCH_DEVICE__SCREEN_DPI
  | typeof SEARCH_DEVICE__SCREEN_HEIGHT_PIXELS
  | typeof SEARCH_DEVICE__SCREEN_WIDTH_PIXELS
  | typeof SEARCH_DEVICE__SIMULATOR
  | typeof SEARCH_DEVICE__STORAGE_SIZE
  | typeof SEARCH_DEVICE__THERMAL_STATE
  | typeof SEARCH_DEVICE__TIMEZONE
  | typeof SEARCH_DEVICE__USABLE_MEMORY
  | typeof SEARCH_DEVICEMEMORY
  | typeof SEARCH_DIST
  | typeof SEARCH_DJANGO__FUNCTION_NAME
  | typeof SEARCH_DJANGO__MIDDLEWARE_NAME
  | typeof SEARCH_EFFECTIVECONNECTIONTYPE
  | typeof SEARCH_ENVIRONMENT
  | typeof SEARCH_ERROR__TYPE
  | typeof SEARCH_EVENT__ID
  | typeof SEARCH_EVENT__NAME
  | typeof SEARCH_EXCEPTION__ESCAPED
  | typeof SEARCH_EXCEPTION__MESSAGE
  | typeof SEARCH_EXCEPTION__STACKTRACE
  | typeof SEARCH_EXCEPTION__TYPE
  | typeof SEARCH_FAAS__COLDSTART
  | typeof SEARCH_FAAS__CRON
  | typeof SEARCH_FAAS__DOCUMENT__COLLECTION
  | typeof SEARCH_FAAS__DOCUMENT__NAME
  | typeof SEARCH_FAAS__DOCUMENT__OPERATION
  | typeof SEARCH_FAAS__DOCUMENT__TIME
  | typeof SEARCH_FAAS__DURATION_IN_MS
  | typeof SEARCH_FAAS__ENTRY_POINT
  | typeof SEARCH_FAAS__EXECUTION
  | typeof SEARCH_FAAS__ID
  | typeof SEARCH_FAAS__IDENTITY
  | typeof SEARCH_FAAS__INSTANCE
  | typeof SEARCH_FAAS__INVOCATION_ID
  | typeof SEARCH_FAAS__INVOKED_NAME
  | typeof SEARCH_FAAS__INVOKED_PROVIDER
  | typeof SEARCH_FAAS__INVOKED_REGION
  | typeof SEARCH_FAAS__MAX_MEMORY
  | typeof SEARCH_FAAS__NAME
  | typeof SEARCH_FAAS__TIME
  | typeof SEARCH_FAAS__TRIGGER
  | typeof SEARCH_FAAS__VERSION
  | typeof SEARCH_FCP
  | typeof SEARCH_FILE__PATH
  | typeof SEARCH_FILE__SIZE
  | typeof SEARCH_FLAG__EVALUATION__KEY
  | typeof SEARCH_FP
  | typeof SEARCH_FRAMES__DELAY
  | typeof SEARCH_FRAMES__FROZEN
  | typeof SEARCH_FRAMES__SLOW
  | typeof SEARCH_FRAMES__TOTAL
  | typeof SEARCH_FRAMES_FROZEN_RATE
  | typeof SEARCH_FRAMES_SLOW_RATE
  | typeof SEARCH_FS_ERROR
  | typeof SEARCH_GCP__FUNCTION__CONTEXT__EVENT_ID
  | typeof SEARCH_GCP__FUNCTION__CONTEXT__EVENT_TYPE
  | typeof SEARCH_GCP__FUNCTION__CONTEXT__ID
  | typeof SEARCH_GCP__FUNCTION__CONTEXT__RESOURCE
  | typeof SEARCH_GCP__FUNCTION__CONTEXT__SOURCE
  | typeof SEARCH_GCP__FUNCTION__CONTEXT__SPECVERSION
  | typeof SEARCH_GCP__FUNCTION__CONTEXT__TIME
  | typeof SEARCH_GCP__FUNCTION__CONTEXT__TIMESTAMP
  | typeof SEARCH_GCP__FUNCTION__CONTEXT__TYPE
  | typeof SEARCH_GCP__PROJECT__ID
  | typeof SEARCH_GCP_REGION
  | typeof SEARCH_GEN_AI__AGENT__NAME
  | typeof SEARCH_GEN_AI__CONTEXT__UTILIZATION
  | typeof SEARCH_GEN_AI__CONTEXT__WINDOW_SIZE
  | typeof SEARCH_GEN_AI__CONVERSATION__ID
  | typeof SEARCH_GEN_AI__CONVERSATION__TITLE
  | typeof SEARCH_GEN_AI__COST__CACHE_CREATION__INPUT_TOKENS
  | typeof SEARCH_GEN_AI__COST__CACHE_READ__INPUT_TOKENS
  | typeof SEARCH_GEN_AI__COST__INPUT_TOKENS
  | typeof SEARCH_GEN_AI__COST__OUTPUT_TOKENS
  | typeof SEARCH_GEN_AI__COST__REASONING__OUTPUT_TOKENS
  | typeof SEARCH_GEN_AI__COST__TOTAL_TOKENS
  | typeof SEARCH_GEN_AI__EMBEDDINGS__INPUT
  | typeof SEARCH_GEN_AI__FUNCTION_ID
  | typeof SEARCH_GEN_AI__INPUT__MESSAGES
  | typeof SEARCH_GEN_AI__MEMORY__QUERY__TEXT
  | typeof SEARCH_GEN_AI__MEMORY__RECORD__COUNT
  | typeof SEARCH_GEN_AI__MEMORY__RECORD__ID
  | typeof SEARCH_GEN_AI__MEMORY__RECORDS
  | typeof SEARCH_GEN_AI__MEMORY__STORE__ID
  | typeof SEARCH_GEN_AI__OPERATION__NAME
  | typeof SEARCH_GEN_AI__OPERATION__TYPE
  | typeof SEARCH_GEN_AI__OUTPUT__MESSAGES
  | typeof SEARCH_GEN_AI__PIPELINE__NAME
  | typeof SEARCH_GEN_AI__PROMPT
  | typeof SEARCH_GEN_AI__PROMPT__NAME
  | typeof SEARCH_GEN_AI__PROMPT__VARIABLE__KEY
  | typeof SEARCH_GEN_AI__PROVIDER__NAME
  | typeof SEARCH_GEN_AI__REQUEST__AVAILABLE_TOOLS
  | typeof SEARCH_GEN_AI__REQUEST__FREQUENCY_PENALTY
  | typeof SEARCH_GEN_AI__REQUEST__MAX_TOKENS
  | typeof SEARCH_GEN_AI__REQUEST__MESSAGES
  | typeof SEARCH_GEN_AI__REQUEST__MODEL
  | typeof SEARCH_GEN_AI__REQUEST__PRESENCE_PENALTY
  | typeof SEARCH_GEN_AI__REQUEST__REASONING__LEVEL
  | typeof SEARCH_GEN_AI__REQUEST__SCHEMA
  | typeof SEARCH_GEN_AI__REQUEST__SEED
  | typeof SEARCH_GEN_AI__REQUEST__STOP_SEQUENCES
  | typeof SEARCH_GEN_AI__REQUEST__TEMPERATURE
  | typeof SEARCH_GEN_AI__REQUEST__TOP_K
  | typeof SEARCH_GEN_AI__REQUEST__TOP_P
  | typeof SEARCH_GEN_AI__RESPONSE__FINISH_REASON
  | typeof SEARCH_GEN_AI__RESPONSE__FINISH_REASONS
  | typeof SEARCH_GEN_AI__RESPONSE__ID
  | typeof SEARCH_GEN_AI__RESPONSE__MODEL
  | typeof SEARCH_GEN_AI__RESPONSE__OBJECT
  | typeof SEARCH_GEN_AI__RESPONSE__STREAMING
  | typeof SEARCH_GEN_AI__RESPONSE__TEXT
  | typeof SEARCH_GEN_AI__RESPONSE__TIME_TO_FIRST_CHUNK
  | typeof SEARCH_GEN_AI__RESPONSE__TIME_TO_FIRST_TOKEN
  | typeof SEARCH_GEN_AI__RESPONSE__TOKENS_PER_SECOND
  | typeof SEARCH_GEN_AI__RESPONSE__TOOL_CALLS
  | typeof SEARCH_GEN_AI__SYSTEM
  | typeof SEARCH_GEN_AI__SYSTEM__MESSAGE
  | typeof SEARCH_GEN_AI__SYSTEM_INSTRUCTIONS
  | typeof SEARCH_GEN_AI__TOOL__CALL__ARGUMENTS
  | typeof SEARCH_GEN_AI__TOOL__CALL__RESULT
  | typeof SEARCH_GEN_AI__TOOL__CALL__RESULT__SIZE
  | typeof SEARCH_GEN_AI__TOOL__DEFINITIONS
  | typeof SEARCH_GEN_AI__TOOL__DESCRIPTION
  | typeof SEARCH_GEN_AI__TOOL__INPUT
  | typeof SEARCH_GEN_AI__TOOL__MESSAGE
  | typeof SEARCH_GEN_AI__TOOL__NAME
  | typeof SEARCH_GEN_AI__TOOL__OUTPUT
  | typeof SEARCH_GEN_AI__TOOL__TYPE
  | typeof SEARCH_GEN_AI__USAGE__CACHE_CREATION__INPUT_TOKENS
  | typeof SEARCH_GEN_AI__USAGE__CACHE_CREATION_INPUT_TOKENS
  | typeof SEARCH_GEN_AI__USAGE__CACHE_READ__INPUT_TOKENS
  | typeof SEARCH_GEN_AI__USAGE__CACHE_READ_INPUT_TOKENS
  | typeof SEARCH_GEN_AI__USAGE__COMPLETION_TOKENS
  | typeof SEARCH_GEN_AI__USAGE__INPUT_TOKENS
  | typeof SEARCH_GEN_AI__USAGE__INPUT_TOKENS__CACHE_WRITE
  | typeof SEARCH_GEN_AI__USAGE__INPUT_TOKENS__CACHED
  | typeof SEARCH_GEN_AI__USAGE__OUTPUT_TOKENS
  | typeof SEARCH_GEN_AI__USAGE__OUTPUT_TOKENS__REASONING
  | typeof SEARCH_GEN_AI__USAGE__PROMPT_TOKENS
  | typeof SEARCH_GEN_AI__USAGE__REASONING__OUTPUT_TOKENS
  | typeof SEARCH_GEN_AI__USAGE__TOTAL_TOKENS
  | typeof SEARCH_GRAPHQL__DOCUMENT
  | typeof SEARCH_GRAPHQL__OPERATION__NAME
  | typeof SEARCH_GRAPHQL__OPERATION__TYPE
  | typeof SEARCH_GRAPHQL__PROCESSING__TYPE
  | typeof SEARCH_GRAPHQL__SOURCE
  | typeof SEARCH_GRPC__ERROR__BAD_REQUEST__FIELD_VIOLATIONS
  | typeof SEARCH_GRPC__ERROR__DEBUG_INFO__DETAIL
  | typeof SEARCH_GRPC__ERROR__DEBUG_INFO__STACK_ENTRIES
  | typeof SEARCH_GRPC__ERROR__ERROR_INFO__DOMAIN
  | typeof SEARCH_GRPC__ERROR__ERROR_INFO__METADATA__KEY
  | typeof SEARCH_GRPC__ERROR__ERROR_INFO__REASON
  | typeof SEARCH_GRPC__ERROR__PRECONDITION_FAILURE__VIOLATIONS
  | typeof SEARCH_GRPC__ERROR__QUOTA_FAILURE__VIOLATIONS
  | typeof SEARCH_GRPC__ERROR__RESOURCE_INFO__DESCRIPTION
  | typeof SEARCH_GRPC__ERROR__RESOURCE_INFO__OWNER
  | typeof SEARCH_GRPC__ERROR__RESOURCE_INFO__RESOURCE_NAME
  | typeof SEARCH_GRPC__ERROR__RESOURCE_INFO__RESOURCE_TYPE
  | typeof SEARCH_GRPC__ERROR__RETRY_INFO__RETRY_DELAY_MS
  | typeof SEARCH_HAPI__EXT__TYPE
  | typeof SEARCH_HAPI__PLUGIN__NAME
  | typeof SEARCH_HAPI__TYPE
  | typeof SEARCH_HARDWARECONCURRENCY
  | typeof SEARCH_HEROKU__DYNO__NAME
  | typeof SEARCH_HEROKU__ERROR__CODE
  | typeof SEARCH_HEROKU__ERROR__DESCRIPTION
  | typeof SEARCH_HEROKU__LOGPLEX__DRAIN_TOKEN
  | typeof SEARCH_HEROKU__ROUTER__CONNECT
  | typeof SEARCH_HEROKU__ROUTER__REQUEST_ID
  | typeof SEARCH_HEROKU__ROUTER__SERVICE
  | typeof SEARCH_HEROKU__SOURCE
  | typeof SEARCH_HTTP__CLIENT_IP
  | typeof SEARCH_HTTP__DECODED_RESPONSE_CONTENT_LENGTH
  | typeof SEARCH_HTTP__FLAVOR
  | typeof SEARCH_HTTP__FRAGMENT
  | typeof SEARCH_HTTP__HOST
  | typeof SEARCH_HTTP__METHOD
  | typeof SEARCH_HTTP__QUERY
  | typeof SEARCH_HTTP__REQUEST__BODY__DATA
  | typeof SEARCH_HTTP__REQUEST__BODY__DECODED_SIZE
  | typeof SEARCH_HTTP__REQUEST__BODY__SIZE
  | typeof SEARCH_HTTP__REQUEST__CONNECT_START
  | typeof SEARCH_HTTP__REQUEST__CONNECTION_END
  | typeof SEARCH_HTTP__REQUEST__DOMAIN_LOOKUP_END
  | typeof SEARCH_HTTP__REQUEST__DOMAIN_LOOKUP_START
  | typeof SEARCH_HTTP__REQUEST__DURATION
  | typeof SEARCH_HTTP__REQUEST__FETCH_START
  | typeof SEARCH_HTTP__REQUEST__HEADER__KEY
  | typeof SEARCH_HTTP__REQUEST__METHOD
  | typeof SEARCH_HTTP__REQUEST__REDIRECT_END
  | typeof SEARCH_HTTP__REQUEST__REDIRECT_START
  | typeof SEARCH_HTTP__REQUEST__REQUEST_START
  | typeof SEARCH_HTTP__REQUEST__RESEND_COUNT
  | typeof SEARCH_HTTP__REQUEST__RESPONSE_END
  | typeof SEARCH_HTTP__REQUEST__RESPONSE_START
  | typeof SEARCH_HTTP__REQUEST__SAME_ORIGIN
  | typeof SEARCH_HTTP__REQUEST__SECURE_CONNECTION_START
  | typeof SEARCH_HTTP__REQUEST__TIME_TO_FIRST_BYTE
  | typeof SEARCH_HTTP__REQUEST__WORKER_START
  | typeof SEARCH_HTTP__REQUEST_CONTENT_LENGTH
  | typeof SEARCH_HTTP__REQUEST_CONTENT_LENGTH_UNCOMPRESSED
  | typeof SEARCH_HTTP__REQUEST_METHOD
  | typeof SEARCH_HTTP__RESPONSE__BODY__DECODED_SIZE
  | typeof SEARCH_HTTP__RESPONSE__BODY__SIZE
  | typeof SEARCH_HTTP__RESPONSE__DELIVERY_TYPE
  | typeof SEARCH_HTTP__RESPONSE__HEADER__KEY
  | typeof SEARCH_HTTP__RESPONSE__HEADER__CONTENT_LENGTH
  | typeof SEARCH_HTTP__RESPONSE__SIZE
  | typeof SEARCH_HTTP__RESPONSE__STATUS_CODE
  | typeof SEARCH_HTTP__RESPONSE__STATUS_TEXT
  | typeof SEARCH_HTTP__RESPONSE_CONTENT_LENGTH
  | typeof SEARCH_HTTP__RESPONSE_CONTENT_LENGTH_UNCOMPRESSED
  | typeof SEARCH_HTTP__RESPONSE_DELIVERY_TYPE
  | typeof SEARCH_HTTP__RESPONSE_STATUS_CODE
  | typeof SEARCH_HTTP__RESPONSE_TRANSFER_SIZE
  | typeof SEARCH_HTTP__ROUTE
  | typeof SEARCH_HTTP__SCHEME
  | typeof SEARCH_HTTP__SERVER__REQUEST__TIME_IN_QUEUE
  | typeof SEARCH_HTTP__SERVER_NAME
  | typeof SEARCH_HTTP__STATUS_CODE
  | typeof SEARCH_HTTP__STATUS_TEXT
  | typeof SEARCH_HTTP__TARGET
  | typeof SEARCH_HTTP__URL
  | typeof SEARCH_HTTP__USER_AGENT
  | typeof SEARCH_ID
  | typeof SEARCH_INP
  | typeof SEARCH_INTEGRITY__BLOCKED_URL
  | typeof SEARCH_INTEGRITY__DESTINATION
  | typeof SEARCH_INTEGRITY__DOCUMENT_URL
  | typeof SEARCH_INTEGRITY__REPORT_ONLY
  | typeof SEARCH_JSONRPC__PROTOCOL__VERSION
  | typeof SEARCH_JSONRPC__REQUEST__ID
  | typeof SEARCH_JVM__GC__ACTION
  | typeof SEARCH_JVM__GC__NAME
  | typeof SEARCH_JVM__MEMORY__POOL__NAME
  | typeof SEARCH_JVM__MEMORY__TYPE
  | typeof SEARCH_JVM__THREAD__DAEMON
  | typeof SEARCH_JVM__THREAD__STATE
  | typeof SEARCH_KOA__NAME
  | typeof SEARCH_KOA__TYPE
  | typeof SEARCH_LANGCHAIN__CHAIN__NAME
  | typeof SEARCH_LCP
  | typeof SEARCH_LCP__ELEMENT
  | typeof SEARCH_LCP__ID
  | typeof SEARCH_LCP__LOADTIME
  | typeof SEARCH_LCP__RENDERTIME
  | typeof SEARCH_LCP__SIZE
  | typeof SEARCH_LCP__URL
  | typeof SEARCH_LINK__TYPE
  | typeof SEARCH_LITESTAR__MIDDLEWARE_NAME
  | typeof SEARCH_LOG__SEVERITY_NUMBER
  | typeof SEARCH_LOG__SEVERITY_TEXT
  | typeof SEARCH_LOGGER__NAME
  | typeof SEARCH_MCP__AUTH__CLIENT__NAME
  | typeof SEARCH_MCP__CANCELLED__REASON
  | typeof SEARCH_MCP__CANCELLED__REQUEST_ID
  | typeof SEARCH_MCP__CLIENT__NAME
  | typeof SEARCH_MCP__CLIENT__TITLE
  | typeof SEARCH_MCP__CLIENT__VERSION
  | typeof SEARCH_MCP__LIFECYCLE__PHASE
  | typeof SEARCH_MCP__LOGGING__DATA_TYPE
  | typeof SEARCH_MCP__LOGGING__LEVEL
  | typeof SEARCH_MCP__LOGGING__LOGGER
  | typeof SEARCH_MCP__LOGGING__MESSAGE
  | typeof SEARCH_MCP__METHOD__NAME
  | typeof SEARCH_MCP__PROGRESS__CURRENT
  | typeof SEARCH_MCP__PROGRESS__MESSAGE
  | typeof SEARCH_MCP__PROGRESS__PERCENTAGE
  | typeof SEARCH_MCP__PROGRESS__TOKEN
  | typeof SEARCH_MCP__PROGRESS__TOTAL
  | typeof SEARCH_MCP__PROMPT__NAME
  | typeof SEARCH_MCP__PROMPT__RESULT__KEY__CONTENT
  | typeof SEARCH_MCP__PROMPT__RESULT__KEY__ROLE
  | typeof SEARCH_MCP__PROMPT__RESULT__DESCRIPTION
  | typeof SEARCH_MCP__PROMPT__RESULT__MESSAGE_CONTENT
  | typeof SEARCH_MCP__PROMPT__RESULT__MESSAGE_COUNT
  | typeof SEARCH_MCP__PROMPT__RESULT__MESSAGE_ROLE
  | typeof SEARCH_MCP__PROTOCOL__READY
  | typeof SEARCH_MCP__PROTOCOL__VERSION
  | typeof SEARCH_MCP__REQUEST__ARGUMENT__KEY
  | typeof SEARCH_MCP__REQUEST__ARGUMENT__NAME
  | typeof SEARCH_MCP__REQUEST__ARGUMENT__URI
  | typeof SEARCH_MCP__REQUEST__ID
  | typeof SEARCH_MCP__RESOURCE__PROTOCOL
  | typeof SEARCH_MCP__RESOURCE__URI
  | typeof SEARCH_MCP__SERVER__NAME
  | typeof SEARCH_MCP__SERVER__TITLE
  | typeof SEARCH_MCP__SERVER__VERSION
  | typeof SEARCH_MCP__SESSION__ID
  | typeof SEARCH_MCP__TOOL__NAME
  | typeof SEARCH_MCP__TOOL__RESULT__KEY__CONTENT
  | typeof SEARCH_MCP__TOOL__RESULT__KEY__CONTENT_TYPE
  | typeof SEARCH_MCP__TOOL__RESULT__KEY__DATA_SIZE
  | typeof SEARCH_MCP__TOOL__RESULT__KEY__MIME_TYPE
  | typeof SEARCH_MCP__TOOL__RESULT__KEY__NAME
  | typeof SEARCH_MCP__TOOL__RESULT__KEY__RESOURCE_MIME_TYPE
  | typeof SEARCH_MCP__TOOL__RESULT__KEY__RESOURCE_URI
  | typeof SEARCH_MCP__TOOL__RESULT__KEY__URI
  | typeof SEARCH_MCP__TOOL__RESULT__CONTENT
  | typeof SEARCH_MCP__TOOL__RESULT__CONTENT_COUNT
  | typeof SEARCH_MCP__TOOL__RESULT__CONTENT_TYPE
  | typeof SEARCH_MCP__TOOL__RESULT__DATA_SIZE
  | typeof SEARCH_MCP__TOOL__RESULT__IS_ERROR
  | typeof SEARCH_MCP__TOOL__RESULT__MIME_TYPE
  | typeof SEARCH_MCP__TOOL__RESULT__NAME
  | typeof SEARCH_MCP__TOOL__RESULT__RESOURCE_MIME_TYPE
  | typeof SEARCH_MCP__TOOL__RESULT__RESOURCE_URI
  | typeof SEARCH_MCP__TOOL__RESULT__URI
  | typeof SEARCH_MCP__TRANSPORT
  | typeof SEARCH_MDC__KEY
  | typeof SEARCH_MESSAGING__BATCH__MESSAGE_COUNT
  | typeof SEARCH_MESSAGING__BULLMQ__FLOW__NAME
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__ATTEMPT_FINISHED_TIMESTAMP
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__BULK__NAMES
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__DEDUPLICATION__KEY
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__IDS
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__KEY
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__NAME
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__PROCESSED_TIMESTAMP
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__SCHEDULER__ID
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__STATE
  | typeof SEARCH_MESSAGING__BULLMQ__JOB__TYPE
  | typeof SEARCH_MESSAGING__BULLMQ__QUEUE__CLEAN__COUNT
  | typeof SEARCH_MESSAGING__BULLMQ__QUEUE__CLEAN__LIMIT
  | typeof SEARCH_MESSAGING__BULLMQ__QUEUE__DRAIN__DELAY
  | typeof SEARCH_MESSAGING__BULLMQ__QUEUE__EVENT__MAX_LENGTH
  | typeof SEARCH_MESSAGING__BULLMQ__QUEUE__GRACE
  | typeof SEARCH_MESSAGING__BULLMQ__QUEUE__JOBS__STATE
  | typeof SEARCH_MESSAGING__BULLMQ__QUEUE__RATE_LIMIT
  | typeof SEARCH_MESSAGING__BULLMQ__WORKER__DO_NOT_WAIT_ACTIVE
  | typeof SEARCH_MESSAGING__BULLMQ__WORKER__FORCE_CLOSE
  | typeof SEARCH_MESSAGING__BULLMQ__WORKER__JOBS_TO_EXTEND_LOCKS
  | typeof SEARCH_MESSAGING__BULLMQ__WORKER__NAME
  | typeof SEARCH_MESSAGING__BULLMQ__WORKER__RATE_LIMIT
  | typeof SEARCH_MESSAGING__BULLMQ__WORKER__STALLED_JOBS
  | typeof SEARCH_MESSAGING__CLIENT__ID
  | typeof SEARCH_MESSAGING__CONVERSATION_ID
  | typeof SEARCH_MESSAGING__DESTINATION
  | typeof SEARCH_MESSAGING__DESTINATION__CONNECTION
  | typeof SEARCH_MESSAGING__DESTINATION__NAME
  | typeof SEARCH_MESSAGING__DESTINATION__PARTITION__ID
  | typeof SEARCH_MESSAGING__DESTINATION_KIND
  | typeof SEARCH_MESSAGING__KAFKA__MESSAGE__KEY
  | typeof SEARCH_MESSAGING__KAFKA__MESSAGE__TOMBSTONE
  | typeof SEARCH_MESSAGING__KAFKA__OFFSET
  | typeof SEARCH_MESSAGING__MESSAGE__BODY__SIZE
  | typeof SEARCH_MESSAGING__MESSAGE__CONVERSATION_ID
  | typeof SEARCH_MESSAGING__MESSAGE__ENVELOPE__SIZE
  | typeof SEARCH_MESSAGING__MESSAGE__ID
  | typeof SEARCH_MESSAGING__MESSAGE__RECEIVE__LATENCY
  | typeof SEARCH_MESSAGING__MESSAGE__RETRY__COUNT
  | typeof SEARCH_MESSAGING__MESSAGE__SYSTEM
  | typeof SEARCH_MESSAGING__MESSAGE_ID
  | typeof SEARCH_MESSAGING__OPERATION
  | typeof SEARCH_MESSAGING__OPERATION__NAME
  | typeof SEARCH_MESSAGING__OPERATION__TYPE
  | typeof SEARCH_MESSAGING__PROTOCOL
  | typeof SEARCH_MESSAGING__PROTOCOL_VERSION
  | typeof SEARCH_MESSAGING__RABBITMQ__DESTINATION__ROUTING_KEY
  | typeof SEARCH_MESSAGING__RABBITMQ__ROUTING_KEY
  | typeof SEARCH_MESSAGING__SYSTEM
  | typeof SEARCH_MESSAGING__URL
  | typeof SEARCH_METHOD
  | typeof SEARCH_MIDDLEWARE__NAME
  | typeof SEARCH_MOBILE__FRAMES_DELAY
  | typeof SEARCH_MOBILE__FROZEN_FRAMES
  | typeof SEARCH_MOBILE__SLOW_FRAMES
  | typeof SEARCH_MOBILE__TOTAL_FRAMES
  | typeof SEARCH_NAVIGATION__ORIGIN
  | typeof SEARCH_NAVIGATION__ROUTE__ID
  | typeof SEARCH_NAVIGATION__TYPE
  | typeof SEARCH_NEL__ELAPSED_TIME
  | typeof SEARCH_NEL__PHASE
  | typeof SEARCH_NEL__REFERRER
  | typeof SEARCH_NEL__SAMPLING_FRACTION
  | typeof SEARCH_NEL__SAMPLING_FUNCTION
  | typeof SEARCH_NEL__TYPE
  | typeof SEARCH_NET__HOST__IP
  | typeof SEARCH_NET__HOST__NAME
  | typeof SEARCH_NET__HOST__PORT
  | typeof SEARCH_NET__PEER__IP
  | typeof SEARCH_NET__PEER__NAME
  | typeof SEARCH_NET__PEER__PORT
  | typeof SEARCH_NET__PROTOCOL__NAME
  | typeof SEARCH_NET__PROTOCOL__VERSION
  | typeof SEARCH_NET__SOCK__FAMILY
  | typeof SEARCH_NET__SOCK__HOST__ADDR
  | typeof SEARCH_NET__SOCK__HOST__PORT
  | typeof SEARCH_NET__SOCK__PEER__ADDR
  | typeof SEARCH_NET__SOCK__PEER__NAME
  | typeof SEARCH_NET__SOCK__PEER__PORT
  | typeof SEARCH_NET__TRANSPORT
  | typeof SEARCH_NETWORK__CONNECTION__EFFECTIVE_TYPE
  | typeof SEARCH_NETWORK__CONNECTION__RTT
  | typeof SEARCH_NETWORK__CONNECTION__TYPE
  | typeof SEARCH_NETWORK__LOCAL__ADDRESS
  | typeof SEARCH_NETWORK__LOCAL__PORT
  | typeof SEARCH_NETWORK__PEER__ADDRESS
  | typeof SEARCH_NETWORK__PEER__PORT
  | typeof SEARCH_NETWORK__PROTOCOL__NAME
  | typeof SEARCH_NETWORK__PROTOCOL__VERSION
  | typeof SEARCH_NETWORK__TRANSPORT
  | typeof SEARCH_NETWORK__TYPE
  | typeof SEARCH_ORIGIN
  | typeof SEARCH_OS__BUILD
  | typeof SEARCH_OS__BUILD_ID
  | typeof SEARCH_OS__DESCRIPTION
  | typeof SEARCH_OS__KERNEL_VERSION
  | typeof SEARCH_OS__NAME
  | typeof SEARCH_OS__RAW_DESCRIPTION
  | typeof SEARCH_OS__ROOTED
  | typeof SEARCH_OS__THEME
  | typeof SEARCH_OS__TYPE
  | typeof SEARCH_OS__VERSION
  | typeof SEARCH_OTEL__KIND
  | typeof SEARCH_OTEL__SCOPE__NAME
  | typeof SEARCH_OTEL__SCOPE__VERSION
  | typeof SEARCH_OTEL__STATUS_CODE
  | typeof SEARCH_OTEL__STATUS_DESCRIPTION
  | typeof SEARCH_PAGE__SERVER_RENDERING__AGE
  | typeof SEARCH_PAGE__SERVER_RENDERING__TYPE
  | typeof SEARCH_PARAMS__KEY
  | typeof SEARCH_PERFORMANCE__ACTIVATIONSTART
  | typeof SEARCH_PERFORMANCE__TIMEORIGIN
  | typeof SEARCH_PLATFORM
  | typeof SEARCH_PORT
  | typeof SEARCH_PREVIOUS_ROUTE
  | typeof SEARCH_PROCESS__COMMAND_ARGS
  | typeof SEARCH_PROCESS__EXECUTABLE__NAME
  | typeof SEARCH_PROCESS__PID
  | typeof SEARCH_PROCESS__RUNTIME__DESCRIPTION
  | typeof SEARCH_PROCESS__RUNTIME__ELIXIR__MEMORY__TYPE
  | typeof SEARCH_PROCESS__RUNTIME__ELIXIR__RUN_QUEUE__TYPE
  | typeof SEARCH_PROCESS__RUNTIME__ENGINE__NAME
  | typeof SEARCH_PROCESS__RUNTIME__ENGINE__VERSION
  | typeof SEARCH_PROCESS__RUNTIME__NAME
  | typeof SEARCH_PROCESS__RUNTIME__VERSION
  | typeof SEARCH_PROFILE__ID
  | typeof SEARCH_PROFILE_ID
  | typeof SEARCH_PROFILER__ID
  | typeof SEARCH_QUERY
  | typeof SEARCH_QUERY__KEY
  | typeof SEARCH_REACT__VERSION
  | typeof SEARCH_REACT_NATIVE__ARCHITECTURE
  | typeof SEARCH_REACT_NATIVE__MODULE__CALL__COUNT
  | typeof SEARCH_REACT_NATIVE__MODULE__CALL__DISTINCT_COUNT
  | typeof SEARCH_REACT_NATIVE__MODULE__DURATION__MAX
  | typeof SEARCH_REACT_NATIVE__MODULE__DURATION__TOTAL
  | typeof SEARCH_REACT_NATIVE__MODULE__ERROR__COUNT
  | typeof SEARCH_REACT_NATIVE__MODULE__KIND
  | typeof SEARCH_REACT_NATIVE__MODULE__METHOD
  | typeof SEARCH_REACT_NATIVE__MODULE__NAME
  | typeof SEARCH_REACT_NATIVE__MODULE__TOP__DURATION
  | typeof SEARCH_REACT_NATIVE__MODULE__TOP__NAME
  | typeof SEARCH_REDIS__COMMAND
  | typeof SEARCH_REDIS__KEY
  | typeof SEARCH_RELEASE
  | typeof SEARCH_REMIX__ACTION_FORM_DATA__KEY
  | typeof SEARCH_REPLAY__ID
  | typeof SEARCH_REPLAYID
  | typeof SEARCH_REPLAY_ID
  | typeof SEARCH_RESOURCE__DEPLOYMENT__ENVIRONMENT
  | typeof SEARCH_RESOURCE__DEPLOYMENT__ENVIRONMENT__NAME
  | typeof SEARCH_RESOURCE__RENDER_BLOCKING_STATUS
  | typeof SEARCH_ROUTE
  | typeof SEARCH_ROUTER__NAVIGATION__ORIGIN
  | typeof SEARCH_ROUTER__NAVIGATION__ROUTE__ID
  | typeof SEARCH_ROUTER__NAVIGATION__TYPE
  | typeof SEARCH_RPC__GRPC__STATUS_CODE
  | typeof SEARCH_RPC__METHOD
  | typeof SEARCH_RPC__RESPONSE__STATUS_CODE
  | typeof SEARCH_RPC__SERVICE
  | typeof SEARCH_RPC__SYSTEM
  | typeof SEARCH_RPC__SYSTEM__NAME
  | typeof SEARCH_RUNTIME__BUILD
  | typeof SEARCH_RUNTIME__NAME
  | typeof SEARCH_RUNTIME__RAW_DESCRIPTION
  | typeof SEARCH_RUNTIME__VERSION
  | typeof SEARCH_SCORE__KEY
  | typeof SEARCH_SCORE__RATIO__KEY
  | typeof SEARCH_SCORE__TOTAL
  | typeof SEARCH_SCORE__WEIGHT__KEY
  | typeof SEARCH_SDK__NAME
  | typeof SEARCH_SDK__VERSION
  | typeof SEARCH_SENTRY__ACTION
  | typeof SEARCH_SENTRY__BROWSER__VERSION
  | typeof SEARCH_SENTRY__CANCELLATION_REASON
  | typeof SEARCH_SENTRY__CATEGORY
  | typeof SEARCH_SENTRY__CLIENT_SAMPLE_RATE
  | typeof SEARCH_SENTRY__DESCRIPTION
  | typeof SEARCH_SENTRY__DEVICE__BATTERY_LEVEL
  | typeof SEARCH_SENTRY__DEVICE__BRAND
  | typeof SEARCH_SENTRY__DEVICE__CHARGING
  | typeof SEARCH_SENTRY__DEVICE__CLASS
  | typeof SEARCH_SENTRY__DEVICE__FAMILY
  | typeof SEARCH_SENTRY__DEVICE__LOCALE
  | typeof SEARCH_SENTRY__DEVICE__MODEL
  | typeof SEARCH_SENTRY__DEVICE__MODEL_ID
  | typeof SEARCH_SENTRY__DEVICE__NAME
  | typeof SEARCH_SENTRY__DEVICE__ONLINE
  | typeof SEARCH_SENTRY__DEVICE__ORIENTATION
  | typeof SEARCH_SENTRY__DEVICE__SCREEN_DENSITY
  | typeof SEARCH_SENTRY__DEVICE__SCREEN_DPI
  | typeof SEARCH_SENTRY__DEVICE__SCREEN_HEIGHT_PIXELS
  | typeof SEARCH_SENTRY__DEVICE__SCREEN_WIDTH_PIXELS
  | typeof SEARCH_SENTRY__DEVICE__SIMULATOR
  | typeof SEARCH_SENTRY__DIST
  | typeof SEARCH_SENTRY__DOMAIN
  | typeof SEARCH_SENTRY__DSC__ENVIRONMENT
  | typeof SEARCH_SENTRY__DSC__PROJECT_ID
  | typeof SEARCH_SENTRY__DSC__PUBLIC_KEY
  | typeof SEARCH_SENTRY__DSC__RELEASE
  | typeof SEARCH_SENTRY__DSC__SAMPLE_RATE
  | typeof SEARCH_SENTRY__DSC__SAMPLED
  | typeof SEARCH_SENTRY__DSC__TRACE_ID
  | typeof SEARCH_SENTRY__DSC__TRANSACTION
  | typeof SEARCH_SENTRY__ENVIRONMENT
  | typeof SEARCH_SENTRY__EVENT__SERIALIZED_BREADCRUMBS
  | typeof SEARCH_SENTRY__EVENT__SERIALIZED_CONTEXTS
  | typeof SEARCH_SENTRY__EVENT__SERIALIZED_EXTRA
  | typeof SEARCH_SENTRY__EVENT__SERIALIZED_META
  | typeof SEARCH_SENTRY__EXCLUSIVE_TIME
  | typeof SEARCH_SENTRY__FRAMES__FROZEN
  | typeof SEARCH_SENTRY__FRAMES__SLOW
  | typeof SEARCH_SENTRY__FRAMES__TOTAL
  | typeof SEARCH_SENTRY__GRAPHQL__OPERATION
  | typeof SEARCH_SENTRY__GROUP
  | typeof SEARCH_SENTRY__HTTP__PREFETCH
  | typeof SEARCH_SENTRY__IDLE_SPAN_FINISH_REASON
  | typeof SEARCH_SENTRY__IS_LOCALHOST
  | typeof SEARCH_SENTRY__IS_REMOTE
  | typeof SEARCH_SENTRY__KIND
  | typeof SEARCH_SENTRY__LINK__TYPE
  | typeof SEARCH_SENTRY__MAIN_THREAD
  | typeof SEARCH_SENTRY__MESSAGE__PARAMETER__KEY
  | typeof SEARCH_SENTRY__MESSAGE__TEMPLATE
  | typeof SEARCH_SENTRY__MESSAGING__DESTINATION__NAME
  | typeof SEARCH_SENTRY__MESSAGING__MESSAGE__ID
  | typeof SEARCH_SENTRY__METRIC__SOURCE
  | typeof SEARCH_SENTRY__MOBILE
  | typeof SEARCH_SENTRY__MODULE__KEY
  | typeof SEARCH_SENTRY__NEXTJS__SSR__FUNCTION__ROUTE
  | typeof SEARCH_SENTRY__NEXTJS__SSR__FUNCTION__TYPE
  | typeof SEARCH_SENTRY__NORMALIZED_DB_QUERY
  | typeof SEARCH_SENTRY__NORMALIZED_DB_QUERY__HASH
  | typeof SEARCH_SENTRY__NORMALIZED_DESCRIPTION
  | typeof SEARCH_SENTRY__OBSERVED_TIMESTAMP_NANOS
  | typeof SEARCH_SENTRY__OP
  | typeof SEARCH_SENTRY__ORIGIN
  | typeof SEARCH_SENTRY__OS__NAME
  | typeof SEARCH_SENTRY__OS__ROOTED
  | typeof SEARCH_SENTRY__PAGELOAD__SPAN_ID
  | typeof SEARCH_SENTRY__PLATFORM
  | typeof SEARCH_SENTRY__PROFILE_ID
  | typeof SEARCH_SENTRY__PROFILER_ID
  | typeof SEARCH_SENTRY__RELAY__INGRESS
  | typeof SEARCH_SENTRY__RELAY__PIPELINE
  | typeof SEARCH_SENTRY__RELEASE
  | typeof SEARCH_SENTRY__REPLAY_ID
  | typeof SEARCH_SENTRY__REPLAY_IS_BUFFERING
  | typeof SEARCH_SENTRY__REPORT_EVENT
  | typeof SEARCH_SENTRY__REQUEST__METHOD
  | typeof SEARCH_SENTRY__REQUEST__URL
  | typeof SEARCH_SENTRY__RUNTIME__NAME
  | typeof SEARCH_SENTRY__SDK__INTEGRATIONS
  | typeof SEARCH_SENTRY__SDK__NAME
  | typeof SEARCH_SENTRY__SDK__VERSION
  | typeof SEARCH_SENTRY__SEGMENT__ID
  | typeof SEARCH_SENTRY__SEGMENT__NAME
  | typeof SEARCH_SENTRY__SEGMENT__NAME__SOURCE
  | typeof SEARCH_SENTRY__SEGMENT_ID
  | typeof SEARCH_SENTRY__SERVER_SAMPLE_RATE
  | typeof SEARCH_SENTRY__SEVERITY_NUMBER
  | typeof SEARCH_SENTRY__SEVERITY_TEXT
  | typeof SEARCH_SENTRY__SOURCE
  | typeof SEARCH_SENTRY__SPAN__SOURCE
  | typeof SEARCH_SENTRY__STATUS
  | typeof SEARCH_SENTRY__STATUS__MESSAGE
  | typeof SEARCH_SENTRY__STATUS_CODE
  | typeof SEARCH_SENTRY__SVELTEKIT__NAVIGATION__FROM
  | typeof SEARCH_SENTRY__SVELTEKIT__NAVIGATION__TO
  | typeof SEARCH_SENTRY__SVELTEKIT__NAVIGATION__TYPE
  | typeof SEARCH_SENTRY__THREAD__NAME
  | typeof SEARCH_SENTRY__TIMESTAMP__SEQUENCE
  | typeof SEARCH_SENTRY__TRACE__PARENT_SPAN_ID
  | typeof SEARCH_SENTRY__TRACE__STATUS
  | typeof SEARCH_SENTRY__TRACE_LIFECYCLE
  | typeof SEARCH_SENTRY__TRANSACTION
  | typeof SEARCH_SENTRY__USER
  | typeof SEARCH_SENTRY__USER__IP
  | typeof SEARCH_SENTRY__USER__USERNAME
  | typeof SEARCH_SERVER__ADDRESS
  | typeof SEARCH_SERVER__EXT__TYPE
  | typeof SEARCH_SERVER__PORT
  | typeof SEARCH_SERVER__SOCKET__ADDRESS
  | typeof SEARCH_SERVER_NAME
  | typeof SEARCH_SERVER_SAMPLE_RATE
  | typeof SEARCH_SERVICE__NAME
  | typeof SEARCH_SERVICE__VERSION
  | typeof SEARCH_SESSION__ID
  | typeof SEARCH_SEVERITY
  | typeof SEARCH_SEVERITY_NUMBER
  | typeof SEARCH_SEVERITY_TEXT
  | typeof SEARCH_SPAN__ACTION
  | typeof SEARCH_SPAN__CATEGORY
  | typeof SEARCH_SPAN__DOMAIN
  | typeof SEARCH_SPAN__GROUP
  | typeof SEARCH_SPAN__KIND
  | typeof SEARCH_SPAN__OP
  | typeof SEARCH_SPAN__STATUS
  | typeof SEARCH_SPAN__STATUS__MESSAGE
  | typeof SEARCH_SPAN__STATUS_CODE
  | typeof SEARCH_SPAN__SYSTEM
  | typeof SEARCH_STALL_PERCENTAGE
  | typeof SEARCH_STALL_TOTAL_TIME
  | typeof SEARCH_STARLETTE__MIDDLEWARE_NAME
  | typeof SEARCH_STARLITE__MIDDLEWARE_NAME
  | typeof SEARCH_STATE__TYPE
  | typeof SEARCH_SUBPROCESS__PID
  | typeof SEARCH_SVELTEKIT__LOAD__ENVIRONMENT
  | typeof SEARCH_SVELTEKIT__LOAD__NODE_ID
  | typeof SEARCH_SVELTEKIT__LOAD__NODE_TYPE
  | typeof SEARCH_SVELTEKIT__TRACING__ORIGINAL_NAME
  | typeof SEARCH_THREAD__ID
  | typeof SEARCH_THREAD__NAME
  | typeof SEARCH_TIMBER__TAG
  | typeof SEARCH_TIME_TO_FULL_DISPLAY
  | typeof SEARCH_TIME_TO_INITIAL_DISPLAY
  | typeof SEARCH_TLS__PROTOCOL__NAME
  | typeof SEARCH_TLS__PROTOCOL__VERSION
  | typeof SEARCH_TRACE__STATUS
  | typeof SEARCH_TRACE_LIFECYCLE
  | typeof SEARCH_TRANSACTION
  | typeof SEARCH_TRANSACTION__SPAN_ID
  | typeof SEARCH_TRPC__PROCEDURE_PATH
  | typeof SEARCH_TRPC__PROCEDURE_TYPE
  | typeof SEARCH_TTFB
  | typeof SEARCH_TTFB__REQUESTTIME
  | typeof SEARCH_TURBO_MODULE__ARCH
  | typeof SEARCH_TURBO_MODULE__METHOD
  | typeof SEARCH_TURBO_MODULE__NAME
  | typeof SEARCH_TURBO_MODULE__TOP_MODULE
  | typeof SEARCH_TURBO_MODULE__TOP_MODULE_DURATION_MS
  | typeof SEARCH_TURBO_MODULE__TOTAL_CALL_COUNT
  | typeof SEARCH_TURBO_MODULE__TOTAL_DURATION_MS
  | typeof SEARCH_TURBO_MODULE__TOTAL_ERROR_COUNT
  | typeof SEARCH_TURBO_MODULE__UNIQUE_METHODS
  | typeof SEARCH_TURBO_MODULES__TOTAL_CALL_COUNT
  | typeof SEARCH_TURBO_MODULES__TOTAL_DURATION_MS
  | typeof SEARCH_TURBO_MODULES__TOTAL_ERROR_COUNT
  | typeof SEARCH_TURBO_MODULES__UNIQUE_METHODS
  | typeof SEARCH_TYPE
  | typeof SEARCH_UI__COMPONENT_NAME
  | typeof SEARCH_UI__CONTRIBUTES_TO_TTFD
  | typeof SEARCH_UI__CONTRIBUTES_TO_TTID
  | typeof SEARCH_UI__ELEMENT__HEIGHT
  | typeof SEARCH_UI__ELEMENT__ID
  | typeof SEARCH_UI__ELEMENT__IDENTIFIER
  | typeof SEARCH_UI__ELEMENT__LOAD_TIME
  | typeof SEARCH_UI__ELEMENT__PAINT_TYPE
  | typeof SEARCH_UI__ELEMENT__RENDER_TIME
  | typeof SEARCH_UI__ELEMENT__TYPE
  | typeof SEARCH_UI__ELEMENT__URL
  | typeof SEARCH_UI__ELEMENT__WIDTH
  | typeof SEARCH_URL
  | typeof SEARCH_URL__DOMAIN
  | typeof SEARCH_URL__FRAGMENT
  | typeof SEARCH_URL__FULL
  | typeof SEARCH_URL__PATH
  | typeof SEARCH_URL__PATH__PARAMETER__KEY
  | typeof SEARCH_URL__PATH__PARAMS__KEY
  | typeof SEARCH_URL__PORT
  | typeof SEARCH_URL__QUERY
  | typeof SEARCH_URL__SAME_ORIGIN
  | typeof SEARCH_URL__SCHEME
  | typeof SEARCH_URL__TEMPLATE
  | typeof SEARCH_USER
  | typeof SEARCH_USER__EMAIL
  | typeof SEARCH_USER__FULL_NAME
  | typeof SEARCH_USER__GEO__CITY
  | typeof SEARCH_USER__GEO__COUNTRY_CODE
  | typeof SEARCH_USER__GEO__REGION
  | typeof SEARCH_USER__GEO__SUBDIVISION
  | typeof SEARCH_USER__GEO__SUBREGION
  | typeof SEARCH_USER__HASH
  | typeof SEARCH_USER__ID
  | typeof SEARCH_USER__IP
  | typeof SEARCH_USER__IP_ADDRESS
  | typeof SEARCH_USER__NAME
  | typeof SEARCH_USER__ROLES
  | typeof SEARCH_USER__USERNAME
  | typeof SEARCH_USER_AGENT__ORIGINAL
  | typeof SEARCH_VERCEL__AI__SETTINGS__CONTEXT__KEY
  | typeof SEARCH_VERCEL__AI__TELEMETRY__METADATA__KEY
  | typeof SEARCH_VERCEL__AI__TOOL_CALL__CONTEXT__KEY
  | typeof SEARCH_VERCEL__BRANCH
  | typeof SEARCH_VERCEL__BUILD_ID
  | typeof SEARCH_VERCEL__DEPLOYMENT_ID
  | typeof SEARCH_VERCEL__DESTINATION
  | typeof SEARCH_VERCEL__EDGE_TYPE
  | typeof SEARCH_VERCEL__ENTRYPOINT
  | typeof SEARCH_VERCEL__EXECUTION_REGION
  | typeof SEARCH_VERCEL__ID
  | typeof SEARCH_VERCEL__JA3_DIGEST
  | typeof SEARCH_VERCEL__JA4_DIGEST
  | typeof SEARCH_VERCEL__LOG_TYPE
  | typeof SEARCH_VERCEL__PATH
  | typeof SEARCH_VERCEL__PROJECT_ID
  | typeof SEARCH_VERCEL__PROJECT_NAME
  | typeof SEARCH_VERCEL__PROXY__CACHE_ID
  | typeof SEARCH_VERCEL__PROXY__CLIENT_IP
  | typeof SEARCH_VERCEL__PROXY__HOST
  | typeof SEARCH_VERCEL__PROXY__LAMBDA_REGION
  | typeof SEARCH_VERCEL__PROXY__METHOD
  | typeof SEARCH_VERCEL__PROXY__PATH
  | typeof SEARCH_VERCEL__PROXY__PATH_TYPE
  | typeof SEARCH_VERCEL__PROXY__PATH_TYPE_VARIANT
  | typeof SEARCH_VERCEL__PROXY__REFERER
  | typeof SEARCH_VERCEL__PROXY__REGION
  | typeof SEARCH_VERCEL__PROXY__RESPONSE_BYTE_SIZE
  | typeof SEARCH_VERCEL__PROXY__SCHEME
  | typeof SEARCH_VERCEL__PROXY__STATUS_CODE
  | typeof SEARCH_VERCEL__PROXY__TIMESTAMP
  | typeof SEARCH_VERCEL__PROXY__USER_AGENT
  | typeof SEARCH_VERCEL__PROXY__VERCEL_CACHE
  | typeof SEARCH_VERCEL__PROXY__VERCEL_ID
  | typeof SEARCH_VERCEL__PROXY__WAF_ACTION
  | typeof SEARCH_VERCEL__PROXY__WAF_RULE_ID
  | typeof SEARCH_VERCEL__REQUEST_ID
  | typeof SEARCH_VERCEL__SOURCE
  | typeof SEARCH_VERCEL__STATUS_CODE
  | typeof SEARCH_WEBSOCKET__EVENT__NAME
  | typeof SEARCH_WEBSOCKET__NAMESPACE;

export const ATTRIBUTE_SEARCH_METADATA: Record<string, AttributeSearchMetadata> = {
  address: {
    canonicalName: 'server.address',
    type: 'string',
    brief: 'The destination hostname or IP address for a TCP connection.',
    deprecationChain: [
      'server.address',
      'address',
      'http.server_name',
      'net.host.name',
      'server_name',
      'http.host',
      'net.peer.name',
    ],
  },
  'ai.citations': {
    canonicalName: 'ai.citations',
    type: 'string[]',
    brief: 'References or sources cited by the AI model in its response.',
    deprecated: true,
    deprecationChain: ['ai.citations'],
  },
  'ai.completion_tokens.used': {
    canonicalName: 'gen_ai.usage.output_tokens',
    type: 'integer',
    brief: 'The number of tokens used to respond to the message.',
    deprecationChain: ['gen_ai.usage.output_tokens', 'ai.completion_tokens.used', 'gen_ai.usage.completion_tokens'],
  },
  'ai.documents': {
    canonicalName: 'ai.documents',
    type: 'string[]',
    brief: 'Documents or content chunks used as context for the AI model.',
    deprecated: true,
    deprecationChain: ['ai.documents'],
  },
  'ai.finish_reason': {
    canonicalName: 'gen_ai.response.finish_reasons',
    type: 'string',
    brief: 'The reason why the model stopped generating.',
    deprecationChain: ['gen_ai.response.finish_reasons', 'ai.finish_reason', 'gen_ai.response.finish_reason'],
  },
  'ai.frequency_penalty': {
    canonicalName: 'gen_ai.request.frequency_penalty',
    type: 'double',
    brief:
      'Used to reduce repetitiveness of generated tokens. The higher the value, the stronger a penalty is applied to previously present tokens, proportional to how many times they have already appeared in the prompt or prior generation.',
    deprecationChain: ['gen_ai.request.frequency_penalty', 'ai.frequency_penalty'],
  },
  'ai.function_call': {
    canonicalName: 'gen_ai.tool.name',
    type: 'string',
    brief:
      'For an AI model call, the function that was called. This is deprecated for OpenAI, and replaced by tool_calls',
    deprecationChain: ['gen_ai.tool.name', 'ai.function_call', 'mcp.tool.name'],
  },
  'ai.generation_id': {
    canonicalName: 'gen_ai.response.id',
    type: 'string',
    brief: 'Unique identifier for the completion.',
    deprecationChain: ['gen_ai.response.id', 'ai.generation_id', 'ai.response.id'],
  },
  'ai.input_messages': {
    canonicalName: 'gen_ai.input.messages',
    type: 'string',
    brief: 'The input messages sent to the model',
    deprecationChain: [
      'gen_ai.input.messages',
      'ai.input_messages',
      'ai.prompt',
      'ai.prompt.messages',
      'ai.texts',
      'gen_ai.prompt',
      'gen_ai.request.messages',
    ],
  },
  'ai.is_search_required': {
    canonicalName: 'ai.is_search_required',
    type: 'boolean',
    brief: 'Boolean indicating if the model needs to perform a search.',
    deprecated: true,
    deprecationChain: ['ai.is_search_required'],
  },
  'ai.metadata': {
    canonicalName: 'ai.metadata',
    type: 'string',
    brief: 'Extra metadata passed to an AI pipeline step.',
    deprecated: true,
    deprecationChain: ['ai.metadata'],
  },
  'ai.model.id': {
    canonicalName: 'gen_ai.request.model',
    type: 'string',
    brief: 'The id of the model used by the Vercel AI SDK.',
    deprecationChain: ['gen_ai.request.model', 'ai.model.id', 'ai.model_id'],
  },
  'ai.model.provider': {
    canonicalName: 'gen_ai.provider.name',
    type: 'string',
    brief: 'The provider of the model.',
    deprecationChain: ['gen_ai.provider.name', 'ai.model.provider', 'gen_ai.system'],
  },
  'ai.model_id': {
    canonicalName: 'gen_ai.request.model',
    type: 'string',
    brief: 'The vendor-specific ID of the model used.',
    deprecationChain: ['gen_ai.request.model', 'ai.model.id', 'ai.model_id'],
  },
  'ai.pipeline.name': {
    canonicalName: 'gen_ai.pipeline.name',
    type: 'string',
    brief: 'The name of the AI pipeline.',
    deprecationChain: ['gen_ai.pipeline.name', 'ai.pipeline.name', 'langchain.chain.name'],
  },
  'ai.preamble': {
    canonicalName: 'gen_ai.system_instructions',
    type: 'string',
    brief:
      "For an AI model call, the preamble parameter. Preambles are a part of the prompt used to adjust the model's overall behavior and conversation style.",
    deprecationChain: ['gen_ai.system_instructions', 'ai.preamble', 'gen_ai.system.message'],
  },
  'ai.presence_penalty': {
    canonicalName: 'gen_ai.request.presence_penalty',
    type: 'double',
    brief:
      'Used to reduce repetitiveness of generated tokens. Similar to frequency_penalty, except that this penalty is applied equally to all tokens that have already appeared, regardless of their exact frequencies.',
    deprecationChain: ['gen_ai.request.presence_penalty', 'ai.presence_penalty'],
  },
  'ai.prompt': {
    canonicalName: 'gen_ai.input.messages',
    type: 'string',
    brief: 'The prompt passed to the Vercel AI SDK, as a stringified object.',
    deprecationChain: [
      'gen_ai.input.messages',
      'ai.input_messages',
      'ai.prompt',
      'ai.prompt.messages',
      'ai.texts',
      'gen_ai.prompt',
      'gen_ai.request.messages',
    ],
  },
  'ai.prompt.messages': {
    canonicalName: 'gen_ai.input.messages',
    type: 'string',
    brief: 'The input messages sent to the AI model.',
    deprecationChain: [
      'gen_ai.input.messages',
      'ai.input_messages',
      'ai.prompt',
      'ai.prompt.messages',
      'ai.texts',
      'gen_ai.prompt',
      'gen_ai.request.messages',
    ],
  },
  'ai.prompt.tools': {
    canonicalName: 'gen_ai.tool.definitions',
    type: 'string[]',
    brief: 'The tools made available to the model, as an array of stringified tool definitions.',
    deprecationChain: ['gen_ai.tool.definitions', 'ai.prompt.tools', 'ai.tools', 'gen_ai.request.available_tools'],
  },
  'ai.prompt_tokens.used': {
    canonicalName: 'gen_ai.usage.input_tokens',
    type: 'integer',
    brief: 'The number of tokens used to process just the prompt.',
    deprecationChain: ['gen_ai.usage.input_tokens', 'ai.prompt_tokens.used', 'gen_ai.usage.prompt_tokens'],
  },
  'ai.raw_prompting': {
    canonicalName: 'ai.raw_prompting',
    type: 'boolean',
    brief: 'When enabled, the user’s prompt will be sent to the model without any pre-processing.',
    deprecated: true,
    deprecationChain: ['ai.raw_prompting'],
  },
  'ai.response.id': {
    canonicalName: 'gen_ai.response.id',
    type: 'string',
    brief: 'The id of the response returned by the model.',
    deprecationChain: ['gen_ai.response.id', 'ai.generation_id', 'ai.response.id'],
  },
  'ai.response.model': {
    canonicalName: 'gen_ai.response.model',
    type: 'string',
    brief: 'The id of the model that produced the response.',
    deprecationChain: ['gen_ai.response.model', 'ai.response.model'],
  },
  'ai.response.object': {
    canonicalName: 'ai.response.object',
    type: 'string',
    brief: 'The type of the object returned by the model.',
    deprecated: true,
    deprecationChain: ['ai.response.object'],
  },
  'ai.response.text': {
    canonicalName: 'gen_ai.output.messages',
    type: 'string',
    brief: 'The text response from the AI model.',
    deprecationChain: [
      'gen_ai.output.messages',
      'ai.response.text',
      'ai.response.toolCalls',
      'ai.responses',
      'ai.tool_calls',
      'gen_ai.response.text',
      'gen_ai.response.tool_calls',
    ],
  },
  'ai.response.timestamp': {
    canonicalName: 'ai.response.timestamp',
    type: 'string',
    brief: 'The ISO 8601 timestamp at which the response was produced.',
    deprecated: true,
    deprecationChain: ['ai.response.timestamp'],
  },
  'ai.response.toolCalls': {
    canonicalName: 'gen_ai.output.messages',
    type: 'string',
    brief: 'The tool calls in the AI model response.',
    deprecationChain: [
      'gen_ai.output.messages',
      'ai.response.text',
      'ai.response.toolCalls',
      'ai.responses',
      'ai.tool_calls',
      'gen_ai.response.text',
      'gen_ai.response.tool_calls',
    ],
  },
  'ai.response_format': {
    canonicalName: 'ai.response_format',
    type: 'string',
    brief: 'For an AI model call, the format of the response',
    deprecated: true,
    deprecationChain: ['ai.response_format'],
  },
  'ai.responses': {
    canonicalName: 'gen_ai.output.messages',
    type: 'string[]',
    brief: 'The response messages sent back by the AI model.',
    deprecationChain: [
      'gen_ai.output.messages',
      'ai.response.text',
      'ai.response.toolCalls',
      'ai.responses',
      'ai.tool_calls',
      'gen_ai.response.text',
      'gen_ai.response.tool_calls',
    ],
  },
  'ai.schema': {
    canonicalName: 'ai.schema',
    type: 'string',
    brief: 'The stringified JSON schema the model output must conform to.',
    deprecated: true,
    deprecationChain: ['ai.schema'],
  },
  'ai.search_queries': {
    canonicalName: 'ai.search_queries',
    type: 'string[]',
    brief: 'Queries used to search for relevant context or documents.',
    deprecated: true,
    deprecationChain: ['ai.search_queries'],
  },
  'ai.search_results': {
    canonicalName: 'ai.search_results',
    type: 'string[]',
    brief: 'Results returned from search queries for context.',
    deprecated: true,
    deprecationChain: ['ai.search_results'],
  },
  'ai.seed': {
    canonicalName: 'gen_ai.request.seed',
    type: 'string',
    brief: 'The seed, ideally models given the same seed and same other parameters will produce the exact same output.',
    deprecationChain: ['gen_ai.request.seed', 'ai.seed'],
  },
  'ai.streaming': {
    canonicalName: 'gen_ai.response.streaming',
    type: 'boolean',
    brief: 'Whether the request was streamed back.',
    deprecationChain: ['gen_ai.response.streaming', 'ai.streaming'],
  },
  'ai.tags': {
    canonicalName: 'ai.tags',
    type: 'string',
    brief: 'Tags that describe an AI pipeline step.',
    deprecated: true,
    deprecationChain: ['ai.tags'],
  },
  'ai.temperature': {
    canonicalName: 'gen_ai.request.temperature',
    type: 'double',
    brief:
      'For an AI model call, the temperature parameter. Temperature essentially means how random the output will be.',
    deprecationChain: ['gen_ai.request.temperature', 'ai.temperature'],
  },
  'ai.texts': {
    canonicalName: 'gen_ai.input.messages',
    type: 'string[]',
    brief: 'Raw text inputs provided to the model.',
    deprecationChain: [
      'gen_ai.input.messages',
      'ai.input_messages',
      'ai.prompt',
      'ai.prompt.messages',
      'ai.texts',
      'gen_ai.prompt',
      'gen_ai.request.messages',
    ],
  },
  'ai.toolCall.args': {
    canonicalName: 'gen_ai.tool.call.arguments',
    type: 'string',
    brief: 'The arguments of the tool call.',
    deprecationChain: ['gen_ai.tool.call.arguments', 'ai.toolCall.args', 'gen_ai.tool.input'],
  },
  'ai.toolCall.result': {
    canonicalName: 'gen_ai.tool.call.result',
    type: 'string',
    brief: 'The result of the tool call.',
    deprecationChain: [
      'gen_ai.tool.call.result',
      'ai.toolCall.result',
      'anthropic.tool_result.content',
      'gen_ai.tool.message',
      'gen_ai.tool.output',
      'mcp.tool.result.content',
    ],
  },
  'ai.tool_calls': {
    canonicalName: 'gen_ai.output.messages',
    type: 'string[]',
    brief: 'For an AI model call, the tool calls that were made.',
    deprecationChain: [
      'gen_ai.output.messages',
      'ai.response.text',
      'ai.response.toolCalls',
      'ai.responses',
      'ai.tool_calls',
      'gen_ai.response.text',
      'gen_ai.response.tool_calls',
    ],
  },
  'ai.tools': {
    canonicalName: 'gen_ai.tool.definitions',
    type: 'string[]',
    brief: 'For an AI model call, the functions that are available',
    deprecationChain: ['gen_ai.tool.definitions', 'ai.prompt.tools', 'ai.tools', 'gen_ai.request.available_tools'],
  },
  'ai.top_k': {
    canonicalName: 'gen_ai.request.top_k',
    type: 'integer',
    brief:
      'Limits the model to only consider the K most likely next tokens, where K is an integer (e.g., top_k=20 means only the 20 highest probability tokens are considered).',
    deprecationChain: ['gen_ai.request.top_k', 'ai.top_k'],
  },
  'ai.top_p': {
    canonicalName: 'gen_ai.request.top_p',
    type: 'double',
    brief:
      'Limits the model to only consider tokens whose cumulative probability mass adds up to p, where p is a float between 0 and 1 (e.g., top_p=0.7 means only tokens that sum up to 70% of the probability mass are considered).',
    deprecationChain: ['gen_ai.request.top_p', 'ai.top_p'],
  },
  'ai.total_cost': {
    canonicalName: 'gen_ai.cost.total_tokens',
    type: 'currency',
    brief: 'The total cost for the tokens used.',
    deprecationChain: ['gen_ai.cost.total_tokens', 'ai.total_cost'],
  },
  'ai.total_tokens.used': {
    canonicalName: 'gen_ai.usage.total_tokens',
    type: 'integer',
    brief: 'The total number of tokens used to process the prompt.',
    deprecationChain: ['gen_ai.usage.total_tokens', 'ai.total_tokens.used', 'ai.usage.tokens'],
  },
  'ai.usage.tokens': {
    canonicalName: 'gen_ai.usage.total_tokens',
    type: 'integer',
    brief: 'The total number of tokens used for the request and the response.',
    deprecationChain: ['gen_ai.usage.total_tokens', 'ai.total_tokens.used', 'ai.usage.tokens'],
  },
  'ai.values': {
    canonicalName: 'ai.values',
    type: 'string',
    brief: 'The stringified values produced by a Vercel AI SDK object or array generation.',
    deprecated: true,
    deprecationChain: ['ai.values'],
  },
  'ai.warnings': {
    canonicalName: 'ai.warnings',
    type: 'string[]',
    brief: 'Warning messages generated during model execution.',
    deprecated: true,
    deprecationChain: ['ai.warnings'],
  },
  'angular.version': {
    canonicalName: 'angular.version',
    type: 'string',
    brief: 'The version of the Angular framework',
    deprecationChain: ['angular.version'],
  },
  'anthropic.tool_result.content': {
    canonicalName: 'gen_ai.tool.call.result',
    type: 'string',
    brief: 'The content of the tool result.',
    deprecationChain: [
      'gen_ai.tool.call.result',
      'ai.toolCall.result',
      'anthropic.tool_result.content',
      'gen_ai.tool.message',
      'gen_ai.tool.output',
      'mcp.tool.result.content',
    ],
  },
  'app.app_build': {
    canonicalName: 'app.build',
    type: 'string',
    brief: 'Internal build identifier, as it appears on the platform.',
    deprecationChain: ['app.build', 'app.app_build'],
  },
  'app.app_identifier': {
    canonicalName: 'app.identifier',
    type: 'string',
    brief: 'Version-independent application identifier, often a dotted bundle ID.',
    deprecationChain: ['app.identifier', 'app.app_identifier'],
  },
  'app.app_name': {
    canonicalName: 'app.name',
    type: 'string',
    brief: 'Human readable application name, as it appears on the platform.',
    deprecationChain: ['app.name', 'app.app_name'],
  },
  'app.app_start_time': {
    canonicalName: 'app.start_time',
    type: 'string',
    brief: 'Formatted UTC timestamp when the user started the application.',
    deprecationChain: ['app.start_time', 'app.app_start_time'],
  },
  'app.app_version': {
    canonicalName: 'app.version',
    type: 'string',
    brief: 'Human readable application version, as it appears on the platform.',
    deprecationChain: ['app.version', 'app.app_version'],
  },
  'app.build': {
    canonicalName: 'app.build',
    type: 'string',
    brief: 'Internal build identifier, as it appears on the platform.',
    deprecationChain: ['app.build', 'app.app_build'],
  },
  'app.identifier': {
    canonicalName: 'app.identifier',
    type: 'string',
    brief: 'Version-independent application identifier, often a dotted bundle ID.',
    deprecationChain: ['app.identifier', 'app.app_identifier'],
  },
  'app.in_foreground': {
    canonicalName: 'app.in_foreground',
    type: 'boolean',
    brief: 'Whether the application is currently in the foreground.',
    deprecationChain: ['app.in_foreground'],
  },
  'app.name': {
    canonicalName: 'app.name',
    type: 'string',
    brief: 'Human readable application name, as it appears on the platform.',
    deprecationChain: ['app.name', 'app.app_name'],
  },
  'app.start_phase': {
    canonicalName: 'app.start_phase',
    type: 'string',
    brief: 'Whether the app was still starting or had finished starting when the data was recorded.',
    deprecationChain: ['app.start_phase'],
  },
  'app.start_time': {
    canonicalName: 'app.start_time',
    type: 'string',
    brief: 'Formatted UTC timestamp when the user started the application.',
    deprecationChain: ['app.start_time', 'app.app_start_time'],
  },
  'app.version': {
    canonicalName: 'app.version',
    type: 'string',
    brief: 'Human readable application version, as it appears on the platform.',
    deprecationChain: ['app.version', 'app.app_version'],
  },
  'app.vitals.frames.delay.value': {
    canonicalName: 'app.vitals.frames.delay.value',
    type: 'second',
    brief:
      'The sum of all delayed frame durations in seconds during the lifetime of the span. For more information see [frames delay](https://develop.sentry.dev/sdk/performance/frames-delay/).',
    deprecationChain: ['app.vitals.frames.delay.value', 'frames.delay', 'mobile.frames_delay'],
  },
  'app.vitals.frames.frozen.count': {
    canonicalName: 'app.vitals.frames.frozen.count',
    type: 'integer',
    brief: 'The number of frozen frames rendered during the lifetime of the span.',
    deprecationChain: [
      'app.vitals.frames.frozen.count',
      'frames.frozen',
      'mobile.frozen_frames',
      'sentry.frames.frozen',
    ],
  },
  'app.vitals.frames.frozen.rate': {
    canonicalName: 'app.vitals.frames.frozen.rate',
    type: 'percentage',
    brief:
      'The fraction of rendered frames that were frozen, calculated as `app.vitals.frames.frozen.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.',
    deprecationChain: ['app.vitals.frames.frozen.rate', 'frames_frozen_rate'],
  },
  'app.vitals.frames.slow.count': {
    canonicalName: 'app.vitals.frames.slow.count',
    type: 'integer',
    brief: 'The number of slow frames rendered during the lifetime of the span.',
    deprecationChain: ['app.vitals.frames.slow.count', 'frames.slow', 'mobile.slow_frames', 'sentry.frames.slow'],
  },
  'app.vitals.frames.slow.rate': {
    canonicalName: 'app.vitals.frames.slow.rate',
    type: 'percentage',
    brief:
      'The fraction of rendered frames that were slow, calculated as `app.vitals.frames.slow.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.',
    deprecationChain: ['app.vitals.frames.slow.rate', 'frames_slow_rate'],
  },
  'app.vitals.frames.total.count': {
    canonicalName: 'app.vitals.frames.total.count',
    type: 'integer',
    brief: 'The number of total frames rendered during the lifetime of the span.',
    deprecationChain: ['app.vitals.frames.total.count', 'frames.total', 'mobile.total_frames', 'sentry.frames.total'],
  },
  'app.vitals.stall.duration': {
    canonicalName: 'app.vitals.stall.duration',
    type: 'double',
    brief:
      'The combined duration of all stalls in milliseconds. Only applies to React Native. This is computed by Relay.',
    deprecationChain: ['app.vitals.stall.duration', 'stall_total_time'],
  },
  'app.vitals.stall.percentage': {
    canonicalName: 'app.vitals.stall.percentage',
    type: 'percentage',
    brief:
      'The fraction of transaction duration during which the app was stalled, between 0.0 and 1.0. For example, 0.8 represents 80%. Only applies to React Native. This is computed by Relay.',
    deprecationChain: ['app.vitals.stall.percentage', 'stall_percentage'],
  },
  'app.vitals.start.cold.value': {
    canonicalName: 'app.vitals.start.cold.value',
    type: 'millisecond',
    brief: 'The duration of a cold app start in milliseconds',
    deprecationChain: ['app.vitals.start.cold.value', 'app_start_cold'],
  },
  'app.vitals.start.prewarmed': {
    canonicalName: 'app.vitals.start.prewarmed',
    type: 'boolean',
    brief: 'Whether the app start was prewarmed.',
    deprecationChain: ['app.vitals.start.prewarmed'],
  },
  'app.vitals.start.reason': {
    canonicalName: 'app.vitals.start.reason',
    type: 'string',
    brief: 'The reason that triggered the app start.',
    deprecationChain: ['app.vitals.start.reason'],
  },
  'app.vitals.start.screen': {
    canonicalName: 'app.vitals.start.screen',
    type: 'string',
    brief:
      'The screen that is rendered when the app start is complete. This is the screen the user first sees and can interact with after launch. The absence of this attribute on the app start span indicates a background app start where no UI was rendered.',
    deprecationChain: ['app.vitals.start.screen'],
  },
  'app.vitals.start.type': {
    canonicalName: 'app.vitals.start.type',
    type: 'string',
    brief: 'The type of app start, for example `cold` or `warm`',
    deprecationChain: ['app.vitals.start.type', 'app_start_type'],
  },
  'app.vitals.start.warm.value': {
    canonicalName: 'app.vitals.start.warm.value',
    type: 'millisecond',
    brief: 'The duration of a warm app start in milliseconds',
    deprecationChain: ['app.vitals.start.warm.value', 'app_start_warm'],
  },
  'app.vitals.ttfd.value': {
    canonicalName: 'app.vitals.ttfd.value',
    type: 'millisecond',
    brief: 'The duration of time to full display in milliseconds',
    deprecationChain: ['app.vitals.ttfd.value', 'time_to_full_display'],
  },
  'app.vitals.ttid.value': {
    canonicalName: 'app.vitals.ttid.value',
    type: 'millisecond',
    brief: 'The duration of time to initial display in milliseconds',
    deprecationChain: ['app.vitals.ttid.value', 'time_to_initial_display'],
  },
  app_start_cold: {
    canonicalName: 'app.vitals.start.cold.value',
    type: 'double',
    brief: 'The duration of a cold app start in milliseconds',
    deprecationChain: ['app.vitals.start.cold.value', 'app_start_cold'],
  },
  app_start_type: {
    canonicalName: 'app.vitals.start.type',
    type: 'string',
    brief: 'Mobile app start variant. Either cold or warm.',
    deprecationChain: ['app.vitals.start.type', 'app_start_type'],
  },
  app_start_warm: {
    canonicalName: 'app.vitals.start.warm.value',
    type: 'double',
    brief: 'The duration of a warm app start in milliseconds',
    deprecationChain: ['app.vitals.start.warm.value', 'app_start_warm'],
  },
  'art.gc.blocking_count': {
    canonicalName: 'art.gc.blocking_count',
    type: 'integer',
    brief: 'Total number of blocking (stop-the-world) garbage collections performed by the Android Runtime',
    deprecationChain: ['art.gc.blocking_count'],
  },
  'art.gc.blocking_time': {
    canonicalName: 'art.gc.blocking_time',
    type: 'double',
    brief: 'Total time spent in blocking (stop-the-world) garbage collections by the Android Runtime, in milliseconds',
    deprecationChain: ['art.gc.blocking_time'],
  },
  'art.gc.pre_oome_count': {
    canonicalName: 'art.gc.pre_oome_count',
    type: 'integer',
    brief:
      'Total number of garbage collections triggered as a last resort before an OutOfMemoryError by the Android Runtime',
    deprecationChain: ['art.gc.pre_oome_count'],
  },
  'art.gc.total_count': {
    canonicalName: 'art.gc.total_count',
    type: 'integer',
    brief: 'Total number of garbage collections performed by the Android Runtime',
    deprecationChain: ['art.gc.total_count'],
  },
  'art.gc.total_time': {
    canonicalName: 'art.gc.total_time',
    type: 'double',
    brief: 'Total time spent in garbage collection by the Android Runtime, in milliseconds',
    deprecationChain: ['art.gc.total_time'],
  },
  'art.gc.waiting_time': {
    canonicalName: 'art.gc.waiting_time',
    type: 'double',
    brief:
      'Total time threads spent waiting for garbage collection to complete in the Android Runtime, in milliseconds',
    deprecationChain: ['art.gc.waiting_time'],
  },
  'art.memory.free': {
    canonicalName: 'art.memory.free',
    type: 'integer',
    brief: 'Free memory available to the process as reported by the Android Runtime, in bytes',
    deprecationChain: ['art.memory.free'],
  },
  'art.memory.free_until_gc': {
    canonicalName: 'art.memory.free_until_gc',
    type: 'integer',
    brief: 'Free memory available before a garbage collection would be triggered by the Android Runtime, in bytes',
    deprecationChain: ['art.memory.free_until_gc'],
  },
  'art.memory.free_until_oome': {
    canonicalName: 'art.memory.free_until_oome',
    type: 'integer',
    brief: 'Free memory available before an OutOfMemoryError would be thrown by the Android Runtime, in bytes',
    deprecationChain: ['art.memory.free_until_oome'],
  },
  'art.memory.max': {
    canonicalName: 'art.memory.max',
    type: 'integer',
    brief: 'Maximum memory the process is allowed to use as reported by the Android Runtime, in bytes',
    deprecationChain: ['art.memory.max'],
  },
  'art.memory.total': {
    canonicalName: 'art.memory.total',
    type: 'integer',
    brief: 'Total memory currently allocated to the process by the Android Runtime, in bytes',
    deprecationChain: ['art.memory.total'],
  },
  'aws.cloudwatch.logs.log_group': {
    canonicalName: 'aws.cloudwatch.logs.log_group',
    type: 'string',
    brief: 'The name of the CloudWatch Logs log group',
    deprecationChain: ['aws.cloudwatch.logs.log_group'],
  },
  'aws.cloudwatch.logs.log_stream': {
    canonicalName: 'aws.cloudwatch.logs.log_stream',
    type: 'string',
    brief: 'The name of the CloudWatch Logs log stream',
    deprecationChain: ['aws.cloudwatch.logs.log_stream'],
  },
  'aws.cloudwatch.logs.url': {
    canonicalName: 'aws.cloudwatch.logs.url',
    type: 'string',
    brief: 'The URL to the CloudWatch Logs log group',
    deprecationChain: ['aws.cloudwatch.logs.url'],
  },
  'aws.dynamodb.attribute_definitions': {
    canonicalName: 'aws.dynamodb.attribute_definitions',
    type: 'string[]',
    brief: 'The JSON-serialized value of each item in the `AttributeDefinitions` request field.',
    deprecationChain: ['aws.dynamodb.attribute_definitions'],
  },
  'aws.dynamodb.attributes_to_get': {
    canonicalName: 'aws.dynamodb.attributes_to_get',
    type: 'string[]',
    brief: 'The value of the `AttributesToGet` request parameter.',
    deprecationChain: ['aws.dynamodb.attributes_to_get'],
  },
  'aws.dynamodb.consistent_read': {
    canonicalName: 'aws.dynamodb.consistent_read',
    type: 'boolean',
    brief: 'The value of the `ConsistentRead` request parameter.',
    deprecationChain: ['aws.dynamodb.consistent_read'],
  },
  'aws.dynamodb.consumed_capacity': {
    canonicalName: 'aws.dynamodb.consumed_capacity',
    type: 'string[]',
    brief: 'The JSON-serialized value of each item in the `ConsumedCapacity` response field.',
    deprecationChain: ['aws.dynamodb.consumed_capacity'],
  },
  'aws.dynamodb.count': {
    canonicalName: 'aws.dynamodb.count',
    type: 'integer',
    brief: 'The value of the `Count` response parameter.',
    deprecationChain: ['aws.dynamodb.count'],
  },
  'aws.dynamodb.exclusive_start_table': {
    canonicalName: 'aws.dynamodb.exclusive_start_table',
    type: 'string',
    brief: 'The value of the `ExclusiveStartTableName` request parameter.',
    deprecationChain: ['aws.dynamodb.exclusive_start_table'],
  },
  'aws.dynamodb.global_secondary_index_updates': {
    canonicalName: 'aws.dynamodb.global_secondary_index_updates',
    type: 'string[]',
    brief: 'The JSON-serialized value of each item in the `GlobalSecondaryIndexUpdates` request field.',
    deprecationChain: ['aws.dynamodb.global_secondary_index_updates'],
  },
  'aws.dynamodb.global_secondary_indexes': {
    canonicalName: 'aws.dynamodb.global_secondary_indexes',
    type: 'string[]',
    brief: 'The JSON-serialized value of each item of the `GlobalSecondaryIndexes` request field.',
    deprecationChain: ['aws.dynamodb.global_secondary_indexes'],
  },
  'aws.dynamodb.index_name': {
    canonicalName: 'aws.dynamodb.index_name',
    type: 'string',
    brief: 'The value of the `IndexName` request parameter.',
    deprecationChain: ['aws.dynamodb.index_name'],
  },
  'aws.dynamodb.item_collection_metrics': {
    canonicalName: 'aws.dynamodb.item_collection_metrics',
    type: 'string',
    brief: 'The JSON-serialized value of the `ItemCollectionMetrics` response field.',
    deprecationChain: ['aws.dynamodb.item_collection_metrics'],
  },
  'aws.dynamodb.limit': {
    canonicalName: 'aws.dynamodb.limit',
    type: 'integer',
    brief: 'The value of the `Limit` request parameter.',
    deprecationChain: ['aws.dynamodb.limit'],
  },
  'aws.dynamodb.local_secondary_indexes': {
    canonicalName: 'aws.dynamodb.local_secondary_indexes',
    type: 'string[]',
    brief: 'The JSON-serialized value of each item of the `LocalSecondaryIndexes` request field.',
    deprecationChain: ['aws.dynamodb.local_secondary_indexes'],
  },
  'aws.dynamodb.projection': {
    canonicalName: 'aws.dynamodb.projection',
    type: 'string',
    brief: 'The value of the `ProjectionExpression` request parameter.',
    deprecationChain: ['aws.dynamodb.projection'],
  },
  'aws.dynamodb.provisioned_read_capacity': {
    canonicalName: 'aws.dynamodb.provisioned_read_capacity',
    type: 'double',
    brief: 'The value of the `ProvisionedThroughput.ReadCapacityUnits` request parameter.',
    deprecationChain: ['aws.dynamodb.provisioned_read_capacity'],
  },
  'aws.dynamodb.provisioned_write_capacity': {
    canonicalName: 'aws.dynamodb.provisioned_write_capacity',
    type: 'double',
    brief: 'The value of the `ProvisionedThroughput.WriteCapacityUnits` request parameter.',
    deprecationChain: ['aws.dynamodb.provisioned_write_capacity'],
  },
  'aws.dynamodb.scan_forward': {
    canonicalName: 'aws.dynamodb.scan_forward',
    type: 'boolean',
    brief: 'The value of the `ScanIndexForward` request parameter.',
    deprecationChain: ['aws.dynamodb.scan_forward'],
  },
  'aws.dynamodb.scanned_count': {
    canonicalName: 'aws.dynamodb.scanned_count',
    type: 'integer',
    brief: 'The value of the `ScannedCount` response parameter.',
    deprecationChain: ['aws.dynamodb.scanned_count'],
  },
  'aws.dynamodb.segment': {
    canonicalName: 'aws.dynamodb.segment',
    type: 'integer',
    brief: 'The value of the `Segment` request parameter.',
    deprecationChain: ['aws.dynamodb.segment'],
  },
  'aws.dynamodb.select': {
    canonicalName: 'aws.dynamodb.select',
    type: 'string',
    brief: 'The value of the `Select` request parameter.',
    deprecationChain: ['aws.dynamodb.select'],
  },
  'aws.dynamodb.table_count': {
    canonicalName: 'aws.dynamodb.table_count',
    type: 'integer',
    brief: 'The number of items in the `TableNames` response parameter.',
    deprecationChain: ['aws.dynamodb.table_count'],
  },
  'aws.dynamodb.table_names': {
    canonicalName: 'aws.dynamodb.table_names',
    type: 'string[]',
    brief: 'The keys in the `RequestItems` object field.',
    deprecationChain: ['aws.dynamodb.table_names'],
  },
  'aws.dynamodb.total_segments': {
    canonicalName: 'aws.dynamodb.total_segments',
    type: 'integer',
    brief: 'The value of the `TotalSegments` request parameter.',
    deprecationChain: ['aws.dynamodb.total_segments'],
  },
  'aws.extended_request_id': {
    canonicalName: 'aws.extended_request_id',
    type: 'string',
    brief: 'The AWS extended request ID as returned in the response headers.',
    deprecationChain: ['aws.extended_request_id', 'aws.request.extended_id'],
  },
  'aws.kinesis.stream.name': {
    canonicalName: 'aws.kinesis.stream_name',
    type: 'string',
    brief: 'The name of the AWS Kinesis stream the request refers to.',
    deprecationChain: ['aws.kinesis.stream_name', 'aws.kinesis.stream.name'],
  },
  'aws.kinesis.stream_name': {
    canonicalName: 'aws.kinesis.stream_name',
    type: 'string',
    brief: 'The name of the AWS Kinesis stream the request refers to.',
    deprecationChain: ['aws.kinesis.stream_name', 'aws.kinesis.stream.name'],
  },
  'aws.lambda.aws_request_id': {
    canonicalName: 'faas.invocation_id',
    type: 'string',
    brief: 'The AWS request ID as received by the Lambda function runtime',
    deprecationChain: ['faas.invocation_id', 'aws.lambda.aws_request_id', 'faas.execution'],
  },
  'aws.lambda.execution_duration_in_millis': {
    canonicalName: 'aws.lambda.execution_duration_in_millis',
    type: 'double',
    brief: 'The execution duration of the Lambda function invocation in milliseconds',
    deprecationChain: ['aws.lambda.execution_duration_in_millis'],
  },
  'aws.lambda.function_name': {
    canonicalName: 'faas.name',
    type: 'string',
    brief: 'The name of the Lambda function',
    deprecationChain: ['faas.name', 'aws.lambda.function_name'],
  },
  'aws.lambda.function_version': {
    canonicalName: 'faas.version',
    type: 'string',
    brief: 'The version of the Lambda function',
    deprecationChain: ['faas.version', 'aws.lambda.function_version'],
  },
  'aws.lambda.initialization_type': {
    canonicalName: 'aws.lambda.initialization_type',
    type: 'string',
    brief: 'How AWS Lambda initialized the execution environment, as reported by AWS_LAMBDA_INITIALIZATION_TYPE.',
    deprecationChain: ['aws.lambda.initialization_type'],
  },
  'aws.lambda.invoked_arn': {
    canonicalName: 'aws.lambda.invoked_arn',
    type: 'string',
    brief: 'The full ARN of the Lambda function that was invoked',
    deprecationChain: ['aws.lambda.invoked_arn', 'aws.lambda.invoked_function_arn'],
  },
  'aws.lambda.invoked_function_arn': {
    canonicalName: 'aws.lambda.invoked_arn',
    type: 'string',
    brief: 'The full ARN of the Lambda function that was invoked',
    deprecationChain: ['aws.lambda.invoked_arn', 'aws.lambda.invoked_function_arn'],
  },
  'aws.lambda.remaining_time_in_millis': {
    canonicalName: 'aws.lambda.remaining_time_in_millis',
    type: 'double',
    brief: 'The remaining time in milliseconds before the Lambda function times out',
    deprecationChain: ['aws.lambda.remaining_time_in_millis'],
  },
  'aws.lambda.resource_mapping.id': {
    canonicalName: 'aws.lambda.resource_mapping.id',
    type: 'string',
    brief:
      "The UUID of the [AWS Lambda EventSource Mapping](https://docs.aws.amazon.com/AWSCloudFormation/latest/UserGuide/aws-resource-lambda-eventsourcemapping.html). An event source is mapped to a lambda function. Its contents are read by Lambda and used to trigger a function. This isn't available in the lambda execution context or the lambda runtime environment. This is going to be populated by the AWS SDK for each language when that UUID is present. Some of these operations are Create/Delete/Get/List/Update EventSourceMapping.",
    deprecationChain: ['aws.lambda.resource_mapping.id'],
  },
  'aws.lambda.target_function.name': {
    canonicalName: 'aws.lambda.target_function.name',
    type: 'string',
    brief: 'The name of the AWS Lambda function that an AWS SDK call acts on.',
    deprecationChain: ['aws.lambda.target_function.name'],
  },
  'aws.lambda.web.endpoint_name': {
    canonicalName: 'aws.lambda.web.endpoint_name',
    type: 'string',
    brief:
      'The name of the AWS Lambda Web Function endpoint that received the request, as reported by the lambda-web-endpoint-name request header.',
    deprecationChain: ['aws.lambda.web.endpoint_name'],
  },
  'aws.log.group.names': {
    canonicalName: 'aws.log.group.names',
    type: 'string[]',
    brief: 'The name(s) of the AWS log group(s) an application is writing to.',
    deprecationChain: ['aws.log.group.names'],
  },
  'aws.log.stream.names': {
    canonicalName: 'aws.log.stream.names',
    type: 'string[]',
    brief: 'The name(s) of the AWS log stream(s) an application is writing to.',
    deprecationChain: ['aws.log.stream.names'],
  },
  'aws.operation_name': {
    canonicalName: 'rpc.method',
    type: 'string',
    brief: 'The name of the API operation invoked on an AWS service.',
    deprecationChain: ['rpc.method', 'aws.operation_name'],
  },
  'aws.request.extended_id': {
    canonicalName: 'aws.extended_request_id',
    type: 'string',
    brief: 'The AWS extended request ID as returned in the response headers.',
    deprecationChain: ['aws.extended_request_id', 'aws.request.extended_id'],
  },
  'aws.request.id': {
    canonicalName: 'aws.request_id',
    type: 'string',
    brief: 'The AWS request ID as returned in the response headers.',
    deprecationChain: ['aws.request_id', 'aws.request.id'],
  },
  'aws.request.url': {
    canonicalName: 'url.full',
    type: 'string',
    brief: 'The URL of the AWS API request.',
    deprecationChain: [
      'url.full',
      'aws.request.url',
      'http.url',
      'integrity.document_url',
      'messaging.url',
      'sentry.request.url',
      'url',
    ],
  },
  'aws.request_id': {
    canonicalName: 'aws.request_id',
    type: 'string',
    brief: 'The AWS request ID as returned in the response headers.',
    deprecationChain: ['aws.request_id', 'aws.request.id'],
  },
  'aws.s3.bucket': {
    canonicalName: 'aws.s3.bucket',
    type: 'string',
    brief: 'The S3 bucket name the request refers to.',
    deprecationChain: ['aws.s3.bucket'],
  },
  'aws.s3.copy_source': {
    canonicalName: 'aws.s3.copy_source',
    type: 'string',
    brief: 'The source object (in the form bucket/key) for the copy operation.',
    deprecationChain: ['aws.s3.copy_source'],
  },
  'aws.s3.delete': {
    canonicalName: 'aws.s3.delete',
    type: 'string',
    brief: 'The JSON-serialized value of Delete request field, which specifies the objects to be deleted.',
    deprecationChain: ['aws.s3.delete'],
  },
  'aws.s3.key': {
    canonicalName: 'aws.s3.key',
    type: 'string',
    brief: 'The S3 object key the request refers to. Corresponds to the --key parameter of the S3 API operations.',
    deprecationChain: ['aws.s3.key'],
  },
  'aws.s3.part_number': {
    canonicalName: 'aws.s3.part_number',
    type: 'integer',
    brief:
      'The part number of the part being uploaded in a multipart-upload operation. This is a positive integer between 1 and 10,000.',
    deprecationChain: ['aws.s3.part_number'],
  },
  'aws.s3.upload_id': {
    canonicalName: 'aws.s3.upload_id',
    type: 'string',
    brief: 'Upload ID that identifies the multipart upload.',
    deprecationChain: ['aws.s3.upload_id'],
  },
  'aws.secretsmanager.secret.arn': {
    canonicalName: 'aws.secretsmanager.secret.arn',
    type: 'string',
    brief: 'The ARN of the Secret stored in Secrets Manager.',
    deprecationChain: ['aws.secretsmanager.secret.arn'],
  },
  'aws.secretsmanager.secret.name': {
    canonicalName: 'aws.secretsmanager.secret.name',
    type: 'string',
    brief: 'The name of the secret stored in AWS Secrets Manager.',
    deprecationChain: ['aws.secretsmanager.secret.name'],
  },
  'aws.sns.topic.arn': {
    canonicalName: 'aws.sns.topic.arn',
    type: 'string',
    brief:
      'The ARN of the AWS SNS Topic. An Amazon SNS topic is a logical access point that acts as a communication channel.',
    deprecationChain: ['aws.sns.topic.arn'],
  },
  'aws.sqs.queue.url': {
    canonicalName: 'aws.sqs.queue.url',
    type: 'string',
    brief:
      'The URL of the AWS SQS Queue. It’s a unique identifier for a queue in Amazon Simple Queue Service (SQS) and is used to access the queue and perform actions on it.',
    deprecationChain: ['aws.sqs.queue.url'],
  },
  'aws.step_functions.activity.arn': {
    canonicalName: 'aws.step_functions.activity.arn',
    type: 'string',
    brief: 'The ARN of the AWS Step Functions Activity.',
    deprecationChain: ['aws.step_functions.activity.arn'],
  },
  'aws.step_functions.activity.name': {
    canonicalName: 'aws.step_functions.activity.name',
    type: 'string',
    brief: 'The name of the AWS Step Functions activity.',
    deprecationChain: ['aws.step_functions.activity.name'],
  },
  'aws.step_functions.execution.arn': {
    canonicalName: 'aws.step_functions.execution.arn',
    type: 'string',
    brief: 'The ARN of the AWS Step Functions Execution.',
    deprecationChain: ['aws.step_functions.execution.arn'],
  },
  'aws.step_functions.state_machine.arn': {
    canonicalName: 'aws.step_functions.state_machine.arn',
    type: 'string',
    brief: 'The ARN of the AWS Step Functions State Machine.',
    deprecationChain: ['aws.step_functions.state_machine.arn'],
  },
  'aws.step_functions.state_machine.name': {
    canonicalName: 'aws.step_functions.state_machine.name',
    type: 'string',
    brief: 'The name of the AWS Step Functions state machine.',
    deprecationChain: ['aws.step_functions.state_machine.name'],
  },
  aws_region: {
    canonicalName: 'cloud.region',
    type: 'string',
    brief: 'The geographical region the AWS resource is running',
    deprecationChain: ['cloud.region', 'aws_region', 'gcp_region'],
  },
  blocked_main_thread: {
    canonicalName: 'blocked_main_thread',
    type: 'boolean',
    brief: 'Whether the main thread was blocked by the span.',
    deprecationChain: ['blocked_main_thread'],
  },
  'browser.bfcache.frame': {
    canonicalName: 'browser.bfcache.frame',
    type: 'string',
    brief:
      "Which frame in the page's frame tree a back/forward cache not-restored reason originated from: the top document or a child frame.",
    deprecationChain: ['browser.bfcache.frame'],
  },
  'browser.bfcache.not_restored_reason_count': {
    canonicalName: 'browser.bfcache.not_restored_reason_count',
    type: 'integer',
    brief:
      'The number of reported reasons a page was not restored from the back/forward cache on a back/forward navigation. 0 when the browser reported no reasons (e.g. non-Chromium browsers).',
    deprecationChain: ['browser.bfcache.not_restored_reason_count'],
  },
  'browser.bfcache.outcome': {
    canonicalName: 'browser.bfcache.outcome',
    type: 'string',
    brief:
      "Whether a back/forward navigation was restored from the browser's back/forward cache (bfcache). 'hit' means the page was restored; 'miss' means it was reloaded.",
    deprecationChain: ['browser.bfcache.outcome'],
  },
  'browser.bfcache.reason': {
    canonicalName: 'browser.bfcache.reason',
    type: 'string',
    brief:
      'A browser-reported reason a page was not restored from the back/forward cache on a back/forward navigation, taken from the notRestoredReasons API. Reported per reason (a single miss can have several). Currently Chromium-only.',
    deprecationChain: ['browser.bfcache.reason'],
  },
  'browser.name': {
    canonicalName: 'browser.name',
    type: 'string',
    brief: 'The name of the browser.',
    deprecationChain: ['browser.name', 'sentry.browser.name'],
  },
  'browser.navigation.id': {
    canonicalName: 'browser.navigation.id',
    type: 'integer',
    brief:
      "The identifier of the navigation the measurement belongs to, incremented by the browser for each navigation within a page's lifetime.",
    deprecationChain: ['browser.navigation.id'],
  },
  'browser.navigation.type': {
    canonicalName: 'browser.navigation.type',
    type: 'string',
    brief: 'The type of navigation the browser performed to arrive at the page the metrics were measured on.',
    deprecationChain: ['browser.navigation.type'],
  },
  'browser.paint.type': {
    canonicalName: 'browser.paint.type',
    type: 'string',
    brief: 'The type of paint timing entry reported by the browser.',
    deprecationChain: ['browser.paint.type'],
  },
  'browser.performance.navigation.activation_start': {
    canonicalName: 'browser.performance.navigation.activation_start',
    type: 'double',
    brief: 'The time between initiating a navigation to a page and the browser activating the page',
    deprecationChain: ['browser.performance.navigation.activation_start', 'performance.activationStart'],
  },
  'browser.performance.time_origin': {
    canonicalName: 'browser.performance.time_origin',
    type: 'double',
    brief: "The browser's performance.timeOrigin timestamp representing the time when the pageload was initiated",
    deprecationChain: ['browser.performance.time_origin', 'performance.timeOrigin'],
  },
  'browser.report.blocked_url': {
    canonicalName: 'browser.report.blocked_url',
    type: 'string',
    brief: 'The URL of the resource that the policy blocked, or would have blocked if it were enforced.',
    deprecationChain: ['browser.report.blocked_url', 'integrity.blocked_url'],
  },
  'browser.report.coop.effective_policy': {
    canonicalName: 'browser.report.coop.effective_policy',
    type: 'string',
    brief: 'The value the policy is set to.',
    deprecationChain: ['browser.report.coop.effective_policy'],
  },
  'browser.report.coop.initial_popup_url': {
    canonicalName: 'browser.report.coop.initial_popup_url',
    type: 'string',
    brief: 'The initial URL of the popup.',
    deprecationChain: ['browser.report.coop.initial_popup_url'],
  },
  'browser.report.coop.next_response_url': {
    canonicalName: 'browser.report.coop.next_response_url',
    type: 'string',
    brief: 'The URL of the page that was navigated to.',
    deprecationChain: ['browser.report.coop.next_response_url'],
  },
  'browser.report.coop.openee_url': {
    canonicalName: 'browser.report.coop.openee_url',
    type: 'string',
    brief: 'The URL of the opened window.',
    deprecationChain: ['browser.report.coop.openee_url'],
  },
  'browser.report.coop.opener_url': {
    canonicalName: 'browser.report.coop.opener_url',
    type: 'string',
    brief: 'The URL of the window that opened the new window.',
    deprecationChain: ['browser.report.coop.opener_url'],
  },
  'browser.report.coop.other_document_url': {
    canonicalName: 'browser.report.coop.other_document_url',
    type: 'string',
    brief: 'The URL of the other document involved in the access.',
    deprecationChain: ['browser.report.coop.other_document_url'],
  },
  'browser.report.coop.previous_response_url': {
    canonicalName: 'browser.report.coop.previous_response_url',
    type: 'string',
    brief: 'The URL of the page that was navigated away from.',
    deprecationChain: ['browser.report.coop.previous_response_url'],
  },
  'browser.report.coop.property': {
    canonicalName: 'browser.report.coop.property',
    type: 'string',
    brief: 'The window property that was accessed across a Cross-Origin-Opener-Policy boundary.',
    deprecationChain: ['browser.report.coop.property'],
  },
  'browser.report.csp.effective_directive': {
    canonicalName: 'browser.report.csp.effective_directive',
    type: 'string',
    brief: 'The directive that the violation falls under.',
    deprecationChain: ['browser.report.csp.effective_directive'],
  },
  'browser.report.csp.original_policy': {
    canonicalName: 'browser.report.csp.original_policy',
    type: 'string',
    brief: 'The full policy that was violated.',
    deprecationChain: ['browser.report.csp.original_policy'],
  },
  'browser.report.csp.sample': {
    canonicalName: 'browser.report.csp.sample',
    type: 'string',
    brief: 'The first characters of the code that caused the violation.',
    deprecationChain: ['browser.report.csp.sample'],
  },
  'browser.report.destination': {
    canonicalName: 'browser.report.destination',
    type: 'string',
    brief: 'What kind of resource the report is about.',
    deprecationChain: ['browser.report.destination', 'integrity.destination'],
  },
  'browser.report.nel.phase': {
    canonicalName: 'browser.report.nel.phase',
    type: 'string',
    brief: 'The phase of the request in which a network error occurred.',
    deprecationChain: ['browser.report.nel.phase', 'nel.phase'],
  },
  'browser.report.nel.sampling_fraction': {
    canonicalName: 'browser.report.nel.sampling_fraction',
    type: 'double',
    brief:
      'The fraction of requests that the reporting policy samples. If the report is about a successful request, this is the fraction for successful requests, otherwise the fraction for failed requests.',
    deprecationChain: ['browser.report.nel.sampling_fraction', 'nel.sampling_fraction', 'nel.sampling_function'],
  },
  'browser.report.report_only': {
    canonicalName: 'browser.report.report_only',
    type: 'boolean',
    brief: 'Whether the violated policy was report-only (true) or enforced (false).',
    deprecationChain: ['browser.report.report_only', 'integrity.report_only'],
  },
  'browser.report.subtype': {
    canonicalName: 'browser.report.subtype',
    type: 'string',
    brief: 'The kind of report within its report type, such as the type of a network error or COOP violation.',
    deprecationChain: ['browser.report.subtype', 'nel.type'],
  },
  'browser.report.type': {
    canonicalName: 'browser.report.type',
    type: 'string',
    brief: 'A browser report sent via reporting API..',
    deprecationChain: ['browser.report.type'],
  },
  'browser.script.invoker': {
    canonicalName: 'browser.script.invoker',
    type: 'string',
    brief: 'How a script was called in the browser.',
    deprecationChain: ['browser.script.invoker'],
  },
  'browser.script.invoker_type': {
    canonicalName: 'browser.script.invoker_type',
    type: 'string',
    brief: 'Browser script entry point type.',
    deprecationChain: ['browser.script.invoker_type'],
  },
  'browser.script.source_char_position': {
    canonicalName: 'browser.script.source_char_position',
    type: 'integer',
    brief: 'A number representing the script character position of the script.',
    deprecationChain: ['browser.script.source_char_position'],
  },
  'browser.version': {
    canonicalName: 'browser.version',
    type: 'string',
    brief: 'The version of the browser.',
    deprecationChain: ['browser.version', 'sentry.browser.version'],
  },
  'browser.web_vital.cls.report_event': {
    canonicalName: 'browser.web_vital.cls.report_event',
    type: 'string',
    brief: 'The event that caused the SDK to report CLS (pagehide or navigation)',
    deprecated: true,
    deprecationChain: ['browser.web_vital.cls.report_event'],
  },
  'browser.web_vital.cls.source.<key>': {
    canonicalName: 'browser.web_vital.cls.source.<key>',
    type: 'string',
    brief: 'The HTML elements or components responsible for the layout shift. <key> is a numeric index from 1 to N',
    deprecationChain: ['browser.web_vital.cls.source.<key>', 'cls.source.<key>'],
  },
  'browser.web_vital.cls.value': {
    canonicalName: 'browser.web_vital.cls.value',
    type: 'double',
    brief: 'The value of the recorded Cumulative Layout Shift (CLS) web vital',
    deprecationChain: ['browser.web_vital.cls.value', 'cls'],
  },
  'browser.web_vital.fcp.value': {
    canonicalName: 'browser.web_vital.fcp.value',
    type: 'millisecond',
    brief: 'The time it takes for the browser to render the first piece of meaningful content on the screen',
    deprecationChain: ['browser.web_vital.fcp.value', 'fcp'],
  },
  'browser.web_vital.fp.value': {
    canonicalName: 'browser.web_vital.fp.value',
    type: 'millisecond',
    brief: 'The time in milliseconds it takes for the browser to render the first pixel on the screen',
    deprecationChain: ['browser.web_vital.fp.value', 'fp'],
  },
  'browser.web_vital.inp.input_delay': {
    canonicalName: 'browser.web_vital.inp.input_delay',
    type: 'double',
    brief:
      'The time between the user interacting with the page and the browser starting to run the event handlers, for the interaction INP was reported on, in milliseconds',
    deprecationChain: ['browser.web_vital.inp.input_delay'],
  },
  'browser.web_vital.inp.interaction_type': {
    canonicalName: 'browser.web_vital.inp.interaction_type',
    type: 'string',
    brief: 'The kind of user interaction INP was reported on',
    deprecationChain: ['browser.web_vital.inp.interaction_type'],
  },
  'browser.web_vital.inp.presentation_delay': {
    canonicalName: 'browser.web_vital.inp.presentation_delay',
    type: 'double',
    brief:
      'The time between the event handlers finishing and the browser presenting the next frame, for the interaction INP was reported on, in milliseconds',
    deprecationChain: ['browser.web_vital.inp.presentation_delay'],
  },
  'browser.web_vital.inp.processing_duration': {
    canonicalName: 'browser.web_vital.inp.processing_duration',
    type: 'double',
    brief: 'The time it took the event handlers to run, for the interaction INP was reported on, in milliseconds',
    deprecationChain: ['browser.web_vital.inp.processing_duration'],
  },
  'browser.web_vital.inp.target': {
    canonicalName: 'browser.web_vital.inp.target',
    type: 'string',
    brief:
      'The HTML element selector or component name of the element the user interacted with, for the interaction INP was reported on',
    deprecationChain: ['browser.web_vital.inp.target'],
  },
  'browser.web_vital.inp.value': {
    canonicalName: 'browser.web_vital.inp.value',
    type: 'millisecond',
    brief: 'The value of the recorded Interaction to Next Paint (INP) web vital',
    deprecationChain: ['browser.web_vital.inp.value', 'inp'],
  },
  'browser.web_vital.lcp.element': {
    canonicalName: 'browser.web_vital.lcp.element',
    type: 'string',
    brief: 'The HTML element selector or component name for which LCP was reported',
    deprecationChain: ['browser.web_vital.lcp.element', 'lcp.element'],
  },
  'browser.web_vital.lcp.element_render_delay': {
    canonicalName: 'browser.web_vital.lcp.element_render_delay',
    type: 'double',
    brief: 'The time between the LCP resource finishing loading and the LCP element being rendered, in milliseconds',
    deprecationChain: ['browser.web_vital.lcp.element_render_delay'],
  },
  'browser.web_vital.lcp.id': {
    canonicalName: 'browser.web_vital.lcp.id',
    type: 'string',
    brief: 'The id of the dom element responsible for the largest contentful paint',
    deprecationChain: ['browser.web_vital.lcp.id', 'lcp.id'],
  },
  'browser.web_vital.lcp.load_time': {
    canonicalName: 'browser.web_vital.lcp.load_time',
    type: 'integer',
    brief: 'The time it took for the LCP element to be loaded',
    deprecationChain: ['browser.web_vital.lcp.load_time', 'lcp.loadTime'],
  },
  'browser.web_vital.lcp.render_time': {
    canonicalName: 'browser.web_vital.lcp.render_time',
    type: 'integer',
    brief: 'The time it took for the LCP element to be rendered',
    deprecationChain: ['browser.web_vital.lcp.render_time', 'lcp.renderTime'],
  },
  'browser.web_vital.lcp.report_event': {
    canonicalName: 'browser.web_vital.lcp.report_event',
    type: 'string',
    brief: 'The event that caused the SDK to report LCP (pagehide or navigation)',
    deprecated: true,
    deprecationChain: ['browser.web_vital.lcp.report_event'],
  },
  'browser.web_vital.lcp.resource_load_delay': {
    canonicalName: 'browser.web_vital.lcp.resource_load_delay',
    type: 'double',
    brief:
      'The time between the first byte of the document arriving and the browser starting to load the LCP resource, in milliseconds',
    deprecationChain: ['browser.web_vital.lcp.resource_load_delay'],
  },
  'browser.web_vital.lcp.resource_load_duration': {
    canonicalName: 'browser.web_vital.lcp.resource_load_duration',
    type: 'double',
    brief: 'The time it took to load the LCP resource, in milliseconds',
    deprecationChain: ['browser.web_vital.lcp.resource_load_duration'],
  },
  'browser.web_vital.lcp.size': {
    canonicalName: 'browser.web_vital.lcp.size',
    type: 'integer',
    brief: 'The size of the largest contentful paint element',
    deprecationChain: ['browser.web_vital.lcp.size', 'lcp.size'],
  },
  'browser.web_vital.lcp.url': {
    canonicalName: 'browser.web_vital.lcp.url',
    type: 'string',
    brief: 'The url of the dom element responsible for the largest contentful paint',
    deprecationChain: ['browser.web_vital.lcp.url', 'lcp.url'],
  },
  'browser.web_vital.lcp.value': {
    canonicalName: 'browser.web_vital.lcp.value',
    type: 'millisecond',
    brief: 'The value of the recorded Largest Contentful Paint (LCP) web vital',
    deprecationChain: ['browser.web_vital.lcp.value', 'lcp'],
  },
  'browser.web_vital.ttfb.request_time': {
    canonicalName: 'browser.web_vital.ttfb.request_time',
    type: 'double',
    brief:
      "The time it takes for the server to process the initial request and send the first byte of a response to the user's browser",
    deprecationChain: ['browser.web_vital.ttfb.request_time', 'ttfb.requestTime'],
  },
  'browser.web_vital.ttfb.value': {
    canonicalName: 'browser.web_vital.ttfb.value',
    type: 'millisecond',
    brief: 'The value of the recorded Time To First Byte (TTFB) web vital in Milliseconds',
    deprecationChain: ['browser.web_vital.ttfb.value', 'ttfb'],
  },
  'cache.hit': {
    canonicalName: 'cache.hit',
    type: 'boolean',
    brief: 'If the cache was hit during this span.',
    deprecationChain: ['cache.hit'],
  },
  'cache.item_age': {
    canonicalName: 'cache.item_age',
    type: 'second',
    brief: 'The age of the cache entry in seconds, measured at read time.',
    deprecationChain: ['cache.item_age'],
  },
  'cache.item_size': {
    canonicalName: 'cache.item_size',
    type: 'byte',
    brief: 'The size of the requested item in the cache. In bytes.',
    deprecationChain: ['cache.item_size'],
  },
  'cache.key': {
    canonicalName: 'cache.key',
    type: 'string[]',
    brief: 'The key of the cache accessed.',
    deprecationChain: ['cache.key'],
  },
  'cache.operation': {
    canonicalName: 'cache.operation',
    type: 'string',
    brief: 'The operation being performed on the cache.',
    deprecationChain: ['cache.operation'],
  },
  'cache.tags': {
    canonicalName: 'cache.tags',
    type: 'string[]',
    brief: 'The tags attached to the cache entry. Tags group entries so a cache can invalidate them together.',
    deprecationChain: ['cache.tags'],
  },
  'cache.ttl': {
    canonicalName: 'cache.ttl',
    type: 'integer',
    brief: 'The TTL (maximum lifetime) of the cache entry in seconds',
    deprecationChain: ['cache.ttl'],
  },
  'cache.write': {
    canonicalName: 'cache.write',
    type: 'boolean',
    brief: 'If the cache operation resulted in a write to the cache.',
    deprecationChain: ['cache.write'],
  },
  channel: {
    canonicalName: 'channel',
    type: 'string',
    brief: 'The channel name that is being used.',
    deprecationChain: ['channel'],
  },
  'client.address': {
    canonicalName: 'client.address',
    type: 'string',
    brief:
      'Client address - domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.',
    deprecationChain: ['client.address', 'http.client_ip'],
  },
  'client.as.number': {
    canonicalName: 'client.as.number',
    type: 'integer',
    brief: 'Autonomous system number (ASN) associated with the client IP address.',
    deprecationChain: ['client.as.number'],
  },
  'client.as.organization': {
    canonicalName: 'client.as.organization',
    type: 'string',
    brief: 'The name of the organization associated with the autonomous system of the client IP address.',
    deprecationChain: ['client.as.organization'],
  },
  'client.port': {
    canonicalName: 'client.port',
    type: 'integer',
    brief: 'Client port number.',
    deprecationChain: ['client.port'],
  },
  client_sample_rate: {
    canonicalName: 'sentry.client_sample_rate',
    type: 'double',
    brief: 'Rate at which a telemetry item (e.g. a span, or metric) was sampled in the SDK.',
    deprecationChain: ['client_sample_rate', 'sentry.client_sample_rate'],
  },
  'cloud.account.id': {
    canonicalName: 'cloud.account.id',
    type: 'string',
    brief: 'The cloud account ID the resource is assigned to',
    deprecationChain: ['cloud.account.id'],
  },
  'cloud.availability_zone': {
    canonicalName: 'cloud.availability_zone',
    type: 'string',
    brief: 'Cloud regions often have multiple, isolated locations known as zones to increase availability',
    deprecationChain: ['cloud.availability_zone'],
  },
  'cloud.platform': {
    canonicalName: 'cloud.platform',
    type: 'string',
    brief: 'The cloud platform in use',
    deprecationChain: ['cloud.platform'],
  },
  'cloud.provider': {
    canonicalName: 'cloud.provider',
    type: 'string',
    brief: 'Name of the cloud provider',
    deprecationChain: ['cloud.provider'],
  },
  'cloud.region': {
    canonicalName: 'cloud.region',
    type: 'string',
    brief: 'The geographical region the resource is running',
    deprecationChain: ['cloud.region', 'aws_region', 'gcp_region'],
  },
  'cloud.resource_id': {
    canonicalName: 'cloud.resource_id',
    type: 'string',
    brief: 'Cloud provider-specific native identifier of the monitored cloud resource',
    deprecationChain: ['cloud.resource_id', 'faas.id'],
  },
  'cloudflare.d1.duration': {
    canonicalName: 'cloudflare.d1.duration',
    type: 'integer',
    brief: 'The duration of a Cloudflare D1 operation.',
    deprecationChain: ['cloudflare.d1.duration'],
  },
  'cloudflare.d1.query_type': {
    canonicalName: 'db.operation.name',
    type: 'string',
    brief: 'The type of query executed in a Cloudflare D1 operation',
    deprecationChain: ['db.operation.name', 'cloudflare.d1.query_type', 'db.operation', 'redis.command'],
  },
  'cloudflare.d1.rows_read': {
    canonicalName: 'cloudflare.d1.rows_read',
    type: 'integer',
    brief: 'The number of rows read in a Cloudflare D1 operation.',
    deprecationChain: ['cloudflare.d1.rows_read'],
  },
  'cloudflare.d1.rows_written': {
    canonicalName: 'cloudflare.d1.rows_written',
    type: 'integer',
    brief: 'The number of rows written in a Cloudflare D1 operation.',
    deprecationChain: ['cloudflare.d1.rows_written'],
  },
  'cloudflare.durable_object.query.bindings': {
    canonicalName: 'cloudflare.durable_object.query.bindings',
    type: 'integer',
    brief: 'The number of bound parameters passed to the SQL exec call.',
    deprecationChain: ['cloudflare.durable_object.query.bindings'],
  },
  'cloudflare.durable_object.response.rows_read': {
    canonicalName: 'cloudflare.durable_object.response.rows_read',
    type: 'integer',
    brief: 'The number of rows read by a Cloudflare Durable Object SQL operation.',
    deprecationChain: ['cloudflare.durable_object.response.rows_read'],
  },
  'cloudflare.durable_object.response.rows_written': {
    canonicalName: 'cloudflare.durable_object.response.rows_written',
    type: 'integer',
    brief: 'The number of rows written by a Cloudflare Durable Object SQL operation.',
    deprecationChain: ['cloudflare.durable_object.response.rows_written'],
  },
  'cloudflare.r2.bucket': {
    canonicalName: 'cloudflare.r2.bucket',
    type: 'string',
    brief: 'The name of the Cloudflare R2 bucket binding',
    deprecationChain: ['cloudflare.r2.bucket'],
  },
  'cloudflare.r2.operation': {
    canonicalName: 'cloudflare.r2.operation',
    type: 'string',
    brief: 'The R2 API operation being performed',
    deprecationChain: ['cloudflare.r2.operation'],
  },
  'cloudflare.r2.request.delimiter': {
    canonicalName: 'cloudflare.r2.request.delimiter',
    type: 'string',
    brief: 'The delimiter used to group objects in an R2 list operation',
    deprecationChain: ['cloudflare.r2.request.delimiter'],
  },
  'cloudflare.r2.request.key': {
    canonicalName: 'cloudflare.r2.request.key',
    type: 'string',
    brief: 'The object key used in the R2 operation',
    deprecationChain: ['cloudflare.r2.request.key'],
  },
  'cloudflare.r2.request.part_number': {
    canonicalName: 'cloudflare.r2.request.part_number',
    type: 'integer',
    brief: 'The part number in a multipart upload operation',
    deprecationChain: ['cloudflare.r2.request.part_number'],
  },
  'cloudflare.r2.request.prefix': {
    canonicalName: 'cloudflare.r2.request.prefix',
    type: 'string',
    brief: 'The prefix used to filter objects in an R2 list operation',
    deprecationChain: ['cloudflare.r2.request.prefix'],
  },
  'cloudflare.workflow.attempt': {
    canonicalName: 'cloudflare.workflow.attempt',
    type: 'integer',
    brief: 'The current attempt number for a Cloudflare Workflow step',
    deprecationChain: ['cloudflare.workflow.attempt'],
  },
  'cloudflare.workflow.retries.backoff': {
    canonicalName: 'cloudflare.workflow.retries.backoff',
    type: 'string',
    brief: 'The backoff strategy for Cloudflare Workflow step retries',
    deprecationChain: ['cloudflare.workflow.retries.backoff'],
  },
  'cloudflare.workflow.retries.delay': {
    canonicalName: 'cloudflare.workflow.retries.delay',
    type: 'string',
    brief: 'The delay between Cloudflare Workflow step retries',
    deprecationChain: ['cloudflare.workflow.retries.delay'],
  },
  'cloudflare.workflow.retries.limit': {
    canonicalName: 'cloudflare.workflow.retries.limit',
    type: 'integer',
    brief: 'The maximum number of retries for a Cloudflare Workflow step',
    deprecationChain: ['cloudflare.workflow.retries.limit'],
  },
  'cloudflare.workflow.timeout': {
    canonicalName: 'cloudflare.workflow.timeout',
    type: 'string',
    brief: 'The timeout duration for a Cloudflare Workflow step',
    deprecationChain: ['cloudflare.workflow.timeout'],
  },
  cls: {
    canonicalName: 'browser.web_vital.cls.value',
    type: 'double',
    brief: 'The value of the recorded Cumulative Layout Shift (CLS) web vital',
    deprecationChain: ['browser.web_vital.cls.value', 'cls'],
  },
  'cls.source.<key>': {
    canonicalName: 'browser.web_vital.cls.source.<key>',
    type: 'string',
    brief: 'The HTML elements or components responsible for the layout shift. <key> is a numeric index from 1 to N',
    deprecationChain: ['browser.web_vital.cls.source.<key>', 'cls.source.<key>'],
  },
  code: {
    canonicalName: 'rpc.response.status_code',
    type: 'string',
    brief: 'Status code of the RPC returned by the RPC server or generated by the client.',
    deprecationChain: ['rpc.response.status_code', 'code', 'rpc.grpc.status_code'],
  },
  'code.file.path': {
    canonicalName: 'code.file.path',
    type: 'string',
    brief:
      'The source code file name that identifies the code unit as uniquely as possible (preferably an absolute file path).',
    deprecationChain: ['code.file.path', 'sveltekit.load.node_id', 'code.filepath'],
  },
  'code.filepath': {
    canonicalName: 'code.file.path',
    type: 'string',
    brief:
      'The source code file name that identifies the code unit as uniquely as possible (preferably an absolute file path).',
    deprecationChain: ['code.file.path', 'sveltekit.load.node_id', 'code.filepath'],
  },
  'code.function': {
    canonicalName: 'code.function',
    type: 'string',
    brief: "The method or function name, or equivalent (usually rightmost part of the code unit's name).",
    deprecationChain: ['code.function', 'code.function.name', 'django.function_name'],
  },
  'code.function.name': {
    canonicalName: 'code.function.name',
    type: 'string',
    brief: 'The method or function fully-qualified name without arguments.',
    deprecationChain: ['code.function.name', 'code.function', 'django.function_name'],
  },
  'code.line.number': {
    canonicalName: 'code.line.number',
    type: 'integer',
    brief:
      'The line number in code.filepath best representing the operation. It SHOULD point within the code unit named in code.function',
    deprecationChain: ['code.line.number', 'code.lineno'],
  },
  'code.lineno': {
    canonicalName: 'code.line.number',
    type: 'integer',
    brief:
      'The line number in code.filepath best representing the operation. It SHOULD point within the code unit named in code.function',
    deprecationChain: ['code.line.number', 'code.lineno'],
  },
  'code.namespace': {
    canonicalName: 'code.namespace',
    type: 'string',
    brief:
      "The 'namespace' within which code.function is defined. Usually the qualified class or module name, such that code.namespace + some separator + code.function form a unique identifier for the code unit.",
    deprecationChain: ['code.namespace'],
  },
  'connection.rtt': {
    canonicalName: 'network.connection.rtt',
    type: 'integer',
    brief: 'Specifies the estimated effective round-trip time of the current connection, in milliseconds.',
    deprecationChain: ['network.connection.rtt', 'connection.rtt'],
  },
  connectionType: {
    canonicalName: 'network.connection.type',
    type: 'string',
    brief: 'Specifies the type of the current connection (e.g. wifi, ethernet, cellular , etc).',
    deprecationChain: ['network.connection.type', 'connectionType', 'device.connection_type'],
  },
  'culture.calendar': {
    canonicalName: 'culture.calendar',
    type: 'string',
    brief: 'The calendar system used by the culture.',
    deprecationChain: ['culture.calendar'],
  },
  'culture.display_name': {
    canonicalName: 'culture.display_name',
    type: 'string',
    brief: 'Human readable name of the culture.',
    deprecationChain: ['culture.display_name'],
  },
  'culture.is_24_hour_format': {
    canonicalName: 'culture.is_24_hour_format',
    type: 'boolean',
    brief: 'Whether the culture uses 24-hour time format.',
    deprecationChain: ['culture.is_24_hour_format'],
  },
  'culture.locale': {
    canonicalName: 'culture.locale',
    type: 'string',
    brief: 'The locale identifier following RFC 4646.',
    deprecationChain: ['culture.locale'],
  },
  'culture.timezone': {
    canonicalName: 'culture.timezone',
    type: 'string',
    brief: 'The timezone of the culture, as a geographic timezone identifier.',
    deprecationChain: ['culture.timezone'],
  },
  'db.collection.name': {
    canonicalName: 'db.collection.name',
    type: 'string',
    brief: 'The name of a collection (table, container) within the database.',
    deprecationChain: ['db.collection.name', 'db.mongodb.collection'],
  },
  'db.connection_string': {
    canonicalName: 'db.connection_string',
    type: 'string',
    brief: 'The connection string used to connect to the database.',
    deprecated: true,
    deprecationChain: ['db.connection_string'],
  },
  'db.driver.name': {
    canonicalName: 'db.driver.name',
    type: 'string',
    brief: 'The name of the driver used for the database connection.',
    deprecationChain: ['db.driver.name'],
  },
  'db.mongodb.collection': {
    canonicalName: 'db.collection.name',
    type: 'string',
    brief: 'The MongoDB collection being accessed.',
    deprecationChain: ['db.collection.name', 'db.mongodb.collection'],
  },
  'db.name': {
    canonicalName: 'db.namespace',
    type: 'string',
    brief: 'The name of the database being accessed.',
    deprecationChain: ['db.namespace', 'db.name'],
  },
  'db.namespace': {
    canonicalName: 'db.namespace',
    type: 'string',
    brief: 'The name of the database being accessed.',
    deprecationChain: ['db.namespace', 'db.name'],
  },
  'db.operation': {
    canonicalName: 'db.operation.name',
    type: 'string',
    brief: 'The name of the operation being executed.',
    deprecationChain: ['db.operation.name', 'cloudflare.d1.query_type', 'db.operation', 'redis.command'],
  },
  'db.operation.batch.size': {
    canonicalName: 'db.operation.batch.size',
    type: 'integer',
    brief:
      'The number of queries included in a batch operation. Operations are only considered batches when they contain two or more operations, and so db.operation.batch.size SHOULD never be 1.',
    deprecationChain: ['db.operation.batch.size'],
  },
  'db.operation.name': {
    canonicalName: 'db.operation.name',
    type: 'string',
    brief: 'The name of the operation being executed.',
    deprecationChain: ['db.operation.name', 'cloudflare.d1.query_type', 'db.operation', 'redis.command'],
  },
  'db.params': {
    canonicalName: 'db.query.parameter.<key>',
    type: 'string',
    brief: 'The query bindings for a database request.',
    deprecationChain: ['db.query.parameter.<key>', 'db.params', 'db.sql.bindings'],
  },
  'db.query.parameter.<key>': {
    canonicalName: 'db.query.parameter.<key>',
    type: 'string',
    brief:
      'A query parameter used in db.query.text, with <key> being the parameter name, and the attribute value being a string representation of the parameter value.',
    deprecationChain: ['db.query.parameter.<key>', 'db.params', 'db.sql.bindings'],
  },
  'db.query.summary': {
    canonicalName: 'db.query.summary',
    type: 'string',
    brief:
      'A shortened representation of operation(s) in the full query. This attribute must be low-cardinality and should only contain the operation table names.',
    deprecationChain: ['db.query.summary'],
  },
  'db.query.text': {
    canonicalName: 'db.query.text',
    type: 'string',
    brief:
      'The database parameterized query being executed. Any parameter values (filters, insertion values, etc) should be replaced with parameter placeholders. If applicable, use `db.query.parameter.<key>` to add the parameter value.',
    deprecationChain: ['db.query.text', 'db.statement', 'query'],
  },
  'db.redis.connection': {
    canonicalName: 'db.redis.connection',
    type: 'string',
    brief: 'The redis connection name.',
    deprecationChain: ['db.redis.connection'],
  },
  'db.redis.key': {
    canonicalName: 'db.redis.key',
    type: 'string',
    brief: 'The key the Redis command is operating on.',
    deprecationChain: ['db.redis.key', 'redis.key'],
  },
  'db.redis.parameters': {
    canonicalName: 'db.redis.parameters',
    type: 'string[]',
    brief: 'The array of command parameters given to a redis command.',
    deprecationChain: ['db.redis.parameters'],
  },
  'db.response.returned_rows': {
    canonicalName: 'db.response.returned_rows',
    type: 'integer',
    brief: 'The number of rows returned by the database operation.',
    deprecationChain: ['db.response.returned_rows'],
  },
  'db.response.status_code': {
    canonicalName: 'db.response.status_code',
    type: 'string',
    brief:
      'Database response status code. The status code returned by the database. Usually it represents an error code, but may also represent partial success, warning, or differentiate between various types of successful outcomes.',
    deprecationChain: ['db.response.status_code'],
  },
  'db.sql.bindings': {
    canonicalName: 'db.query.parameter.<key>',
    type: 'string[]',
    brief: 'The array of query bindings.',
    deprecationChain: ['db.query.parameter.<key>', 'db.params', 'db.sql.bindings'],
  },
  'db.statement': {
    canonicalName: 'db.query.text',
    type: 'string',
    brief: 'The database statement being executed.',
    deprecationChain: ['db.query.text', 'db.statement', 'query'],
  },
  'db.stored_procedure.name': {
    canonicalName: 'db.stored_procedure.name',
    type: 'string',
    brief: 'The name of a stored procedure being called.',
    deprecationChain: ['db.stored_procedure.name'],
  },
  'db.system': {
    canonicalName: 'db.system.name',
    type: 'string',
    brief:
      'An identifier for the database management system (DBMS) product being used. See [OpenTelemetry docs](https://github.com/open-telemetry/semantic-conventions/blob/main/docs/database/database-spans.md#notes-and-well-known-identifiers-for-dbsystem) for a list of well-known identifiers.',
    deprecationChain: ['db.system.name', 'db.system', 'span.system'],
  },
  'db.system.name': {
    canonicalName: 'db.system.name',
    type: 'string',
    brief:
      'An identifier for the database management system (DBMS) product being used. See [OpenTelemetry docs](https://github.com/open-telemetry/semantic-conventions/blob/main/docs/database/database-spans.md#notes-and-well-known-identifiers-for-dbsystem) for a list of well-known identifiers.',
    deprecationChain: ['db.system.name', 'db.system', 'span.system'],
  },
  'db.user': {
    canonicalName: 'db.user',
    type: 'string',
    brief: 'The database user.',
    deprecationChain: ['db.user'],
  },
  'device.archs': {
    canonicalName: 'device.archs',
    type: 'string[]',
    brief: 'The CPU architectures of the device.',
    deprecationChain: ['device.archs'],
  },
  'device.battery_level': {
    canonicalName: 'device.battery_level',
    type: 'double',
    brief: 'The battery level of the device as a percentage (0-100).',
    deprecationChain: ['device.battery_level', 'sentry.device.battery_level'],
  },
  'device.battery_temperature': {
    canonicalName: 'device.battery_temperature',
    type: 'double',
    brief: 'The battery temperature of the device in Celsius.',
    deprecationChain: ['device.battery_temperature'],
  },
  'device.boot_time': {
    canonicalName: 'device.boot_time',
    type: 'string',
    brief: 'A formatted UTC timestamp when the system was booted.',
    deprecationChain: ['device.boot_time'],
  },
  'device.brand': {
    canonicalName: 'device.brand',
    type: 'string',
    brief: 'The brand of the device.',
    deprecationChain: ['device.brand', 'sentry.device.brand'],
  },
  'device.charging': {
    canonicalName: 'device.charging',
    type: 'boolean',
    brief: 'Whether the device was charging or not.',
    deprecationChain: ['device.charging', 'sentry.device.charging'],
  },
  'device.chipset': {
    canonicalName: 'device.chipset',
    type: 'string',
    brief: 'The chipset of the device.',
    deprecationChain: ['device.chipset'],
  },
  'device.class': {
    canonicalName: 'device.class',
    type: 'string',
    brief:
      'The classification of the device. For example, `low`, `medium`, or `high`. Typically inferred by Relay - SDKs generally do not need to set this directly.',
    deprecationChain: ['device.class', 'sentry.device.class'],
  },
  'device.connection_type': {
    canonicalName: 'network.connection.type',
    type: 'string',
    brief: 'The internet connection type currently being used by the device.',
    deprecationChain: ['network.connection.type', 'connectionType', 'device.connection_type'],
  },
  'device.cpu_description': {
    canonicalName: 'device.cpu_description',
    type: 'string',
    brief: 'A description of the CPU of the device.',
    deprecationChain: ['device.cpu_description'],
  },
  'device.external_free_storage': {
    canonicalName: 'device.external_free_storage',
    type: 'integer',
    brief: 'External storage free size in bytes.',
    deprecationChain: ['device.external_free_storage'],
  },
  'device.external_storage_size': {
    canonicalName: 'device.external_storage_size',
    type: 'integer',
    brief: 'External storage total size in bytes.',
    deprecationChain: ['device.external_storage_size'],
  },
  'device.family': {
    canonicalName: 'device.family',
    type: 'string',
    brief: 'The family of the device.',
    deprecationChain: ['device.family', 'sentry.device.family'],
  },
  'device.free_memory': {
    canonicalName: 'device.free_memory',
    type: 'integer',
    brief: 'Free system memory in bytes.',
    deprecationChain: ['device.free_memory'],
  },
  'device.free_storage': {
    canonicalName: 'device.free_storage',
    type: 'integer',
    brief: 'Free device storage in bytes.',
    deprecationChain: ['device.free_storage'],
  },
  'device.id': {
    canonicalName: 'device.id',
    type: 'string',
    brief: 'Unique device identifier.',
    deprecationChain: ['device.id'],
  },
  'device.locale': {
    canonicalName: 'device.locale',
    type: 'string',
    brief: 'The locale of the device.',
    deprecationChain: ['device.locale', 'sentry.device.locale'],
  },
  'device.low_memory': {
    canonicalName: 'device.low_memory',
    type: 'boolean',
    brief: 'Whether the device was low on memory.',
    deprecationChain: ['device.low_memory'],
  },
  'device.low_power_mode': {
    canonicalName: 'device.low_power_mode',
    type: 'boolean',
    brief: 'Whether the device is in Low Power Mode.',
    deprecationChain: ['device.low_power_mode'],
  },
  'device.manufacturer': {
    canonicalName: 'device.manufacturer',
    type: 'string',
    brief: 'The manufacturer of the device.',
    deprecationChain: ['device.manufacturer'],
  },
  'device.memory.estimated_capacity': {
    canonicalName: 'device.memory.estimated_capacity',
    type: 'integer',
    brief:
      'The estimated total memory capacity of the device, only a rough estimation in gigabytes. Browsers report estimations in buckets of powers of 2, mostly capped at 8 GB',
    deprecationChain: ['device.memory.estimated_capacity', 'deviceMemory'],
  },
  'device.memory_size': {
    canonicalName: 'device.memory_size',
    type: 'integer',
    brief: 'Total system memory available in bytes.',
    deprecationChain: ['device.memory_size'],
  },
  'device.model': {
    canonicalName: 'device.model',
    type: 'string',
    brief: 'The model of the device.',
    deprecationChain: ['device.model', 'sentry.device.model'],
  },
  'device.model_id': {
    canonicalName: 'device.model_id',
    type: 'string',
    brief: 'An internal hardware revision to identify the device exactly.',
    deprecationChain: ['device.model_id', 'sentry.device.model_id'],
  },
  'device.name': {
    canonicalName: 'device.name',
    type: 'string',
    brief: 'The user-assigned name of the mobile device.',
    deprecationChain: ['device.name', 'sentry.device.name'],
  },
  'device.online': {
    canonicalName: 'device.online',
    type: 'boolean',
    brief: 'Whether the device was online or not.',
    deprecationChain: ['device.online', 'sentry.device.online'],
  },
  'device.orientation': {
    canonicalName: 'device.orientation',
    type: 'string',
    brief: 'The orientation of the device, either "portrait" or "landscape".',
    deprecationChain: ['device.orientation', 'sentry.device.orientation'],
  },
  'device.processor_count': {
    canonicalName: 'device.processor_count',
    type: 'integer',
    brief: 'Number of "logical processors".',
    deprecationChain: ['device.processor_count', 'hardwareConcurrency'],
  },
  'device.processor_frequency': {
    canonicalName: 'device.processor_frequency',
    type: 'double',
    brief: 'Processor frequency in MHz.',
    deprecationChain: ['device.processor_frequency'],
  },
  'device.screen_density': {
    canonicalName: 'device.screen_density',
    type: 'double',
    brief: 'The screen density of the device.',
    deprecationChain: ['device.screen_density', 'sentry.device.screen_density'],
  },
  'device.screen_dpi': {
    canonicalName: 'device.screen_dpi',
    type: 'integer',
    brief: 'The screen density in dots-per-inch (DPI) of the device.',
    deprecationChain: ['device.screen_dpi', 'sentry.device.screen_dpi'],
  },
  'device.screen_height_pixels': {
    canonicalName: 'device.screen_height_pixels',
    type: 'integer',
    brief: 'The height of the device screen in pixels.',
    deprecationChain: ['device.screen_height_pixels', 'sentry.device.screen_height_pixels'],
  },
  'device.screen_width_pixels': {
    canonicalName: 'device.screen_width_pixels',
    type: 'integer',
    brief: 'The width of the device screen in pixels.',
    deprecationChain: ['device.screen_width_pixels', 'sentry.device.screen_width_pixels'],
  },
  'device.simulator': {
    canonicalName: 'device.simulator',
    type: 'boolean',
    brief: 'Whether the device is a simulator or an actual device.',
    deprecationChain: ['device.simulator', 'sentry.device.simulator'],
  },
  'device.storage_size': {
    canonicalName: 'device.storage_size',
    type: 'integer',
    brief: 'Total device storage in bytes.',
    deprecationChain: ['device.storage_size'],
  },
  'device.thermal_state': {
    canonicalName: 'device.thermal_state',
    type: 'string',
    brief: "The thermal state of the device. Based on Apple's `ProcessInfo.ThermalState` enum.",
    deprecationChain: ['device.thermal_state'],
  },
  'device.timezone': {
    canonicalName: 'device.timezone',
    type: 'string',
    brief: 'The timezone of the device.',
    deprecationChain: ['device.timezone'],
  },
  'device.usable_memory': {
    canonicalName: 'device.usable_memory',
    type: 'integer',
    brief: 'Memory usable for the app in bytes.',
    deprecationChain: ['device.usable_memory'],
  },
  deviceMemory: {
    canonicalName: 'device.memory.estimated_capacity',
    type: 'string',
    brief: 'The estimated total memory capacity of the device, only a rough estimation in gigabytes.',
    deprecationChain: ['device.memory.estimated_capacity', 'deviceMemory'],
  },
  dist: {
    canonicalName: 'sentry.dist',
    type: 'string',
    brief: 'The sentry dist.',
    deprecationChain: ['sentry.dist', 'dist'],
  },
  'django.function_name': {
    canonicalName: 'code.function.name',
    type: 'string',
    brief: 'The fully qualified name of a function used in a Django context.',
    deprecationChain: ['code.function.name', 'code.function', 'django.function_name'],
  },
  'django.middleware_name': {
    canonicalName: 'middleware.name',
    type: 'string',
    brief: 'The name of the Django middleware.',
    deprecationChain: [
      'middleware.name',
      'django.middleware_name',
      'litestar.middleware_name',
      'starlette.middleware_name',
      'starlite.middleware_name',
    ],
  },
  effectiveConnectionType: {
    canonicalName: 'network.connection.effective_type',
    type: 'string',
    brief: 'Specifies the estimated effective type of the current connection (e.g. slow-2g, 2g, 3g, 4g).',
    deprecationChain: ['network.connection.effective_type', 'effectiveConnectionType'],
  },
  environment: {
    canonicalName: 'sentry.environment',
    type: 'string',
    brief: 'The sentry environment.',
    deprecationChain: [
      'environment',
      'sentry.environment',
      'resource.deployment.environment',
      'resource.deployment.environment.name',
    ],
  },
  'error.type': {
    canonicalName: 'error.type',
    type: 'string',
    brief: 'Describes a class of error the operation ended with.',
    deprecationChain: ['error.type', 'fs_error', 'mcp.tool.result.is_error'],
  },
  'event.id': {
    canonicalName: 'event.id',
    type: 'integer',
    brief: 'The unique identifier for this event (log record)',
    deprecationChain: ['event.id'],
  },
  'event.name': {
    canonicalName: 'event.name',
    type: 'string',
    brief: 'The name that uniquely identifies this event (log record)',
    deprecationChain: ['event.name'],
  },
  'exception.escaped': {
    canonicalName: 'exception.escaped',
    type: 'boolean',
    brief:
      'SHOULD be set to true if the exception event is recorded at a point where it is known that the exception is escaping the scope of the span.',
    deprecationChain: ['exception.escaped'],
  },
  'exception.message': {
    canonicalName: 'exception.message',
    type: 'string',
    brief: 'The error message.',
    deprecationChain: ['exception.message'],
  },
  'exception.stacktrace': {
    canonicalName: 'exception.stacktrace',
    type: 'string',
    brief:
      'A stacktrace as a string in the natural representation for the language runtime. The representation is to be determined and documented by each language SIG.',
    deprecationChain: ['exception.stacktrace'],
  },
  'exception.type': {
    canonicalName: 'exception.type',
    type: 'string',
    brief:
      'The type of the exception (its fully-qualified class name, if applicable). The dynamic type of the exception should be preferred over the static type in languages that support it.',
    deprecationChain: ['exception.type'],
  },
  'faas.coldstart': {
    canonicalName: 'faas.coldstart',
    type: 'boolean',
    brief: 'A boolean that is true if the serverless function is executed for the first time (aka cold-start).',
    deprecationChain: ['faas.coldstart'],
  },
  'faas.cron': {
    canonicalName: 'faas.cron',
    type: 'string',
    brief: 'A string containing the schedule period as Cron Expression.',
    deprecationChain: ['faas.cron'],
  },
  'faas.document.collection': {
    canonicalName: 'faas.document.collection',
    type: 'string',
    brief:
      'The name of the source on which the triggering operation was performed. For example, in Cloud Storage or S3 corresponds to the bucket name, and in Cosmos DB to the database name.',
    deprecationChain: ['faas.document.collection'],
  },
  'faas.document.name': {
    canonicalName: 'faas.document.name',
    type: 'string',
    brief:
      'The document name/table subjected to the operation. For example, in Cloud Storage or S3 is the name of the file, and in Cosmos DB the table name.',
    deprecationChain: ['faas.document.name'],
  },
  'faas.document.operation': {
    canonicalName: 'faas.document.operation',
    type: 'string',
    brief: 'Describes the type of the operation that was performed on the data.',
    deprecationChain: ['faas.document.operation'],
  },
  'faas.document.time': {
    canonicalName: 'faas.document.time',
    type: 'string',
    brief: 'A string containing the time when the data was accessed in the ISO 8601 format expressed in UTC.',
    deprecationChain: ['faas.document.time'],
  },
  'faas.duration_in_ms': {
    canonicalName: 'faas.duration_in_ms',
    type: 'integer',
    brief: 'The duration a function took to run, in milliseconds.',
    deprecationChain: ['faas.duration_in_ms'],
  },
  'faas.entry_point': {
    canonicalName: 'faas.entry_point',
    type: 'string',
    brief: "The code that's run when the cloud provider invokes your function.",
    deprecationChain: ['faas.entry_point'],
  },
  'faas.execution': {
    canonicalName: 'faas.invocation_id',
    type: 'string',
    brief: 'The execution ID of the current function execution.',
    deprecationChain: ['faas.invocation_id', 'aws.lambda.aws_request_id', 'faas.execution'],
  },
  'faas.id': {
    canonicalName: 'cloud.resource_id',
    type: 'string',
    brief: 'The unique ID of the single function that this runtime instance executes.',
    deprecationChain: ['cloud.resource_id', 'faas.id'],
  },
  'faas.identity': {
    canonicalName: 'faas.identity',
    type: 'string',
    brief:
      'The Service Account (GCP), IAM Execution Role (AWS), or Managed Identity (Azure) used by the serverless function when interacting with other cloud services',
    deprecationChain: ['faas.identity'],
  },
  'faas.instance': {
    canonicalName: 'faas.instance',
    type: 'string',
    brief:
      'The execution environment ID as a string, that will be potentially reused for other invocations to the same function/function version.',
    deprecationChain: ['faas.instance'],
  },
  'faas.invocation_id': {
    canonicalName: 'faas.invocation_id',
    type: 'string',
    brief: 'The invocation ID of the current function invocation.',
    deprecationChain: ['faas.invocation_id', 'aws.lambda.aws_request_id', 'faas.execution'],
  },
  'faas.invoked_name': {
    canonicalName: 'faas.invoked_name',
    type: 'string',
    brief: 'The name of the invoked function.',
    deprecationChain: ['faas.invoked_name'],
  },
  'faas.invoked_provider': {
    canonicalName: 'faas.invoked_provider',
    type: 'string',
    brief: 'The cloud provider of the invoked function.',
    deprecationChain: ['faas.invoked_provider'],
  },
  'faas.invoked_region': {
    canonicalName: 'faas.invoked_region',
    type: 'string',
    brief: 'The cloud region of the invoked function.',
    deprecationChain: ['faas.invoked_region'],
  },
  'faas.max_memory': {
    canonicalName: 'faas.max_memory',
    type: 'byte',
    brief: 'The amount of memory available to the serverless function, in bytes.',
    deprecationChain: ['faas.max_memory'],
  },
  'faas.name': {
    canonicalName: 'faas.name',
    type: 'string',
    brief: 'The name of the serverless function',
    deprecationChain: ['faas.name', 'aws.lambda.function_name'],
  },
  'faas.time': {
    canonicalName: 'faas.time',
    type: 'string',
    brief: 'A string containing the function invocation time in the ISO 8601 format expressed in UTC.',
    deprecationChain: ['faas.time'],
  },
  'faas.trigger': {
    canonicalName: 'faas.trigger',
    type: 'string',
    brief: 'Type of the trigger which caused this function invocation.',
    deprecationChain: ['faas.trigger'],
  },
  'faas.version': {
    canonicalName: 'faas.version',
    type: 'string',
    brief: 'The version of the function that was invoked',
    deprecationChain: ['faas.version', 'aws.lambda.function_version'],
  },
  fcp: {
    canonicalName: 'browser.web_vital.fcp.value',
    type: 'double',
    brief: 'The time it takes for the browser to render the first piece of meaningful content on the screen',
    deprecationChain: ['browser.web_vital.fcp.value', 'fcp'],
  },
  'file.path': {
    canonicalName: 'file.path',
    type: 'string',
    brief: 'Path to the file.',
    deprecationChain: ['file.path'],
  },
  'file.size': {
    canonicalName: 'file.size',
    type: 'integer',
    brief: 'File size in bytes.',
    deprecationChain: ['file.size'],
  },
  'flag.evaluation.<key>': {
    canonicalName: 'flag.evaluation.<key>',
    type: 'boolean',
    brief:
      'An instance of a feature flag evaluation. The value of this attribute is the boolean representing the evaluation result. The <key> suffix is the name of the feature flag.',
    deprecationChain: ['flag.evaluation.<key>'],
  },
  fp: {
    canonicalName: 'browser.web_vital.fp.value',
    type: 'double',
    brief: 'The time it takes for the browser to render the first pixel on the screen',
    deprecationChain: ['browser.web_vital.fp.value', 'fp'],
  },
  frames_frozen_rate: {
    canonicalName: 'app.vitals.frames.frozen.rate',
    type: 'double',
    brief:
      'The rate of frozen frames, or `app.vitals.frames.frozen.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.',
    deprecationChain: ['app.vitals.frames.frozen.rate', 'frames_frozen_rate'],
  },
  frames_slow_rate: {
    canonicalName: 'app.vitals.frames.slow.rate',
    type: 'double',
    brief:
      'The rate of slow frames, or `app.vitals.frames.slow.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.',
    deprecationChain: ['app.vitals.frames.slow.rate', 'frames_slow_rate'],
  },
  fs_error: {
    canonicalName: 'error.type',
    type: 'string',
    brief: 'The error message of a file system error.',
    deprecationChain: ['error.type', 'fs_error', 'mcp.tool.result.is_error'],
  },
  'gcp.function.context.event_id': {
    canonicalName: 'gcp.function.context.event_id',
    type: 'string',
    brief: 'The event ID from the legacy GCP Cloud Function context (1st gen)',
    deprecationChain: ['gcp.function.context.event_id'],
  },
  'gcp.function.context.event_type': {
    canonicalName: 'gcp.function.context.event_type',
    type: 'string',
    brief: 'The type of the GCP Cloud Function event',
    deprecationChain: ['gcp.function.context.event_type'],
  },
  'gcp.function.context.id': {
    canonicalName: 'gcp.function.context.id',
    type: 'string',
    brief: 'The unique event ID from the GCP CloudEvents context (2nd gen Cloud Functions)',
    deprecationChain: ['gcp.function.context.id'],
  },
  'gcp.function.context.resource': {
    canonicalName: 'gcp.function.context.resource',
    type: 'string',
    brief: 'The resource that triggered the GCP Cloud Function event',
    deprecationChain: ['gcp.function.context.resource'],
  },
  'gcp.function.context.source': {
    canonicalName: 'gcp.function.context.source',
    type: 'string',
    brief: 'The source of the GCP Cloud Function event',
    deprecationChain: ['gcp.function.context.source'],
  },
  'gcp.function.context.specversion': {
    canonicalName: 'gcp.function.context.specversion',
    type: 'string',
    brief: 'The CloudEvents specification version of the GCP Cloud Function event',
    deprecationChain: ['gcp.function.context.specversion'],
  },
  'gcp.function.context.time': {
    canonicalName: 'gcp.function.context.time',
    type: 'string',
    brief: 'The timestamp of the GCP Cloud Function event',
    deprecationChain: ['gcp.function.context.time'],
  },
  'gcp.function.context.timestamp': {
    canonicalName: 'gcp.function.context.timestamp',
    type: 'string',
    brief: 'The legacy timestamp of the GCP Cloud Function event',
    deprecationChain: ['gcp.function.context.timestamp'],
  },
  'gcp.function.context.type': {
    canonicalName: 'gcp.function.context.type',
    type: 'string',
    brief: 'The type of the GCP Cloud Function event context',
    deprecationChain: ['gcp.function.context.type'],
  },
  'gcp.project.id': {
    canonicalName: 'gcp.project.id',
    type: 'string',
    brief: 'The ID of the project in GCP that this resource is associated with',
    deprecationChain: ['gcp.project.id'],
  },
  gcp_region: {
    canonicalName: 'cloud.region',
    type: 'string',
    brief: 'The geographical region the GCP resource is running',
    deprecationChain: ['cloud.region', 'aws_region', 'gcp_region'],
  },
  'gen_ai.agent.name': {
    canonicalName: 'gen_ai.agent.name',
    type: 'string',
    brief: 'The name of the agent being used.',
    deprecationChain: ['gen_ai.agent.name'],
  },
  'gen_ai.context.utilization': {
    canonicalName: 'gen_ai.context.utilization',
    type: 'double',
    brief: 'The fraction of the model context window utilized by this generation.',
    deprecationChain: ['gen_ai.context.utilization'],
  },
  'gen_ai.context.window_size': {
    canonicalName: 'gen_ai.context.window_size',
    type: 'integer',
    brief: 'The maximum context window size supported by the model for this generation.',
    deprecationChain: ['gen_ai.context.window_size'],
  },
  'gen_ai.conversation.id': {
    canonicalName: 'gen_ai.conversation.id',
    type: 'string',
    brief:
      'The unique identifier for a conversation (session, thread), used to store and correlate messages within this conversation.',
    deprecationChain: ['gen_ai.conversation.id'],
  },
  'gen_ai.conversation.title': {
    canonicalName: 'gen_ai.conversation.title',
    type: 'string',
    brief:
      'The human-readable title of the conversation, set by the application. If it changes during the conversation, the latest value applies.',
    deprecationChain: ['gen_ai.conversation.title'],
  },
  'gen_ai.cost.cache_creation.input_tokens': {
    canonicalName: 'gen_ai.cost.cache_creation.input_tokens',
    type: 'currency',
    brief: 'The cost of input tokens written to cache in USD.',
    deprecationChain: ['gen_ai.cost.cache_creation.input_tokens'],
  },
  'gen_ai.cost.cache_read.input_tokens': {
    canonicalName: 'gen_ai.cost.cache_read.input_tokens',
    type: 'currency',
    brief: 'The cost of cached input tokens in USD.',
    deprecationChain: ['gen_ai.cost.cache_read.input_tokens'],
  },
  'gen_ai.cost.input_tokens': {
    canonicalName: 'gen_ai.cost.input_tokens',
    type: 'currency',
    brief: 'The total cost of all input tokens in USD (includes cached and cache creation tokens).',
    deprecationChain: ['gen_ai.cost.input_tokens'],
  },
  'gen_ai.cost.output_tokens': {
    canonicalName: 'gen_ai.cost.output_tokens',
    type: 'currency',
    brief: 'The total cost of all output tokens in USD (includes reasoning tokens).',
    deprecationChain: ['gen_ai.cost.output_tokens'],
  },
  'gen_ai.cost.reasoning.output_tokens': {
    canonicalName: 'gen_ai.cost.reasoning.output_tokens',
    type: 'currency',
    brief: 'The cost of reasoning output tokens in USD.',
    deprecationChain: ['gen_ai.cost.reasoning.output_tokens'],
  },
  'gen_ai.cost.total_tokens': {
    canonicalName: 'gen_ai.cost.total_tokens',
    type: 'currency',
    brief: 'The total cost for the tokens used.',
    deprecationChain: ['gen_ai.cost.total_tokens', 'ai.total_cost'],
  },
  'gen_ai.embeddings.input': {
    canonicalName: 'gen_ai.embeddings.input',
    type: 'string',
    brief: 'The input to the embeddings model.',
    deprecationChain: ['gen_ai.embeddings.input'],
  },
  'gen_ai.function_id': {
    canonicalName: 'gen_ai.function_id',
    type: 'string',
    brief:
      'Framework-specific tracing label for the execution of a function or other unit of execution in a generative AI system.',
    deprecationChain: ['gen_ai.function_id'],
  },
  'gen_ai.input.messages': {
    canonicalName: 'gen_ai.input.messages',
    type: 'string',
    brief: 'The messages passed to the model.',
    deprecationChain: [
      'gen_ai.input.messages',
      'ai.input_messages',
      'ai.prompt',
      'ai.prompt.messages',
      'ai.texts',
      'gen_ai.prompt',
      'gen_ai.request.messages',
    ],
  },
  'gen_ai.memory.query.text': {
    canonicalName: 'gen_ai.memory.query.text',
    type: 'string',
    brief:
      "The search query used to retrieve memories. Only applicable to 'search_memory'. Opt-in: instrumentations SHOULD NOT capture this by default and SHOULD gate it behind explicit user opt-in, as it may contain sensitive information.",
    deprecationChain: ['gen_ai.memory.query.text'],
  },
  'gen_ai.memory.record.count': {
    canonicalName: 'gen_ai.memory.record.count',
    type: 'integer',
    brief:
      "The number of memory records relevant to the operation. For 'search_memory' this is the number returned; for 'create_memory', 'update_memory', 'upsert_memory' and 'delete_memory' it is the number the operation attempted to create, modify, create-or-update, or delete respectively.",
    deprecationChain: ['gen_ai.memory.record.count'],
  },
  'gen_ai.memory.record.id': {
    canonicalName: 'gen_ai.memory.record.id',
    type: 'string',
    brief:
      "The unique identifier of the memory record. Set when the operation applies to a specific memory record. For 'delete_memory', its absence may indicate the operation intends to delete all memory records in the store.",
    deprecationChain: ['gen_ai.memory.record.id'],
  },
  'gen_ai.memory.records': {
    canonicalName: 'gen_ai.memory.records',
    type: 'string',
    brief:
      'The memory records stored or retrieved in a memory operation. Stringified JSON array; each element follows the OTel MemoryRecord schema: {content (required), id, metadata, score}. Opt-in: instrumentations SHOULD NOT capture this by default and SHOULD gate it behind explicit user opt-in, as it may contain sensitive information including user/PII data.',
    deprecationChain: ['gen_ai.memory.records'],
  },
  'gen_ai.memory.store.id': {
    canonicalName: 'gen_ai.memory.store.id',
    type: 'string',
    brief:
      'The unique identifier of the memory store the operation targets. What this maps to is implementation-specific (e.g. a collection, namespace, or vector index) and SHOULD be documented per integration.',
    deprecationChain: ['gen_ai.memory.store.id'],
  },
  'gen_ai.operation.name': {
    canonicalName: 'gen_ai.operation.name',
    type: 'string',
    brief: 'The name of the operation being performed.',
    deprecationChain: ['gen_ai.operation.name'],
  },
  'gen_ai.operation.type': {
    canonicalName: 'gen_ai.operation.type',
    type: 'string',
    brief:
      'The type of AI operation. Added during ingestion based on span.op and gen_ai.operation.type. Used to filter and aggregate data in the UI',
    deprecationChain: ['gen_ai.operation.type'],
  },
  'gen_ai.output.messages': {
    canonicalName: 'gen_ai.output.messages',
    type: 'string',
    brief:
      'Messages returned by the model where each message represents a specific model response (choice, candidate).',
    deprecationChain: [
      'gen_ai.output.messages',
      'ai.response.text',
      'ai.response.toolCalls',
      'ai.responses',
      'ai.tool_calls',
      'gen_ai.response.text',
      'gen_ai.response.tool_calls',
    ],
  },
  'gen_ai.pipeline.name': {
    canonicalName: 'gen_ai.pipeline.name',
    type: 'string',
    brief: 'Name of the AI pipeline or chain being executed.',
    deprecationChain: ['gen_ai.pipeline.name', 'ai.pipeline.name', 'langchain.chain.name'],
  },
  'gen_ai.prompt': {
    canonicalName: 'gen_ai.input.messages',
    type: 'string',
    brief: 'The input messages sent to the model',
    deprecationChain: [
      'gen_ai.input.messages',
      'ai.input_messages',
      'ai.prompt',
      'ai.prompt.messages',
      'ai.texts',
      'gen_ai.prompt',
      'gen_ai.request.messages',
    ],
  },
  'gen_ai.prompt.name': {
    canonicalName: 'gen_ai.prompt.name',
    type: 'string',
    brief: 'The name of the prompt that uniquely identifies it.',
    deprecationChain: ['gen_ai.prompt.name', 'mcp.prompt.name'],
  },
  'gen_ai.prompt.variable.<key>': {
    canonicalName: 'gen_ai.prompt.variable.<key>',
    type: 'string',
    brief:
      'Variables supplied to the prompt template. The <key> is the variable name, and the value is the variable value serialized as a string.',
    deprecationChain: ['gen_ai.prompt.variable.<key>'],
  },
  'gen_ai.provider.name': {
    canonicalName: 'gen_ai.provider.name',
    type: 'string',
    brief: 'The Generative AI provider as identified by the client or server instrumentation.',
    deprecationChain: ['gen_ai.provider.name', 'ai.model.provider', 'gen_ai.system'],
  },
  'gen_ai.request.available_tools': {
    canonicalName: 'gen_ai.tool.definitions',
    type: 'string',
    brief: 'The available tools for the model. It has to be a stringified version of an array of objects.',
    deprecationChain: ['gen_ai.tool.definitions', 'ai.prompt.tools', 'ai.tools', 'gen_ai.request.available_tools'],
  },
  'gen_ai.request.frequency_penalty': {
    canonicalName: 'gen_ai.request.frequency_penalty',
    type: 'double',
    brief:
      'Used to reduce repetitiveness of generated tokens. The higher the value, the stronger a penalty is applied to previously present tokens, proportional to how many times they have already appeared in the prompt or prior generation.',
    deprecationChain: ['gen_ai.request.frequency_penalty', 'ai.frequency_penalty'],
  },
  'gen_ai.request.max_tokens': {
    canonicalName: 'gen_ai.request.max_tokens',
    type: 'integer',
    brief: 'The maximum number of tokens to generate in the response.',
    deprecationChain: ['gen_ai.request.max_tokens'],
  },
  'gen_ai.request.messages': {
    canonicalName: 'gen_ai.input.messages',
    type: 'string',
    brief:
      'The messages passed to the model. It has to be a stringified version of an array of objects. The `role` attribute of each object must be `"user"`, `"assistant"`, `"tool"`, or `"system"`. For messages of the role `"tool"`, the `content` can be a string or an arbitrary object with information about the tool call. For other messages the `content` can be either a string or a list of objects in the format `{type: "text", text:"..."}`.',
    deprecationChain: [
      'gen_ai.input.messages',
      'ai.input_messages',
      'ai.prompt',
      'ai.prompt.messages',
      'ai.texts',
      'gen_ai.prompt',
      'gen_ai.request.messages',
    ],
  },
  'gen_ai.request.model': {
    canonicalName: 'gen_ai.request.model',
    type: 'string',
    brief: 'The model identifier being used for the request.',
    deprecationChain: ['gen_ai.request.model', 'ai.model.id', 'ai.model_id'],
  },
  'gen_ai.request.presence_penalty': {
    canonicalName: 'gen_ai.request.presence_penalty',
    type: 'double',
    brief:
      'Used to reduce repetitiveness of generated tokens. Similar to frequency_penalty, except that this penalty is applied equally to all tokens that have already appeared, regardless of their exact frequencies.',
    deprecationChain: ['gen_ai.request.presence_penalty', 'ai.presence_penalty'],
  },
  'gen_ai.request.reasoning.level': {
    canonicalName: 'gen_ai.request.reasoning.level',
    type: 'string',
    brief: 'The reasoning or thinking effort level requested for a GenAI model. Supported values vary by provider.',
    deprecationChain: ['gen_ai.request.reasoning.level'],
  },
  'gen_ai.request.schema': {
    canonicalName: 'gen_ai.request.schema',
    type: 'string',
    brief: 'The stringified JSON schema the model output must conform to.',
    deprecated: true,
    deprecationChain: ['gen_ai.request.schema'],
  },
  'gen_ai.request.seed': {
    canonicalName: 'gen_ai.request.seed',
    type: 'string',
    brief: 'The seed, ideally models given the same seed and same other parameters will produce the exact same output.',
    deprecationChain: ['gen_ai.request.seed', 'ai.seed'],
  },
  'gen_ai.request.stop_sequences': {
    canonicalName: 'gen_ai.request.stop_sequences',
    type: 'string[]',
    brief: 'List of sequences that the model will use to stop generating further tokens.',
    deprecationChain: ['gen_ai.request.stop_sequences'],
  },
  'gen_ai.request.temperature': {
    canonicalName: 'gen_ai.request.temperature',
    type: 'double',
    brief:
      'For an AI model call, the temperature parameter. Temperature essentially means how random the output will be.',
    deprecationChain: ['gen_ai.request.temperature', 'ai.temperature'],
  },
  'gen_ai.request.top_k': {
    canonicalName: 'gen_ai.request.top_k',
    type: 'integer',
    brief:
      'Limits the model to only consider the K most likely next tokens, where K is an integer (e.g., top_k=20 means only the 20 highest probability tokens are considered).',
    deprecationChain: ['gen_ai.request.top_k', 'ai.top_k'],
  },
  'gen_ai.request.top_p': {
    canonicalName: 'gen_ai.request.top_p',
    type: 'double',
    brief:
      'Limits the model to only consider tokens whose cumulative probability mass adds up to p, where p is a float between 0 and 1 (e.g., top_p=0.7 means only tokens that sum up to 70% of the probability mass are considered).',
    deprecationChain: ['gen_ai.request.top_p', 'ai.top_p'],
  },
  'gen_ai.response.finish_reason': {
    canonicalName: 'gen_ai.response.finish_reasons',
    type: 'string',
    brief: 'The reason why the model stopped generating (singular form).',
    deprecationChain: ['gen_ai.response.finish_reasons', 'ai.finish_reason', 'gen_ai.response.finish_reason'],
  },
  'gen_ai.response.finish_reasons': {
    canonicalName: 'gen_ai.response.finish_reasons',
    type: 'string',
    brief: 'The reason why the model stopped generating.',
    deprecationChain: ['gen_ai.response.finish_reasons', 'ai.finish_reason', 'gen_ai.response.finish_reason'],
  },
  'gen_ai.response.id': {
    canonicalName: 'gen_ai.response.id',
    type: 'string',
    brief: 'Unique identifier for the completion.',
    deprecationChain: ['gen_ai.response.id', 'ai.generation_id', 'ai.response.id'],
  },
  'gen_ai.response.model': {
    canonicalName: 'gen_ai.response.model',
    type: 'string',
    brief: 'The vendor-specific ID of the model used.',
    deprecationChain: ['gen_ai.response.model', 'ai.response.model'],
  },
  'gen_ai.response.object': {
    canonicalName: 'gen_ai.response.object',
    type: 'string',
    brief: 'The type of the object returned by the model.',
    deprecated: true,
    deprecationChain: ['gen_ai.response.object'],
  },
  'gen_ai.response.streaming': {
    canonicalName: 'gen_ai.response.streaming',
    type: 'boolean',
    brief: "Whether or not the AI model call's response was streamed back asynchronously",
    deprecationChain: ['gen_ai.response.streaming', 'ai.streaming'],
  },
  'gen_ai.response.text': {
    canonicalName: 'gen_ai.output.messages',
    type: 'string',
    brief:
      "The model's response text messages. It has to be a stringified version of an array of response text messages.",
    deprecationChain: [
      'gen_ai.output.messages',
      'ai.response.text',
      'ai.response.toolCalls',
      'ai.responses',
      'ai.tool_calls',
      'gen_ai.response.text',
      'gen_ai.response.tool_calls',
    ],
  },
  'gen_ai.response.time_to_first_chunk': {
    canonicalName: 'gen_ai.response.time_to_first_chunk',
    type: 'double',
    brief:
      'Time from the start of a logical inference operation to the first chunk in its streaming response, in seconds.',
    deprecationChain: ['gen_ai.response.time_to_first_chunk', 'gen_ai.response.time_to_first_token'],
  },
  'gen_ai.response.time_to_first_token': {
    canonicalName: 'gen_ai.response.time_to_first_chunk',
    type: 'double',
    brief:
      'Time from the start of a logical inference operation to the first chunk in its streaming response, in seconds.',
    deprecationChain: ['gen_ai.response.time_to_first_chunk', 'gen_ai.response.time_to_first_token'],
  },
  'gen_ai.response.tokens_per_second': {
    canonicalName: 'gen_ai.response.tokens_per_second',
    type: 'double',
    brief: 'The total output tokens per seconds throughput',
    deprecationChain: ['gen_ai.response.tokens_per_second'],
  },
  'gen_ai.response.tool_calls': {
    canonicalName: 'gen_ai.output.messages',
    type: 'string',
    brief: "The tool calls in the model's response. It has to be a stringified version of an array of objects.",
    deprecationChain: [
      'gen_ai.output.messages',
      'ai.response.text',
      'ai.response.toolCalls',
      'ai.responses',
      'ai.tool_calls',
      'gen_ai.response.text',
      'gen_ai.response.tool_calls',
    ],
  },
  'gen_ai.system': {
    canonicalName: 'gen_ai.provider.name',
    type: 'string',
    brief: 'The provider of the model.',
    deprecationChain: ['gen_ai.provider.name', 'ai.model.provider', 'gen_ai.system'],
  },
  'gen_ai.system.message': {
    canonicalName: 'gen_ai.system_instructions',
    type: 'string',
    brief: 'The system instructions passed to the model.',
    deprecationChain: ['gen_ai.system_instructions', 'ai.preamble', 'gen_ai.system.message'],
  },
  'gen_ai.system_instructions': {
    canonicalName: 'gen_ai.system_instructions',
    type: 'string',
    brief: 'The system message or instructions provided to the GenAI model separately from the chat history.',
    deprecationChain: ['gen_ai.system_instructions', 'ai.preamble', 'gen_ai.system.message'],
  },
  'gen_ai.tool.call.arguments': {
    canonicalName: 'gen_ai.tool.call.arguments',
    type: 'string',
    brief: 'The arguments of the tool call.',
    deprecationChain: ['gen_ai.tool.call.arguments', 'ai.toolCall.args', 'gen_ai.tool.input'],
  },
  'gen_ai.tool.call.result': {
    canonicalName: 'gen_ai.tool.call.result',
    type: 'string',
    brief: 'The result of the tool call.',
    deprecationChain: [
      'gen_ai.tool.call.result',
      'ai.toolCall.result',
      'anthropic.tool_result.content',
      'gen_ai.tool.message',
      'gen_ai.tool.output',
      'mcp.tool.result.content',
    ],
  },
  'gen_ai.tool.call.result.size': {
    canonicalName: 'gen_ai.tool.call.result.size',
    type: 'byte',
    brief: 'The UTF-8 byte length of the serialized tool call result, measured before truncation.',
    deprecationChain: ['gen_ai.tool.call.result.size'],
  },
  'gen_ai.tool.definitions': {
    canonicalName: 'gen_ai.tool.definitions',
    type: 'string',
    brief:
      'The list of source system tool definitions available to the GenAI agent or model. It has to be a stringified version of an array of objects.',
    deprecationChain: ['gen_ai.tool.definitions', 'ai.prompt.tools', 'ai.tools', 'gen_ai.request.available_tools'],
  },
  'gen_ai.tool.description': {
    canonicalName: 'gen_ai.tool.description',
    type: 'string',
    brief: 'The description of the tool being used.',
    deprecationChain: ['gen_ai.tool.description'],
  },
  'gen_ai.tool.input': {
    canonicalName: 'gen_ai.tool.call.arguments',
    type: 'string',
    brief: 'The input of the tool being used. It has to be a stringified version of the input to the tool.',
    deprecationChain: ['gen_ai.tool.call.arguments', 'ai.toolCall.args', 'gen_ai.tool.input'],
  },
  'gen_ai.tool.message': {
    canonicalName: 'gen_ai.tool.call.result',
    type: 'string',
    brief: 'The response from a tool or function call passed to the model.',
    deprecationChain: [
      'gen_ai.tool.call.result',
      'ai.toolCall.result',
      'anthropic.tool_result.content',
      'gen_ai.tool.message',
      'gen_ai.tool.output',
      'mcp.tool.result.content',
    ],
  },
  'gen_ai.tool.name': {
    canonicalName: 'gen_ai.tool.name',
    type: 'string',
    brief: 'Name of the tool utilized by the agent.',
    deprecationChain: ['gen_ai.tool.name', 'ai.function_call', 'mcp.tool.name'],
  },
  'gen_ai.tool.output': {
    canonicalName: 'gen_ai.tool.call.result',
    type: 'string',
    brief: 'The output of the tool being used. It has to be a stringified version of the output of the tool.',
    deprecationChain: [
      'gen_ai.tool.call.result',
      'ai.toolCall.result',
      'anthropic.tool_result.content',
      'gen_ai.tool.message',
      'gen_ai.tool.output',
      'mcp.tool.result.content',
    ],
  },
  'gen_ai.tool.type': {
    canonicalName: 'gen_ai.tool.type',
    type: 'string',
    brief: 'The type of tool being used.',
    deprecated: true,
    deprecationChain: ['gen_ai.tool.type'],
  },
  'gen_ai.usage.cache_creation.input_tokens': {
    canonicalName: 'gen_ai.usage.cache_creation.input_tokens',
    type: 'integer',
    brief: 'The number of tokens written to the cache when processing the AI input (prompt).',
    deprecationChain: [
      'gen_ai.usage.cache_creation.input_tokens',
      'gen_ai.usage.cache_creation_input_tokens',
      'gen_ai.usage.input_tokens.cache_write',
    ],
  },
  'gen_ai.usage.cache_creation_input_tokens': {
    canonicalName: 'gen_ai.usage.cache_creation.input_tokens',
    type: 'integer',
    brief: 'The number of tokens written to the cache when processing the AI input (prompt).',
    deprecationChain: [
      'gen_ai.usage.cache_creation.input_tokens',
      'gen_ai.usage.cache_creation_input_tokens',
      'gen_ai.usage.input_tokens.cache_write',
    ],
  },
  'gen_ai.usage.cache_read.input_tokens': {
    canonicalName: 'gen_ai.usage.cache_read.input_tokens',
    type: 'integer',
    brief: 'The number of cached tokens used to process the AI input (prompt).',
    deprecationChain: [
      'gen_ai.usage.cache_read.input_tokens',
      'gen_ai.usage.cache_read_input_tokens',
      'gen_ai.usage.input_tokens.cached',
    ],
  },
  'gen_ai.usage.cache_read_input_tokens': {
    canonicalName: 'gen_ai.usage.cache_read.input_tokens',
    type: 'integer',
    brief: 'The number of cached tokens used to process the AI input (prompt).',
    deprecationChain: [
      'gen_ai.usage.cache_read.input_tokens',
      'gen_ai.usage.cache_read_input_tokens',
      'gen_ai.usage.input_tokens.cached',
    ],
  },
  'gen_ai.usage.completion_tokens': {
    canonicalName: 'gen_ai.usage.output_tokens',
    type: 'integer',
    brief: 'The number of tokens used in the GenAI response (completion).',
    deprecationChain: ['gen_ai.usage.output_tokens', 'ai.completion_tokens.used', 'gen_ai.usage.completion_tokens'],
  },
  'gen_ai.usage.input_tokens': {
    canonicalName: 'gen_ai.usage.input_tokens',
    type: 'integer',
    brief: 'The number of tokens used to process the AI input (prompt) including cached input tokens.',
    deprecationChain: ['gen_ai.usage.input_tokens', 'ai.prompt_tokens.used', 'gen_ai.usage.prompt_tokens'],
  },
  'gen_ai.usage.input_tokens.cache_write': {
    canonicalName: 'gen_ai.usage.cache_creation.input_tokens',
    type: 'integer',
    brief: 'The number of tokens written to the cache when processing the AI input (prompt).',
    deprecationChain: [
      'gen_ai.usage.cache_creation.input_tokens',
      'gen_ai.usage.cache_creation_input_tokens',
      'gen_ai.usage.input_tokens.cache_write',
    ],
  },
  'gen_ai.usage.input_tokens.cached': {
    canonicalName: 'gen_ai.usage.cache_read.input_tokens',
    type: 'integer',
    brief: 'The number of cached tokens used to process the AI input (prompt).',
    deprecationChain: [
      'gen_ai.usage.cache_read.input_tokens',
      'gen_ai.usage.cache_read_input_tokens',
      'gen_ai.usage.input_tokens.cached',
    ],
  },
  'gen_ai.usage.output_tokens': {
    canonicalName: 'gen_ai.usage.output_tokens',
    type: 'integer',
    brief: 'The number of tokens used for creating the AI output (including reasoning tokens).',
    deprecationChain: ['gen_ai.usage.output_tokens', 'ai.completion_tokens.used', 'gen_ai.usage.completion_tokens'],
  },
  'gen_ai.usage.output_tokens.reasoning': {
    canonicalName: 'gen_ai.usage.reasoning.output_tokens',
    type: 'integer',
    brief: 'The number of tokens used for reasoning to create the AI output.',
    deprecationChain: ['gen_ai.usage.reasoning.output_tokens', 'gen_ai.usage.output_tokens.reasoning'],
  },
  'gen_ai.usage.prompt_tokens': {
    canonicalName: 'gen_ai.usage.input_tokens',
    type: 'integer',
    brief: 'The number of tokens used in the GenAI input (prompt).',
    deprecationChain: ['gen_ai.usage.input_tokens', 'ai.prompt_tokens.used', 'gen_ai.usage.prompt_tokens'],
  },
  'gen_ai.usage.reasoning.output_tokens': {
    canonicalName: 'gen_ai.usage.reasoning.output_tokens',
    type: 'integer',
    brief: 'The number of tokens used for reasoning to create the AI output.',
    deprecationChain: ['gen_ai.usage.reasoning.output_tokens', 'gen_ai.usage.output_tokens.reasoning'],
  },
  'gen_ai.usage.total_tokens': {
    canonicalName: 'gen_ai.usage.total_tokens',
    type: 'integer',
    brief: 'The total number of tokens used to process the prompt. (input tokens plus output tokens)',
    deprecationChain: ['gen_ai.usage.total_tokens', 'ai.total_tokens.used', 'ai.usage.tokens'],
  },
  'graphql.document': {
    canonicalName: 'graphql.document',
    type: 'string',
    brief: 'The GraphQL document being executed.',
    deprecationChain: ['graphql.document', 'graphql.source'],
  },
  'graphql.operation.name': {
    canonicalName: 'graphql.operation.name',
    type: 'string',
    brief: 'The name of the operation being executed.',
    deprecationChain: ['graphql.operation.name'],
  },
  'graphql.operation.type': {
    canonicalName: 'graphql.operation.type',
    type: 'string',
    brief: 'The type of the operation being executed.',
    deprecationChain: ['graphql.operation.type'],
  },
  'graphql.processing.type': {
    canonicalName: 'graphql.processing.type',
    type: 'string',
    brief: 'The type of processing represented by this span.',
    deprecationChain: ['graphql.processing.type'],
  },
  'graphql.source': {
    canonicalName: 'graphql.document',
    type: 'string',
    brief: 'The GraphQL document being executed.',
    deprecationChain: ['graphql.document', 'graphql.source'],
  },
  'grpc.error.bad_request.field_violations': {
    canonicalName: 'grpc.error.bad_request.field_violations',
    type: 'string[]',
    brief:
      'The individual field violations from a google.rpc.BadRequest error detail. Each entry is a JSON-encoded object with field, description, reason, and (optional) localized_message keys, mirroring google.rpc.BadRequest.FieldViolation.',
    deprecationChain: ['grpc.error.bad_request.field_violations'],
  },
  'grpc.error.debug_info.detail': {
    canonicalName: 'grpc.error.debug_info.detail',
    type: 'string',
    brief:
      'Additional debugging information, such as a server-side stack trace, from a google.rpc.DebugInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.',
    deprecationChain: ['grpc.error.debug_info.detail'],
  },
  'grpc.error.debug_info.stack_entries': {
    canonicalName: 'grpc.error.debug_info.stack_entries',
    type: 'string[]',
    brief:
      'The server-side stack trace entries from a google.rpc.DebugInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.',
    deprecationChain: ['grpc.error.debug_info.stack_entries'],
  },
  'grpc.error.error_info.domain': {
    canonicalName: 'grpc.error.error_info.domain',
    type: 'string',
    brief: 'The logical grouping to which the gRPC error reason belongs, from the google.rpc.ErrorInfo error detail.',
    deprecationChain: ['grpc.error.error_info.domain'],
  },
  'grpc.error.error_info.metadata.<key>': {
    canonicalName: 'grpc.error.error_info.metadata.<key>',
    type: 'string',
    brief:
      'Additional structured metadata attached to a google.rpc.ErrorInfo error detail, with <key> being the metadata key name. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.',
    deprecationChain: ['grpc.error.error_info.metadata.<key>'],
  },
  'grpc.error.error_info.reason': {
    canonicalName: 'grpc.error.error_info.reason',
    type: 'string',
    brief:
      'The reason for the gRPC error, as defined by the service that generated it, from the google.rpc.ErrorInfo error detail.',
    deprecationChain: ['grpc.error.error_info.reason'],
  },
  'grpc.error.precondition_failure.violations': {
    canonicalName: 'grpc.error.precondition_failure.violations',
    type: 'string[]',
    brief:
      'The individual precondition violations from a google.rpc.PreconditionFailure error detail. Each entry is a JSON-encoded object with type, subject, and description keys. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly, since violation subjects may identify specific resources or users.',
    deprecationChain: ['grpc.error.precondition_failure.violations'],
  },
  'grpc.error.quota_failure.violations': {
    canonicalName: 'grpc.error.quota_failure.violations',
    type: 'string[]',
    brief:
      'The individual quota violations from a google.rpc.QuotaFailure error detail. Each entry is a JSON-encoded object with subject, description, api_service, quota_metric, quota_id, quota_dimensions, quota_value, and (optional) future_quota_value keys, mirroring google.rpc.QuotaFailure.Violation. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly, since violation subjects may identify specific resources or users.',
    deprecationChain: ['grpc.error.quota_failure.violations'],
  },
  'grpc.error.resource_info.description': {
    canonicalName: 'grpc.error.resource_info.description',
    type: 'string',
    brief:
      'A description of the error that occurred while accessing the resource, from a google.rpc.ResourceInfo error detail.',
    deprecationChain: ['grpc.error.resource_info.description'],
  },
  'grpc.error.resource_info.owner': {
    canonicalName: 'grpc.error.resource_info.owner',
    type: 'string',
    brief:
      'The owner of the resource being accessed (e.g. project or account owning it), from a google.rpc.ResourceInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.',
    deprecationChain: ['grpc.error.resource_info.owner'],
  },
  'grpc.error.resource_info.resource_name': {
    canonicalName: 'grpc.error.resource_info.resource_name',
    type: 'string',
    brief:
      'The name of the resource being accessed, from a google.rpc.ResourceInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.',
    deprecationChain: ['grpc.error.resource_info.resource_name'],
  },
  'grpc.error.resource_info.resource_type': {
    canonicalName: 'grpc.error.resource_info.resource_type',
    type: 'string',
    brief: 'The type of resource being accessed, from a google.rpc.ResourceInfo error detail.',
    deprecationChain: ['grpc.error.resource_info.resource_type'],
  },
  'grpc.error.retry_info.retry_delay_ms': {
    canonicalName: 'grpc.error.retry_info.retry_delay_ms',
    type: 'integer',
    brief:
      'How long the client should wait before retrying the gRPC call, in milliseconds, from the google.rpc.RetryInfo error detail.',
    deprecationChain: ['grpc.error.retry_info.retry_delay_ms'],
  },
  'hapi.ext.type': {
    canonicalName: 'hapi.ext.type',
    type: 'string',
    brief: 'The request lifecycle extension point where the Hapi extension function runs.',
    deprecationChain: ['hapi.ext.type', 'server.ext.type'],
  },
  'hapi.plugin.name': {
    canonicalName: 'hapi.plugin.name',
    type: 'string',
    brief: 'The name of the Hapi plugin that registered the route.',
    deprecationChain: ['hapi.plugin.name'],
  },
  'hapi.type': {
    canonicalName: 'hapi.type',
    type: 'string',
    brief: 'The type of the Hapi layer that the span describes: `router`, `plugin`, or `server.ext`.',
    deprecationChain: ['hapi.type'],
  },
  hardwareConcurrency: {
    canonicalName: 'device.processor_count',
    type: 'string',
    brief: 'The number of logical CPU cores available.',
    deprecationChain: ['device.processor_count', 'hardwareConcurrency'],
  },
  'heroku.dyno.name': {
    canonicalName: 'heroku.dyno.name',
    type: 'string',
    brief: 'Name of the Heroku dyno serving the request or emitting telemetry',
    deprecationChain: ['heroku.dyno.name'],
  },
  'heroku.error.code': {
    canonicalName: 'heroku.error.code',
    type: 'string',
    brief: 'Heroku error code reported by a router or platform log',
    deprecationChain: ['heroku.error.code'],
  },
  'heroku.error.description': {
    canonicalName: 'heroku.error.description',
    type: 'string',
    brief: 'Description of the Heroku error reported by a router or platform log',
    deprecationChain: ['heroku.error.description'],
  },
  'heroku.logplex.drain_token': {
    canonicalName: 'heroku.logplex.drain_token',
    type: 'string',
    brief: 'Identifier of the Heroku log drain that delivered the log, from the Logplex-Drain-Token header',
    deprecationChain: ['heroku.logplex.drain_token'],
  },
  'heroku.router.connect': {
    canonicalName: 'heroku.router.connect',
    type: 'double',
    brief: 'Time in milliseconds the Heroku router spent establishing a connection to the dyno',
    deprecationChain: ['heroku.router.connect'],
  },
  'heroku.router.request_id': {
    canonicalName: 'heroku.router.request_id',
    type: 'string',
    brief: 'Request identifier reported by the Heroku router',
    deprecationChain: ['heroku.router.request_id'],
  },
  'heroku.router.service': {
    canonicalName: 'heroku.router.service',
    type: 'double',
    brief:
      'Time in milliseconds spent proxying data between the backend dyno and the client, as reported by the Heroku router',
    deprecationChain: ['heroku.router.service'],
  },
  'heroku.source': {
    canonicalName: 'heroku.source',
    type: 'string',
    brief: 'Logplex source of a Heroku log line.',
    deprecationChain: ['heroku.source'],
  },
  'http.client_ip': {
    canonicalName: 'client.address',
    type: 'string',
    brief:
      'Client address - domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.',
    deprecationChain: ['client.address', 'http.client_ip'],
  },
  'http.decoded_response_content_length': {
    canonicalName: 'http.response.body.decoded_size',
    type: 'byte',
    brief: 'The decoded body size of the response (in bytes).',
    deprecationChain: [
      'http.response.body.decoded_size',
      'http.decoded_response_content_length',
      'http.response_content_length_uncompressed',
    ],
  },
  'http.flavor': {
    canonicalName: 'network.protocol.version',
    type: 'string',
    brief: 'The actual version of the protocol used for network communication.',
    deprecationChain: ['network.protocol.version', 'http.flavor', 'messaging.protocol_version', 'net.protocol.version'],
  },
  'http.fragment': {
    canonicalName: 'http.fragment',
    type: 'string',
    brief:
      'The fragments present in the URI. Note that this contains the leading # character, while the `url.fragment` attribute does not.',
    deprecationChain: ['http.fragment'],
  },
  'http.host': {
    canonicalName: 'server.address',
    type: 'string',
    brief: 'The domain name.',
    deprecationChain: [
      'server.address',
      'address',
      'http.server_name',
      'net.host.name',
      'server_name',
      'http.host',
      'net.peer.name',
    ],
  },
  'http.method': {
    canonicalName: 'http.request.method',
    type: 'string',
    brief: 'The HTTP method used.',
    deprecationChain: ['http.request.method', 'http.method', 'http.request_method', 'method', 'sentry.request.method'],
  },
  'http.query': {
    canonicalName: 'http.query',
    type: 'string',
    brief:
      'The query string present in the URL. Note that this contains the leading ? character, while the `url.query` attribute does not.',
    deprecationChain: ['http.query'],
  },
  'http.request.body.data': {
    canonicalName: 'http.request.body.data',
    type: 'string',
    brief: 'HTTP request body data. Can be given as string or structural data of any format.',
    deprecationChain: ['http.request.body.data'],
  },
  'http.request.body.decoded_size': {
    canonicalName: 'http.request.body.decoded_size',
    type: 'integer',
    brief: 'The decoded body size of the request (in bytes).',
    deprecationChain: ['http.request.body.decoded_size', 'http.request_content_length_uncompressed'],
  },
  'http.request.body.size': {
    canonicalName: 'http.request.body.size',
    type: 'integer',
    brief: 'The encoded body size of the request (in bytes).',
    deprecationChain: ['http.request.body.size', 'http.request_content_length'],
  },
  'http.request.connect_start': {
    canonicalName: 'http.request.connect_start',
    type: 'double',
    brief:
      'The UNIX timestamp representing the time immediately before the user agent starts establishing the connection to the server to retrieve the resource.',
    deprecationChain: ['http.request.connect_start'],
  },
  'http.request.connection_end': {
    canonicalName: 'http.request.connection_end',
    type: 'double',
    brief:
      'The UNIX timestamp representing the time immediately after the browser finishes establishing the connection to the server to retrieve the resource. The timestamp value includes the time interval to establish the transport connection, as well as other time intervals such as TLS handshake and SOCKS authentication.',
    deprecationChain: ['http.request.connection_end'],
  },
  'http.request.domain_lookup_end': {
    canonicalName: 'http.request.domain_lookup_end',
    type: 'double',
    brief:
      'The UNIX timestamp representing the time immediately after the browser finishes the domain-name lookup for the resource.',
    deprecationChain: ['http.request.domain_lookup_end'],
  },
  'http.request.domain_lookup_start': {
    canonicalName: 'http.request.domain_lookup_start',
    type: 'double',
    brief:
      'The UNIX timestamp representing the time immediately before the browser starts the domain name lookup for the resource.',
    deprecationChain: ['http.request.domain_lookup_start'],
  },
  'http.request.duration': {
    canonicalName: 'http.request.duration',
    type: 'integer',
    brief: 'The duration of a HTTP request, in milliseconds.',
    deprecationChain: ['http.request.duration', 'nel.elapsed_time'],
  },
  'http.request.fetch_start': {
    canonicalName: 'http.request.fetch_start',
    type: 'double',
    brief: 'The UNIX timestamp representing the time immediately before the browser starts to fetch the resource.',
    deprecationChain: ['http.request.fetch_start'],
  },
  'http.request.header.<key>': {
    canonicalName: 'http.request.header.<key>',
    type: 'string[]',
    brief:
      'HTTP request headers, <key> being the lower-cased, but otherwise unchanged HTTP Header name, the value being the header values.',
    deprecationChain: ['http.request.header.<key>'],
  },
  'http.request.method': {
    canonicalName: 'http.request.method',
    type: 'string',
    brief: 'The HTTP method used.',
    deprecationChain: ['http.request.method', 'http.method', 'http.request_method', 'method', 'sentry.request.method'],
  },
  'http.request.redirect_end': {
    canonicalName: 'http.request.redirect_end',
    type: 'double',
    brief:
      'The UNIX timestamp representing the timestamp immediately after receiving the last byte of the response of the last redirect',
    deprecationChain: ['http.request.redirect_end'],
  },
  'http.request.redirect_start': {
    canonicalName: 'http.request.redirect_start',
    type: 'double',
    brief: 'The UNIX timestamp representing the start time of the fetch which that initiates the redirect.',
    deprecationChain: ['http.request.redirect_start'],
  },
  'http.request.request_start': {
    canonicalName: 'http.request.request_start',
    type: 'double',
    brief:
      'The UNIX timestamp representing the time immediately before the browser starts requesting the resource from the server, cache, or local resource. If the transport connection fails and the browser retires the request, the value returned will be the start of the retry request.',
    deprecationChain: ['http.request.request_start'],
  },
  'http.request.resend_count': {
    canonicalName: 'http.request.resend_count',
    type: 'integer',
    brief: 'The ordinal number of request resending attempt (for any reason, including redirects).',
    deprecationChain: ['http.request.resend_count'],
  },
  'http.request.response_end': {
    canonicalName: 'http.request.response_end',
    type: 'double',
    brief:
      'The UNIX timestamp representing the time immediately after the browser receives the last byte of the resource or immediately before the transport connection is closed, whichever comes first.',
    deprecationChain: ['http.request.response_end'],
  },
  'http.request.response_start': {
    canonicalName: 'http.request.response_start',
    type: 'double',
    brief:
      'The UNIX timestamp representing the time immediately before the browser starts requesting the resource from the server, cache, or local resource. If the transport connection fails and the browser retires the request, the value returned will be the start of the retry request.',
    deprecationChain: ['http.request.response_start'],
  },
  'http.request.same_origin': {
    canonicalName: 'http.request.same_origin',
    type: 'boolean',
    brief: "Indicates that a URL has the same origin as the current page's origin in the browser.",
    deprecationChain: ['http.request.same_origin', 'url.same_origin'],
  },
  'http.request.secure_connection_start': {
    canonicalName: 'http.request.secure_connection_start',
    type: 'double',
    brief:
      'The UNIX timestamp representing the time immediately before the browser starts the handshake process to secure the current connection. If a secure connection is not used, the property returns zero.',
    deprecationChain: ['http.request.secure_connection_start'],
  },
  'http.request.time_to_first_byte': {
    canonicalName: 'http.request.time_to_first_byte',
    type: 'double',
    brief:
      "The time in seconds from the browser's timeorigin to when the first byte of the request's response was received. See https://web.dev/articles/ttfb#measure-resource-requests",
    deprecationChain: ['http.request.time_to_first_byte'],
  },
  'http.request.worker_start': {
    canonicalName: 'http.request.worker_start',
    type: 'double',
    brief:
      'The UNIX timestamp representing the timestamp immediately before dispatching the FetchEvent if a Service Worker thread is already running, or immediately before starting the Service Worker thread if it is not already running.',
    deprecationChain: ['http.request.worker_start'],
  },
  'http.request_content_length': {
    canonicalName: 'http.request.body.size',
    type: 'integer',
    brief: 'The encoded body size of the request (in bytes).',
    deprecationChain: ['http.request.body.size', 'http.request_content_length'],
  },
  'http.request_content_length_uncompressed': {
    canonicalName: 'http.request.body.decoded_size',
    type: 'integer',
    brief: 'The decoded body size of the request (in bytes).',
    deprecationChain: ['http.request.body.decoded_size', 'http.request_content_length_uncompressed'],
  },
  'http.request_method': {
    canonicalName: 'http.request.method',
    type: 'string',
    brief: 'The HTTP method used.',
    deprecationChain: ['http.request.method', 'http.method', 'http.request_method', 'method', 'sentry.request.method'],
  },
  'http.response.body.decoded_size': {
    canonicalName: 'http.response.body.decoded_size',
    type: 'byte',
    brief: 'The decoded body size of the response (in bytes).',
    deprecationChain: [
      'http.response.body.decoded_size',
      'http.decoded_response_content_length',
      'http.response_content_length_uncompressed',
    ],
  },
  'http.response.body.size': {
    canonicalName: 'http.response.body.size',
    type: 'byte',
    brief: 'The encoded body size of the response (in bytes).',
    deprecationChain: [
      'http.response.body.size',
      'http.response.header.content-length',
      'http.response_content_length',
    ],
  },
  'http.response.delivery_type': {
    canonicalName: 'http.response.delivery_type',
    type: 'string',
    brief:
      "The delivery type of the resource, as reported by the browser's PerformanceResourceTiming.deliveryType property.",
    deprecationChain: ['http.response.delivery_type', 'http.response_delivery_type'],
  },
  'http.response.header.<key>': {
    canonicalName: 'http.response.header.<key>',
    type: 'string[]',
    brief:
      'HTTP response headers, <key> being the lower-cased, but otherwise unchanged HTTP Header name, the value being the header values.',
    deprecationChain: ['http.response.header.<key>'],
  },
  'http.response.header.content-length': {
    canonicalName: 'http.response.header.content-length',
    type: 'string',
    brief: 'The size of the message body sent to the recipient (in bytes)',
    deprecationChain: [
      'http.response.header.content-length',
      'http.response.body.size',
      'http.response_content_length',
    ],
  },
  'http.response.size': {
    canonicalName: 'http.response.size',
    type: 'byte',
    brief: 'The transfer size of the response (in bytes).',
    deprecationChain: ['http.response.size', 'http.response_transfer_size'],
  },
  'http.response.status_text': {
    canonicalName: 'http.response.status_text',
    type: 'string',
    brief: 'The reason phrase of the HTTP response.',
    deprecationChain: ['http.response.status_text', 'http.status_text'],
  },
  'http.response_content_length': {
    canonicalName: 'http.response.body.size',
    type: 'byte',
    brief: 'The encoded body size of the response (in bytes).',
    deprecationChain: [
      'http.response.body.size',
      'http.response.header.content-length',
      'http.response_content_length',
    ],
  },
  'http.response_content_length_uncompressed': {
    canonicalName: 'http.response.body.decoded_size',
    type: 'integer',
    brief: 'The decoded body size of the response (in bytes).',
    deprecationChain: [
      'http.response.body.decoded_size',
      'http.decoded_response_content_length',
      'http.response_content_length_uncompressed',
    ],
  },
  'http.response_delivery_type': {
    canonicalName: 'http.response.delivery_type',
    type: 'string',
    brief:
      "The delivery type of the resource, as reported by the browser's PerformanceResourceTiming.deliveryType property.",
    deprecationChain: ['http.response.delivery_type', 'http.response_delivery_type'],
  },
  'http.response_status_code': {
    canonicalName: 'http.response.status_code',
    type: 'integer',
    brief: 'The status code of the HTTP response.',
    deprecationChain: ['http.response_status_code', 'http.response.status_code', 'http.status_code'],
  },
  'http.response_transfer_size': {
    canonicalName: 'http.response.size',
    type: 'byte',
    brief: 'The transfer size of the response (in bytes).',
    deprecationChain: ['http.response.size', 'http.response_transfer_size'],
  },
  'http.route': {
    canonicalName: 'http.route',
    type: 'string',
    brief: 'The matched route, that is, the path template in the format used by the respective server framework.',
    deprecationChain: ['http.route', 'route'],
  },
  'http.scheme': {
    canonicalName: 'url.scheme',
    type: 'string',
    brief: 'The URI scheme component identifying the used protocol.',
    deprecationChain: ['url.scheme', 'http.scheme'],
  },
  'http.server.request.time_in_queue': {
    canonicalName: 'http.server.request.time_in_queue',
    type: 'double',
    brief:
      'The time in milliseconds the request spent in the server queue before processing began. Measured from the X-Request-Start header set by reverse proxies (e.g., Nginx, HAProxy, Heroku) to when the application started handling the request.',
    deprecationChain: ['http.server.request.time_in_queue'],
  },
  'http.server_name': {
    canonicalName: 'server.address',
    type: 'string',
    brief: 'The server domain name',
    deprecationChain: [
      'server.address',
      'address',
      'http.server_name',
      'net.host.name',
      'server_name',
      'http.host',
      'net.peer.name',
    ],
  },
  'http.status_code': {
    canonicalName: 'http.response.status_code',
    type: 'integer',
    brief: 'The status code of the HTTP response.',
    deprecationChain: ['http.response_status_code', 'http.response.status_code', 'http.status_code'],
  },
  'http.status_text': {
    canonicalName: 'http.response.status_text',
    type: 'string',
    brief: 'The reason phrase of the HTTP response',
    deprecationChain: ['http.response.status_text', 'http.status_text'],
  },
  'http.target': {
    canonicalName: 'http.target',
    type: 'string',
    brief: 'The pathname and query string of the URL.',
    deprecated: true,
    deprecationChain: ['http.target'],
  },
  'http.url': {
    canonicalName: 'url.full',
    type: 'string',
    brief: 'The URL of the resource that was fetched.',
    deprecationChain: [
      'url.full',
      'aws.request.url',
      'http.url',
      'integrity.document_url',
      'messaging.url',
      'sentry.request.url',
      'url',
    ],
  },
  'http.user_agent': {
    canonicalName: 'user_agent.original',
    type: 'string',
    brief: 'Value of the HTTP User-Agent header sent by the client.',
    deprecationChain: ['user_agent.original', 'http.user_agent'],
  },
  id: {
    canonicalName: 'id',
    type: 'string',
    brief: 'A unique identifier for the span.',
    deprecationChain: ['id'],
  },
  inp: {
    canonicalName: 'browser.web_vital.inp.value',
    type: 'double',
    brief: 'The value of the recorded Interaction to Next Paint (INP) web vital',
    deprecationChain: ['browser.web_vital.inp.value', 'inp'],
  },
  'integrity.blocked_url': {
    canonicalName: 'browser.report.blocked_url',
    type: 'string',
    brief: 'The URL of the resource blocked by the integrity policy.',
    deprecationChain: ['browser.report.blocked_url', 'integrity.blocked_url'],
  },
  'integrity.destination': {
    canonicalName: 'browser.report.destination',
    type: 'string',
    brief: 'The destination type of the resource affected by the integrity policy.',
    deprecationChain: ['browser.report.destination', 'integrity.destination'],
  },
  'integrity.document_url': {
    canonicalName: 'url.full',
    type: 'string',
    brief: 'The URL of the document where the integrity violation occurred.',
    deprecationChain: [
      'url.full',
      'aws.request.url',
      'http.url',
      'integrity.document_url',
      'messaging.url',
      'sentry.request.url',
      'url',
    ],
  },
  'integrity.report_only': {
    canonicalName: 'browser.report.report_only',
    type: 'boolean',
    brief: 'Whether the integrity violation was generated by a report-only policy.',
    deprecationChain: ['browser.report.report_only', 'integrity.report_only'],
  },
  'jsonrpc.protocol.version': {
    canonicalName: 'jsonrpc.protocol.version',
    type: 'string',
    brief: 'The version of the JSON-RPC protocol used.',
    deprecationChain: ['jsonrpc.protocol.version'],
  },
  'jsonrpc.request.id': {
    canonicalName: 'jsonrpc.request.id',
    type: 'string',
    brief: 'The JSON-RPC request identifier, used to correlate a request with its response.',
    deprecationChain: ['jsonrpc.request.id', 'mcp.request.id'],
  },
  'jvm.gc.action': {
    canonicalName: 'jvm.gc.action',
    type: 'string',
    brief: 'Name of the garbage collector action.',
    deprecationChain: ['jvm.gc.action'],
  },
  'jvm.gc.name': {
    canonicalName: 'jvm.gc.name',
    type: 'string',
    brief: 'Name of the garbage collector.',
    deprecationChain: ['jvm.gc.name'],
  },
  'jvm.memory.pool.name': {
    canonicalName: 'jvm.memory.pool.name',
    type: 'string',
    brief: 'Name of the memory pool.',
    deprecationChain: ['jvm.memory.pool.name'],
  },
  'jvm.memory.type': {
    canonicalName: 'jvm.memory.type',
    type: 'string',
    brief: 'Name of the memory pool.',
    deprecationChain: ['jvm.memory.type'],
  },
  'jvm.thread.daemon': {
    canonicalName: 'jvm.thread.daemon',
    type: 'boolean',
    brief: 'Whether the thread is daemon or not.',
    deprecationChain: ['jvm.thread.daemon'],
  },
  'jvm.thread.state': {
    canonicalName: 'jvm.thread.state',
    type: 'string',
    brief: 'State of the thread.',
    deprecationChain: ['jvm.thread.state'],
  },
  'koa.name': {
    canonicalName: 'koa.name',
    type: 'string',
    brief: 'The name of the Koa middleware or matched route that handled the request.',
    deprecated: true,
    deprecationChain: ['koa.name'],
  },
  'koa.type': {
    canonicalName: 'koa.type',
    type: 'string',
    brief: 'The type of the Koa layer that handled the request.',
    deprecationChain: ['koa.type'],
  },
  'langchain.chain.name': {
    canonicalName: 'gen_ai.pipeline.name',
    type: 'string',
    brief: 'The name of the LangChain chain being executed.',
    deprecationChain: ['gen_ai.pipeline.name', 'ai.pipeline.name', 'langchain.chain.name'],
  },
  lcp: {
    canonicalName: 'browser.web_vital.lcp.value',
    type: 'double',
    brief: 'The value of the recorded Largest Contentful Paint (LCP) web vital',
    deprecationChain: ['browser.web_vital.lcp.value', 'lcp'],
  },
  'lcp.element': {
    canonicalName: 'browser.web_vital.lcp.element',
    type: 'string',
    brief: 'The dom element responsible for the largest contentful paint.',
    deprecationChain: ['browser.web_vital.lcp.element', 'lcp.element'],
  },
  'lcp.id': {
    canonicalName: 'browser.web_vital.lcp.id',
    type: 'string',
    brief: 'The id of the dom element responsible for the largest contentful paint.',
    deprecationChain: ['browser.web_vital.lcp.id', 'lcp.id'],
  },
  'lcp.loadTime': {
    canonicalName: 'browser.web_vital.lcp.load_time',
    type: 'integer',
    brief: 'The time it took for the LCP element to be loaded',
    deprecationChain: ['browser.web_vital.lcp.load_time', 'lcp.loadTime'],
  },
  'lcp.renderTime': {
    canonicalName: 'browser.web_vital.lcp.render_time',
    type: 'integer',
    brief: 'The time it took for the LCP element to be rendered',
    deprecationChain: ['browser.web_vital.lcp.render_time', 'lcp.renderTime'],
  },
  'lcp.size': {
    canonicalName: 'browser.web_vital.lcp.size',
    type: 'integer',
    brief: 'The size of the largest contentful paint element.',
    deprecationChain: ['browser.web_vital.lcp.size', 'lcp.size'],
  },
  'lcp.url': {
    canonicalName: 'browser.web_vital.lcp.url',
    type: 'string',
    brief: 'The url of the dom element responsible for the largest contentful paint.',
    deprecationChain: ['browser.web_vital.lcp.url', 'lcp.url'],
  },
  'link.type': {
    canonicalName: 'sentry.link.type',
    type: 'string',
    brief: 'Set on a span link. Describes the relationship between the span and the linked span.',
    deprecationChain: ['link.type', 'sentry.link.type'],
  },
  'litestar.middleware_name': {
    canonicalName: 'middleware.name',
    type: 'string',
    brief: 'The name of the Litestar middleware.',
    deprecationChain: [
      'middleware.name',
      'django.middleware_name',
      'litestar.middleware_name',
      'starlette.middleware_name',
      'starlite.middleware_name',
    ],
  },
  'logger.name': {
    canonicalName: 'logger.name',
    type: 'string',
    brief: 'The name of the logger that generated this event.',
    deprecationChain: ['logger.name'],
  },
  'mcp.auth.client.name': {
    canonicalName: 'mcp.auth.client.name',
    type: 'string',
    brief:
      'Registered OAuth client application name associated with the authenticated MCP request. Taken from OAuth client registration metadata (client_name) made available by the authentication layer. This is distinct from the MCP implementation name in mcp.client.name; omit it when the OAuth client name is unavailable.',
    deprecationChain: ['mcp.auth.client.name'],
  },
  'mcp.cancelled.reason': {
    canonicalName: 'mcp.cancelled.reason',
    type: 'string',
    brief: 'Reason for the cancellation of an MCP operation.',
    deprecationChain: ['mcp.cancelled.reason'],
  },
  'mcp.cancelled.request_id': {
    canonicalName: 'mcp.cancelled.request_id',
    type: 'string',
    brief: 'Request ID of the cancelled MCP operation.',
    deprecationChain: ['mcp.cancelled.request_id'],
  },
  'mcp.client.name': {
    canonicalName: 'mcp.client.name',
    type: 'string',
    brief:
      'Name of the MCP client implementation, as declared in clientInfo. This is distinct from the registered OAuth application name in mcp.auth.client.name.',
    deprecationChain: ['mcp.client.name'],
  },
  'mcp.client.title': {
    canonicalName: 'mcp.client.title',
    type: 'string',
    brief: 'Display title of the MCP client implementation, as declared in clientInfo.',
    deprecationChain: ['mcp.client.title'],
  },
  'mcp.client.version': {
    canonicalName: 'mcp.client.version',
    type: 'string',
    brief: 'Version of the MCP client implementation, as declared in clientInfo.',
    deprecationChain: ['mcp.client.version'],
  },
  'mcp.lifecycle.phase': {
    canonicalName: 'mcp.lifecycle.phase',
    type: 'string',
    brief: 'Lifecycle phase indicator for MCP operations.',
    deprecationChain: ['mcp.lifecycle.phase'],
  },
  'mcp.logging.data_type': {
    canonicalName: 'mcp.logging.data_type',
    type: 'string',
    brief: 'Data type of the logged message content.',
    deprecationChain: ['mcp.logging.data_type'],
  },
  'mcp.logging.level': {
    canonicalName: 'mcp.logging.level',
    type: 'string',
    brief: 'Log level for MCP logging operations.',
    deprecationChain: ['mcp.logging.level'],
  },
  'mcp.logging.logger': {
    canonicalName: 'mcp.logging.logger',
    type: 'string',
    brief: 'Logger name for MCP logging operations.',
    deprecationChain: ['mcp.logging.logger'],
  },
  'mcp.logging.message': {
    canonicalName: 'mcp.logging.message',
    type: 'string',
    brief: 'Log message content from MCP logging operations.',
    deprecationChain: ['mcp.logging.message'],
  },
  'mcp.method.name': {
    canonicalName: 'mcp.method.name',
    type: 'string',
    brief: 'The name of the MCP request or notification method being called.',
    deprecationChain: ['mcp.method.name'],
  },
  'mcp.progress.current': {
    canonicalName: 'mcp.progress.current',
    type: 'double',
    brief: 'Current progress value of an MCP operation.',
    deprecationChain: ['mcp.progress.current'],
  },
  'mcp.progress.message': {
    canonicalName: 'mcp.progress.message',
    type: 'string',
    brief: 'Progress message describing the current state of an MCP operation.',
    deprecationChain: ['mcp.progress.message'],
  },
  'mcp.progress.percentage': {
    canonicalName: 'mcp.progress.percentage',
    type: 'double',
    brief: 'Calculated progress percentage of an MCP operation. Computed from current/total * 100.',
    deprecationChain: ['mcp.progress.percentage'],
  },
  'mcp.progress.token': {
    canonicalName: 'mcp.progress.token',
    type: 'string',
    brief: 'Token for tracking progress of an MCP operation.',
    deprecationChain: ['mcp.progress.token'],
  },
  'mcp.progress.total': {
    canonicalName: 'mcp.progress.total',
    type: 'double',
    brief: 'Total progress target value of an MCP operation.',
    deprecationChain: ['mcp.progress.total'],
  },
  'mcp.prompt.name': {
    canonicalName: 'gen_ai.prompt.name',
    type: 'string',
    brief: 'Name of the MCP prompt template being used.',
    deprecationChain: ['gen_ai.prompt.name', 'mcp.prompt.name'],
  },
  'mcp.prompt.result.<key>.content': {
    canonicalName: 'mcp.prompt.result.<key>.content',
    type: 'string',
    brief: 'Legacy text content of an indexed message in a multi-message MCP prompt result.',
    deprecationChain: ['mcp.prompt.result.<key>.content'],
  },
  'mcp.prompt.result.<key>.role': {
    canonicalName: 'mcp.prompt.result.<key>.role',
    type: 'string',
    brief: 'Legacy role of an indexed message in a multi-message MCP prompt result.',
    deprecationChain: ['mcp.prompt.result.<key>.role'],
  },
  'mcp.prompt.result.description': {
    canonicalName: 'mcp.prompt.result.description',
    type: 'string',
    brief: 'Description of the prompt result.',
    deprecationChain: ['mcp.prompt.result.description'],
  },
  'mcp.prompt.result.message_content': {
    canonicalName: 'mcp.prompt.result.message_content',
    type: 'string',
    brief: 'Content of the message in the prompt result. Used for single message results only.',
    deprecationChain: ['mcp.prompt.result.message_content'],
  },
  'mcp.prompt.result.message_count': {
    canonicalName: 'mcp.prompt.result.message_count',
    type: 'integer',
    brief: 'Number of messages in the prompt result.',
    deprecationChain: ['mcp.prompt.result.message_count'],
  },
  'mcp.prompt.result.message_role': {
    canonicalName: 'mcp.prompt.result.message_role',
    type: 'string',
    brief: 'Role of the message in the prompt result. Used for single message results only.',
    deprecationChain: ['mcp.prompt.result.message_role'],
  },
  'mcp.protocol.ready': {
    canonicalName: 'mcp.protocol.ready',
    type: 'integer',
    brief:
      'Readiness indicator for the legacy MCP initialization handshake. A non-zero value indicates that notifications/initialized has completed initialization. Omit for protocol versions without this handshake.',
    deprecationChain: ['mcp.protocol.ready'],
  },
  'mcp.protocol.version': {
    canonicalName: 'mcp.protocol.version',
    type: 'string',
    brief: 'Version of the Model Context Protocol used for the operation.',
    deprecationChain: ['mcp.protocol.version'],
  },
  'mcp.request.argument.<key>': {
    canonicalName: 'mcp.request.argument.<key>',
    type: 'string',
    brief:
      'MCP request argument with dynamic key suffix. The <key> is replaced with the actual argument name. The value is a JSON-stringified representation of the argument value.',
    deprecationChain: ['mcp.request.argument.<key>'],
  },
  'mcp.request.argument.name': {
    canonicalName: 'mcp.request.argument.name',
    type: 'string',
    brief: 'Name argument from prompts/get MCP request.',
    deprecationChain: ['mcp.request.argument.name'],
  },
  'mcp.request.argument.uri': {
    canonicalName: 'mcp.request.argument.uri',
    type: 'string',
    brief: 'URI argument from resources/read MCP request.',
    deprecationChain: ['mcp.request.argument.uri'],
  },
  'mcp.request.id': {
    canonicalName: 'jsonrpc.request.id',
    type: 'string',
    brief: 'JSON-RPC request identifier for the MCP request, used to correlate the request with its response.',
    deprecationChain: ['jsonrpc.request.id', 'mcp.request.id'],
  },
  'mcp.resource.protocol': {
    canonicalName: 'mcp.resource.protocol',
    type: 'string',
    brief:
      'URI scheme of the MCP resource being accessed, extracted from its URI. This is distinct from the network protocol used to communicate with the MCP server.',
    deprecationChain: ['mcp.resource.protocol'],
  },
  'mcp.resource.uri': {
    canonicalName: 'mcp.resource.uri',
    type: 'string',
    brief: 'The resource URI being accessed in an MCP operation.',
    deprecationChain: ['mcp.resource.uri'],
  },
  'mcp.server.name': {
    canonicalName: 'mcp.server.name',
    type: 'string',
    brief: 'Name of the MCP server implementation, as declared in serverInfo.',
    deprecationChain: ['mcp.server.name'],
  },
  'mcp.server.title': {
    canonicalName: 'mcp.server.title',
    type: 'string',
    brief: 'Display title of the MCP server implementation, as declared in serverInfo.',
    deprecationChain: ['mcp.server.title'],
  },
  'mcp.server.version': {
    canonicalName: 'mcp.server.version',
    type: 'string',
    brief: 'Version of the MCP server implementation, as declared in serverInfo.',
    deprecationChain: ['mcp.server.version'],
  },
  'mcp.session.id': {
    canonicalName: 'mcp.session.id',
    type: 'string',
    brief: 'Identifier for an MCP protocol session, when the operation belongs to a session.',
    deprecationChain: ['mcp.session.id'],
  },
  'mcp.tool.name': {
    canonicalName: 'gen_ai.tool.name',
    type: 'string',
    brief: 'Name of the MCP tool being called.',
    deprecationChain: ['gen_ai.tool.name', 'ai.function_call', 'mcp.tool.name'],
  },
  'mcp.tool.result.<key>.content': {
    canonicalName: 'mcp.tool.result.<key>.content',
    type: 'string',
    brief: 'Legacy text content of an indexed content item in a multi-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.<key>.content'],
  },
  'mcp.tool.result.<key>.content_type': {
    canonicalName: 'mcp.tool.result.<key>.content_type',
    type: 'string',
    brief: 'Legacy content type of an indexed content item in a multi-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.<key>.content_type'],
  },
  'mcp.tool.result.<key>.data_size': {
    canonicalName: 'mcp.tool.result.<key>.data_size',
    type: 'integer',
    brief:
      'Legacy length of the data string in UTF-16 code units of an indexed content item in a multi-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.<key>.data_size'],
  },
  'mcp.tool.result.<key>.mime_type': {
    canonicalName: 'mcp.tool.result.<key>.mime_type',
    type: 'string',
    brief: 'Legacy MIME type of an indexed content item in a multi-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.<key>.mime_type'],
  },
  'mcp.tool.result.<key>.name': {
    canonicalName: 'mcp.tool.result.<key>.name',
    type: 'string',
    brief: 'Legacy resource link name of an indexed content item in a multi-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.<key>.name'],
  },
  'mcp.tool.result.<key>.resource_mime_type': {
    canonicalName: 'mcp.tool.result.<key>.resource_mime_type',
    type: 'string',
    brief: 'Legacy embedded resource MIME type of an indexed content item in a multi-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.<key>.resource_mime_type'],
  },
  'mcp.tool.result.<key>.resource_uri': {
    canonicalName: 'mcp.tool.result.<key>.resource_uri',
    type: 'string',
    brief: 'Legacy embedded resource URI of an indexed content item in a multi-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.<key>.resource_uri'],
  },
  'mcp.tool.result.<key>.uri': {
    canonicalName: 'mcp.tool.result.<key>.uri',
    type: 'string',
    brief: 'Legacy resource link URI of an indexed content item in a multi-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.<key>.uri'],
  },
  'mcp.tool.result.content': {
    canonicalName: 'gen_ai.tool.call.result',
    type: 'string',
    brief: 'The content of the tool result.',
    deprecationChain: [
      'gen_ai.tool.call.result',
      'ai.toolCall.result',
      'anthropic.tool_result.content',
      'gen_ai.tool.message',
      'gen_ai.tool.output',
      'mcp.tool.result.content',
    ],
  },
  'mcp.tool.result.content_count': {
    canonicalName: 'mcp.tool.result.content_count',
    type: 'integer',
    brief: 'Number of content items in the tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.content_count'],
  },
  'mcp.tool.result.content_type': {
    canonicalName: 'mcp.tool.result.content_type',
    type: 'string',
    brief: 'Legacy content type of the content item in a single-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.content_type'],
  },
  'mcp.tool.result.data_size': {
    canonicalName: 'mcp.tool.result.data_size',
    type: 'integer',
    brief:
      'Legacy length of the data string in UTF-16 code units of the content item in a single-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.data_size'],
  },
  'mcp.tool.result.is_error': {
    canonicalName: 'error.type',
    type: 'boolean',
    brief: 'Whether a tool execution resulted in an error.',
    deprecationChain: ['error.type', 'fs_error', 'mcp.tool.result.is_error'],
  },
  'mcp.tool.result.mime_type': {
    canonicalName: 'mcp.tool.result.mime_type',
    type: 'string',
    brief: 'Legacy MIME type of the content item in a single-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.mime_type'],
  },
  'mcp.tool.result.name': {
    canonicalName: 'mcp.tool.result.name',
    type: 'string',
    brief: 'Legacy resource link name of the content item in a single-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.name'],
  },
  'mcp.tool.result.resource_mime_type': {
    canonicalName: 'mcp.tool.result.resource_mime_type',
    type: 'string',
    brief: 'Legacy embedded resource MIME type of the content item in a single-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.resource_mime_type'],
  },
  'mcp.tool.result.resource_uri': {
    canonicalName: 'mcp.tool.result.resource_uri',
    type: 'string',
    brief: 'Legacy embedded resource URI of the content item in a single-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.resource_uri'],
  },
  'mcp.tool.result.uri': {
    canonicalName: 'mcp.tool.result.uri',
    type: 'string',
    brief: 'Legacy resource link URI of the content item in a single-item MCP tool result.',
    deprecated: true,
    deprecationChain: ['mcp.tool.result.uri'],
  },
  'mcp.transport': {
    canonicalName: 'mcp.transport',
    type: 'string',
    brief:
      'MCP transport implementation name, such as the transport class name. This identifies the implementation, not the network transport or application protocol.',
    deprecationChain: ['mcp.transport'],
  },
  'mdc.<key>': {
    canonicalName: 'mdc.<key>',
    type: 'string',
    brief:
      "Attributes from the Mapped Diagnostic Context (MDC) present at the moment the log record was created. The MDC is supported by all the most popular logging solutions in the Java ecosystem, and it's usually implemented as a thread-local map that stores context for e.g. a specific request.",
    deprecationChain: ['mdc.<key>'],
  },
  'messaging.batch.message_count': {
    canonicalName: 'messaging.batch.message_count',
    type: 'integer',
    brief: 'The number of messages sent, received, or processed in the scope of the batching operation.',
    deprecationChain: ['messaging.batch.message_count'],
  },
  'messaging.bullmq.flow.name': {
    canonicalName: 'messaging.bullmq.flow.name',
    type: 'string',
    brief: 'The name of the root job of the BullMQ flow that FlowProducer.add() adds.',
    deprecationChain: ['messaging.bullmq.flow.name'],
  },
  'messaging.bullmq.job.attempt_finished_timestamp': {
    canonicalName: 'messaging.bullmq.job.attempt_finished_timestamp',
    type: 'integer',
    brief: 'The time in milliseconds since the Unix epoch when the current attempt of the BullMQ job finished.',
    deprecationChain: ['messaging.bullmq.job.attempt_finished_timestamp'],
  },
  'messaging.bullmq.job.bulk.names': {
    canonicalName: 'messaging.bullmq.job.bulk.names',
    type: 'string[]',
    brief: 'The names of the BullMQ jobs or flows that one bulk operation adds, for example Queue.addBulk().',
    deprecationChain: ['messaging.bullmq.job.bulk.names'],
  },
  'messaging.bullmq.job.deduplication.key': {
    canonicalName: 'messaging.bullmq.job.deduplication.key',
    type: 'string',
    brief: 'The deduplication ID that Queue.removeDeduplicationKey() removes.',
    deprecationChain: ['messaging.bullmq.job.deduplication.key'],
  },
  'messaging.bullmq.job.ids': {
    canonicalName: 'messaging.bullmq.job.ids',
    type: 'string[]',
    brief: 'The IDs of the BullMQ jobs that Queue.clean() removed.',
    deprecationChain: ['messaging.bullmq.job.ids'],
  },
  'messaging.bullmq.job.key': {
    canonicalName: 'messaging.bullmq.job.key',
    type: 'string',
    brief:
      'The key that a BullMQ remove operation for a debounce or repeatable key gets, for example Queue.removeDebounceKey().',
    deprecationChain: ['messaging.bullmq.job.key'],
  },
  'messaging.bullmq.job.name': {
    canonicalName: 'messaging.bullmq.job.name',
    type: 'string',
    brief: 'The name of the BullMQ job, which the user passes to Queue.add() to identify the kind of work.',
    deprecationChain: ['messaging.bullmq.job.name'],
  },
  'messaging.bullmq.job.processed_timestamp': {
    canonicalName: 'messaging.bullmq.job.processed_timestamp',
    type: 'integer',
    brief: 'The time in milliseconds since the Unix epoch when the Worker started to process the BullMQ job.',
    deprecationChain: ['messaging.bullmq.job.processed_timestamp'],
  },
  'messaging.bullmq.job.scheduler.id': {
    canonicalName: 'messaging.bullmq.job.scheduler.id',
    type: 'string',
    brief: 'The ID of the BullMQ job scheduler that adds the job.',
    deprecationChain: ['messaging.bullmq.job.scheduler.id'],
  },
  'messaging.bullmq.job.state': {
    canonicalName: 'messaging.bullmq.job.state',
    type: 'string',
    brief: 'The state of the BullMQ job that a job metric counts.',
    deprecationChain: ['messaging.bullmq.job.state'],
  },
  'messaging.bullmq.job.type': {
    canonicalName: 'messaging.bullmq.job.type',
    type: 'string',
    brief: 'The job state from which Queue.clean() removes BullMQ jobs.',
    deprecationChain: ['messaging.bullmq.job.type'],
  },
  'messaging.bullmq.queue.clean.count': {
    canonicalName: 'messaging.bullmq.queue.clean.count',
    type: 'integer',
    brief: 'The number of BullMQ jobs that Queue.clean() removed.',
    deprecationChain: ['messaging.bullmq.queue.clean.count'],
  },
  'messaging.bullmq.queue.clean.limit': {
    canonicalName: 'messaging.bullmq.queue.clean.limit',
    type: 'integer',
    brief: 'The maximum number of BullMQ jobs that Queue.clean() removes.',
    deprecationChain: ['messaging.bullmq.queue.clean.limit'],
  },
  'messaging.bullmq.queue.drain.delay': {
    canonicalName: 'messaging.bullmq.queue.drain.delay',
    type: 'boolean',
    brief: 'Whether Queue.drain() also removes the delayed BullMQ jobs.',
    deprecationChain: ['messaging.bullmq.queue.drain.delay'],
  },
  'messaging.bullmq.queue.event.max_length': {
    canonicalName: 'messaging.bullmq.queue.event.max_length',
    type: 'integer',
    brief: 'The maximum number of events that Queue.trimEvents() keeps in the BullMQ event stream.',
    deprecationChain: ['messaging.bullmq.queue.event.max_length'],
  },
  'messaging.bullmq.queue.grace': {
    canonicalName: 'messaging.bullmq.queue.grace',
    type: 'integer',
    brief: 'The grace period in milliseconds that Queue.clean() uses. Only BullMQ jobs that are older are removed.',
    deprecationChain: ['messaging.bullmq.queue.grace'],
  },
  'messaging.bullmq.queue.jobs.state': {
    canonicalName: 'messaging.bullmq.queue.jobs.state',
    type: 'string',
    brief: 'The BullMQ job state that the queue job count metric counts.',
    deprecationChain: ['messaging.bullmq.queue.jobs.state'],
  },
  'messaging.bullmq.queue.rate_limit': {
    canonicalName: 'messaging.bullmq.queue.rate_limit',
    type: 'integer',
    brief: 'The time in milliseconds for which Queue.rateLimit() rate-limits the BullMQ queue.',
    deprecationChain: ['messaging.bullmq.queue.rate_limit'],
  },
  'messaging.bullmq.worker.do_not_wait_active': {
    canonicalName: 'messaging.bullmq.worker.do_not_wait_active',
    type: 'boolean',
    brief: 'Whether Worker.pause() returns without waiting for the active BullMQ jobs to finish.',
    deprecationChain: ['messaging.bullmq.worker.do_not_wait_active'],
  },
  'messaging.bullmq.worker.force_close': {
    canonicalName: 'messaging.bullmq.worker.force_close',
    type: 'boolean',
    brief: 'Whether Worker.close() closes the Worker without waiting for the active BullMQ jobs to finish.',
    deprecationChain: ['messaging.bullmq.worker.force_close'],
  },
  'messaging.bullmq.worker.jobs_to_extend_locks': {
    canonicalName: 'messaging.bullmq.worker.jobs_to_extend_locks',
    type: 'string[]',
    brief: 'The IDs of the BullMQ jobs whose locks the Worker extends.',
    deprecationChain: ['messaging.bullmq.worker.jobs_to_extend_locks'],
  },
  'messaging.bullmq.worker.name': {
    canonicalName: 'messaging.bullmq.worker.name',
    type: 'string',
    brief: 'The name that the user gives to the BullMQ Worker in its options.',
    deprecationChain: ['messaging.bullmq.worker.name'],
  },
  'messaging.bullmq.worker.rate_limit': {
    canonicalName: 'messaging.bullmq.worker.rate_limit',
    type: 'integer',
    brief: 'The time in milliseconds for which Worker.rateLimit() rate-limits the BullMQ Worker.',
    deprecationChain: ['messaging.bullmq.worker.rate_limit'],
  },
  'messaging.bullmq.worker.stalled_jobs': {
    canonicalName: 'messaging.bullmq.worker.stalled_jobs',
    type: 'string[]',
    brief: 'The IDs of the stalled BullMQ jobs that the Worker moved back to the wait state.',
    deprecationChain: ['messaging.bullmq.worker.stalled_jobs'],
  },
  'messaging.client.id': {
    canonicalName: 'messaging.client.id',
    type: 'string',
    brief: 'A unique identifier for the client that consumes or produces a message.',
    deprecationChain: ['messaging.client.id'],
  },
  'messaging.conversation_id': {
    canonicalName: 'messaging.message.conversation_id',
    type: 'string',
    brief:
      'The conversation ID identifying the conversation to which the message belongs, represented as a string. Sometimes called "Correlation ID".',
    deprecationChain: ['messaging.message.conversation_id', 'messaging.conversation_id'],
  },
  'messaging.destination': {
    canonicalName: 'messaging.destination.name',
    type: 'string',
    brief: 'The message destination name.',
    deprecationChain: ['messaging.destination.name', 'messaging.destination', 'sentry.messaging.destination.name'],
  },
  'messaging.destination.connection': {
    canonicalName: 'messaging.destination.connection',
    type: 'string',
    brief: 'The message destination connection.',
    deprecationChain: ['messaging.destination.connection'],
  },
  'messaging.destination.name': {
    canonicalName: 'messaging.destination.name',
    type: 'string',
    brief: 'The message destination name.',
    deprecationChain: ['messaging.destination.name', 'messaging.destination', 'sentry.messaging.destination.name'],
  },
  'messaging.destination.partition.id': {
    canonicalName: 'messaging.destination.partition.id',
    type: 'string',
    brief:
      'The identifier of the partition messages are sent to or received from, unique within the messaging.destination.name.',
    deprecationChain: ['messaging.destination.partition.id'],
  },
  'messaging.destination_kind': {
    canonicalName: 'messaging.destination_kind',
    type: 'string',
    brief: 'The kind of message destination.',
    deprecated: true,
    deprecationChain: ['messaging.destination_kind'],
  },
  'messaging.kafka.message.key': {
    canonicalName: 'messaging.kafka.message.key',
    type: 'string',
    brief:
      "Message keys in Kafka are used for grouping alike messages to ensure they're processed on the same partition. They differ from messaging.message.id in that they're not unique. If the key is null, the attribute MUST NOT be set.",
    deprecationChain: ['messaging.kafka.message.key'],
  },
  'messaging.kafka.message.tombstone': {
    canonicalName: 'messaging.kafka.message.tombstone',
    type: 'boolean',
    brief: 'A boolean that is true if the message is a tombstone.',
    deprecationChain: ['messaging.kafka.message.tombstone'],
  },
  'messaging.kafka.offset': {
    canonicalName: 'messaging.kafka.offset',
    type: 'integer',
    brief: 'The offset of a record in the corresponding Kafka partition.',
    deprecationChain: ['messaging.kafka.offset'],
  },
  'messaging.message.body.size': {
    canonicalName: 'messaging.message.body.size',
    type: 'byte',
    brief: 'The size of the message body in bytes.',
    deprecationChain: ['messaging.message.body.size'],
  },
  'messaging.message.conversation_id': {
    canonicalName: 'messaging.message.conversation_id',
    type: 'string',
    brief:
      'The conversation ID identifying the conversation to which the message belongs, represented as a string. Sometimes called "Correlation ID".',
    deprecationChain: ['messaging.message.conversation_id', 'messaging.conversation_id'],
  },
  'messaging.message.envelope.size': {
    canonicalName: 'messaging.message.envelope.size',
    type: 'integer',
    brief: 'The size of the message body and metadata in bytes.',
    deprecationChain: ['messaging.message.envelope.size'],
  },
  'messaging.message.id': {
    canonicalName: 'messaging.message.id',
    type: 'string',
    brief: 'A value used by the messaging system as an identifier for the message, represented as a string.',
    deprecationChain: ['messaging.message.id', 'messaging.message_id', 'sentry.messaging.message.id'],
  },
  'messaging.message.receive.latency': {
    canonicalName: 'messaging.message.receive.latency',
    type: 'millisecond',
    brief: 'The latency between when the message was published and received.',
    deprecationChain: ['messaging.message.receive.latency'],
  },
  'messaging.message.retry.count': {
    canonicalName: 'messaging.message.retry.count',
    type: 'integer',
    brief: 'The amount of attempts to send the message.',
    deprecationChain: ['messaging.message.retry.count'],
  },
  'messaging.message.system': {
    canonicalName: 'messaging.system',
    type: 'string',
    brief: 'The messaging system as identified by the client instrumentation.',
    deprecationChain: ['messaging.system', 'messaging.message.system'],
  },
  'messaging.message_id': {
    canonicalName: 'messaging.message.id',
    type: 'string',
    brief: 'A value used by the messaging system as an identifier for the message, represented as a string.',
    deprecationChain: ['messaging.message.id', 'messaging.message_id', 'sentry.messaging.message.id'],
  },
  'messaging.operation': {
    canonicalName: 'messaging.operation.name',
    type: 'string',
    brief: 'The name of the messaging operation being performed.',
    deprecationChain: ['messaging.operation.name', 'messaging.operation'],
  },
  'messaging.operation.name': {
    canonicalName: 'messaging.operation.name',
    type: 'string',
    brief: 'The name of the messaging operation being performed',
    deprecationChain: ['messaging.operation.name', 'messaging.operation'],
  },
  'messaging.operation.type': {
    canonicalName: 'messaging.operation.type',
    type: 'string',
    brief: 'A string identifying the type of the messaging operation',
    deprecationChain: ['messaging.operation.type'],
  },
  'messaging.protocol': {
    canonicalName: 'network.protocol.name',
    type: 'string',
    brief: 'OSI application layer or non-OSI equivalent.',
    deprecationChain: ['network.protocol.name', 'messaging.protocol', 'net.protocol.name'],
  },
  'messaging.protocol_version': {
    canonicalName: 'network.protocol.version',
    type: 'string',
    brief: 'The actual version of the protocol used for network communication.',
    deprecationChain: ['network.protocol.version', 'http.flavor', 'messaging.protocol_version', 'net.protocol.version'],
  },
  'messaging.rabbitmq.destination.routing_key': {
    canonicalName: 'messaging.rabbitmq.destination.routing_key',
    type: 'string',
    brief: 'RabbitMQ message routing key.',
    deprecationChain: ['messaging.rabbitmq.destination.routing_key', 'messaging.rabbitmq.routing_key'],
  },
  'messaging.rabbitmq.routing_key': {
    canonicalName: 'messaging.rabbitmq.destination.routing_key',
    type: 'string',
    brief: 'RabbitMQ message routing key.',
    deprecationChain: ['messaging.rabbitmq.destination.routing_key', 'messaging.rabbitmq.routing_key'],
  },
  'messaging.system': {
    canonicalName: 'messaging.system',
    type: 'string',
    brief: 'The messaging system as identified by the client instrumentation.',
    deprecationChain: ['messaging.system', 'messaging.message.system'],
  },
  'messaging.url': {
    canonicalName: 'url.full',
    type: 'string',
    brief: 'The connection string of the messaging broker.',
    deprecationChain: [
      'url.full',
      'aws.request.url',
      'http.url',
      'integrity.document_url',
      'messaging.url',
      'sentry.request.url',
      'url',
    ],
  },
  method: {
    canonicalName: 'http.request.method',
    type: 'string',
    brief: 'The HTTP method used.',
    deprecationChain: ['http.request.method', 'http.method', 'http.request_method', 'method', 'sentry.request.method'],
  },
  'middleware.name': {
    canonicalName: 'middleware.name',
    type: 'string',
    brief: 'The name of the middleware.',
    deprecationChain: [
      'middleware.name',
      'django.middleware_name',
      'litestar.middleware_name',
      'starlette.middleware_name',
      'starlite.middleware_name',
    ],
  },
  'mobile.frames_delay': {
    canonicalName: 'app.vitals.frames.delay.value',
    type: 'second',
    brief:
      'The sum of all delayed frame durations in seconds during the lifetime of the span. For more information see [frames delay](https://develop.sentry.dev/sdk/performance/frames-delay/).',
    deprecationChain: ['app.vitals.frames.delay.value', 'frames.delay', 'mobile.frames_delay'],
  },
  'mobile.frozen_frames': {
    canonicalName: 'app.vitals.frames.frozen.count',
    type: 'integer',
    brief: 'The number of frozen frames rendered during the lifetime of the span.',
    deprecationChain: [
      'app.vitals.frames.frozen.count',
      'frames.frozen',
      'mobile.frozen_frames',
      'sentry.frames.frozen',
    ],
  },
  'mobile.slow_frames': {
    canonicalName: 'app.vitals.frames.slow.count',
    type: 'integer',
    brief: 'The number of slow frames rendered during the lifetime of the span.',
    deprecationChain: ['app.vitals.frames.slow.count', 'frames.slow', 'mobile.slow_frames', 'sentry.frames.slow'],
  },
  'mobile.total_frames': {
    canonicalName: 'app.vitals.frames.total.count',
    type: 'integer',
    brief: 'The number of total frames rendered during the lifetime of the span.',
    deprecationChain: ['app.vitals.frames.total.count', 'frames.total', 'mobile.total_frames', 'sentry.frames.total'],
  },
  'navigation.origin': {
    canonicalName: 'router.navigation.origin',
    type: 'string',
    brief:
      'The origin of the navigation (usually client side router navigations). Should preferably be a parameterized template (like url.template) or a URL path otherwise.',
    deprecationChain: ['router.navigation.origin', 'navigation.origin', 'sentry.sveltekit.navigation.from'],
  },
  'navigation.route.id': {
    canonicalName: 'router.navigation.route.id',
    type: 'string',
    brief:
      'The identifier of the matched client-side route, as assigned by the routing framework (e.g., vue-router name, react-router id).',
    deprecationChain: ['router.navigation.route.id', 'navigation.route.id'],
  },
  'navigation.type': {
    canonicalName: 'router.navigation.type',
    type: 'string',
    brief: 'The type of navigation done by a client-side router.',
    deprecationChain: ['router.navigation.type', 'navigation.type', 'sentry.sveltekit.navigation.type'],
  },
  'nel.elapsed_time': {
    canonicalName: 'http.request.duration',
    type: 'integer',
    brief:
      'The elapsed number of milliseconds between the start of the resource fetch and when it was completed or aborted by the user agent.',
    deprecationChain: ['http.request.duration', 'nel.elapsed_time'],
  },
  'nel.phase': {
    canonicalName: 'browser.report.nel.phase',
    type: 'string',
    brief: 'If request failed, the phase of its network error. If request succeeded, "application".',
    deprecationChain: ['browser.report.nel.phase', 'nel.phase'],
  },
  'nel.referrer': {
    canonicalName: 'nel.referrer',
    type: 'string',
    brief: "request's referrer, as determined by the referrer policy associated with its client.",
    deprecated: true,
    deprecationChain: ['nel.referrer'],
  },
  'nel.sampling_fraction': {
    canonicalName: 'browser.report.nel.sampling_fraction',
    type: 'double',
    brief: 'The sampling fraction used to determine if the request should be sampled.',
    deprecationChain: ['browser.report.nel.sampling_fraction', 'nel.sampling_fraction', 'nel.sampling_function'],
  },
  'nel.sampling_function': {
    canonicalName: 'browser.report.nel.sampling_fraction',
    type: 'double',
    brief: 'The sampling function used to determine if the request should be sampled.',
    deprecationChain: ['browser.report.nel.sampling_fraction', 'nel.sampling_fraction', 'nel.sampling_function'],
  },
  'nel.type': {
    canonicalName: 'browser.report.subtype',
    type: 'string',
    brief: 'If request failed, the type of its network error. If request succeeded, "ok".',
    deprecationChain: ['browser.report.subtype', 'nel.type'],
  },
  'net.host.ip': {
    canonicalName: 'network.local.address',
    type: 'string',
    brief: 'Local address of the network connection - IP address or Unix domain socket name.',
    deprecationChain: ['network.local.address', 'net.host.ip', 'net.sock.host.addr'],
  },
  'net.host.name': {
    canonicalName: 'server.address',
    type: 'string',
    brief:
      'Server domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.',
    deprecationChain: [
      'server.address',
      'address',
      'http.server_name',
      'net.host.name',
      'server_name',
      'http.host',
      'net.peer.name',
    ],
  },
  'net.host.port': {
    canonicalName: 'server.port',
    type: 'integer',
    brief: 'Server port number.',
    deprecationChain: ['server.port', 'net.host.port', 'port', 'net.peer.port'],
  },
  'net.peer.ip': {
    canonicalName: 'network.peer.address',
    type: 'string',
    brief: 'Peer address of the network connection - IP address or Unix domain socket name.',
    deprecationChain: ['network.peer.address', 'net.peer.ip', 'net.sock.peer.addr', 'server.socket.address'],
  },
  'net.peer.name': {
    canonicalName: 'server.address',
    type: 'string',
    brief:
      'Server domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.',
    deprecationChain: [
      'server.address',
      'address',
      'http.server_name',
      'net.host.name',
      'server_name',
      'http.host',
      'net.peer.name',
    ],
  },
  'net.peer.port': {
    canonicalName: 'server.port',
    type: 'integer',
    brief: 'Peer port number.',
    deprecationChain: ['server.port', 'net.host.port', 'port', 'net.peer.port'],
  },
  'net.protocol.name': {
    canonicalName: 'network.protocol.name',
    type: 'string',
    brief: 'OSI application layer or non-OSI equivalent.',
    deprecationChain: ['network.protocol.name', 'messaging.protocol', 'net.protocol.name'],
  },
  'net.protocol.version': {
    canonicalName: 'network.protocol.version',
    type: 'string',
    brief: 'The actual version of the protocol used for network communication.',
    deprecationChain: ['network.protocol.version', 'http.flavor', 'messaging.protocol_version', 'net.protocol.version'],
  },
  'net.sock.family': {
    canonicalName: 'network.transport',
    type: 'string',
    brief: 'OSI transport and network layer',
    deprecationChain: ['network.transport', 'net.sock.family', 'net.transport'],
  },
  'net.sock.host.addr': {
    canonicalName: 'network.local.address',
    type: 'string',
    brief: 'Local address of the network connection mapping to Unix domain socket name.',
    deprecationChain: ['network.local.address', 'net.host.ip', 'net.sock.host.addr'],
  },
  'net.sock.host.port': {
    canonicalName: 'network.local.port',
    type: 'integer',
    brief: 'Local port number of the network connection.',
    deprecationChain: ['network.local.port', 'net.sock.host.port'],
  },
  'net.sock.peer.addr': {
    canonicalName: 'network.peer.address',
    type: 'string',
    brief: 'Peer address of the network connection - IP address',
    deprecationChain: ['network.peer.address', 'net.peer.ip', 'net.sock.peer.addr', 'server.socket.address'],
  },
  'net.sock.peer.name': {
    canonicalName: 'net.sock.peer.name',
    type: 'string',
    brief: 'Peer address of the network connection - Unix domain socket name',
    deprecated: true,
    deprecationChain: ['net.sock.peer.name'],
  },
  'net.sock.peer.port': {
    canonicalName: 'network.peer.port',
    type: 'integer',
    brief: 'Peer port number of the network connection.',
    deprecationChain: ['network.peer.port', 'net.sock.peer.port'],
  },
  'net.transport': {
    canonicalName: 'network.transport',
    type: 'string',
    brief: 'OSI transport layer or inter-process communication method.',
    deprecationChain: ['network.transport', 'net.sock.family', 'net.transport'],
  },
  'network.connection.effective_type': {
    canonicalName: 'network.connection.effective_type',
    type: 'string',
    brief: 'Specifies the effective type of the current connection (e.g. slow-2g, 2g, 3g, 4g).',
    deprecationChain: ['network.connection.effective_type', 'effectiveConnectionType'],
  },
  'network.connection.rtt': {
    canonicalName: 'network.connection.rtt',
    type: 'integer',
    brief: 'Specifies the estimated effective round-trip time of the current connection, in milliseconds.',
    deprecationChain: ['network.connection.rtt', 'connection.rtt'],
  },
  'network.connection.type': {
    canonicalName: 'network.connection.type',
    type: 'string',
    brief: 'Specifies the type of the current connection (e.g. wifi, ethernet, cellular , etc).',
    deprecationChain: ['network.connection.type', 'connectionType', 'device.connection_type'],
  },
  'network.local.address': {
    canonicalName: 'network.local.address',
    type: 'string',
    brief: 'Local address of the network connection - IP address or Unix domain socket name.',
    deprecationChain: ['network.local.address', 'net.host.ip', 'net.sock.host.addr'],
  },
  'network.local.port': {
    canonicalName: 'network.local.port',
    type: 'integer',
    brief: 'Local port number of the network connection.',
    deprecationChain: ['network.local.port', 'net.sock.host.port'],
  },
  'network.peer.address': {
    canonicalName: 'network.peer.address',
    type: 'string',
    brief: 'Peer address of the network connection - IP address or Unix domain socket name.',
    deprecationChain: ['network.peer.address', 'net.peer.ip', 'net.sock.peer.addr', 'server.socket.address'],
  },
  'network.peer.port': {
    canonicalName: 'network.peer.port',
    type: 'integer',
    brief: 'Peer port number of the network connection.',
    deprecationChain: ['network.peer.port', 'net.sock.peer.port'],
  },
  'network.protocol.name': {
    canonicalName: 'network.protocol.name',
    type: 'string',
    brief: 'OSI application layer or non-OSI equivalent.',
    deprecationChain: ['network.protocol.name', 'messaging.protocol', 'net.protocol.name'],
  },
  'network.protocol.version': {
    canonicalName: 'network.protocol.version',
    type: 'string',
    brief: 'The actual version of the protocol used for network communication.',
    deprecationChain: ['network.protocol.version', 'http.flavor', 'messaging.protocol_version', 'net.protocol.version'],
  },
  'network.transport': {
    canonicalName: 'network.transport',
    type: 'string',
    brief: 'OSI transport layer or inter-process communication method.',
    deprecationChain: ['network.transport', 'net.sock.family', 'net.transport'],
  },
  'network.type': {
    canonicalName: 'network.type',
    type: 'string',
    brief: 'OSI network layer or non-OSI equivalent.',
    deprecationChain: ['network.type'],
  },
  origin: {
    canonicalName: 'sentry.origin',
    type: 'string',
    brief: 'The origin of the instrumentation (e.g. span, log, etc.)',
    deprecationChain: ['origin', 'sentry.origin'],
  },
  'os.build': {
    canonicalName: 'os.build_id',
    type: 'string',
    brief: 'The build ID of the operating system.',
    deprecationChain: ['os.build_id', 'os.build'],
  },
  'os.build_id': {
    canonicalName: 'os.build_id',
    type: 'string',
    brief: 'The build ID of the operating system.',
    deprecationChain: ['os.build_id', 'os.build'],
  },
  'os.description': {
    canonicalName: 'os.description',
    type: 'string',
    brief:
      'Human readable (not intended to be parsed) OS version information, like e.g. reported by ver or lsb_release -a commands.',
    deprecationChain: ['os.description'],
  },
  'os.kernel_version': {
    canonicalName: 'os.kernel_version',
    type: 'string',
    brief: 'An independent kernel version string. Typically the entire output of the `uname` syscall.',
    deprecationChain: ['os.kernel_version'],
  },
  'os.name': {
    canonicalName: 'os.name',
    type: 'string',
    brief: 'Human readable operating system name.',
    deprecationChain: ['os.name', 'sentry.os.name'],
  },
  'os.raw_description': {
    canonicalName: 'os.raw_description',
    type: 'string',
    brief:
      'An unprocessed description string obtained by the operating system. For some well-known runtimes, Sentry will attempt to parse `name` and `version` from this string, if they are not explicitly given.',
    deprecationChain: ['os.raw_description'],
  },
  'os.rooted': {
    canonicalName: 'os.rooted',
    type: 'boolean',
    brief: 'Whether the operating system has been jailbroken or rooted.',
    deprecationChain: ['os.rooted', 'sentry.os.rooted'],
  },
  'os.theme': {
    canonicalName: 'os.theme',
    type: 'string',
    brief: 'Whether the OS runs in dark mode or light mode.',
    deprecationChain: ['os.theme'],
  },
  'os.type': {
    canonicalName: 'os.type',
    type: 'string',
    brief: 'The operating system type.',
    deprecationChain: ['os.type'],
  },
  'os.version': {
    canonicalName: 'os.version',
    type: 'string',
    brief: 'The version of the operating system.',
    deprecationChain: ['os.version'],
  },
  'otel.kind': {
    canonicalName: 'sentry.kind',
    type: 'string',
    brief:
      'The span kind (https://opentelemetry.io/docs/concepts/signals/traces/#span-kind). Deprecated, use `sentry.kind` instead.',
    deprecationChain: ['span.kind', 'sentry.kind', 'otel.kind'],
  },
  'otel.scope.name': {
    canonicalName: 'otel.scope.name',
    type: 'string',
    brief: 'The name of the instrumentation scope - (InstrumentationScope.Name in OTLP).',
    deprecationChain: ['otel.scope.name'],
  },
  'otel.scope.version': {
    canonicalName: 'otel.scope.version',
    type: 'string',
    brief: 'The version of the instrumentation scope - (InstrumentationScope.Version in OTLP).',
    deprecationChain: ['otel.scope.version'],
  },
  'otel.status_code': {
    canonicalName: 'otel.status_code',
    type: 'string',
    brief: 'Name of the code, either “OK” or “ERROR”. MUST NOT be set if the status code is UNSET.',
    deprecationChain: ['otel.status_code'],
  },
  'otel.status_description': {
    canonicalName: 'otel.status_description',
    type: 'string',
    brief: 'Description of the Status if it has a value, otherwise not set.',
    deprecationChain: ['otel.status_description'],
  },
  'page.server_rendering.age': {
    canonicalName: 'page.server_rendering.age',
    type: 'second',
    brief:
      'Set on a pageload span. The time in seconds from the start of the server render of the reused part of the page to the start of the span.',
    deprecationChain: ['page.server_rendering.age'],
  },
  'page.server_rendering.type': {
    canonicalName: 'page.server_rendering.type',
    type: 'string',
    brief:
      'Set on a pageload span. Describes how the server rendered the content of the page: to reuse it for other requests, only for this request, or a mix of both.',
    deprecationChain: ['page.server_rendering.type'],
  },
  'params.<key>': {
    canonicalName: 'params.<key>',
    type: 'string',
    brief:
      'Decoded parameters extracted from a URL path. Usually added by client-side routing frameworks like vue-router.',
    deprecationChain: ['params.<key>', 'url.path.parameter.<key>', 'url.path.params.<key>'],
  },
  'performance.activationStart': {
    canonicalName: 'browser.performance.navigation.activation_start',
    type: 'double',
    brief: 'The time between initiating a navigation to a page and the browser activating the page',
    deprecationChain: ['browser.performance.navigation.activation_start', 'performance.activationStart'],
  },
  'performance.timeOrigin': {
    canonicalName: 'browser.performance.time_origin',
    type: 'double',
    brief: "The browser's performance.timeOrigin timestamp representing the time when the pageload was initiated",
    deprecationChain: ['browser.performance.time_origin', 'performance.timeOrigin'],
  },
  platform: {
    canonicalName: 'sentry.platform',
    type: 'string',
    brief: 'The sdk platform that generated the event.',
    deprecationChain: ['platform', 'sentry.platform'],
  },
  port: {
    canonicalName: 'server.port',
    type: 'integer',
    brief: 'The destination port for a TCP connection.',
    deprecationChain: ['server.port', 'net.host.port', 'port', 'net.peer.port'],
  },
  previous_route: {
    canonicalName: 'previous_route',
    type: 'string',
    brief: 'Also used by mobile SDKs to indicate the previous route in the application.',
    deprecationChain: ['previous_route'],
  },
  'process.command_args': {
    canonicalName: 'process.command_args',
    type: 'string[]',
    brief: 'All the command arguments (including the command/executable itself) as received by the process.',
    deprecationChain: ['process.command_args'],
  },
  'process.executable.name': {
    canonicalName: 'process.executable.name',
    type: 'string',
    brief: 'The name of the executable that started the process.',
    deprecationChain: ['process.executable.name'],
  },
  'process.pid': {
    canonicalName: 'process.pid',
    type: 'integer',
    brief: 'The process ID of the running process.',
    deprecationChain: ['process.pid', 'subprocess.pid'],
  },
  'process.runtime.description': {
    canonicalName: 'process.runtime.description',
    type: 'string',
    brief:
      'An additional description about the runtime of the process, for example a specific vendor customization of the runtime environment. Equivalent to `raw_description` in the Sentry runtime context.',
    deprecationChain: ['process.runtime.description', 'runtime.raw_description'],
  },
  'process.runtime.elixir.memory.type': {
    canonicalName: 'process.runtime.elixir.memory.type',
    type: 'string',
    brief:
      'The kind of BEAM memory a measurement covers: processes, atom, binary, code, ets, or other for the rest of the VM total.',
    deprecationChain: ['process.runtime.elixir.memory.type'],
  },
  'process.runtime.elixir.run_queue.type': {
    canonicalName: 'process.runtime.elixir.run_queue.type',
    type: 'string',
    brief:
      'The kind of BEAM run queue a measurement covers: cpu for the normal and dirty CPU scheduler run queues, io for the dirty IO run queue.',
    deprecationChain: ['process.runtime.elixir.run_queue.type'],
  },
  'process.runtime.engine.name': {
    canonicalName: 'process.runtime.engine.name',
    type: 'string',
    brief: 'The name of the runtime engine.',
    deprecationChain: ['process.runtime.engine.name'],
  },
  'process.runtime.engine.version': {
    canonicalName: 'process.runtime.engine.version',
    type: 'string',
    brief: 'The version of the runtime engine.',
    deprecationChain: ['process.runtime.engine.version'],
  },
  'process.runtime.name': {
    canonicalName: 'process.runtime.name',
    type: 'string',
    brief: 'The name of the runtime. Equivalent to `name` in the Sentry runtime context.',
    deprecationChain: ['process.runtime.name', 'runtime.name', 'sentry.runtime.name'],
  },
  'process.runtime.version': {
    canonicalName: 'process.runtime.version',
    type: 'string',
    brief:
      'The version of the runtime of this process, as returned by the runtime without modification. Equivalent to `version` in the Sentry runtime context.',
    deprecationChain: ['process.runtime.version', 'runtime.version'],
  },
  'profile.id': {
    canonicalName: 'sentry.profile_id',
    type: 'string',
    brief:
      'The ID of the Sentry profile the span is associated with. This is only meaningful for transaction-based profiling.',
    deprecationChain: ['profile.id', 'sentry.profile_id', 'profile_id'],
  },
  profile_id: {
    canonicalName: 'sentry.profile_id',
    type: 'string',
    brief:
      'The ID of the Sentry profile the span is associated with. This is only meaningful for transaction-based profiling.',
    deprecationChain: ['profile.id', 'sentry.profile_id', 'profile_id'],
  },
  'profiler.id': {
    canonicalName: 'sentry.profiler_id',
    type: 'string',
    brief: 'The id of the currently running profiler (continuous profiling)',
    deprecationChain: ['profiler.id', 'sentry.profiler_id'],
  },
  query: {
    canonicalName: 'db.query.text',
    type: 'string',
    brief: 'The database query being executed.',
    deprecationChain: ['db.query.text', 'db.statement', 'query'],
  },
  'query.<key>': {
    canonicalName: 'url.query',
    type: 'string',
    brief: 'An item in a query string. Usually added by client-side routing frameworks like vue-router.',
    deprecationChain: ['url.query', 'query.<key>'],
  },
  'react.version': {
    canonicalName: 'react.version',
    type: 'string',
    brief: 'The version of the React framework',
    deprecationChain: ['react.version'],
  },
  'react_native.architecture': {
    canonicalName: 'react_native.architecture',
    type: 'string',
    brief:
      'The React Native architecture the app is running on. `new` for the New Architecture, where native modules are resolved as TurboModules through `TurboModuleRegistry`, `legacy` for the Old Architecture bridge.',
    deprecationChain: ['react_native.architecture', 'turbo_module.arch'],
  },
  'react_native.module.call.count': {
    canonicalName: 'react_native.module.call.count',
    type: 'integer',
    brief: 'The number of native module calls observed during the lifetime of the span.',
    deprecationChain: [
      'react_native.module.call.count',
      'turbo_module.total_call_count',
      'turbo_modules.total_call_count',
    ],
  },
  'react_native.module.call.distinct_count': {
    canonicalName: 'react_native.module.call.distinct_count',
    type: 'integer',
    brief:
      'The number of distinct native module and method pairs called during the lifetime of the span. Useful as a cardinality signal when the per-method breakdown has been truncated.',
    deprecationChain: [
      'react_native.module.call.distinct_count',
      'turbo_module.unique_methods',
      'turbo_modules.unique_methods',
    ],
  },
  'react_native.module.duration.max': {
    canonicalName: 'react_native.module.duration.max',
    type: 'millisecond',
    brief:
      'The duration of the slowest single native module call observed during the lifetime of the span, in milliseconds.',
    deprecationChain: ['react_native.module.duration.max'],
  },
  'react_native.module.duration.total': {
    canonicalName: 'react_native.module.duration.total',
    type: 'millisecond',
    brief:
      'The combined wall-clock duration of all native module calls observed during the lifetime of the span, in milliseconds. Calls overlap, so this can exceed the span duration.',
    deprecationChain: [
      'react_native.module.duration.total',
      'turbo_module.total_duration_ms',
      'turbo_modules.total_duration_ms',
    ],
  },
  'react_native.module.error.count': {
    canonicalName: 'react_native.module.error.count',
    type: 'integer',
    brief:
      'The number of native module calls that failed during the lifetime of the span. A call counts as failed when it threw, rejected, or — on the Old Architecture bridge only — invoked its failure callback.',
    deprecationChain: [
      'react_native.module.error.count',
      'turbo_module.total_error_count',
      'turbo_modules.total_error_count',
    ],
  },
  'react_native.module.kind': {
    canonicalName: 'react_native.module.kind',
    type: 'string',
    brief:
      'Whether the native module call completed synchronously or reported completion later through a Promise or a callback. One of `sync` or `async`.',
    deprecationChain: ['react_native.module.kind'],
  },
  'react_native.module.method': {
    canonicalName: 'react_native.module.method',
    type: 'string',
    brief: 'The name of the native module method that was called.',
    deprecationChain: ['react_native.module.method', 'turbo_module.method'],
  },
  'react_native.module.name': {
    canonicalName: 'react_native.module.name',
    type: 'string',
    brief:
      'The name of the native module the call was dispatched to. On the New Architecture this is the TurboModule name, on the Old Architecture the `NativeModules` key.',
    deprecationChain: ['react_native.module.name', 'turbo_module.name'],
  },
  'react_native.module.top.duration': {
    canonicalName: 'react_native.module.top.duration',
    type: 'millisecond',
    brief: 'The total duration attributed to `react_native.module.top.name`, in milliseconds.',
    deprecationChain: ['react_native.module.top.duration', 'turbo_module.top_module_duration_ms'],
  },
  'react_native.module.top.name': {
    canonicalName: 'react_native.module.top.name',
    type: 'string',
    brief:
      'The native module and method that accounted for the most total duration during the lifetime of the span, formatted as `<module>.<method>`.',
    deprecationChain: ['react_native.module.top.name', 'turbo_module.top_module'],
  },
  'redis.command': {
    canonicalName: 'db.operation.name',
    type: 'string',
    brief: 'The name of the Redis operation being executed.',
    deprecationChain: ['db.operation.name', 'cloudflare.d1.query_type', 'db.operation', 'redis.command'],
  },
  'redis.key': {
    canonicalName: 'db.redis.key',
    type: 'string',
    brief: 'The key the Redis command is operating on.',
    deprecationChain: ['db.redis.key', 'redis.key'],
  },
  release: {
    canonicalName: 'sentry.release',
    type: 'string',
    brief: 'The sentry release.',
    deprecationChain: ['release', 'sentry.release', 'service.version'],
  },
  'remix.action_form_data.<key>': {
    canonicalName: 'remix.action_form_data.<key>',
    type: 'string',
    brief: 'Remix form data, <key> being the form data key, the value being the form data value.',
    deprecationChain: ['remix.action_form_data.<key>'],
  },
  'replay.id': {
    canonicalName: 'sentry.replay_id',
    type: 'string',
    brief: 'The id of the sentry replay.',
    deprecationChain: ['replay.id', 'sentry.replay_id', 'replay_id', 'replayId'],
  },
  replayId: {
    canonicalName: 'sentry.replay_id',
    type: 'string',
    brief: 'The id of the sentry replay.',
    deprecationChain: ['replay.id', 'sentry.replay_id', 'replay_id', 'replayId'],
  },
  replay_id: {
    canonicalName: 'sentry.replay_id',
    type: 'string',
    brief: 'The id of the sentry replay.',
    deprecationChain: ['replay.id', 'sentry.replay_id', 'replay_id', 'replayId'],
  },
  'resource.deployment.environment': {
    canonicalName: 'sentry.environment',
    type: 'string',
    brief: 'The software deployment environment name.',
    deprecationChain: [
      'environment',
      'sentry.environment',
      'resource.deployment.environment',
      'resource.deployment.environment.name',
    ],
  },
  'resource.deployment.environment.name': {
    canonicalName: 'sentry.environment',
    type: 'string',
    brief: 'The software deployment environment name.',
    deprecationChain: [
      'environment',
      'sentry.environment',
      'resource.deployment.environment',
      'resource.deployment.environment.name',
    ],
  },
  'resource.render_blocking_status': {
    canonicalName: 'resource.render_blocking_status',
    type: 'string',
    brief: 'The render blocking status of the resource.',
    deprecationChain: ['resource.render_blocking_status'],
  },
  route: {
    canonicalName: 'http.route',
    type: 'string',
    brief:
      'The matched route, that is, the path template in the format used by the respective server framework. Also used by mobile SDKs to indicate the current route in the application.',
    deprecationChain: ['http.route', 'route'],
  },
  'router.navigation.origin': {
    canonicalName: 'router.navigation.origin',
    type: 'string',
    brief:
      'The origin of the navigation (usually client side router navigations). Should preferably be a parameterized template (like url.template) or a URL path otherwise.',
    deprecationChain: ['router.navigation.origin', 'navigation.origin', 'sentry.sveltekit.navigation.from'],
  },
  'router.navigation.route.id': {
    canonicalName: 'router.navigation.route.id',
    type: 'string',
    brief:
      'The identifier of the matched client-side route, as assigned by the routing framework (e.g., vue-router name, react-router id).',
    deprecationChain: ['router.navigation.route.id', 'navigation.route.id'],
  },
  'router.navigation.type': {
    canonicalName: 'router.navigation.type',
    type: 'string',
    brief: 'The type of navigation done by a client-side router.',
    deprecationChain: ['router.navigation.type', 'navigation.type', 'sentry.sveltekit.navigation.type'],
  },
  'rpc.grpc.status_code': {
    canonicalName: 'rpc.response.status_code',
    type: 'integer',
    brief: 'The numeric status code of the gRPC request.',
    deprecationChain: ['rpc.response.status_code', 'code', 'rpc.grpc.status_code'],
  },
  'rpc.method': {
    canonicalName: 'rpc.method',
    type: 'string',
    brief: 'The fully-qualified logical name of the method from the RPC interface perspective.',
    deprecationChain: ['rpc.method', 'aws.operation_name'],
  },
  'rpc.response.status_code': {
    canonicalName: 'rpc.response.status_code',
    type: 'string',
    brief: 'Status code of the RPC returned by the RPC server or generated by the client.',
    deprecationChain: ['rpc.response.status_code', 'code', 'rpc.grpc.status_code'],
  },
  'rpc.service': {
    canonicalName: 'rpc.service',
    type: 'string',
    brief: 'The full (logical) name of the service being called, including its package name, if applicable.',
    deprecationChain: ['rpc.service'],
  },
  'rpc.system': {
    canonicalName: 'rpc.system.name',
    type: 'string',
    brief: 'A string identifying the remoting system.',
    deprecationChain: ['rpc.system.name', 'rpc.system'],
  },
  'rpc.system.name': {
    canonicalName: 'rpc.system.name',
    type: 'string',
    brief: 'A string identifying the remoting system.',
    deprecationChain: ['rpc.system.name', 'rpc.system'],
  },
  'runtime.build': {
    canonicalName: 'runtime.build',
    type: 'string',
    brief: 'The application build string, when it is separate from the version.',
    deprecated: true,
    deprecationChain: ['runtime.build'],
  },
  'runtime.name': {
    canonicalName: 'process.runtime.name',
    type: 'string',
    brief: 'The name of the runtime. For example node, CPython, or rustc.',
    deprecationChain: ['process.runtime.name', 'runtime.name', 'sentry.runtime.name'],
  },
  'runtime.raw_description': {
    canonicalName: 'process.runtime.description',
    type: 'string',
    brief:
      'Unprocessed description string as obtained from the runtime. Used to extract name and version for well-known runtimes.',
    deprecationChain: ['process.runtime.description', 'runtime.raw_description'],
  },
  'runtime.version': {
    canonicalName: 'process.runtime.version',
    type: 'string',
    brief: 'The version of the runtime.',
    deprecationChain: ['process.runtime.version', 'runtime.version'],
  },
  'score.<key>': {
    canonicalName: 'score.<key>',
    type: 'double',
    brief:
      'The weighted performance score for a web vital. This is defined as `score.weight.<key>` * `score.ratio.<key>`.',
    deprecationChain: ['score.<key>'],
  },
  'score.ratio.<key>': {
    canonicalName: 'score.ratio.<key>',
    type: 'double',
    brief: 'The score for a web vital, normalized to a number between 0 and 1.',
    deprecationChain: ['score.ratio.<key>'],
  },
  'score.total': {
    canonicalName: 'score.total',
    type: 'double',
    brief:
      'The total performance score of a span. This is the sum of individual weighted web vital scores (see `score.<key>`).',
    deprecationChain: ['score.total'],
  },
  'score.weight.<key>': {
    canonicalName: 'score.weight.<key>',
    type: 'double',
    brief: "The relative weight of a web vital in a span's performance score.",
    deprecationChain: ['score.weight.<key>'],
  },
  'sdk.name': {
    canonicalName: 'sentry.sdk.name',
    type: 'string',
    brief: 'The sentry sdk name.',
    deprecationChain: ['sdk.name', 'sentry.sdk.name'],
  },
  'sdk.version': {
    canonicalName: 'sentry.sdk.version',
    type: 'string',
    brief: 'The sentry sdk version.',
    deprecationChain: ['sdk.version', 'sentry.sdk.version'],
  },
  'sentry.browser.version': {
    canonicalName: 'browser.version',
    type: 'string',
    brief: 'The version of the browser.',
    deprecationChain: ['browser.version', 'sentry.browser.version'],
  },
  'sentry.cancellation_reason': {
    canonicalName: 'sentry.cancellation_reason',
    type: 'string',
    brief: 'The reason why a span ended early.',
    deprecationChain: ['sentry.cancellation_reason'],
  },
  'sentry.description': {
    canonicalName: 'sentry.description',
    type: 'string',
    brief: 'The human-readable description of a span.',
    deprecationChain: ['sentry.description'],
  },
  'sentry.device.battery_level': {
    canonicalName: 'device.battery_level',
    type: 'double',
    brief: 'The battery level of the device as a percentage (0-100).',
    deprecationChain: ['device.battery_level', 'sentry.device.battery_level'],
  },
  'sentry.device.brand': {
    canonicalName: 'device.brand',
    type: 'string',
    brief: 'The brand of the device.',
    deprecationChain: ['device.brand', 'sentry.device.brand'],
  },
  'sentry.device.charging': {
    canonicalName: 'device.charging',
    type: 'boolean',
    brief: 'Whether the device was charging or not.',
    deprecationChain: ['device.charging', 'sentry.device.charging'],
  },
  'sentry.device.class': {
    canonicalName: 'device.class',
    type: 'string',
    brief:
      'The classification of the device. For example, `low`, `medium`, or `high`. Typically inferred by Relay - SDKs generally do not need to set this directly.',
    deprecationChain: ['device.class', 'sentry.device.class'],
  },
  'sentry.device.family': {
    canonicalName: 'device.family',
    type: 'string',
    brief: 'The family of the device.',
    deprecationChain: ['device.family', 'sentry.device.family'],
  },
  'sentry.device.locale': {
    canonicalName: 'device.locale',
    type: 'string',
    brief: 'The locale of the device.',
    deprecationChain: ['device.locale', 'sentry.device.locale'],
  },
  'sentry.device.model': {
    canonicalName: 'device.model',
    type: 'string',
    brief: 'The model of the device.',
    deprecationChain: ['device.model', 'sentry.device.model'],
  },
  'sentry.device.model_id': {
    canonicalName: 'device.model_id',
    type: 'string',
    brief: 'An internal hardware revision to identify the device exactly.',
    deprecationChain: ['device.model_id', 'sentry.device.model_id'],
  },
  'sentry.device.name': {
    canonicalName: 'device.name',
    type: 'string',
    brief: 'The user-assigned name of the mobile device.',
    deprecationChain: ['device.name', 'sentry.device.name'],
  },
  'sentry.device.online': {
    canonicalName: 'device.online',
    type: 'boolean',
    brief: 'Whether the device was online or not.',
    deprecationChain: ['device.online', 'sentry.device.online'],
  },
  'sentry.device.orientation': {
    canonicalName: 'device.orientation',
    type: 'string',
    brief: 'The orientation of the device, either "portrait" or "landscape".',
    deprecationChain: ['device.orientation', 'sentry.device.orientation'],
  },
  'sentry.device.screen_density': {
    canonicalName: 'device.screen_density',
    type: 'double',
    brief: 'The screen density of the device.',
    deprecationChain: ['device.screen_density', 'sentry.device.screen_density'],
  },
  'sentry.device.screen_dpi': {
    canonicalName: 'device.screen_dpi',
    type: 'integer',
    brief: 'The screen density in dots-per-inch (DPI) of the device.',
    deprecationChain: ['device.screen_dpi', 'sentry.device.screen_dpi'],
  },
  'sentry.device.screen_height_pixels': {
    canonicalName: 'device.screen_height_pixels',
    type: 'integer',
    brief: 'The height of the device screen in pixels.',
    deprecationChain: ['device.screen_height_pixels', 'sentry.device.screen_height_pixels'],
  },
  'sentry.device.screen_width_pixels': {
    canonicalName: 'device.screen_width_pixels',
    type: 'integer',
    brief: 'The width of the device screen in pixels.',
    deprecationChain: ['device.screen_width_pixels', 'sentry.device.screen_width_pixels'],
  },
  'sentry.device.simulator': {
    canonicalName: 'device.simulator',
    type: 'boolean',
    brief: 'Whether the device is a simulator or an actual device.',
    deprecationChain: ['device.simulator', 'sentry.device.simulator'],
  },
  'sentry.dist': {
    canonicalName: 'sentry.dist',
    type: 'string',
    brief: 'The sentry dist.',
    deprecationChain: ['sentry.dist', 'dist'],
  },
  'sentry.dsc.environment': {
    canonicalName: 'sentry.dsc.environment',
    type: 'string',
    brief: 'The environment from the dynamic sampling context.',
    internal: true,
    deprecationChain: ['sentry.dsc.environment'],
  },
  'sentry.dsc.project_id': {
    canonicalName: 'sentry.dsc.project_id',
    type: 'string',
    brief:
      'The ID of the project where the trace originated (i.e. the project of the SDK that started the trace). Propagated through the dynamic sampling context and set by Relay during ingestion.',
    internal: true,
    deprecationChain: ['sentry.dsc.project_id'],
  },
  'sentry.dsc.public_key': {
    canonicalName: 'sentry.dsc.public_key',
    type: 'string',
    brief: 'The public key from the dynamic sampling context.',
    internal: true,
    deprecationChain: ['sentry.dsc.public_key'],
  },
  'sentry.dsc.release': {
    canonicalName: 'sentry.dsc.release',
    type: 'string',
    brief: 'The release identifier from the dynamic sampling context.',
    internal: true,
    deprecationChain: ['sentry.dsc.release'],
  },
  'sentry.dsc.sample_rate': {
    canonicalName: 'sentry.dsc.sample_rate',
    type: 'string',
    brief: 'The sample rate from the dynamic sampling context.',
    internal: true,
    deprecationChain: ['sentry.dsc.sample_rate'],
  },
  'sentry.dsc.sampled': {
    canonicalName: 'sentry.dsc.sampled',
    type: 'boolean',
    brief: 'Whether the event was sampled according to the dynamic sampling context.',
    internal: true,
    deprecationChain: ['sentry.dsc.sampled'],
  },
  'sentry.dsc.trace_id': {
    canonicalName: 'sentry.dsc.trace_id',
    type: 'string',
    brief: 'The trace ID from the dynamic sampling context.',
    internal: true,
    deprecationChain: ['sentry.dsc.trace_id'],
  },
  'sentry.dsc.transaction': {
    canonicalName: 'sentry.dsc.transaction',
    type: 'string',
    brief: 'The transaction name from the dynamic sampling context.',
    internal: true,
    deprecationChain: ['sentry.dsc.transaction'],
  },
  'sentry.event.serialized_breadcrumbs': {
    canonicalName: 'sentry.event.serialized_breadcrumbs',
    type: 'string',
    brief: 'JSON-serialized `breadcrumbs` property from a Sentry event.',
    internal: true,
    deprecationChain: ['sentry.event.serialized_breadcrumbs'],
  },
  'sentry.event.serialized_contexts': {
    canonicalName: 'sentry.event.serialized_contexts',
    type: 'string',
    brief: 'JSON-serialized `contexts` property from a Sentry event.',
    internal: true,
    deprecationChain: ['sentry.event.serialized_contexts'],
  },
  'sentry.event.serialized_extra': {
    canonicalName: 'sentry.event.serialized_extra',
    type: 'string',
    brief: 'JSON-serialized `extra` property from a Sentry event.',
    internal: true,
    deprecationChain: ['sentry.event.serialized_extra'],
  },
  'sentry.event.serialized_meta': {
    canonicalName: 'sentry.event.serialized_meta',
    type: 'string',
    brief: 'JSON-serialized `_meta` for the `sentry.event.serialized_*` properties from a Sentry event.',
    internal: true,
    deprecationChain: ['sentry.event.serialized_meta'],
  },
  'sentry.exclusive_time': {
    canonicalName: 'sentry.exclusive_time',
    type: 'double',
    brief: 'The exclusive time duration of the span in milliseconds.',
    deprecationChain: ['sentry.exclusive_time'],
  },
  'sentry.frames.frozen': {
    canonicalName: 'app.vitals.frames.frozen.count',
    type: 'integer',
    brief: 'The number of frozen frames rendered during the lifetime of the span.',
    deprecationChain: [
      'app.vitals.frames.frozen.count',
      'frames.frozen',
      'mobile.frozen_frames',
      'sentry.frames.frozen',
    ],
  },
  'sentry.frames.slow': {
    canonicalName: 'app.vitals.frames.slow.count',
    type: 'integer',
    brief: 'The number of slow frames rendered during the lifetime of the span.',
    deprecationChain: ['app.vitals.frames.slow.count', 'frames.slow', 'mobile.slow_frames', 'sentry.frames.slow'],
  },
  'sentry.frames.total': {
    canonicalName: 'app.vitals.frames.total.count',
    type: 'integer',
    brief: 'The number of total frames rendered during the lifetime of the span.',
    deprecationChain: ['app.vitals.frames.total.count', 'frames.total', 'mobile.total_frames', 'sentry.frames.total'],
  },
  'sentry.graphql.operation': {
    canonicalName: 'sentry.graphql.operation',
    type: 'string',
    brief: 'Indicates the type of graphql operation, emitted by the Javascript SDK.',
    deprecationChain: ['sentry.graphql.operation'],
  },
  'sentry.http.prefetch': {
    canonicalName: 'sentry.http.prefetch',
    type: 'boolean',
    brief: 'If an http request was a prefetch request.',
    deprecationChain: ['sentry.http.prefetch'],
  },
  'sentry.idle_span_finish_reason': {
    canonicalName: 'sentry.idle_span_finish_reason',
    type: 'string',
    brief: 'The reason why an idle span ended early.',
    deprecationChain: ['sentry.idle_span_finish_reason'],
  },
  'sentry.is_localhost': {
    canonicalName: 'sentry.is_localhost',
    type: 'boolean',
    brief: 'Indicates whether a telemetry item was sent on a host, device or browser on a localhost URL or IP address.',
    internal: true,
    deprecationChain: ['sentry.is_localhost'],
  },
  'sentry.is_remote': {
    canonicalName: 'sentry.is_remote',
    type: 'boolean',
    brief:
      "Indicates whether a span's parent is remote, i.e. created in another process, typically another service. See OpenTelemetry's [`SpanContext.IsRemote`](https://opentelemetry.io/docs/specs/otel/trace/api/#isremote).",
    deprecationChain: ['sentry.is_remote'],
  },
  'sentry.main_thread': {
    canonicalName: 'sentry.main_thread',
    type: 'boolean',
    brief: 'Whether the span or event occurred on the main thread. Computed by Relay and should not be set by SDKs.',
    deprecationChain: ['sentry.main_thread'],
  },
  'sentry.message.parameter.<key>': {
    canonicalName: 'sentry.message.parameter.<key>',
    type: 'string',
    brief:
      "A parameter used in the message template. <key> can either be the number that represent the parameter's position in the template string (sentry.message.parameter.0, sentry.message.parameter.1, etc) or the parameter's name (sentry.message.parameter.item_id, sentry.message.parameter.user_id, etc)",
    deprecationChain: ['sentry.message.parameter.<key>'],
  },
  'sentry.message.template': {
    canonicalName: 'sentry.message.template',
    type: 'string',
    brief: 'The parameterized template string.',
    deprecationChain: ['sentry.message.template'],
  },
  'sentry.messaging.destination.name': {
    canonicalName: 'messaging.destination.name',
    type: 'string',
    brief: 'The message destination name.',
    deprecationChain: ['messaging.destination.name', 'messaging.destination', 'sentry.messaging.destination.name'],
  },
  'sentry.messaging.message.id': {
    canonicalName: 'messaging.message.id',
    type: 'string',
    brief: 'A value used by the messaging system as an identifier for the message, represented as a string.',
    deprecationChain: ['messaging.message.id', 'messaging.message_id', 'sentry.messaging.message.id'],
  },
  'sentry.metric.source': {
    canonicalName: 'sentry.metric.source',
    type: 'string',
    brief:
      'The provenance of a metric.  For example, this can be set to indicate if a metric was generated by Relay from a span.',
    deprecationChain: ['sentry.metric.source'],
  },
  'sentry.mobile': {
    canonicalName: 'sentry.mobile',
    type: 'boolean',
    brief: 'Whether the application is using a mobile SDK. Computed by Relay and should not be set by SDKs.',
    deprecationChain: ['sentry.mobile'],
  },
  'sentry.module.<key>': {
    canonicalName: 'sentry.module.<key>',
    type: 'string',
    brief: 'A module that was loaded in the process. The key is the name of the module.',
    deprecationChain: ['sentry.module.<key>'],
  },
  'sentry.nextjs.ssr.function.route': {
    canonicalName: 'sentry.nextjs.ssr.function.route',
    type: 'string',
    brief:
      'A parameterized route for a function in Next.js that contributes to Server-Side Rendering. Should be present on spans that track such functions when the file location of the function is known.',
    deprecationChain: ['sentry.nextjs.ssr.function.route'],
  },
  'sentry.nextjs.ssr.function.type': {
    canonicalName: 'sentry.nextjs.ssr.function.type',
    type: 'string',
    brief:
      'A descriptor for a for a function in Next.js that contributes to Server-Side Rendering. Should be present on spans that track such functions.',
    deprecationChain: ['sentry.nextjs.ssr.function.type'],
  },
  'sentry.normalized_db_query': {
    canonicalName: 'sentry.normalized_db_query',
    type: 'string',
    brief: 'The normalized version of `db.query.text`.',
    deprecationChain: ['sentry.normalized_db_query'],
  },
  'sentry.normalized_db_query.hash': {
    canonicalName: 'sentry.normalized_db_query.hash',
    type: 'string',
    brief: 'The hash of `sentry.normalized_db_query`.',
    deprecationChain: ['sentry.normalized_db_query.hash'],
  },
  'sentry.normalized_description': {
    canonicalName: 'sentry.normalized_description',
    type: 'string',
    brief:
      'Used as a generic attribute representing the normalized `sentry.description`. This refers to the legacy use case of `sentry.description` where it holds relevant data depending on the type of span (e.g. database query, resource url, http request description, etc).',
    deprecationChain: ['sentry.normalized_description'],
  },
  'sentry.observed_timestamp_nanos': {
    canonicalName: 'sentry.observed_timestamp_nanos',
    type: 'string',
    brief: 'The timestamp at which an envelope was received by Relay, in nanoseconds.',
    deprecationChain: ['sentry.observed_timestamp_nanos'],
  },
  'sentry.os.name': {
    canonicalName: 'os.name',
    type: 'string',
    brief: 'Human readable operating system name.',
    deprecationChain: ['os.name', 'sentry.os.name'],
  },
  'sentry.os.rooted': {
    canonicalName: 'os.rooted',
    type: 'boolean',
    brief: 'Whether the operating system has been jailbroken or rooted.',
    deprecationChain: ['os.rooted', 'sentry.os.rooted'],
  },
  'sentry.pageload.span_id': {
    canonicalName: 'sentry.pageload.span_id',
    type: 'string',
    brief: 'The id of the pageload span, set by web vital spans and metrics',
    deprecationChain: ['sentry.pageload.span_id'],
  },
  'sentry.relay.ingress': {
    canonicalName: 'sentry.relay.ingress',
    type: 'string',
    brief: 'How an item (span, log, &c.) entered Relay.',
    internal: true,
    deprecationChain: ['sentry.relay.ingress'],
  },
  'sentry.relay.pipeline': {
    canonicalName: 'sentry.relay.pipeline',
    type: 'string',
    brief: 'An internal descriptor of which processing pipeline an item went through in Relay.',
    internal: true,
    deprecationChain: ['sentry.relay.pipeline'],
  },
  'sentry.replay_is_buffering': {
    canonicalName: 'sentry.replay_is_buffering',
    type: 'boolean',
    brief:
      'A sentinel attribute on log events indicating whether the current Session Replay is being buffered (onErrorSampleRate).',
    deprecationChain: ['sentry.replay_is_buffering'],
  },
  'sentry.report_event': {
    canonicalName: 'sentry.report_event',
    type: 'string',
    brief: '(Deprecated) The event that caused the SDK to report CLS or LCP (pagehide or navigation)',
    deprecated: true,
    deprecationChain: ['sentry.report_event'],
  },
  'sentry.request.method': {
    canonicalName: 'http.request.method',
    type: 'string',
    brief: 'The HTTP method used.',
    deprecationChain: ['http.request.method', 'http.method', 'http.request_method', 'method', 'sentry.request.method'],
  },
  'sentry.request.url': {
    canonicalName: 'url.full',
    type: 'string',
    brief: 'The URL of the resource that was fetched.',
    deprecationChain: [
      'url.full',
      'aws.request.url',
      'http.url',
      'integrity.document_url',
      'messaging.url',
      'sentry.request.url',
      'url',
    ],
  },
  'sentry.runtime.name': {
    canonicalName: 'process.runtime.name',
    type: 'string',
    brief: 'The name of the runtime. Equivalent to `name` in the Sentry runtime context.',
    deprecationChain: ['process.runtime.name', 'runtime.name', 'sentry.runtime.name'],
  },
  'sentry.sdk.integrations': {
    canonicalName: 'sentry.sdk.integrations',
    type: 'string[]',
    brief:
      'A list of names identifying enabled integrations. The list shouldhave all enabled integrations, including default integrations. Defaultintegrations are included because different SDK releases may contain differentdefault integrations.',
    deprecationChain: ['sentry.sdk.integrations'],
  },
  'sentry.segment.id': {
    canonicalName: 'sentry.segment.id',
    type: 'string',
    brief: 'The segment ID of a span',
    deprecationChain: ['sentry.segment.id', 'sentry.segment_id', 'transaction.span_id'],
  },
  'sentry.segment.name.source': {
    canonicalName: 'sentry.segment.name.source',
    type: 'string',
    brief: 'The source of the segment span name. Should only be set on segment spans.',
    internal: true,
    deprecationChain: ['sentry.segment.name.source'],
  },
  'sentry.source': {
    canonicalName: 'sentry.source',
    type: 'string',
    brief: 'The source of a span, also referred to as transaction source.',
    deprecated: true,
    deprecationChain: ['sentry.source'],
  },
  'sentry.span.source': {
    canonicalName: 'sentry.span.source',
    type: 'string',
    brief: 'The source of a span, also referred to as transaction source.',
    deprecated: true,
    deprecationChain: ['sentry.span.source'],
  },
  'sentry.sveltekit.navigation.from': {
    canonicalName: 'router.navigation.origin',
    type: 'string',
    brief: 'the navigation origin (sveltekit router)',
    deprecationChain: ['router.navigation.origin', 'navigation.origin', 'sentry.sveltekit.navigation.from'],
  },
  'sentry.sveltekit.navigation.to': {
    canonicalName: 'sentry.sveltekit.navigation.to',
    type: 'string',
    brief: 'the navigation destination',
    deprecated: true,
    deprecationChain: ['sentry.sveltekit.navigation.to'],
  },
  'sentry.sveltekit.navigation.type': {
    canonicalName: 'router.navigation.type',
    type: 'string',
    brief: 'The type of navigation event emitted from the sveltekit client router',
    deprecationChain: ['router.navigation.type', 'navigation.type', 'sentry.sveltekit.navigation.type'],
  },
  'sentry.thread.name': {
    canonicalName: 'thread.name',
    type: 'string',
    brief: 'Current thread name.',
    deprecationChain: ['thread.name', 'sentry.thread.name'],
  },
  'sentry.timestamp.sequence': {
    canonicalName: 'sentry.timestamp.sequence',
    type: 'integer',
    brief:
      'A sequencing counter for deterministic ordering of logs or metrics when timestamps share the same integer millisecond. Starts at 0 on SDK initialization, increments by 1 for each captured item, and resets to 0 when the integer millisecond of the current item differs from the previous one.',
    deprecationChain: ['sentry.timestamp.sequence'],
  },
  'sentry.trace.parent_span_id': {
    canonicalName: 'sentry.trace.parent_span_id',
    type: 'string',
    brief:
      'The span id of the span that was active when the log was collected. This should not be set if there was no active span.',
    deprecated: true,
    deprecationChain: ['sentry.trace.parent_span_id'],
  },
  'sentry.transaction': {
    canonicalName: 'sentry.segment.name',
    type: 'string',
    brief: 'The sentry transaction (segment name).',
    deprecationChain: ['transaction', 'sentry.segment.name', 'sentry.transaction'],
  },
  'server.address': {
    canonicalName: 'server.address',
    type: 'string',
    brief:
      'Preferably the server domain name if available without reverse DNS lookup, or an IP address or Unix domain socket name. For compatibility, it may contain what the hostname command returns on UNIX systems, the fully qualified hostname, or another name specified by the user.',
    deprecationChain: [
      'server.address',
      'address',
      'http.server_name',
      'net.host.name',
      'server_name',
      'http.host',
      'net.peer.name',
    ],
  },
  'server.ext.type': {
    canonicalName: 'hapi.ext.type',
    type: 'string',
    brief: 'The request lifecycle extension point where the Hapi extension function runs.',
    deprecationChain: ['hapi.ext.type', 'server.ext.type'],
  },
  'server.port': {
    canonicalName: 'server.port',
    type: 'integer',
    brief: 'Server port number.',
    deprecationChain: ['server.port', 'net.host.port', 'port', 'net.peer.port'],
  },
  'server.socket.address': {
    canonicalName: 'network.peer.address',
    type: 'string',
    brief: 'Server address of the socket connection - IP address or Unix domain socket name.',
    deprecationChain: ['network.peer.address', 'net.peer.ip', 'net.sock.peer.addr', 'server.socket.address'],
  },
  server_name: {
    canonicalName: 'server.address',
    type: 'string',
    brief: 'The name of the device. On servers and desktops, this is typically the hostname.',
    deprecationChain: [
      'server.address',
      'address',
      'http.server_name',
      'net.host.name',
      'server_name',
      'http.host',
      'net.peer.name',
    ],
  },
  server_sample_rate: {
    canonicalName: 'sentry.server_sample_rate',
    type: 'double',
    brief: 'Rate at which a span was sampled in Relay.',
    deprecationChain: ['server_sample_rate', 'sentry.server_sample_rate'],
  },
  'service.name': {
    canonicalName: 'service.name',
    type: 'string',
    brief: 'Logical name of the service.',
    deprecationChain: ['service.name'],
  },
  'service.version': {
    canonicalName: 'service.version',
    type: 'string',
    brief: 'The version string of the service API or implementation. The format is not defined by these conventions.',
    deprecationChain: ['service.version', 'sentry.release', 'release'],
  },
  'session.id': {
    canonicalName: 'session.id',
    type: 'string',
    brief: 'A unique id identifying the active session at the time of setting this attribute',
    deprecationChain: ['session.id'],
  },
  severity: {
    canonicalName: 'sentry.severity_text',
    type: 'string',
    brief: 'The severity level of a log, as text.',
    deprecationChain: ['severity', 'sentry.severity_text', 'severity_text', 'log.severity_text'],
  },
  severity_number: {
    canonicalName: 'sentry.severity_number',
    type: 'integer',
    brief: 'The severity of a log, as an OpenTelemetry severity number from 1 to 24. Higher numbers are more severe.',
    deprecationChain: ['severity_number', 'sentry.severity_number', 'log.severity_number'],
  },
  'span.action': {
    canonicalName: 'sentry.action',
    type: 'string',
    brief:
      'Used as a generic attribute representing the action depending on the type of span. For instance, this is the database query operation for DB spans, and the request method for HTTP spans.',
    deprecationChain: ['span.action', 'sentry.action'],
  },
  'span.category': {
    canonicalName: 'sentry.category',
    type: 'string',
    brief:
      'The high-level category of a span, derived from the span operation or span attributes. This categorizes spans by their general purpose (e.g., database, HTTP, UI).',
    deprecationChain: ['span.category', 'sentry.category'],
  },
  'span.domain': {
    canonicalName: 'sentry.domain',
    type: 'string',
    brief:
      'Used as a generic attribute representing the domain depending on the type of span. For instance, this is the collection/table name for database spans, and the server address for HTTP spans.',
    deprecationChain: ['span.domain', 'sentry.domain'],
  },
  'span.group': {
    canonicalName: 'sentry.group',
    type: 'string',
    brief:
      'Stores the hash of `sentry.normalized_description`. This is primarily used for grouping spans in the product end.',
    deprecationChain: ['span.group', 'sentry.group'],
  },
  'span.kind': {
    canonicalName: 'sentry.kind',
    type: 'string',
    brief:
      'Used to clarify the relationship between parents and children, or to distinguish between spans, e.g. a `server` and `client` span with the same name.',
    deprecationChain: ['span.kind', 'sentry.kind', 'otel.kind'],
  },
  'span.op': {
    canonicalName: 'sentry.op',
    type: 'string',
    brief: 'The operation of a span.',
    deprecationChain: ['span.op', 'sentry.op'],
  },
  'span.status': {
    canonicalName: 'sentry.status',
    type: 'string',
    brief:
      'The span\'s status (either "ok" or "error"). Older SDKs may set this to a more specific error, but this behaviour is deprecated.',
    deprecationChain: ['span.status', 'sentry.status'],
  },
  'span.status.message': {
    canonicalName: 'sentry.status.message',
    type: 'string',
    brief: 'The from OTLP extracted status message.',
    deprecationChain: ['span.status.message', 'sentry.status.message'],
  },
  'span.status_code': {
    canonicalName: 'sentry.status_code',
    type: 'integer',
    brief:
      'The HTTP status code used in Sentry Insights. Typically set by Sentry during ingestion, rather than by clients.',
    deprecationChain: ['span.status_code', 'sentry.status_code'],
  },
  stall_percentage: {
    canonicalName: 'app.vitals.stall.percentage',
    type: 'double',
    brief: 'The fraction of time the app was stalled. Only applies to React Native. This is computed by Relay.',
    deprecationChain: ['app.vitals.stall.percentage', 'stall_percentage'],
  },
  stall_total_time: {
    canonicalName: 'app.vitals.stall.duration',
    type: 'double',
    brief:
      'The combined duration of all stalls in milliseconds. Only applies to React Native. This is computed by Relay.',
    deprecationChain: ['app.vitals.stall.duration', 'stall_total_time'],
  },
  'starlette.middleware_name': {
    canonicalName: 'middleware.name',
    type: 'string',
    brief: 'The name of the Starlette middleware.',
    deprecationChain: [
      'middleware.name',
      'django.middleware_name',
      'litestar.middleware_name',
      'starlette.middleware_name',
      'starlite.middleware_name',
    ],
  },
  'starlite.middleware_name': {
    canonicalName: 'middleware.name',
    type: 'string',
    brief: 'The name of the Starlite middleware.',
    deprecationChain: [
      'middleware.name',
      'django.middleware_name',
      'litestar.middleware_name',
      'starlette.middleware_name',
      'starlite.middleware_name',
    ],
  },
  'state.type': {
    canonicalName: 'state.type',
    type: 'string',
    brief: 'The type of state management library',
    deprecationChain: ['state.type'],
  },
  'subprocess.pid': {
    canonicalName: 'process.pid',
    type: 'integer',
    brief: 'The process ID of a subprocess.',
    deprecationChain: ['process.pid', 'subprocess.pid'],
  },
  'sveltekit.load.environment': {
    canonicalName: 'sveltekit.load.environment',
    type: 'string',
    brief:
      "The runtime environment in which the SvelteKit load function was executed. Known values are `'server'` and `'client'`.",
    deprecationChain: ['sveltekit.load.environment'],
  },
  'sveltekit.load.node_id': {
    canonicalName: 'sveltekit.load.node_id',
    type: 'string',
    brief: 'The path to the SvelteKit load function.',
    deprecationChain: ['sveltekit.load.node_id', 'code.file.path', 'code.filepath'],
  },
  'sveltekit.load.node_type': {
    canonicalName: 'sveltekit.load.node_type',
    type: 'string',
    brief:
      'The kind of SvelteKit load function that was executed, distinguishing page from layout and universal from server load functions.',
    deprecationChain: ['sveltekit.load.node_type'],
  },
  'sveltekit.tracing.original_name': {
    canonicalName: 'sveltekit.tracing.original_name',
    type: 'string',
    brief: 'The original span name as emitted by SvelteKit.',
    deprecationChain: ['sveltekit.tracing.original_name'],
  },
  'thread.id': {
    canonicalName: 'thread.id',
    type: 'integer',
    brief: 'Current “managed” thread ID.',
    deprecationChain: ['thread.id', 'sentry.thread.id'],
  },
  'thread.name': {
    canonicalName: 'thread.name',
    type: 'string',
    brief: 'Current thread name.',
    deprecationChain: ['thread.name', 'sentry.thread.name'],
  },
  'timber.tag': {
    canonicalName: 'timber.tag',
    type: 'string',
    brief: 'The log tag provided by the timber logging framework.',
    deprecationChain: ['timber.tag'],
  },
  time_to_full_display: {
    canonicalName: 'app.vitals.ttfd.value',
    type: 'double',
    brief: 'The duration of time to full display in milliseconds',
    deprecationChain: ['app.vitals.ttfd.value', 'time_to_full_display'],
  },
  time_to_initial_display: {
    canonicalName: 'app.vitals.ttid.value',
    type: 'double',
    brief: 'The duration of time to initial display in milliseconds',
    deprecationChain: ['app.vitals.ttid.value', 'time_to_initial_display'],
  },
  'tls.protocol.name': {
    canonicalName: 'tls.protocol.name',
    type: 'string',
    brief: 'Normalized lowercase protocol name parsed from the negotiated SSL/TLS protocol version',
    deprecationChain: ['tls.protocol.name'],
  },
  'tls.protocol.version': {
    canonicalName: 'tls.protocol.version',
    type: 'string',
    brief: 'Numeric part of the version parsed from the negotiated SSL/TLS protocol version',
    deprecationChain: ['tls.protocol.version'],
  },
  'trace.status': {
    canonicalName: 'sentry.trace.status',
    type: 'string',
    brief:
      'The segment\'s status (either "ok" or "error"). Older SDKs may set this to a more specific error, but this behaviour is deprecated.',
    deprecationChain: ['trace.status', 'sentry.trace.status'],
  },
  trace_lifecycle: {
    canonicalName: 'sentry.trace_lifecycle',
    type: 'string',
    brief: 'Indicates the chosen trace lifecycle mode of the SDK (stream or static)',
    deprecationChain: ['trace_lifecycle', 'sentry.trace_lifecycle'],
  },
  transaction: {
    canonicalName: 'sentry.segment.name',
    type: 'string',
    brief: 'The segment name of a span',
    deprecationChain: ['transaction', 'sentry.segment.name', 'sentry.transaction'],
  },
  'transaction.span_id': {
    canonicalName: 'sentry.segment.id',
    type: 'string',
    brief: 'The segment ID of a span',
    deprecationChain: ['sentry.segment.id', 'sentry.segment_id', 'transaction.span_id'],
  },
  'trpc.procedure_path': {
    canonicalName: 'trpc.procedure_path',
    type: 'string',
    brief: 'The path of the tRPC procedure being called',
    deprecationChain: ['trpc.procedure_path'],
  },
  'trpc.procedure_type': {
    canonicalName: 'trpc.procedure_type',
    type: 'string',
    brief: 'The type of the tRPC procedure',
    deprecationChain: ['trpc.procedure_type'],
  },
  ttfb: {
    canonicalName: 'browser.web_vital.ttfb.value',
    type: 'double',
    brief: 'The value of the recorded Time To First Byte (TTFB) web vital in milliseconds',
    deprecationChain: ['browser.web_vital.ttfb.value', 'ttfb'],
  },
  'ttfb.requestTime': {
    canonicalName: 'browser.web_vital.ttfb.request_time',
    type: 'double',
    brief:
      "The time it takes for the server to process the initial request and send the first byte of a response to the user's browser",
    deprecationChain: ['browser.web_vital.ttfb.request_time', 'ttfb.requestTime'],
  },
  'turbo_module.arch': {
    canonicalName: 'react_native.architecture',
    type: 'string',
    brief:
      'The React Native architecture the call was observed on. `new` for a TurboModule resolved through `TurboModuleRegistry`, `legacy` for a module reached over the Old Architecture bridge. Only applies to React Native.',
    deprecationChain: ['react_native.architecture', 'turbo_module.arch'],
  },
  'turbo_module.method': {
    canonicalName: 'react_native.module.method',
    type: 'string',
    brief: 'The name of the native module method that was called. Only applies to React Native.',
    deprecationChain: ['react_native.module.method', 'turbo_module.method'],
  },
  'turbo_module.name': {
    canonicalName: 'react_native.module.name',
    type: 'string',
    brief:
      'The name of the native module the call was dispatched to. On the New Architecture this is the TurboModule name, on the Old Architecture the `NativeModules` key. Only applies to React Native.',
    deprecationChain: ['react_native.module.name', 'turbo_module.name'],
  },
  'turbo_module.top_module': {
    canonicalName: 'react_native.module.top.name',
    type: 'string',
    brief:
      'The native module and method that accounted for the most total duration during the lifetime of the span. Only applies to React Native.',
    deprecationChain: ['react_native.module.top.name', 'turbo_module.top_module'],
  },
  'turbo_module.top_module_duration_ms': {
    canonicalName: 'react_native.module.top.duration',
    type: 'double',
    brief:
      'The total duration attributed to the top native module method, in milliseconds. Only applies to React Native.',
    deprecationChain: ['react_native.module.top.duration', 'turbo_module.top_module_duration_ms'],
  },
  'turbo_module.total_call_count': {
    canonicalName: 'react_native.module.call.count',
    type: 'integer',
    brief: 'The number of native module calls observed during the lifetime of the span. Only applies to React Native.',
    deprecationChain: [
      'react_native.module.call.count',
      'turbo_module.total_call_count',
      'turbo_modules.total_call_count',
    ],
  },
  'turbo_module.total_duration_ms': {
    canonicalName: 'react_native.module.duration.total',
    type: 'double',
    brief:
      'The combined duration of all native module calls observed during the lifetime of the span, in milliseconds. Only applies to React Native.',
    deprecationChain: [
      'react_native.module.duration.total',
      'turbo_module.total_duration_ms',
      'turbo_modules.total_duration_ms',
    ],
  },
  'turbo_module.total_error_count': {
    canonicalName: 'react_native.module.error.count',
    type: 'integer',
    brief:
      'The number of native module calls that failed during the lifetime of the span. Only applies to React Native.',
    deprecationChain: [
      'react_native.module.error.count',
      'turbo_module.total_error_count',
      'turbo_modules.total_error_count',
    ],
  },
  'turbo_module.unique_methods': {
    canonicalName: 'react_native.module.call.distinct_count',
    type: 'integer',
    brief:
      'The number of distinct native module and method pairs called during the lifetime of the span. Only applies to React Native.',
    deprecationChain: [
      'react_native.module.call.distinct_count',
      'turbo_module.unique_methods',
      'turbo_modules.unique_methods',
    ],
  },
  'turbo_modules.total_call_count': {
    canonicalName: 'react_native.module.call.count',
    type: 'integer',
    brief: 'The number of native module calls in the flushed call aggregate. Only applies to React Native.',
    deprecationChain: [
      'react_native.module.call.count',
      'turbo_module.total_call_count',
      'turbo_modules.total_call_count',
    ],
  },
  'turbo_modules.total_duration_ms': {
    canonicalName: 'react_native.module.duration.total',
    type: 'double',
    brief:
      'The combined duration of all native module calls in the flushed call aggregate, in milliseconds. Only applies to React Native.',
    deprecationChain: [
      'react_native.module.duration.total',
      'turbo_module.total_duration_ms',
      'turbo_modules.total_duration_ms',
    ],
  },
  'turbo_modules.total_error_count': {
    canonicalName: 'react_native.module.error.count',
    type: 'integer',
    brief: 'The number of failed native module calls in the flushed call aggregate. Only applies to React Native.',
    deprecationChain: [
      'react_native.module.error.count',
      'turbo_module.total_error_count',
      'turbo_modules.total_error_count',
    ],
  },
  'turbo_modules.unique_methods': {
    canonicalName: 'react_native.module.call.distinct_count',
    type: 'integer',
    brief:
      'The number of distinct native module and method pairs in the flushed call aggregate. Only applies to React Native.',
    deprecationChain: [
      'react_native.module.call.distinct_count',
      'turbo_module.unique_methods',
      'turbo_modules.unique_methods',
    ],
  },
  type: {
    canonicalName: 'type',
    type: 'string',
    brief: 'More granular type of the operation happening.',
    deprecationChain: ['type'],
  },
  'ui.component_name': {
    canonicalName: 'ui.component_name',
    type: 'string',
    brief: 'The name of the associated component.',
    deprecationChain: ['ui.component_name'],
  },
  'ui.contributes_to_ttfd': {
    canonicalName: 'ui.contributes_to_ttfd',
    type: 'boolean',
    brief: 'Whether the span execution contributed to the TTFD (time to fully drawn) metric.',
    deprecationChain: ['ui.contributes_to_ttfd'],
  },
  'ui.contributes_to_ttid': {
    canonicalName: 'ui.contributes_to_ttid',
    type: 'boolean',
    brief: 'Whether the span execution contributed to the TTID (time to initial display) metric.',
    deprecationChain: ['ui.contributes_to_ttid'],
  },
  'ui.element.height': {
    canonicalName: 'ui.element.height',
    type: 'integer',
    brief: 'The height of the UI element (for Html in pixels)',
    deprecationChain: ['ui.element.height'],
  },
  'ui.element.id': {
    canonicalName: 'ui.element.id',
    type: 'string',
    brief: 'The id of the UI element',
    deprecationChain: ['ui.element.id'],
  },
  'ui.element.identifier': {
    canonicalName: 'ui.element.identifier',
    type: 'string',
    brief: 'The identifier used to measure the UI element timing',
    deprecationChain: ['ui.element.identifier'],
  },
  'ui.element.load_time': {
    canonicalName: 'ui.element.load_time',
    type: 'double',
    brief: 'The loading time of a UI element (from time origin to finished loading)',
    deprecationChain: ['ui.element.load_time'],
  },
  'ui.element.paint_type': {
    canonicalName: 'ui.element.paint_type',
    type: 'string',
    brief: "The type of element paint. Can either be 'image-paint' or 'text-paint'",
    deprecationChain: ['ui.element.paint_type'],
  },
  'ui.element.render_time': {
    canonicalName: 'ui.element.render_time',
    type: 'double',
    brief: 'The rendering time of the UI element (from time origin to finished rendering)',
    deprecationChain: ['ui.element.render_time'],
  },
  'ui.element.type': {
    canonicalName: 'ui.element.type',
    type: 'string',
    brief: 'type of the UI element',
    deprecationChain: ['ui.element.type'],
  },
  'ui.element.url': {
    canonicalName: 'ui.element.url',
    type: 'string',
    brief: 'The URL of the UI element (e.g. an img src)',
    deprecationChain: ['ui.element.url'],
  },
  'ui.element.width': {
    canonicalName: 'ui.element.width',
    type: 'integer',
    brief: 'The width of the UI element (for HTML in pixels)',
    deprecationChain: ['ui.element.width'],
  },
  url: {
    canonicalName: 'url.full',
    type: 'string',
    brief: 'The URL of the resource that was fetched.',
    deprecationChain: [
      'url.full',
      'aws.request.url',
      'http.url',
      'integrity.document_url',
      'messaging.url',
      'sentry.request.url',
      'url',
    ],
  },
  'url.domain': {
    canonicalName: 'url.domain',
    type: 'string',
    brief:
      'Server domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.',
    deprecationChain: ['url.domain'],
  },
  'url.fragment': {
    canonicalName: 'url.fragment',
    type: 'string',
    brief:
      'The fragments present in the URI. Note that this does not contain the leading # character, while the `http.fragment` attribute does.',
    deprecationChain: ['url.fragment'],
  },
  'url.full': {
    canonicalName: 'url.full',
    type: 'string',
    brief: 'The URL of the resource that was fetched.',
    deprecationChain: [
      'url.full',
      'aws.request.url',
      'http.url',
      'integrity.document_url',
      'messaging.url',
      'sentry.request.url',
      'url',
    ],
  },
  'url.path': {
    canonicalName: 'url.path',
    type: 'string',
    brief: 'The URI path component.',
    deprecationChain: ['url.path'],
  },
  'url.path.parameter.<key>': {
    canonicalName: 'url.path.parameter.<key>',
    type: 'string',
    brief:
      'Decoded parameters extracted from a URL path. Usually added by client-side routing frameworks like vue-router.',
    deprecationChain: ['url.path.parameter.<key>', 'params.<key>', 'url.path.params.<key>'],
  },
  'url.path.params.<key>': {
    canonicalName: 'url.path.parameter.<key>',
    type: 'string',
    brief:
      'Decoded parameters extracted from a URL path. Usually added by client-side routing frameworks like vue-router.',
    deprecationChain: ['url.path.parameter.<key>', 'params.<key>', 'url.path.params.<key>'],
  },
  'url.port': {
    canonicalName: 'url.port',
    type: 'integer',
    brief: 'Server port number.',
    deprecationChain: ['url.port'],
  },
  'url.query': {
    canonicalName: 'url.query',
    type: 'string',
    brief:
      'The query string present in the URL. Note that this does not contain the leading ? character, while the `http.query` attribute does.',
    deprecationChain: ['url.query', 'query.<key>'],
  },
  'url.same_origin': {
    canonicalName: 'http.request.same_origin',
    type: 'boolean',
    brief: "Indicates that a URL has the same origin as the current page's origin in the browser.",
    deprecationChain: ['http.request.same_origin', 'url.same_origin'],
  },
  'url.scheme': {
    canonicalName: 'url.scheme',
    type: 'string',
    brief: 'The URI scheme component identifying the used protocol.',
    deprecationChain: ['url.scheme', 'http.scheme'],
  },
  'url.template': {
    canonicalName: 'url.template',
    type: 'string',
    brief: 'The low-cardinality template of an absolute URL path reference.',
    deprecationChain: ['url.template'],
  },
  user: {
    canonicalName: 'sentry.user',
    type: 'string',
    brief:
      "Combined identifier of the user, used for the `user` tag and for counting unique users. Set to the first available of the user's ID, username, email address, or IP address, prefixed with which one it is: `id:`, `username:`, `email:`, or `ip:`.",
    deprecationChain: ['user', 'sentry.user'],
  },
  'user.email': {
    canonicalName: 'user.email',
    type: 'string',
    brief: 'User email address.',
    deprecationChain: ['user.email', 'sentry.user.email'],
  },
  'user.full_name': {
    canonicalName: 'user.full_name',
    type: 'string',
    brief: "User's full name.",
    deprecationChain: ['user.full_name'],
  },
  'user.geo.city': {
    canonicalName: 'user.geo.city',
    type: 'string',
    brief: 'Human readable city name.',
    deprecationChain: ['user.geo.city', 'sentry.user.geo.city'],
  },
  'user.geo.country_code': {
    canonicalName: 'user.geo.country_code',
    type: 'string',
    brief: 'Two-letter country code (ISO 3166-1 alpha-2).',
    deprecationChain: ['user.geo.country_code', 'sentry.user.geo.country_code'],
  },
  'user.geo.region': {
    canonicalName: 'user.geo.region',
    type: 'string',
    brief: 'Human readable region name or code.',
    deprecationChain: ['user.geo.region', 'sentry.user.geo.region'],
  },
  'user.geo.subdivision': {
    canonicalName: 'user.geo.subdivision',
    type: 'string',
    brief: 'Human readable subdivision name.',
    deprecationChain: ['user.geo.subdivision', 'sentry.user.geo.subdivision'],
  },
  'user.geo.subregion': {
    canonicalName: 'user.geo.subregion',
    type: 'string',
    brief:
      "UN M49 subregion code of the user's location, derived from user.geo.country_code. Sub-Saharan Africa and Latin America and the Caribbean are split into their M49 intermediate regions.",
    deprecationChain: ['user.geo.subregion', 'sentry.user.geo.subregion'],
  },
  'user.hash': {
    canonicalName: 'user.hash',
    type: 'string',
    brief: 'Unique user hash to correlate information for a user in anonymized form.',
    deprecationChain: ['user.hash'],
  },
  'user.id': {
    canonicalName: 'user.id',
    type: 'string',
    brief: 'Unique identifier of the user.',
    deprecationChain: ['user.id', 'sentry.user.id'],
  },
  'user.ip': {
    canonicalName: 'user.ip_address',
    type: 'string',
    brief: 'The IP address of the user.',
    deprecationChain: ['user.ip_address', 'sentry.user.ip', 'user.ip'],
  },
  'user.ip_address': {
    canonicalName: 'user.ip_address',
    type: 'string',
    brief: 'The IP address of the user.',
    deprecationChain: ['user.ip_address', 'sentry.user.ip', 'user.ip'],
  },
  'user.name': {
    canonicalName: 'user.name',
    type: 'string',
    brief: 'Short name or login/username of the user.',
    deprecationChain: ['user.name', 'sentry.user.username', 'user.username'],
  },
  'user.roles': {
    canonicalName: 'user.roles',
    type: 'string[]',
    brief: 'Array of user roles at the time of the event.',
    deprecationChain: ['user.roles'],
  },
  'user.username': {
    canonicalName: 'user.name',
    type: 'string',
    brief: 'Short name or login/username of the user.',
    deprecationChain: ['user.name', 'sentry.user.username', 'user.username'],
  },
  'user_agent.original': {
    canonicalName: 'user_agent.original',
    type: 'string',
    brief: 'Value of the HTTP User-Agent header sent by the client.',
    deprecationChain: ['user_agent.original', 'http.user_agent'],
  },
  'vercel.ai.settings.context.<key>': {
    canonicalName: 'vercel.ai.settings.context.<key>',
    type: 'string',
    brief:
      'A runtime context property of a Vercel AI SDK call that the app included in telemetry through `telemetry.includeRuntimeContext`, with <key> being the top-level context property name.',
    deprecationChain: ['vercel.ai.settings.context.<key>'],
  },
  'vercel.ai.telemetry.metadata.<key>': {
    canonicalName: 'vercel.ai.telemetry.metadata.<key>',
    type: 'string',
    brief:
      'Metadata passed to a Vercel AI SDK call through `experimental_telemetry.metadata`, with <key> being the metadata key name.',
    deprecationChain: ['vercel.ai.telemetry.metadata.<key>'],
  },
  'vercel.ai.tool_call.context.<key>': {
    canonicalName: 'vercel.ai.tool_call.context.<key>',
    type: 'string',
    brief:
      'A tool context property of a Vercel AI SDK tool call that the app included in telemetry through `telemetry.includeToolsContext`, with <key> being the top-level context property name.',
    deprecationChain: ['vercel.ai.tool_call.context.<key>'],
  },
  'vercel.branch': {
    canonicalName: 'vercel.branch',
    type: 'string',
    brief: 'Git branch name for Vercel project',
    deprecationChain: ['vercel.branch'],
  },
  'vercel.build_id': {
    canonicalName: 'vercel.build_id',
    type: 'string',
    brief: 'Identifier for the Vercel build (only present on build logs)',
    deprecationChain: ['vercel.build_id'],
  },
  'vercel.deployment_id': {
    canonicalName: 'vercel.deployment_id',
    type: 'string',
    brief: 'Identifier for the Vercel deployment',
    deprecationChain: ['vercel.deployment_id'],
  },
  'vercel.destination': {
    canonicalName: 'vercel.destination',
    type: 'string',
    brief: 'Origin of the external content in Vercel (only on external logs)',
    deprecationChain: ['vercel.destination'],
  },
  'vercel.edge_type': {
    canonicalName: 'vercel.edge_type',
    type: 'string',
    brief: 'Type of edge runtime in Vercel',
    deprecationChain: ['vercel.edge_type'],
  },
  'vercel.entrypoint': {
    canonicalName: 'vercel.entrypoint',
    type: 'string',
    brief: 'Entrypoint for the request in Vercel',
    deprecationChain: ['vercel.entrypoint'],
  },
  'vercel.execution_region': {
    canonicalName: 'vercel.execution_region',
    type: 'string',
    brief: 'Region where the request is executed',
    deprecationChain: ['vercel.execution_region'],
  },
  'vercel.id': {
    canonicalName: 'vercel.id',
    type: 'string',
    brief: 'Unique identifier for the log entry in Vercel',
    deprecationChain: ['vercel.id'],
  },
  'vercel.ja3_digest': {
    canonicalName: 'vercel.ja3_digest',
    type: 'string',
    brief: 'JA3 fingerprint digest of Vercel request',
    deprecationChain: ['vercel.ja3_digest'],
  },
  'vercel.ja4_digest': {
    canonicalName: 'vercel.ja4_digest',
    type: 'string',
    brief: 'JA4 fingerprint digest',
    deprecationChain: ['vercel.ja4_digest'],
  },
  'vercel.log_type': {
    canonicalName: 'vercel.log_type',
    type: 'string',
    brief: 'Vercel log output type',
    deprecationChain: ['vercel.log_type'],
  },
  'vercel.path': {
    canonicalName: 'vercel.path',
    type: 'string',
    brief: 'Function or dynamic path of the request in Vercel.',
    deprecationChain: ['vercel.path'],
  },
  'vercel.project_id': {
    canonicalName: 'vercel.project_id',
    type: 'string',
    brief: 'Identifier for the Vercel project',
    deprecationChain: ['vercel.project_id'],
  },
  'vercel.project_name': {
    canonicalName: 'vercel.project_name',
    type: 'string',
    brief: 'Name of the Vercel project',
    deprecationChain: ['vercel.project_name'],
  },
  'vercel.proxy.cache_id': {
    canonicalName: 'vercel.proxy.cache_id',
    type: 'string',
    brief: 'Original request ID when request is served from cache',
    deprecationChain: ['vercel.proxy.cache_id'],
  },
  'vercel.proxy.client_ip': {
    canonicalName: 'vercel.proxy.client_ip',
    type: 'string',
    brief: 'Client IP address',
    deprecationChain: ['vercel.proxy.client_ip'],
  },
  'vercel.proxy.host': {
    canonicalName: 'vercel.proxy.host',
    type: 'string',
    brief: 'Hostname of the request',
    deprecationChain: ['vercel.proxy.host'],
  },
  'vercel.proxy.lambda_region': {
    canonicalName: 'vercel.proxy.lambda_region',
    type: 'string',
    brief: 'Region where lambda function executed',
    deprecationChain: ['vercel.proxy.lambda_region'],
  },
  'vercel.proxy.method': {
    canonicalName: 'vercel.proxy.method',
    type: 'string',
    brief: 'HTTP method of the request',
    deprecationChain: ['vercel.proxy.method'],
  },
  'vercel.proxy.path': {
    canonicalName: 'vercel.proxy.path',
    type: 'string',
    brief: 'Request path with query parameters',
    deprecationChain: ['vercel.proxy.path'],
  },
  'vercel.proxy.path_type': {
    canonicalName: 'vercel.proxy.path_type',
    type: 'string',
    brief: 'How the request was served based on its path and project configuration',
    deprecationChain: ['vercel.proxy.path_type'],
  },
  'vercel.proxy.path_type_variant': {
    canonicalName: 'vercel.proxy.path_type_variant',
    type: 'string',
    brief: 'Variant of the path type',
    deprecationChain: ['vercel.proxy.path_type_variant'],
  },
  'vercel.proxy.referer': {
    canonicalName: 'vercel.proxy.referer',
    type: 'string',
    brief: 'Referer of the request',
    deprecationChain: ['vercel.proxy.referer'],
  },
  'vercel.proxy.region': {
    canonicalName: 'vercel.proxy.region',
    type: 'string',
    brief: 'Region where the request is processed',
    deprecationChain: ['vercel.proxy.region'],
  },
  'vercel.proxy.response_byte_size': {
    canonicalName: 'vercel.proxy.response_byte_size',
    type: 'integer',
    brief: 'Size of the response in bytes',
    deprecationChain: ['vercel.proxy.response_byte_size'],
  },
  'vercel.proxy.scheme': {
    canonicalName: 'vercel.proxy.scheme',
    type: 'string',
    brief: 'Protocol of the request',
    deprecationChain: ['vercel.proxy.scheme'],
  },
  'vercel.proxy.status_code': {
    canonicalName: 'vercel.proxy.status_code',
    type: 'integer',
    brief: 'HTTP status code of the proxy request',
    deprecationChain: ['vercel.proxy.status_code'],
  },
  'vercel.proxy.timestamp': {
    canonicalName: 'vercel.proxy.timestamp',
    type: 'integer',
    brief: 'Unix timestamp when the proxy request was made',
    deprecationChain: ['vercel.proxy.timestamp'],
  },
  'vercel.proxy.user_agent': {
    canonicalName: 'vercel.proxy.user_agent',
    type: 'string[]',
    brief: 'User agent strings of the request',
    deprecationChain: ['vercel.proxy.user_agent'],
  },
  'vercel.proxy.vercel_cache': {
    canonicalName: 'vercel.proxy.vercel_cache',
    type: 'string',
    brief: 'Cache status sent to the browser',
    deprecationChain: ['vercel.proxy.vercel_cache'],
  },
  'vercel.proxy.vercel_id': {
    canonicalName: 'vercel.proxy.vercel_id',
    type: 'string',
    brief: 'Vercel-specific identifier',
    deprecationChain: ['vercel.proxy.vercel_id'],
  },
  'vercel.proxy.waf_action': {
    canonicalName: 'vercel.proxy.waf_action',
    type: 'string',
    brief: 'Action taken by firewall rules',
    deprecationChain: ['vercel.proxy.waf_action'],
  },
  'vercel.proxy.waf_rule_id': {
    canonicalName: 'vercel.proxy.waf_rule_id',
    type: 'string',
    brief: 'ID of the firewall rule that matched',
    deprecationChain: ['vercel.proxy.waf_rule_id'],
  },
  'vercel.request_id': {
    canonicalName: 'vercel.request_id',
    type: 'string',
    brief: 'Identifier of the Vercel request',
    deprecationChain: ['vercel.request_id'],
  },
  'vercel.source': {
    canonicalName: 'vercel.source',
    type: 'string',
    brief: 'Origin of the Vercel log (build, edge, lambda, static, external, or firewall)',
    deprecationChain: ['vercel.source'],
  },
  'vercel.status_code': {
    canonicalName: 'vercel.status_code',
    type: 'integer',
    brief: 'HTTP status code of the request (-1 means no response returned and the lambda crashed)',
    deprecationChain: ['vercel.status_code'],
  },
  'websocket.event.name': {
    canonicalName: 'websocket.event.name',
    type: 'string',
    brief: 'The name of the event a WebSocket message is dispatched on.',
    deprecationChain: ['websocket.event.name'],
  },
  'websocket.namespace': {
    canonicalName: 'websocket.namespace',
    type: 'string',
    brief:
      'The namespace a WebSocket message is received on, for protocols that support namespaces, such as Socket.IO.',
    deprecationChain: ['websocket.namespace'],
  },
};
