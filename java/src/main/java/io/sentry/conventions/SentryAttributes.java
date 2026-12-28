// This is an auto-generated file. Do not edit!

package io.sentry.conventions;

import org.jetbrains.annotations.ApiStatus;

/** Contains all attribute names, as defined in the Sentry Semantic Conventions registry. */
@ApiStatus.Internal
public final class SentryAttributes {

  private SentryAttributes() {}

  /**
   * The destination hostname or IP address for a TCP connection.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead - Old namespace-less attribute, to be replaced with server.address for span-first future
   */
  @Deprecated
  public static final String ADDRESS = "address";

  /**
   * References or sources cited by the AI model in its response.
   *
   * <p>Type: string[]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_CITATIONS = "ai.citations";

  /**
   * The number of tokens used to respond to the message.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_OUTPUT_TOKENS} (gen_ai.usage.output_tokens) instead
   */
  @Deprecated
  public static final String AI_COMPLETION_TOKENS_USED = "ai.completion_tokens.used";

  /**
   * Documents or content chunks used as context for the AI model.
   *
   * <p>Type: string[]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_DOCUMENTS = "ai.documents";

  /**
   * The reason why the model stopped generating.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_FINISH_REASONS} (gen_ai.response.finish_reasons) instead
   */
  @Deprecated
  public static final String AI_FINISH_REASON = "ai.finish_reason";

  /**
   * Used to reduce repetitiveness of generated tokens. The higher the value, the stronger a penalty is applied to previously present tokens, proportional to how many times they have already appeared in the prompt or prior generation.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_FREQUENCY_PENALTY} (gen_ai.request.frequency_penalty) instead
   */
  @Deprecated
  public static final String AI_FREQUENCY_PENALTY = "ai.frequency_penalty";

  /**
   * For an AI model call, the function that was called. This is deprecated for OpenAI, and replaced by tool_calls
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_NAME} (gen_ai.tool.name) instead
   */
  @Deprecated
  public static final String AI_FUNCTION_CALL = "ai.function_call";

  /**
   * Unique identifier for the completion.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_ID} (gen_ai.response.id) instead
   */
  @Deprecated
  public static final String AI_GENERATION_ID = "ai.generation_id";

  /**
   * The input messages sent to the model
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead
   */
  @Deprecated
  public static final String AI_INPUT_MESSAGES = "ai.input_messages";

  /**
   * Boolean indicating if the model needs to perform a search.
   *
   * <p>Type: boolean
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_IS_SEARCH_REQUIRED = "ai.is_search_required";

  /**
   * Extra metadata passed to an AI pipeline step.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_METADATA = "ai.metadata";

  /**
   * The id of the model used by the Vercel AI SDK.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_MODEL} (gen_ai.request.model) instead - This attribute is being deprecated in favor of gen_ai.request.model.
   */
  @Deprecated
  public static final String AI_MODEL_ID = "ai.model.id";

  /**
   * The provider of the model.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_PROVIDER_NAME} (gen_ai.provider.name) instead
   */
  @Deprecated
  public static final String AI_MODEL_PROVIDER = "ai.model.provider";

  /**
   * The vendor-specific ID of the model used.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_MODEL} (gen_ai.request.model) instead
   */
  @Deprecated
  public static final String _AI_MODEL_ID = "ai.model_id";

  /**
   * The name of the AI pipeline.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_PIPELINE_NAME} (gen_ai.pipeline.name) instead
   */
  @Deprecated
  public static final String AI_PIPELINE_NAME = "ai.pipeline.name";

  /**
   * For an AI model call, the preamble parameter. Preambles are a part of the prompt used to adjust the model's overall behavior and conversation style.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_SYSTEM_INSTRUCTIONS} (gen_ai.system_instructions) instead
   */
  @Deprecated
  public static final String AI_PREAMBLE = "ai.preamble";

  /**
   * Used to reduce repetitiveness of generated tokens. Similar to frequency_penalty, except that this penalty is applied equally to all tokens that have already appeared, regardless of their exact frequencies.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_PRESENCE_PENALTY} (gen_ai.request.presence_penalty) instead
   */
  @Deprecated
  public static final String AI_PRESENCE_PENALTY = "ai.presence_penalty";

  /**
   * The prompt passed to the Vercel AI SDK, as a stringified object.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead - This attribute is being deprecated in favor of gen_ai.input.messages.
   */
  @Deprecated
  public static final String AI_PROMPT = "ai.prompt";

  /**
   * The input messages sent to the AI model.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead
   */
  @Deprecated
  public static final String AI_PROMPT_MESSAGES = "ai.prompt.messages";

  /**
   * The tools made available to the model, as an array of stringified tool definitions.
   *
   * <p>Type: string[]
   *
   * @deprecated Use {@link #GEN_AI_TOOL_DEFINITIONS} (gen_ai.tool.definitions) instead - This attribute is being deprecated in favor of gen_ai.tool.definitions.
   */
  @Deprecated
  public static final String AI_PROMPT_TOOLS = "ai.prompt.tools";

  /**
   * The number of tokens used to process just the prompt.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_INPUT_TOKENS} (gen_ai.usage.input_tokens) instead
   */
  @Deprecated
  public static final String AI_PROMPT_TOKENS_USED = "ai.prompt_tokens.used";

  /**
   * When enabled, the user’s prompt will be sent to the model without any pre-processing.
   *
   * <p>Type: boolean
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_RAW_PROMPTING = "ai.raw_prompting";

  /**
   * The id of the response returned by the model.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_ID} (gen_ai.response.id) instead - This attribute is being deprecated in favor of gen_ai.response.id.
   */
  @Deprecated
  public static final String AI_RESPONSE_ID = "ai.response.id";

  /**
   * The id of the model that produced the response.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_MODEL} (gen_ai.response.model) instead - This attribute is being deprecated in favor of gen_ai.response.model.
   */
  @Deprecated
  public static final String AI_RESPONSE_MODEL = "ai.response.model";

  /**
   * The type of the object returned by the model.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The Sentry conventions have no replacement for the raw Vercel AI response object type.
   */
  @Deprecated
  public static final String AI_RESPONSE_OBJECT = "ai.response.object";

  /**
   * The text response from the AI model.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String AI_RESPONSE_TEXT = "ai.response.text";

  /**
   * The ISO 8601 timestamp at which the response was produced.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The span start and end timestamps carry the same information.
   */
  @Deprecated
  public static final String AI_RESPONSE_TIMESTAMP = "ai.response.timestamp";

  /**
   * The tool calls in the AI model response.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String AI_RESPONSE_TOOLCALLS = "ai.response.toolCalls";

  /**
   * For an AI model call, the format of the response
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_RESPONSE_FORMAT = "ai.response_format";

  /**
   * The response messages sent back by the AI model.
   *
   * <p>Type: string[]
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String AI_RESPONSES = "ai.responses";

  /**
   * The stringified JSON schema the model output must conform to.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The Sentry conventions have no replacement for the requested output schema.
   */
  @Deprecated
  public static final String AI_SCHEMA = "ai.schema";

  /**
   * Queries used to search for relevant context or documents.
   *
   * <p>Type: string[]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_SEARCH_QUERIES = "ai.search_queries";

  /**
   * Results returned from search queries for context.
   *
   * <p>Type: string[]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_SEARCH_RESULTS = "ai.search_results";

  /**
   * The seed, ideally models given the same seed and same other parameters will produce the exact same output.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_SEED} (gen_ai.request.seed) instead
   */
  @Deprecated
  public static final String AI_SEED = "ai.seed";

  /**
   * Whether the request was streamed back.
   *
   * <p>Type: boolean
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_STREAMING} (gen_ai.response.streaming) instead
   */
  @Deprecated
  public static final String AI_STREAMING = "ai.streaming";

  /**
   * Tags that describe an AI pipeline step.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_TAGS = "ai.tags";

  /**
   * For an AI model call, the temperature parameter. Temperature essentially means how random the output will be.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_TEMPERATURE} (gen_ai.request.temperature) instead
   */
  @Deprecated
  public static final String AI_TEMPERATURE = "ai.temperature";

  /**
   * Raw text inputs provided to the model.
   *
   * <p>Type: string[]
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead
   */
  @Deprecated
  public static final String AI_TEXTS = "ai.texts";

  /**
   * The arguments of the tool call.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_ARGUMENTS} (gen_ai.tool.call.arguments) instead
   */
  @Deprecated
  public static final String AI_TOOLCALL_ARGS = "ai.toolCall.args";

  /**
   * The result of the tool call.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead
   */
  @Deprecated
  public static final String AI_TOOLCALL_RESULT = "ai.toolCall.result";

  /**
   * For an AI model call, the tool calls that were made.
   *
   * <p>Type: string[]
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String AI_TOOL_CALLS = "ai.tool_calls";

  /**
   * For an AI model call, the functions that are available
   *
   * <p>Type: string[]
   *
   * @deprecated Use {@link #GEN_AI_TOOL_DEFINITIONS} (gen_ai.tool.definitions) instead
   */
  @Deprecated
  public static final String AI_TOOLS = "ai.tools";

  /**
   * Limits the model to only consider the K most likely next tokens, where K is an integer (e.g., top_k=20 means only the 20 highest probability tokens are considered).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_TOP_K} (gen_ai.request.top_k) instead
   */
  @Deprecated
  public static final String AI_TOP_K = "ai.top_k";

  /**
   * Limits the model to only consider tokens whose cumulative probability mass adds up to p, where p is a float between 0 and 1 (e.g., top_p=0.7 means only tokens that sum up to 70% of the probability mass are considered).
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_TOP_P} (gen_ai.request.top_p) instead
   */
  @Deprecated
  public static final String AI_TOP_P = "ai.top_p";

  /**
   * The total cost for the tokens used.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #GEN_AI_COST_TOTAL_TOKENS} (gen_ai.cost.total_tokens) instead
   */
  @Deprecated
  public static final String AI_TOTAL_COST = "ai.total_cost";

  /**
   * The total number of tokens used to process the prompt.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_TOTAL_TOKENS} (gen_ai.usage.total_tokens) instead
   */
  @Deprecated
  public static final String AI_TOTAL_TOKENS_USED = "ai.total_tokens.used";

  /**
   * The total number of tokens used for the request and the response.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_TOTAL_TOKENS} (gen_ai.usage.total_tokens) instead - This attribute is being deprecated in favor of gen_ai.usage.total_tokens.
   */
  @Deprecated
  public static final String AI_USAGE_TOKENS = "ai.usage.tokens";

  /**
   * The stringified values produced by a Vercel AI SDK object or array generation.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - This attribute is deprecated. Use gen_ai.output.messages for model output instead.
   */
  @Deprecated
  public static final String AI_VALUES = "ai.values";

  /**
   * Warning messages generated during model execution.
   *
   * <p>Type: string[]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_WARNINGS = "ai.warnings";

  /**
   * The version of the Angular framework
   *
   * <p>Type: string
   */
  public static final String ANGULAR_VERSION = "angular.version";

  /**
   * The content of the tool result.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead - Use gen_ai.tool.call.result for tool results.
   */
  @Deprecated
  public static final String ANTHROPIC_TOOL_RESULT_CONTENT = "anthropic.tool_result.content";

  /**
   * Internal build identifier, as it appears on the platform.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #APP_BUILD} (app.build) instead - Deprecated in favor of app.build
   */
  @Deprecated
  public static final String APP_APP_BUILD = "app.app_build";

  /**
   * Version-independent application identifier, often a dotted bundle ID.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #APP_IDENTIFIER} (app.identifier) instead - Deprecated in favor of app.identifier
   */
  @Deprecated
  public static final String APP_APP_IDENTIFIER = "app.app_identifier";

  /**
   * Human readable application name, as it appears on the platform.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #APP_NAME} (app.name) instead - Deprecated in favor of app.name
   */
  @Deprecated
  public static final String APP_APP_NAME = "app.app_name";

  /**
   * Formatted UTC timestamp when the user started the application.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #APP_START_TIME} (app.start_time) instead - Deprecated in favor of app.start_time
   */
  @Deprecated
  public static final String APP_APP_START_TIME = "app.app_start_time";

  /**
   * Human readable application version, as it appears on the platform.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #APP_VERSION} (app.version) instead - Deprecated in favor of app.version
   */
  @Deprecated
  public static final String APP_APP_VERSION = "app.app_version";

  /**
   * Internal build identifier, as it appears on the platform.
   *
   * <p>Type: string
   */
  public static final String APP_BUILD = "app.build";

  /**
   * Version-independent application identifier, often a dotted bundle ID.
   *
   * <p>Type: string
   */
  public static final String APP_IDENTIFIER = "app.identifier";

  /**
   * Whether the application is currently in the foreground.
   *
   * <p>Type: boolean
   */
  public static final String APP_IN_FOREGROUND = "app.in_foreground";

  /**
   * Human readable application name, as it appears on the platform.
   *
   * <p>Type: string
   */
  public static final String APP_NAME = "app.name";

  /**
   * Whether the app was still starting or had finished starting when the data was recorded.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `starting` - The data was recorded before the app start ended.<br>
   * - `steady_state` - The data was recorded after the app start ended.
   */
  public static final String APP_START_PHASE = "app.start_phase";

  /**
   * Formatted UTC timestamp when the user started the application.
   *
   * <p>Type: string
   */
  public static final String APP_START_TIME = "app.start_time";

  /**
   * Human readable application version, as it appears on the platform.
   *
   * <p>Type: string
   */
  public static final String APP_VERSION = "app.version";

  /**
   * The sum of all delayed frame durations in seconds during the lifetime of the span. For more information see [frames delay](https://develop.sentry.dev/sdk/performance/frames-delay/).
   *
   * <p>Type: integer
   */
  public static final String APP_VITALS_FRAMES_DELAY_VALUE = "app.vitals.frames.delay.value";

  /**
   * The number of frozen frames rendered during the lifetime of the span.
   *
   * <p>Type: integer
   */
  public static final String APP_VITALS_FRAMES_FROZEN_COUNT = "app.vitals.frames.frozen.count";

  /**
   * The fraction of rendered frames that were frozen, calculated as `app.vitals.frames.frozen.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.
   *
   * <p>Type: double
   */
  public static final String APP_VITALS_FRAMES_FROZEN_RATE = "app.vitals.frames.frozen.rate";

  /**
   * The number of slow frames rendered during the lifetime of the span.
   *
   * <p>Type: integer
   */
  public static final String APP_VITALS_FRAMES_SLOW_COUNT = "app.vitals.frames.slow.count";

  /**
   * The fraction of rendered frames that were slow, calculated as `app.vitals.frames.slow.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.
   *
   * <p>Type: double
   */
  public static final String APP_VITALS_FRAMES_SLOW_RATE = "app.vitals.frames.slow.rate";

  /**
   * The number of total frames rendered during the lifetime of the span.
   *
   * <p>Type: integer
   */
  public static final String APP_VITALS_FRAMES_TOTAL_COUNT = "app.vitals.frames.total.count";

  /**
   * The combined duration of all stalls in milliseconds. Only applies to React Native. This is computed by Relay.
   *
   * <p>Type: double
   */
  public static final String APP_VITALS_STALL_DURATION = "app.vitals.stall.duration";

  /**
   * The fraction of transaction duration during which the app was stalled, between 0.0 and 1.0. For example, 0.8 represents 80%. Only applies to React Native. This is computed by Relay.
   *
   * <p>Type: double
   */
  public static final String APP_VITALS_STALL_PERCENTAGE = "app.vitals.stall.percentage";

  /**
   * The duration of a cold app start in milliseconds
   *
   * <p>Type: double
   */
  public static final String APP_VITALS_START_COLD_VALUE = "app.vitals.start.cold.value";

  /**
   * Whether the app start was prewarmed.
   *
   * <p>Type: boolean
   */
  public static final String APP_VITALS_START_PREWARMED = "app.vitals.start.prewarmed";

  /**
   * The reason that triggered the app start.
   *
   * <p>Type: string
   */
  public static final String APP_VITALS_START_REASON = "app.vitals.start.reason";

  /**
   * The screen that is rendered when the app start is complete. This is the screen the user first sees and can interact with after launch. The absence of this attribute on the app start span indicates a background app start where no UI was rendered.
   *
   * <p>Type: string
   */
  public static final String APP_VITALS_START_SCREEN = "app.vitals.start.screen";

  /**
   * The type of app start, for example `cold` or `warm`
   *
   * <p>Type: string
   */
  public static final String APP_VITALS_START_TYPE = "app.vitals.start.type";

  /**
   * The duration of a warm app start in milliseconds
   *
   * <p>Type: double
   */
  public static final String APP_VITALS_START_WARM_VALUE = "app.vitals.start.warm.value";

  /**
   * The duration of time to full display in milliseconds
   *
   * <p>Type: double
   */
  public static final String APP_VITALS_TTFD_VALUE = "app.vitals.ttfd.value";

  /**
   * The duration of time to initial display in milliseconds
   *
   * <p>Type: double
   */
  public static final String APP_VITALS_TTID_VALUE = "app.vitals.ttid.value";

  /**
   * The duration of a cold app start in milliseconds
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #APP_VITALS_START_COLD_VALUE} (app.vitals.start.cold.value) instead - Replaced by app.vitals.start.cold.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String APP_START_COLD = "app_start_cold";

  /**
   * Mobile app start variant. Either cold or warm.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #APP_VITALS_START_TYPE} (app.vitals.start.type) instead - Replaced by app.vitals.start.type to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String APP_START_TYPE = "app_start_type";

  /**
   * The duration of a warm app start in milliseconds
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #APP_VITALS_START_WARM_VALUE} (app.vitals.start.warm.value) instead - Replaced by app.vitals.start.warm.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String APP_START_WARM = "app_start_warm";

  /**
   * Total number of blocking (stop-the-world) garbage collections performed by the Android Runtime
   *
   * <p>Type: integer
   */
  public static final String ART_GC_BLOCKING_COUNT = "art.gc.blocking_count";

  /**
   * Total time spent in blocking (stop-the-world) garbage collections by the Android Runtime, in milliseconds
   *
   * <p>Type: double
   */
  public static final String ART_GC_BLOCKING_TIME = "art.gc.blocking_time";

  /**
   * Total number of garbage collections triggered as a last resort before an OutOfMemoryError by the Android Runtime
   *
   * <p>Type: integer
   */
  public static final String ART_GC_PRE_OOME_COUNT = "art.gc.pre_oome_count";

  /**
   * Total number of garbage collections performed by the Android Runtime
   *
   * <p>Type: integer
   */
  public static final String ART_GC_TOTAL_COUNT = "art.gc.total_count";

  /**
   * Total time spent in garbage collection by the Android Runtime, in milliseconds
   *
   * <p>Type: double
   */
  public static final String ART_GC_TOTAL_TIME = "art.gc.total_time";

  /**
   * Total time threads spent waiting for garbage collection to complete in the Android Runtime, in milliseconds
   *
   * <p>Type: double
   */
  public static final String ART_GC_WAITING_TIME = "art.gc.waiting_time";

  /**
   * Free memory available to the process as reported by the Android Runtime, in bytes
   *
   * <p>Type: integer
   */
  public static final String ART_MEMORY_FREE = "art.memory.free";

  /**
   * Free memory available before a garbage collection would be triggered by the Android Runtime, in bytes
   *
   * <p>Type: integer
   */
  public static final String ART_MEMORY_FREE_UNTIL_GC = "art.memory.free_until_gc";

  /**
   * Free memory available before an OutOfMemoryError would be thrown by the Android Runtime, in bytes
   *
   * <p>Type: integer
   */
  public static final String ART_MEMORY_FREE_UNTIL_OOME = "art.memory.free_until_oome";

  /**
   * Maximum memory the process is allowed to use as reported by the Android Runtime, in bytes
   *
   * <p>Type: integer
   */
  public static final String ART_MEMORY_MAX = "art.memory.max";

  /**
   * Total memory currently allocated to the process by the Android Runtime, in bytes
   *
   * <p>Type: integer
   */
  public static final String ART_MEMORY_TOTAL = "art.memory.total";

  /**
   * The name of the CloudWatch Logs log group
   *
   * <p>Type: string
   */
  public static final String AWS_CLOUDWATCH_LOGS_LOG_GROUP = "aws.cloudwatch.logs.log_group";

  /**
   * The name of the CloudWatch Logs log stream
   *
   * <p>Type: string
   */
  public static final String AWS_CLOUDWATCH_LOGS_LOG_STREAM = "aws.cloudwatch.logs.log_stream";

  /**
   * The URL to the CloudWatch Logs log group
   *
   * <p>Type: string
   */
  public static final String AWS_CLOUDWATCH_LOGS_URL = "aws.cloudwatch.logs.url";

  /**
   * The JSON-serialized value of each item in the `AttributeDefinitions` request field.
   *
   * <p>Type: string[]
   */
  public static final String AWS_DYNAMODB_ATTRIBUTE_DEFINITIONS = "aws.dynamodb.attribute_definitions";

  /**
   * The value of the `AttributesToGet` request parameter.
   *
   * <p>Type: string[]
   */
  public static final String AWS_DYNAMODB_ATTRIBUTES_TO_GET = "aws.dynamodb.attributes_to_get";

  /**
   * The value of the `ConsistentRead` request parameter.
   *
   * <p>Type: boolean
   */
  public static final String AWS_DYNAMODB_CONSISTENT_READ = "aws.dynamodb.consistent_read";

  /**
   * The JSON-serialized value of each item in the `ConsumedCapacity` response field.
   *
   * <p>Type: string[]
   */
  public static final String AWS_DYNAMODB_CONSUMED_CAPACITY = "aws.dynamodb.consumed_capacity";

  /**
   * The value of the `Count` response parameter.
   *
   * <p>Type: integer
   */
  public static final String AWS_DYNAMODB_COUNT = "aws.dynamodb.count";

  /**
   * The value of the `ExclusiveStartTableName` request parameter.
   *
   * <p>Type: string
   */
  public static final String AWS_DYNAMODB_EXCLUSIVE_START_TABLE = "aws.dynamodb.exclusive_start_table";

  /**
   * The JSON-serialized value of each item in the `GlobalSecondaryIndexUpdates` request field.
   *
   * <p>Type: string[]
   */
  public static final String AWS_DYNAMODB_GLOBAL_SECONDARY_INDEX_UPDATES = "aws.dynamodb.global_secondary_index_updates";

  /**
   * The JSON-serialized value of each item of the `GlobalSecondaryIndexes` request field.
   *
   * <p>Type: string[]
   */
  public static final String AWS_DYNAMODB_GLOBAL_SECONDARY_INDEXES = "aws.dynamodb.global_secondary_indexes";

  /**
   * The value of the `IndexName` request parameter.
   *
   * <p>Type: string
   */
  public static final String AWS_DYNAMODB_INDEX_NAME = "aws.dynamodb.index_name";

  /**
   * The JSON-serialized value of the `ItemCollectionMetrics` response field.
   *
   * <p>Type: string
   */
  public static final String AWS_DYNAMODB_ITEM_COLLECTION_METRICS = "aws.dynamodb.item_collection_metrics";

  /**
   * The value of the `Limit` request parameter.
   *
   * <p>Type: integer
   */
  public static final String AWS_DYNAMODB_LIMIT = "aws.dynamodb.limit";

  /**
   * The JSON-serialized value of each item of the `LocalSecondaryIndexes` request field.
   *
   * <p>Type: string[]
   */
  public static final String AWS_DYNAMODB_LOCAL_SECONDARY_INDEXES = "aws.dynamodb.local_secondary_indexes";

  /**
   * The value of the `ProjectionExpression` request parameter.
   *
   * <p>Type: string
   */
  public static final String AWS_DYNAMODB_PROJECTION = "aws.dynamodb.projection";

  /**
   * The value of the `ProvisionedThroughput.ReadCapacityUnits` request parameter.
   *
   * <p>Type: double
   */
  public static final String AWS_DYNAMODB_PROVISIONED_READ_CAPACITY = "aws.dynamodb.provisioned_read_capacity";

  /**
   * The value of the `ProvisionedThroughput.WriteCapacityUnits` request parameter.
   *
   * <p>Type: double
   */
  public static final String AWS_DYNAMODB_PROVISIONED_WRITE_CAPACITY = "aws.dynamodb.provisioned_write_capacity";

  /**
   * The value of the `ScanIndexForward` request parameter.
   *
   * <p>Type: boolean
   */
  public static final String AWS_DYNAMODB_SCAN_FORWARD = "aws.dynamodb.scan_forward";

  /**
   * The value of the `ScannedCount` response parameter.
   *
   * <p>Type: integer
   */
  public static final String AWS_DYNAMODB_SCANNED_COUNT = "aws.dynamodb.scanned_count";

  /**
   * The value of the `Segment` request parameter.
   *
   * <p>Type: integer
   */
  public static final String AWS_DYNAMODB_SEGMENT = "aws.dynamodb.segment";

  /**
   * The value of the `Select` request parameter.
   *
   * <p>Type: string
   */
  public static final String AWS_DYNAMODB_SELECT = "aws.dynamodb.select";

  /**
   * The number of items in the `TableNames` response parameter.
   *
   * <p>Type: integer
   */
  public static final String AWS_DYNAMODB_TABLE_COUNT = "aws.dynamodb.table_count";

  /**
   * The keys in the `RequestItems` object field.
   *
   * <p>Type: string[]
   */
  public static final String AWS_DYNAMODB_TABLE_NAMES = "aws.dynamodb.table_names";

  /**
   * The value of the `TotalSegments` request parameter.
   *
   * <p>Type: integer
   */
  public static final String AWS_DYNAMODB_TOTAL_SEGMENTS = "aws.dynamodb.total_segments";

  /**
   * The AWS extended request ID as returned in the response headers.
   *
   * <p>Type: string
   */
  public static final String AWS_EXTENDED_REQUEST_ID = "aws.extended_request_id";

  /**
   * The name of the AWS Kinesis stream the request refers to.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #AWS_KINESIS_STREAM_NAME} (aws.kinesis.stream_name) instead - This attribute is being deprecated in favor of aws.kinesis.stream_name, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String _AWS_KINESIS_STREAM_NAME = "aws.kinesis.stream.name";

  /**
   * The name of the AWS Kinesis stream the request refers to.
   *
   * <p>Type: string
   */
  public static final String AWS_KINESIS_STREAM_NAME = "aws.kinesis.stream_name";

  /**
   * The AWS request ID as received by the Lambda function runtime
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #FAAS_INVOCATION_ID} (faas.invocation_id) instead - This attribute is being deprecated in favor of faas.invocation_id
   */
  @Deprecated
  public static final String AWS_LAMBDA_AWS_REQUEST_ID = "aws.lambda.aws_request_id";

  /**
   * The execution duration of the Lambda function invocation in milliseconds
   *
   * <p>Type: double
   */
  public static final String AWS_LAMBDA_EXECUTION_DURATION_IN_MILLIS = "aws.lambda.execution_duration_in_millis";

  /**
   * The name of the Lambda function
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #FAAS_NAME} (faas.name) instead - Use the OTel-aligned faas.name attribute instead
   */
  @Deprecated
  public static final String AWS_LAMBDA_FUNCTION_NAME = "aws.lambda.function_name";

  /**
   * The version of the Lambda function
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #FAAS_VERSION} (faas.version) instead - Use the OTel-aligned faas.version attribute instead
   */
  @Deprecated
  public static final String AWS_LAMBDA_FUNCTION_VERSION = "aws.lambda.function_version";

  /**
   * How AWS Lambda initialized the execution environment, as reported by AWS_LAMBDA_INITIALIZATION_TYPE.
   *
   * <p>Type: string
   */
  public static final String AWS_LAMBDA_INITIALIZATION_TYPE = "aws.lambda.initialization_type";

  /**
   * The full ARN of the Lambda function that was invoked
   *
   * <p>Type: string
   */
  public static final String AWS_LAMBDA_INVOKED_ARN = "aws.lambda.invoked_arn";

  /**
   * The full ARN of the Lambda function that was invoked
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #AWS_LAMBDA_INVOKED_ARN} (aws.lambda.invoked_arn) instead - This attribute is being deprecated in favor of aws.lambda.invoked_arn
   */
  @Deprecated
  public static final String AWS_LAMBDA_INVOKED_FUNCTION_ARN = "aws.lambda.invoked_function_arn";

  /**
   * The remaining time in milliseconds before the Lambda function times out
   *
   * <p>Type: double
   */
  public static final String AWS_LAMBDA_REMAINING_TIME_IN_MILLIS = "aws.lambda.remaining_time_in_millis";

  /**
   * The UUID of the [AWS Lambda EventSource Mapping](https://docs.aws.amazon.com/AWSCloudFormation/latest/UserGuide/aws-resource-lambda-eventsourcemapping.html). An event source is mapped to a lambda function. Its contents are read by Lambda and used to trigger a function. This isn't available in the lambda execution context or the lambda runtime environment. This is going to be populated by the AWS SDK for each language when that UUID is present. Some of these operations are Create/Delete/Get/List/Update EventSourceMapping.
   *
   * <p>Type: string
   */
  public static final String AWS_LAMBDA_RESOURCE_MAPPING_ID = "aws.lambda.resource_mapping.id";

  /**
   * The name of the AWS Lambda function that an AWS SDK call acts on.
   *
   * <p>Type: string
   */
  public static final String AWS_LAMBDA_TARGET_FUNCTION_NAME = "aws.lambda.target_function.name";

  /**
   * The name of the AWS Lambda Web Function endpoint that received the request, as reported by the lambda-web-endpoint-name request header.
   *
   * <p>Type: string
   */
  public static final String AWS_LAMBDA_WEB_ENDPOINT_NAME = "aws.lambda.web.endpoint_name";

  /**
   * The name(s) of the AWS log group(s) an application is writing to.
   *
   * <p>Type: string[]
   */
  public static final String AWS_LOG_GROUP_NAMES = "aws.log.group.names";

  /**
   * The name(s) of the AWS log stream(s) an application is writing to.
   *
   * <p>Type: string[]
   */
  public static final String AWS_LOG_STREAM_NAMES = "aws.log.stream.names";

  /**
   * The name of the API operation invoked on an AWS service.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #RPC_METHOD} (rpc.method) instead - This attribute is being deprecated in favor of rpc.method, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String AWS_OPERATION_NAME = "aws.operation_name";

  /**
   * The AWS extended request ID as returned in the response headers.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #AWS_EXTENDED_REQUEST_ID} (aws.extended_request_id) instead - This attribute is being deprecated in favor of aws.extended_request_id, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String AWS_REQUEST_EXTENDED_ID = "aws.request.extended_id";

  /**
   * The AWS request ID as returned in the response headers.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #AWS_REQUEST_ID} (aws.request_id) instead - This attribute is being deprecated in favor of aws.request_id, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String _AWS_REQUEST_ID = "aws.request.id";

  /**
   * The URL of the AWS API request.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead - This attribute is being deprecated in favor of url.full, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String AWS_REQUEST_URL = "aws.request.url";

  /**
   * The AWS request ID as returned in the response headers.
   *
   * <p>Type: string
   */
  public static final String AWS_REQUEST_ID = "aws.request_id";

  /**
   * The S3 bucket name the request refers to.
   *
   * <p>Type: string
   */
  public static final String AWS_S3_BUCKET = "aws.s3.bucket";

  /**
   * The source object (in the form bucket/key) for the copy operation.
   *
   * <p>Type: string
   */
  public static final String AWS_S3_COPY_SOURCE = "aws.s3.copy_source";

  /**
   * The JSON-serialized value of Delete request field, which specifies the objects to be deleted.
   *
   * <p>Type: string
   */
  public static final String AWS_S3_DELETE = "aws.s3.delete";

  /**
   * The S3 object key the request refers to. Corresponds to the --key parameter of the S3 API operations.
   *
   * <p>Type: string
   */
  public static final String AWS_S3_KEY = "aws.s3.key";

  /**
   * The part number of the part being uploaded in a multipart-upload operation. This is a positive integer between 1 and 10,000.
   *
   * <p>Type: integer
   */
  public static final String AWS_S3_PART_NUMBER = "aws.s3.part_number";

  /**
   * Upload ID that identifies the multipart upload.
   *
   * <p>Type: string
   */
  public static final String AWS_S3_UPLOAD_ID = "aws.s3.upload_id";

  /**
   * The ARN of the Secret stored in Secrets Manager.
   *
   * <p>Type: string
   */
  public static final String AWS_SECRETSMANAGER_SECRET_ARN = "aws.secretsmanager.secret.arn";

  /**
   * The name of the secret stored in AWS Secrets Manager.
   *
   * <p>Type: string
   */
  public static final String AWS_SECRETSMANAGER_SECRET_NAME = "aws.secretsmanager.secret.name";

  /**
   * The ARN of the AWS SNS Topic. An Amazon SNS topic is a logical access point that acts as a communication channel.
   *
   * <p>Type: string
   */
  public static final String AWS_SNS_TOPIC_ARN = "aws.sns.topic.arn";

  /**
   * The URL of the AWS SQS Queue. It’s a unique identifier for a queue in Amazon Simple Queue Service (SQS) and is used to access the queue and perform actions on it.
   *
   * <p>Type: string
   */
  public static final String AWS_SQS_QUEUE_URL = "aws.sqs.queue.url";

  /**
   * The ARN of the AWS Step Functions Activity.
   *
   * <p>Type: string
   */
  public static final String AWS_STEP_FUNCTIONS_ACTIVITY_ARN = "aws.step_functions.activity.arn";

  /**
   * The name of the AWS Step Functions activity.
   *
   * <p>Type: string
   */
  public static final String AWS_STEP_FUNCTIONS_ACTIVITY_NAME = "aws.step_functions.activity.name";

  /**
   * The ARN of the AWS Step Functions Execution.
   *
   * <p>Type: string
   */
  public static final String AWS_STEP_FUNCTIONS_EXECUTION_ARN = "aws.step_functions.execution.arn";

  /**
   * The ARN of the AWS Step Functions State Machine.
   *
   * <p>Type: string
   */
  public static final String AWS_STEP_FUNCTIONS_STATE_MACHINE_ARN = "aws.step_functions.state_machine.arn";

  /**
   * The name of the AWS Step Functions state machine.
   *
   * <p>Type: string
   */
  public static final String AWS_STEP_FUNCTIONS_STATE_MACHINE_NAME = "aws.step_functions.state_machine.name";

  /**
   * The geographical region the AWS resource is running
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #CLOUD_REGION} (cloud.region) instead
   */
  @Deprecated
  public static final String AWS_REGION = "aws_region";

  /**
   * Whether the main thread was blocked by the span.
   *
   * <p>Type: boolean
   */
  public static final String BLOCKED_MAIN_THREAD = "blocked_main_thread";

  /**
   * Which frame in the page's frame tree a back/forward cache not-restored reason originated from: the top document or a child frame.
   *
   * <p>Type: string
   */
  public static final String BROWSER_BFCACHE_FRAME = "browser.bfcache.frame";

  /**
   * The number of reported reasons a page was not restored from the back/forward cache on a back/forward navigation. 0 when the browser reported no reasons (e.g. non-Chromium browsers).
   *
   * <p>Type: integer
   */
  public static final String BROWSER_BFCACHE_NOT_RESTORED_REASON_COUNT = "browser.bfcache.not_restored_reason_count";

  /**
   * Whether a back/forward navigation was restored from the browser's back/forward cache (bfcache). 'hit' means the page was restored; 'miss' means it was reloaded.
   *
   * <p>Type: string
   */
  public static final String BROWSER_BFCACHE_OUTCOME = "browser.bfcache.outcome";

  /**
   * A browser-reported reason a page was not restored from the back/forward cache on a back/forward navigation, taken from the notRestoredReasons API. Reported per reason (a single miss can have several). Currently Chromium-only.
   *
   * <p>Type: string
   */
  public static final String BROWSER_BFCACHE_REASON = "browser.bfcache.reason";

  /**
   * The name of the browser.
   *
   * <p>Type: string
   */
  public static final String BROWSER_NAME = "browser.name";

  /**
   * The identifier of the navigation the measurement belongs to, incremented by the browser for each navigation within a page's lifetime.
   *
   * <p>Type: integer
   */
  public static final String BROWSER_NAVIGATION_ID = "browser.navigation.id";

  /**
   * The type of navigation the browser performed to arrive at the page the metrics were measured on.
   *
   * <p>Type: string
   */
  public static final String BROWSER_NAVIGATION_TYPE = "browser.navigation.type";

  /**
   * The type of paint timing entry reported by the browser.
   *
   * <p>Type: string
   */
  public static final String BROWSER_PAINT_TYPE = "browser.paint.type";

  /**
   * The time between initiating a navigation to a page and the browser activating the page
   *
   * <p>Type: double
   */
  public static final String BROWSER_PERFORMANCE_NAVIGATION_ACTIVATION_START = "browser.performance.navigation.activation_start";

  /**
   * The browser's performance.timeOrigin timestamp representing the time when the pageload was initiated
   *
   * <p>Type: double
   */
  public static final String BROWSER_PERFORMANCE_TIME_ORIGIN = "browser.performance.time_origin";

  /**
   * A browser report sent via reporting API..
   *
   * <p>Type: string
   */
  public static final String BROWSER_REPORT_TYPE = "browser.report.type";

  /**
   * How a script was called in the browser.
   *
   * <p>Type: string
   */
  public static final String BROWSER_SCRIPT_INVOKER = "browser.script.invoker";

  /**
   * Browser script entry point type.
   *
   * <p>Type: string
   */
  public static final String BROWSER_SCRIPT_INVOKER_TYPE = "browser.script.invoker_type";

  /**
   * A number representing the script character position of the script.
   *
   * <p>Type: integer
   */
  public static final String BROWSER_SCRIPT_SOURCE_CHAR_POSITION = "browser.script.source_char_position";

  /**
   * The version of the browser.
   *
   * <p>Type: string
   */
  public static final String BROWSER_VERSION = "browser.version";

  /**
   * The event that caused the SDK to report CLS (pagehide or navigation)
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - The JavaScript SDK stopped setting this in v11. With per-navigation web vitals, web-vitals decides when the CLS value is final, so there is no report event to record. No replacement.
   */
  @Deprecated
  public static final String BROWSER_WEB_VITAL_CLS_REPORT_EVENT = "browser.web_vital.cls.report_event";

  /**
   * The HTML elements or components responsible for the layout shift. &lt;key&gt; is a numeric index from 1 to N
   *
   * <p>Type: string
   */
  public static final String BROWSER_WEB_VITAL_CLS_SOURCE_KEY = "browser.web_vital.cls.source.<key>";

  /**
   * Base key for {@link #BROWSER_WEB_VITAL_CLS_SOURCE_KEY}. Use with a dynamic suffix, e.g. {@code BROWSER_WEB_VITAL_CLS_SOURCE_KEY_BASE + "." + key}.
   */
  public static final String BROWSER_WEB_VITAL_CLS_SOURCE_KEY_BASE = "browser.web_vital.cls.source";

  /**
   * The value of the recorded Cumulative Layout Shift (CLS) web vital
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_CLS_VALUE = "browser.web_vital.cls.value";

  /**
   * The time it takes for the browser to render the first piece of meaningful content on the screen
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_FCP_VALUE = "browser.web_vital.fcp.value";

  /**
   * The time in milliseconds it takes for the browser to render the first pixel on the screen
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_FP_VALUE = "browser.web_vital.fp.value";

  /**
   * The time between the user interacting with the page and the browser starting to run the event handlers, for the interaction INP was reported on, in milliseconds
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_INP_INPUT_DELAY = "browser.web_vital.inp.input_delay";

  /**
   * The kind of user interaction INP was reported on
   *
   * <p>Type: string
   */
  public static final String BROWSER_WEB_VITAL_INP_INTERACTION_TYPE = "browser.web_vital.inp.interaction_type";

  /**
   * The time between the event handlers finishing and the browser presenting the next frame, for the interaction INP was reported on, in milliseconds
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_INP_PRESENTATION_DELAY = "browser.web_vital.inp.presentation_delay";

  /**
   * The time it took the event handlers to run, for the interaction INP was reported on, in milliseconds
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_INP_PROCESSING_DURATION = "browser.web_vital.inp.processing_duration";

  /**
   * The HTML element selector or component name of the element the user interacted with, for the interaction INP was reported on
   *
   * <p>Type: string
   */
  public static final String BROWSER_WEB_VITAL_INP_TARGET = "browser.web_vital.inp.target";

  /**
   * The value of the recorded Interaction to Next Paint (INP) web vital
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_INP_VALUE = "browser.web_vital.inp.value";

  /**
   * The HTML element selector or component name for which LCP was reported
   *
   * <p>Type: string
   */
  public static final String BROWSER_WEB_VITAL_LCP_ELEMENT = "browser.web_vital.lcp.element";

  /**
   * The time between the LCP resource finishing loading and the LCP element being rendered, in milliseconds
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_LCP_ELEMENT_RENDER_DELAY = "browser.web_vital.lcp.element_render_delay";

  /**
   * The id of the dom element responsible for the largest contentful paint
   *
   * <p>Type: string
   */
  public static final String BROWSER_WEB_VITAL_LCP_ID = "browser.web_vital.lcp.id";

  /**
   * The time it took for the LCP element to be loaded
   *
   * <p>Type: integer
   */
  public static final String BROWSER_WEB_VITAL_LCP_LOAD_TIME = "browser.web_vital.lcp.load_time";

  /**
   * The time it took for the LCP element to be rendered
   *
   * <p>Type: integer
   */
  public static final String BROWSER_WEB_VITAL_LCP_RENDER_TIME = "browser.web_vital.lcp.render_time";

  /**
   * The event that caused the SDK to report LCP (pagehide or navigation)
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - The JavaScript SDK stopped setting this in v11. With per-navigation web vitals, web-vitals decides when the LCP value is final, so there is no report event to record. No replacement.
   */
  @Deprecated
  public static final String BROWSER_WEB_VITAL_LCP_REPORT_EVENT = "browser.web_vital.lcp.report_event";

  /**
   * The time between the first byte of the document arriving and the browser starting to load the LCP resource, in milliseconds
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_LCP_RESOURCE_LOAD_DELAY = "browser.web_vital.lcp.resource_load_delay";

  /**
   * The time it took to load the LCP resource, in milliseconds
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_LCP_RESOURCE_LOAD_DURATION = "browser.web_vital.lcp.resource_load_duration";

  /**
   * The size of the largest contentful paint element
   *
   * <p>Type: integer
   */
  public static final String BROWSER_WEB_VITAL_LCP_SIZE = "browser.web_vital.lcp.size";

  /**
   * The url of the dom element responsible for the largest contentful paint
   *
   * <p>Type: string
   */
  public static final String BROWSER_WEB_VITAL_LCP_URL = "browser.web_vital.lcp.url";

  /**
   * The value of the recorded Largest Contentful Paint (LCP) web vital
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_LCP_VALUE = "browser.web_vital.lcp.value";

  /**
   * The time it takes for the server to process the initial request and send the first byte of a response to the user's browser
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_TTFB_REQUEST_TIME = "browser.web_vital.ttfb.request_time";

  /**
   * The value of the recorded Time To First Byte (TTFB) web vital in Milliseconds
   *
   * <p>Type: double
   */
  public static final String BROWSER_WEB_VITAL_TTFB_VALUE = "browser.web_vital.ttfb.value";

  /**
   * If the cache was hit during this span.
   *
   * <p>Type: boolean
   */
  public static final String CACHE_HIT = "cache.hit";

  /**
   * The age of the cache entry in seconds, measured at read time.
   *
   * <p>Type: integer
   */
  public static final String CACHE_ITEM_AGE = "cache.item_age";

  /**
   * The size of the requested item in the cache. In bytes.
   *
   * <p>Type: integer
   */
  public static final String CACHE_ITEM_SIZE = "cache.item_size";

  /**
   * The key of the cache accessed.
   *
   * <p>Type: string[]
   */
  public static final String CACHE_KEY = "cache.key";

  /**
   * The operation being performed on the cache.
   *
   * <p>Type: string
   */
  public static final String CACHE_OPERATION = "cache.operation";

  /**
   * The tags attached to the cache entry. Tags group entries so a cache can invalidate them together.
   *
   * <p>Type: string[]
   */
  public static final String CACHE_TAGS = "cache.tags";

  /**
   * The TTL (maximum lifetime) of the cache entry in seconds
   *
   * <p>Type: integer
   */
  public static final String CACHE_TTL = "cache.ttl";

  /**
   * If the cache operation resulted in a write to the cache.
   *
   * <p>Type: boolean
   */
  public static final String CACHE_WRITE = "cache.write";

  /**
   * The channel name that is being used.
   *
   * <p>Type: string
   */
  public static final String CHANNEL = "channel";

  /**
   * Client address - domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string
   */
  public static final String CLIENT_ADDRESS = "client.address";

  /**
   * Autonomous system number (ASN) associated with the client IP address.
   *
   * <p>Type: integer
   */
  public static final String CLIENT_AS_NUMBER = "client.as.number";

  /**
   * The name of the organization associated with the autonomous system of the client IP address.
   *
   * <p>Type: string
   */
  public static final String CLIENT_AS_ORGANIZATION = "client.as.organization";

  /**
   * Client port number.
   *
   * <p>Type: integer
   */
  public static final String CLIENT_PORT = "client.port";

  /**
   * The cloud account ID the resource is assigned to
   *
   * <p>Type: string
   */
  public static final String CLOUD_ACCOUNT_ID = "cloud.account.id";

  /**
   * Cloud regions often have multiple, isolated locations known as zones to increase availability
   *
   * <p>Type: string
   */
  public static final String CLOUD_AVAILABILITY_ZONE = "cloud.availability_zone";

  /**
   * The cloud platform in use
   *
   * <p>Type: string
   */
  public static final String CLOUD_PLATFORM = "cloud.platform";

  /**
   * Name of the cloud provider
   *
   * <p>Type: string
   */
  public static final String CLOUD_PROVIDER = "cloud.provider";

  /**
   * The geographical region the resource is running
   *
   * <p>Type: string
   */
  public static final String CLOUD_REGION = "cloud.region";

  /**
   * Cloud provider-specific native identifier of the monitored cloud resource
   *
   * <p>Type: string
   */
  public static final String CLOUD_RESOURCE_ID = "cloud.resource_id";

  /**
   * The duration of a Cloudflare D1 operation.
   *
   * <p>Type: integer
   */
  public static final String CLOUDFLARE_D1_DURATION = "cloudflare.d1.duration";

  /**
   * The type of query executed in a Cloudflare D1 operation
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_OPERATION_NAME} (db.operation.name) instead
   */
  @Deprecated
  public static final String CLOUDFLARE_D1_QUERY_TYPE = "cloudflare.d1.query_type";

  /**
   * The number of rows read in a Cloudflare D1 operation.
   *
   * <p>Type: integer
   */
  public static final String CLOUDFLARE_D1_ROWS_READ = "cloudflare.d1.rows_read";

  /**
   * The number of rows written in a Cloudflare D1 operation.
   *
   * <p>Type: integer
   */
  public static final String CLOUDFLARE_D1_ROWS_WRITTEN = "cloudflare.d1.rows_written";

  /**
   * The number of bound parameters passed to the SQL exec call.
   *
   * <p>Type: integer
   */
  public static final String CLOUDFLARE_DURABLE_OBJECT_QUERY_BINDINGS = "cloudflare.durable_object.query.bindings";

  /**
   * The number of rows read by a Cloudflare Durable Object SQL operation.
   *
   * <p>Type: integer
   */
  public static final String CLOUDFLARE_DURABLE_OBJECT_RESPONSE_ROWS_READ = "cloudflare.durable_object.response.rows_read";

  /**
   * The number of rows written by a Cloudflare Durable Object SQL operation.
   *
   * <p>Type: integer
   */
  public static final String CLOUDFLARE_DURABLE_OBJECT_RESPONSE_ROWS_WRITTEN = "cloudflare.durable_object.response.rows_written";

  /**
   * The name of the Cloudflare R2 bucket binding
   *
   * <p>Type: string
   */
  public static final String CLOUDFLARE_R2_BUCKET = "cloudflare.r2.bucket";

  /**
   * The R2 API operation being performed
   *
   * <p>Type: string
   */
  public static final String CLOUDFLARE_R2_OPERATION = "cloudflare.r2.operation";

  /**
   * The delimiter used to group objects in an R2 list operation
   *
   * <p>Type: string
   */
  public static final String CLOUDFLARE_R2_REQUEST_DELIMITER = "cloudflare.r2.request.delimiter";

  /**
   * The object key used in the R2 operation
   *
   * <p>Type: string
   */
  public static final String CLOUDFLARE_R2_REQUEST_KEY = "cloudflare.r2.request.key";

  /**
   * The part number in a multipart upload operation
   *
   * <p>Type: integer
   */
  public static final String CLOUDFLARE_R2_REQUEST_PART_NUMBER = "cloudflare.r2.request.part_number";

  /**
   * The prefix used to filter objects in an R2 list operation
   *
   * <p>Type: string
   */
  public static final String CLOUDFLARE_R2_REQUEST_PREFIX = "cloudflare.r2.request.prefix";

  /**
   * The current attempt number for a Cloudflare Workflow step
   *
   * <p>Type: integer
   */
  public static final String CLOUDFLARE_WORKFLOW_ATTEMPT = "cloudflare.workflow.attempt";

  /**
   * The backoff strategy for Cloudflare Workflow step retries
   *
   * <p>Type: string
   */
  public static final String CLOUDFLARE_WORKFLOW_RETRIES_BACKOFF = "cloudflare.workflow.retries.backoff";

  /**
   * The delay between Cloudflare Workflow step retries
   *
   * <p>Type: string
   */
  public static final String CLOUDFLARE_WORKFLOW_RETRIES_DELAY = "cloudflare.workflow.retries.delay";

  /**
   * The maximum number of retries for a Cloudflare Workflow step
   *
   * <p>Type: integer
   */
  public static final String CLOUDFLARE_WORKFLOW_RETRIES_LIMIT = "cloudflare.workflow.retries.limit";

  /**
   * The timeout duration for a Cloudflare Workflow step
   *
   * <p>Type: string
   */
  public static final String CLOUDFLARE_WORKFLOW_TIMEOUT = "cloudflare.workflow.timeout";

  /**
   * The HTML elements or components responsible for the layout shift. &lt;key&gt; is a numeric index from 1 to N
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_CLS_SOURCE_KEY} (browser.web_vital.cls.source.&lt;key&gt;) instead - The CLS source is now recorded as a browser.web_vital.cls.source.&lt;key&gt; attribute.
   */
  @Deprecated
  public static final String CLS_SOURCE_KEY = "cls.source.<key>";

  /**
   * Base key for {@link #CLS_SOURCE_KEY}. Use with a dynamic suffix, e.g. {@code CLS_SOURCE_KEY_BASE + "." + key}.
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_CLS_SOURCE_KEY_BASE} (browser.web_vital.cls.source) instead - The CLS source is now recorded as a browser.web_vital.cls.source.&lt;key&gt; attribute.
   */
  @Deprecated
  public static final String CLS_SOURCE_KEY_BASE = "cls.source";

  /**
   * The value of the recorded Cumulative Layout Shift (CLS) web vital
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_CLS_VALUE} (browser.web_vital.cls.value) instead - The CLS web vital is now recorded as a browser.web_vital.cls.value attribute.
   */
  @Deprecated
  public static final String CLS = "cls";

  /**
   * The source code file name that identifies the code unit as uniquely as possible (preferably an absolute file path).
   *
   * <p>Type: string
   */
  public static final String CODE_FILE_PATH = "code.file.path";

  /**
   * The source code file name that identifies the code unit as uniquely as possible (preferably an absolute file path).
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #CODE_FILE_PATH} (code.file.path) instead
   */
  @Deprecated
  public static final String CODE_FILEPATH = "code.filepath";

  /**
   * The method or function name, or equivalent (usually rightmost part of the code unit's name).
   *
   * <p>Type: string
   */
  public static final String CODE_FUNCTION = "code.function";

  /**
   * The method or function fully-qualified name without arguments.
   *
   * <p>Type: string
   */
  public static final String CODE_FUNCTION_NAME = "code.function.name";

  /**
   * The line number in code.filepath best representing the operation. It SHOULD point within the code unit named in code.function
   *
   * <p>Type: integer
   */
  public static final String CODE_LINE_NUMBER = "code.line.number";

  /**
   * The line number in code.filepath best representing the operation. It SHOULD point within the code unit named in code.function
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #CODE_LINE_NUMBER} (code.line.number) instead
   */
  @Deprecated
  public static final String CODE_LINENO = "code.lineno";

  /**
   * The 'namespace' within which code.function is defined. Usually the qualified class or module name, such that code.namespace + some separator + code.function form a unique identifier for the code unit.
   *
   * <p>Type: string
   */
  public static final String CODE_NAMESPACE = "code.namespace";

  /**
   * Status code of the RPC returned by the RPC server or generated by the client.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #RPC_RESPONSE_STATUS_CODE} (rpc.response.status_code) instead
   */
  @Deprecated
  public static final String CODE = "code";

  /**
   * Specifies the estimated effective round-trip time of the current connection, in milliseconds.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #NETWORK_CONNECTION_RTT} (network.connection.rtt) instead - Old attribute name (no official namespace), to be replaced with network.connection.rtt for span-first future
   */
  @Deprecated
  public static final String CONNECTION_RTT = "connection.rtt";

  /**
   * Specifies the type of the current connection (e.g. wifi, ethernet, cellular , etc).
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_CONNECTION_TYPE} (network.connection.type) instead - Old namespace-less attribute, to be replaced with network.connection.type for span-first future
   */
  @Deprecated
  public static final String CONNECTIONTYPE = "connectionType";

  /**
   * The calendar system used by the culture.
   *
   * <p>Type: string
   */
  public static final String CULTURE_CALENDAR = "culture.calendar";

  /**
   * Human readable name of the culture.
   *
   * <p>Type: string
   */
  public static final String CULTURE_DISPLAY_NAME = "culture.display_name";

  /**
   * Whether the culture uses 24-hour time format.
   *
   * <p>Type: boolean
   */
  public static final String CULTURE_IS_24_HOUR_FORMAT = "culture.is_24_hour_format";

  /**
   * The locale identifier following RFC 4646.
   *
   * <p>Type: string
   */
  public static final String CULTURE_LOCALE = "culture.locale";

  /**
   * The timezone of the culture, as a geographic timezone identifier.
   *
   * <p>Type: string
   */
  public static final String CULTURE_TIMEZONE = "culture.timezone";

  /**
   * The name of a collection (table, container) within the database.
   *
   * <p>Type: string
   */
  public static final String DB_COLLECTION_NAME = "db.collection.name";

  /**
   * The connection string used to connect to the database.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The connection is described by server.address and server.port instead, so the value cannot be copied to a single replacement attribute.
   */
  @Deprecated
  public static final String DB_CONNECTION_STRING = "db.connection_string";

  /**
   * The name of the driver used for the database connection.
   *
   * <p>Type: string
   */
  public static final String DB_DRIVER_NAME = "db.driver.name";

  /**
   * The MongoDB collection being accessed.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_COLLECTION_NAME} (db.collection.name) instead - This attribute is being deprecated in favor of db.collection.name, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String DB_MONGODB_COLLECTION = "db.mongodb.collection";

  /**
   * The name of the database being accessed.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_NAMESPACE} (db.namespace) instead
   */
  @Deprecated
  public static final String DB_NAME = "db.name";

  /**
   * The name of the database being accessed.
   *
   * <p>Type: string
   */
  public static final String DB_NAMESPACE = "db.namespace";

  /**
   * The name of the operation being executed.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_OPERATION_NAME} (db.operation.name) instead
   */
  @Deprecated
  public static final String DB_OPERATION = "db.operation";

  /**
   * The number of queries included in a batch operation. Operations are only considered batches when they contain two or more operations, and so db.operation.batch.size SHOULD never be 1.
   *
   * <p>Type: integer
   */
  public static final String DB_OPERATION_BATCH_SIZE = "db.operation.batch.size";

  /**
   * The name of the operation being executed.
   *
   * <p>Type: string
   */
  public static final String DB_OPERATION_NAME = "db.operation.name";

  /**
   * The query bindings for a database request.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_QUERY_PARAMETER_KEY} (db.query.parameter.&lt;key&gt;) instead - Instead of adding every binding in the db.params attribute, add them as individual entries with db.query.parameter.&lt;key&gt;.
   */
  @Deprecated
  public static final String DB_PARAMS = "db.params";

  /**
   * A query parameter used in db.query.text, with &lt;key&gt; being the parameter name, and the attribute value being a string representation of the parameter value.
   *
   * <p>Type: string
   */
  public static final String DB_QUERY_PARAMETER_KEY = "db.query.parameter.<key>";

  /**
   * Base key for {@link #DB_QUERY_PARAMETER_KEY}. Use with a dynamic suffix, e.g. {@code DB_QUERY_PARAMETER_KEY_BASE + "." + key}.
   */
  public static final String DB_QUERY_PARAMETER_KEY_BASE = "db.query.parameter";

  /**
   * A shortened representation of operation(s) in the full query. This attribute must be low-cardinality and should only contain the operation table names.
   *
   * <p>Type: string
   */
  public static final String DB_QUERY_SUMMARY = "db.query.summary";

  /**
   * The database parameterized query being executed. Any parameter values (filters, insertion values, etc) should be replaced with parameter placeholders. If applicable, use `db.query.parameter.&lt;key&gt;` to add the parameter value.
   *
   * <p>Type: string
   */
  public static final String DB_QUERY_TEXT = "db.query.text";

  /**
   * The redis connection name.
   *
   * <p>Type: string
   */
  public static final String DB_REDIS_CONNECTION = "db.redis.connection";

  /**
   * The key the Redis command is operating on.
   *
   * <p>Type: string
   */
  public static final String DB_REDIS_KEY = "db.redis.key";

  /**
   * The array of command parameters given to a redis command.
   *
   * <p>Type: string[]
   */
  public static final String DB_REDIS_PARAMETERS = "db.redis.parameters";

  /**
   * The number of rows returned by the database operation.
   *
   * <p>Type: integer
   */
  public static final String DB_RESPONSE_RETURNED_ROWS = "db.response.returned_rows";

  /**
   * Database response status code. The status code returned by the database. Usually it represents an error code, but may also represent partial success, warning, or differentiate between various types of successful outcomes.
   *
   * <p>Type: string
   */
  public static final String DB_RESPONSE_STATUS_CODE = "db.response.status_code";

  /**
   * The array of query bindings.
   *
   * <p>Type: string[]
   *
   * @deprecated Use {@link #DB_QUERY_PARAMETER_KEY} (db.query.parameter.&lt;key&gt;) instead - Instead of adding every binding in the db.sql.bindings attribute, add them as individual entries with db.query.parameter.&lt;key&gt;.
   */
  @Deprecated
  public static final String DB_SQL_BINDINGS = "db.sql.bindings";

  /**
   * The database statement being executed.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_QUERY_TEXT} (db.query.text) instead - While this attribute never specifically required parameterization, the replacement, db.query.text, does.
   */
  @Deprecated
  public static final String DB_STATEMENT = "db.statement";

  /**
   * The name of a stored procedure being called.
   *
   * <p>Type: string
   */
  public static final String DB_STORED_PROCEDURE_NAME = "db.stored_procedure.name";

  /**
   * An identifier for the database management system (DBMS) product being used. See [OpenTelemetry docs](https://github.com/open-telemetry/semantic-conventions/blob/main/docs/database/database-spans.md#notes-and-well-known-identifiers-for-dbsystem) for a list of well-known identifiers.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_SYSTEM_NAME} (db.system.name) instead
   */
  @Deprecated
  public static final String DB_SYSTEM = "db.system";

  /**
   * An identifier for the database management system (DBMS) product being used. See [OpenTelemetry docs](https://github.com/open-telemetry/semantic-conventions/blob/main/docs/database/database-spans.md#notes-and-well-known-identifiers-for-dbsystem) for a list of well-known identifiers.
   *
   * <p>Type: string
   */
  public static final String DB_SYSTEM_NAME = "db.system.name";

  /**
   * The database user.
   *
   * <p>Type: string
   */
  public static final String DB_USER = "db.user";

  /**
   * The CPU architectures of the device.
   *
   * <p>Type: string[]
   */
  public static final String DEVICE_ARCHS = "device.archs";

  /**
   * The battery level of the device as a percentage (0-100).
   *
   * <p>Type: double
   */
  public static final String DEVICE_BATTERY_LEVEL = "device.battery_level";

  /**
   * The battery temperature of the device in Celsius.
   *
   * <p>Type: double
   */
  public static final String DEVICE_BATTERY_TEMPERATURE = "device.battery_temperature";

  /**
   * A formatted UTC timestamp when the system was booted.
   *
   * <p>Type: string
   */
  public static final String DEVICE_BOOT_TIME = "device.boot_time";

  /**
   * The brand of the device.
   *
   * <p>Type: string
   */
  public static final String DEVICE_BRAND = "device.brand";

  /**
   * Whether the device was charging or not.
   *
   * <p>Type: boolean
   */
  public static final String DEVICE_CHARGING = "device.charging";

  /**
   * The chipset of the device.
   *
   * <p>Type: string
   */
  public static final String DEVICE_CHIPSET = "device.chipset";

  /**
   * The classification of the device. For example, `low`, `medium`, or `high`. Typically inferred by Relay - SDKs generally do not need to set this directly.
   *
   * <p>Type: string
   */
  public static final String DEVICE_CLASS = "device.class";

  /**
   * The internet connection type currently being used by the device.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_CONNECTION_TYPE} (network.connection.type) instead - This attribute is being deprecated in favor of network.connection.type
   */
  @Deprecated
  public static final String DEVICE_CONNECTION_TYPE = "device.connection_type";

  /**
   * A description of the CPU of the device.
   *
   * <p>Type: string
   */
  public static final String DEVICE_CPU_DESCRIPTION = "device.cpu_description";

  /**
   * External storage free size in bytes.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_EXTERNAL_FREE_STORAGE = "device.external_free_storage";

  /**
   * External storage total size in bytes.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_EXTERNAL_STORAGE_SIZE = "device.external_storage_size";

  /**
   * The family of the device.
   *
   * <p>Type: string
   */
  public static final String DEVICE_FAMILY = "device.family";

  /**
   * Free system memory in bytes.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_FREE_MEMORY = "device.free_memory";

  /**
   * Free device storage in bytes.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_FREE_STORAGE = "device.free_storage";

  /**
   * Unique device identifier.
   *
   * <p>Type: string
   */
  public static final String DEVICE_ID = "device.id";

  /**
   * The locale of the device.
   *
   * <p>Type: string
   */
  public static final String DEVICE_LOCALE = "device.locale";

  /**
   * Whether the device was low on memory.
   *
   * <p>Type: boolean
   */
  public static final String DEVICE_LOW_MEMORY = "device.low_memory";

  /**
   * Whether the device is in Low Power Mode.
   *
   * <p>Type: boolean
   */
  public static final String DEVICE_LOW_POWER_MODE = "device.low_power_mode";

  /**
   * The manufacturer of the device.
   *
   * <p>Type: string
   */
  public static final String DEVICE_MANUFACTURER = "device.manufacturer";

  /**
   * The estimated total memory capacity of the device, only a rough estimation in gigabytes. Browsers report estimations in buckets of powers of 2, mostly capped at 8 GB
   *
   * <p>Type: integer
   */
  public static final String DEVICE_MEMORY_ESTIMATED_CAPACITY = "device.memory.estimated_capacity";

  /**
   * Total system memory available in bytes.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_MEMORY_SIZE = "device.memory_size";

  /**
   * The model of the device.
   *
   * <p>Type: string
   */
  public static final String DEVICE_MODEL = "device.model";

  /**
   * An internal hardware revision to identify the device exactly.
   *
   * <p>Type: string
   */
  public static final String DEVICE_MODEL_ID = "device.model_id";

  /**
   * The user-assigned name of the mobile device.
   *
   * <p>Type: string
   */
  public static final String DEVICE_NAME = "device.name";

  /**
   * Whether the device was online or not.
   *
   * <p>Type: boolean
   */
  public static final String DEVICE_ONLINE = "device.online";

  /**
   * The orientation of the device, either "portrait" or "landscape".
   *
   * <p>Type: string
   */
  public static final String DEVICE_ORIENTATION = "device.orientation";

  /**
   * Number of "logical processors".
   *
   * <p>Type: integer
   */
  public static final String DEVICE_PROCESSOR_COUNT = "device.processor_count";

  /**
   * Processor frequency in MHz.
   *
   * <p>Type: double
   */
  public static final String DEVICE_PROCESSOR_FREQUENCY = "device.processor_frequency";

  /**
   * The screen density of the device.
   *
   * <p>Type: double
   */
  public static final String DEVICE_SCREEN_DENSITY = "device.screen_density";

  /**
   * The screen density in dots-per-inch (DPI) of the device.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_SCREEN_DPI = "device.screen_dpi";

  /**
   * The height of the device screen in pixels.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_SCREEN_HEIGHT_PIXELS = "device.screen_height_pixels";

  /**
   * The width of the device screen in pixels.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_SCREEN_WIDTH_PIXELS = "device.screen_width_pixels";

  /**
   * Whether the device is a simulator or an actual device.
   *
   * <p>Type: boolean
   */
  public static final String DEVICE_SIMULATOR = "device.simulator";

  /**
   * Total device storage in bytes.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_STORAGE_SIZE = "device.storage_size";

  /**
   * The thermal state of the device. Based on Apple's `ProcessInfo.ThermalState` enum.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `nominal`<br>
   * - `fair`<br>
   * - `serious`<br>
   * - `critical`
   */
  public static final String DEVICE_THERMAL_STATE = "device.thermal_state";

  /**
   * The timezone of the device.
   *
   * <p>Type: string
   */
  public static final String DEVICE_TIMEZONE = "device.timezone";

  /**
   * Memory usable for the app in bytes.
   *
   * <p>Type: integer
   */
  public static final String DEVICE_USABLE_MEMORY = "device.usable_memory";

  /**
   * The estimated total memory capacity of the device, only a rough estimation in gigabytes.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_MEMORY_ESTIMATED_CAPACITY} (device.memory.estimated_capacity) instead - Old namespace-less attribute, to be replaced with device.memory.estimated_capacity for span-first future
   */
  @Deprecated
  public static final String DEVICEMEMORY = "deviceMemory";

  /**
   * The sentry dist.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_DIST} (sentry.dist) instead - This attribute is being deprecated in favor of sentry.dist.
   */
  @Deprecated
  public static final String DIST = "dist";

  /**
   * The fully qualified name of a function used in a Django context.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #CODE_FUNCTION_NAME} (code.function.name) instead - This attribute is being deprecated in favor of code.function.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String DJANGO_FUNCTION_NAME = "django.function_name";

  /**
   * The name of the Django middleware.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MIDDLEWARE_NAME} (middleware.name) instead - This attribute is being deprecated in favor of middleware.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String DJANGO_MIDDLEWARE_NAME = "django.middleware_name";

  /**
   * Specifies the estimated effective type of the current connection (e.g. slow-2g, 2g, 3g, 4g).
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_CONNECTION_EFFECTIVE_TYPE} (network.connection.effective_type) instead - Old namespace-less attribute, to be replaced with network.connection.effective_type for span-first future
   */
  @Deprecated
  public static final String EFFECTIVECONNECTIONTYPE = "effectiveConnectionType";

  /**
   * The sentry environment.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_ENVIRONMENT} (sentry.environment) instead
   */
  @Deprecated
  public static final String ENVIRONMENT = "environment";

  /**
   * Describes a class of error the operation ended with.
   *
   * <p>Type: string
   */
  public static final String ERROR_TYPE = "error.type";

  /**
   * The unique identifier for this event (log record)
   *
   * <p>Type: integer
   */
  public static final String EVENT_ID = "event.id";

  /**
   * The name that uniquely identifies this event (log record)
   *
   * <p>Type: string
   */
  public static final String EVENT_NAME = "event.name";

  /**
   * SHOULD be set to true if the exception event is recorded at a point where it is known that the exception is escaping the scope of the span.
   *
   * <p>Type: boolean
   */
  public static final String EXCEPTION_ESCAPED = "exception.escaped";

  /**
   * The error message.
   *
   * <p>Type: string
   */
  public static final String EXCEPTION_MESSAGE = "exception.message";

  /**
   * A stacktrace as a string in the natural representation for the language runtime. The representation is to be determined and documented by each language SIG.
   *
   * <p>Type: string
   */
  public static final String EXCEPTION_STACKTRACE = "exception.stacktrace";

  /**
   * The type of the exception (its fully-qualified class name, if applicable). The dynamic type of the exception should be preferred over the static type in languages that support it.
   *
   * <p>Type: string
   */
  public static final String EXCEPTION_TYPE = "exception.type";

  /**
   * A boolean that is true if the serverless function is executed for the first time (aka cold-start).
   *
   * <p>Type: boolean
   */
  public static final String FAAS_COLDSTART = "faas.coldstart";

  /**
   * A string containing the schedule period as Cron Expression.
   *
   * <p>Type: string
   */
  public static final String FAAS_CRON = "faas.cron";

  /**
   * The name of the source on which the triggering operation was performed. For example, in Cloud Storage or S3 corresponds to the bucket name, and in Cosmos DB to the database name.
   *
   * <p>Type: string
   */
  public static final String FAAS_DOCUMENT_COLLECTION = "faas.document.collection";

  /**
   * The document name/table subjected to the operation. For example, in Cloud Storage or S3 is the name of the file, and in Cosmos DB the table name.
   *
   * <p>Type: string
   */
  public static final String FAAS_DOCUMENT_NAME = "faas.document.name";

  /**
   * Describes the type of the operation that was performed on the data.
   *
   * <p>Type: string
   */
  public static final String FAAS_DOCUMENT_OPERATION = "faas.document.operation";

  /**
   * A string containing the time when the data was accessed in the ISO 8601 format expressed in UTC.
   *
   * <p>Type: string
   */
  public static final String FAAS_DOCUMENT_TIME = "faas.document.time";

  /**
   * The duration a function took to run, in milliseconds.
   *
   * <p>Type: integer
   */
  public static final String FAAS_DURATION_IN_MS = "faas.duration_in_ms";

  /**
   * The code that's run when the cloud provider invokes your function.
   *
   * <p>Type: string
   */
  public static final String FAAS_ENTRY_POINT = "faas.entry_point";

  /**
   * The execution ID of the current function execution.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #FAAS_INVOCATION_ID} (faas.invocation_id) instead - This attribute is being deprecated in favor of faas.invocation_id, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String FAAS_EXECUTION = "faas.execution";

  /**
   * The unique ID of the single function that this runtime instance executes.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #CLOUD_RESOURCE_ID} (cloud.resource_id) instead - This attribute is being deprecated in favor of cloud.resource_id, which is the OTel-aligned replacement (renamed in OTel semantic conventions v1.19.0).
   */
  @Deprecated
  public static final String FAAS_ID = "faas.id";

  /**
   * The Service Account (GCP), IAM Execution Role (AWS), or Managed Identity (Azure) used by the serverless function when interacting with other cloud services
   *
   * <p>Type: string
   */
  public static final String FAAS_IDENTITY = "faas.identity";

  /**
   * The execution environment ID as a string, that will be potentially reused for other invocations to the same function/function version.
   *
   * <p>Type: string
   */
  public static final String FAAS_INSTANCE = "faas.instance";

  /**
   * The invocation ID of the current function invocation.
   *
   * <p>Type: string
   */
  public static final String FAAS_INVOCATION_ID = "faas.invocation_id";

  /**
   * The name of the invoked function.
   *
   * <p>Type: string
   */
  public static final String FAAS_INVOKED_NAME = "faas.invoked_name";

  /**
   * The cloud provider of the invoked function.
   *
   * <p>Type: string
   */
  public static final String FAAS_INVOKED_PROVIDER = "faas.invoked_provider";

  /**
   * The cloud region of the invoked function.
   *
   * <p>Type: string
   */
  public static final String FAAS_INVOKED_REGION = "faas.invoked_region";

  /**
   * The amount of memory available to the serverless function, in bytes.
   *
   * <p>Type: integer
   */
  public static final String FAAS_MAX_MEMORY = "faas.max_memory";

  /**
   * The name of the serverless function
   *
   * <p>Type: string
   */
  public static final String FAAS_NAME = "faas.name";

  /**
   * A string containing the function invocation time in the ISO 8601 format expressed in UTC.
   *
   * <p>Type: string
   */
  public static final String FAAS_TIME = "faas.time";

  /**
   * Type of the trigger which caused this function invocation.
   *
   * <p>Type: string
   */
  public static final String FAAS_TRIGGER = "faas.trigger";

  /**
   * The version of the function that was invoked
   *
   * <p>Type: string
   */
  public static final String FAAS_VERSION = "faas.version";

  /**
   * The time it takes for the browser to render the first piece of meaningful content on the screen
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_FCP_VALUE} (browser.web_vital.fcp.value) instead - This attribute is being deprecated in favor of browser.web_vital.fcp.value
   */
  @Deprecated
  public static final String FCP = "fcp";

  /**
   * Path to the file.
   *
   * <p>Type: string
   */
  public static final String FILE_PATH = "file.path";

  /**
   * File size in bytes.
   *
   * <p>Type: integer
   */
  public static final String FILE_SIZE = "file.size";

  /**
   * An instance of a feature flag evaluation. The value of this attribute is the boolean representing the evaluation result. The &lt;key&gt; suffix is the name of the feature flag.
   *
   * <p>Type: boolean
   */
  public static final String FLAG_EVALUATION_KEY = "flag.evaluation.<key>";

  /**
   * Base key for {@link #FLAG_EVALUATION_KEY}. Use with a dynamic suffix, e.g. {@code FLAG_EVALUATION_KEY_BASE + "." + key}.
   */
  public static final String FLAG_EVALUATION_KEY_BASE = "flag.evaluation";

  /**
   * The time it takes for the browser to render the first pixel on the screen
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_FP_VALUE} (browser.web_vital.fp.value) instead - This attribute is being deprecated in favor of browser.web_vital.fp.value
   */
  @Deprecated
  public static final String FP = "fp";

  /**
   * The sum of all delayed frame durations in seconds during the lifetime of the span. For more information see [frames delay](https://develop.sentry.dev/sdk/performance/frames-delay/).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_DELAY_VALUE} (app.vitals.frames.delay.value) instead - Replaced by app.vitals.frames.delay.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_DELAY = "frames.delay";

  /**
   * The number of frozen frames rendered during the lifetime of the span.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_FROZEN_COUNT} (app.vitals.frames.frozen.count) instead - Replaced by app.vitals.frames.frozen.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_FROZEN = "frames.frozen";

  /**
   * The number of slow frames rendered during the lifetime of the span.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_SLOW_COUNT} (app.vitals.frames.slow.count) instead - Replaced by app.vitals.frames.slow.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_SLOW = "frames.slow";

  /**
   * The number of total frames rendered during the lifetime of the span.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_TOTAL_COUNT} (app.vitals.frames.total.count) instead - Replaced by app.vitals.frames.total.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_TOTAL = "frames.total";

  /**
   * The rate of frozen frames, or `app.vitals.frames.frozen.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_FROZEN_RATE} (app.vitals.frames.frozen.rate) instead - Replaced by app.vitals.frames.frozen.rate to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_FROZEN_RATE = "frames_frozen_rate";

  /**
   * The rate of slow frames, or `app.vitals.frames.slow.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_SLOW_RATE} (app.vitals.frames.slow.rate) instead - Replaced by app.vitals.frames.slow.rate to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_SLOW_RATE = "frames_slow_rate";

  /**
   * The error message of a file system error.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #ERROR_TYPE} (error.type) instead - This attribute is not part of the OpenTelemetry specification and error.type fits much better. The value changes from the full error message to the syscall error code, so the old value cannot be copied over.
   */
  @Deprecated
  public static final String FS_ERROR = "fs_error";

  /**
   * The event ID from the legacy GCP Cloud Function context (1st gen)
   *
   * <p>Type: string
   */
  public static final String GCP_FUNCTION_CONTEXT_EVENT_ID = "gcp.function.context.event_id";

  /**
   * The type of the GCP Cloud Function event
   *
   * <p>Type: string
   */
  public static final String GCP_FUNCTION_CONTEXT_EVENT_TYPE = "gcp.function.context.event_type";

  /**
   * The unique event ID from the GCP CloudEvents context (2nd gen Cloud Functions)
   *
   * <p>Type: string
   */
  public static final String GCP_FUNCTION_CONTEXT_ID = "gcp.function.context.id";

  /**
   * The resource that triggered the GCP Cloud Function event
   *
   * <p>Type: string
   */
  public static final String GCP_FUNCTION_CONTEXT_RESOURCE = "gcp.function.context.resource";

  /**
   * The source of the GCP Cloud Function event
   *
   * <p>Type: string
   */
  public static final String GCP_FUNCTION_CONTEXT_SOURCE = "gcp.function.context.source";

  /**
   * The CloudEvents specification version of the GCP Cloud Function event
   *
   * <p>Type: string
   */
  public static final String GCP_FUNCTION_CONTEXT_SPECVERSION = "gcp.function.context.specversion";

  /**
   * The timestamp of the GCP Cloud Function event
   *
   * <p>Type: string
   */
  public static final String GCP_FUNCTION_CONTEXT_TIME = "gcp.function.context.time";

  /**
   * The legacy timestamp of the GCP Cloud Function event
   *
   * <p>Type: string
   */
  public static final String GCP_FUNCTION_CONTEXT_TIMESTAMP = "gcp.function.context.timestamp";

  /**
   * The type of the GCP Cloud Function event context
   *
   * <p>Type: string
   */
  public static final String GCP_FUNCTION_CONTEXT_TYPE = "gcp.function.context.type";

  /**
   * The ID of the project in GCP that this resource is associated with
   *
   * <p>Type: string
   */
  public static final String GCP_PROJECT_ID = "gcp.project.id";

  /**
   * The geographical region the GCP resource is running
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #CLOUD_REGION} (cloud.region) instead
   */
  @Deprecated
  public static final String GCP_REGION = "gcp_region";

  /**
   * The name of the agent being used.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_AGENT_NAME = "gen_ai.agent.name";

  /**
   * The fraction of the model context window utilized by this generation.
   *
   * <p>Type: double
   */
  public static final String GEN_AI_CONTEXT_UTILIZATION = "gen_ai.context.utilization";

  /**
   * The maximum context window size supported by the model for this generation.
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_CONTEXT_WINDOW_SIZE = "gen_ai.context.window_size";

  /**
   * The unique identifier for a conversation (session, thread), used to store and correlate messages within this conversation.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_CONVERSATION_ID = "gen_ai.conversation.id";

  /**
   * The cost of input tokens written to cache in USD.
   *
   * <p>Type: double
   */
  public static final String GEN_AI_COST_CACHE_CREATION_INPUT_TOKENS = "gen_ai.cost.cache_creation.input_tokens";

  /**
   * The cost of cached input tokens in USD.
   *
   * <p>Type: double
   */
  public static final String GEN_AI_COST_CACHE_READ_INPUT_TOKENS = "gen_ai.cost.cache_read.input_tokens";

  /**
   * The total cost of all input tokens in USD (includes cached and cache creation tokens).
   *
   * <p>Type: double
   */
  public static final String GEN_AI_COST_INPUT_TOKENS = "gen_ai.cost.input_tokens";

  /**
   * The total cost of all output tokens in USD (includes reasoning tokens).
   *
   * <p>Type: double
   */
  public static final String GEN_AI_COST_OUTPUT_TOKENS = "gen_ai.cost.output_tokens";

  /**
   * The cost of reasoning output tokens in USD.
   *
   * <p>Type: double
   */
  public static final String GEN_AI_COST_REASONING_OUTPUT_TOKENS = "gen_ai.cost.reasoning.output_tokens";

  /**
   * The total cost for the tokens used.
   *
   * <p>Type: double
   */
  public static final String GEN_AI_COST_TOTAL_TOKENS = "gen_ai.cost.total_tokens";

  /**
   * The input to the embeddings model.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_EMBEDDINGS_INPUT = "gen_ai.embeddings.input";

  /**
   * Framework-specific tracing label for the execution of a function or other unit of execution in a generative AI system.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_FUNCTION_ID = "gen_ai.function_id";

  /**
   * The messages passed to the model.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_INPUT_MESSAGES = "gen_ai.input.messages";

  /**
   * The search query used to retrieve memories. Only applicable to 'search_memory'. Opt-in: instrumentations SHOULD NOT capture this by default and SHOULD gate it behind explicit user opt-in, as it may contain sensitive information.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_MEMORY_QUERY_TEXT = "gen_ai.memory.query.text";

  /**
   * The number of memory records relevant to the operation. For 'search_memory' this is the number returned; for 'create_memory', 'update_memory', 'upsert_memory' and 'delete_memory' it is the number the operation attempted to create, modify, create-or-update, or delete respectively.
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_MEMORY_RECORD_COUNT = "gen_ai.memory.record.count";

  /**
   * The unique identifier of the memory record. Set when the operation applies to a specific memory record. For 'delete_memory', its absence may indicate the operation intends to delete all memory records in the store.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_MEMORY_RECORD_ID = "gen_ai.memory.record.id";

  /**
   * The memory records stored or retrieved in a memory operation. Stringified JSON array; each element follows the OTel MemoryRecord schema: {content (required), id, metadata, score}. Opt-in: instrumentations SHOULD NOT capture this by default and SHOULD gate it behind explicit user opt-in, as it may contain sensitive information including user/PII data.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_MEMORY_RECORDS = "gen_ai.memory.records";

  /**
   * The unique identifier of the memory store the operation targets. What this maps to is implementation-specific (e.g. a collection, namespace, or vector index) and SHOULD be documented per integration.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_MEMORY_STORE_ID = "gen_ai.memory.store.id";

  /**
   * The name of the operation being performed.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `chat`<br>
   * - `create_agent`<br>
   * - `create_memory`<br>
   * - `create_memory_store`<br>
   * - `decide`<br>
   * - `delete_memory`<br>
   * - `delete_memory_store`<br>
   * - `embeddings`<br>
   * - `evaluate`<br>
   * - `execute_tool`<br>
   * - `extract`<br>
   * - `generate_content`<br>
   * - `invoke_agent`<br>
   * - `search_memory`<br>
   * - `text_completion`<br>
   * - `update_memory`<br>
   * - `upsert_memory`
   */
  public static final String GEN_AI_OPERATION_NAME = "gen_ai.operation.name";

  /**
   * The type of AI operation. Added during ingestion based on span.op and gen_ai.operation.type. Used to filter and aggregate data in the UI
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `agent` - invoke_agent and create_agent spans<br>
   * - `ai_client` - any LLM call<br>
   * - `tool` - execute_tool spans<br>
   * - `handoff` - handoff spans<br>
   * - `memory` - gen_ai.memory.client spans<br>
   * - `other` - input and output processors, skill loading, guardrails etc.
   */
  public static final String GEN_AI_OPERATION_TYPE = "gen_ai.operation.type";

  /**
   * Messages returned by the model where each message represents a specific model response (choice, candidate).
   *
   * <p>Type: string
   */
  public static final String GEN_AI_OUTPUT_MESSAGES = "gen_ai.output.messages";

  /**
   * Name of the AI pipeline or chain being executed.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_PIPELINE_NAME = "gen_ai.pipeline.name";

  /**
   * The input messages sent to the model
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead - Deprecated from OTEL, use gen_ai.input.messages with the new format instead.
   */
  @Deprecated
  public static final String GEN_AI_PROMPT = "gen_ai.prompt";

  /**
   * The name of the prompt that uniquely identifies it.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_PROMPT_NAME = "gen_ai.prompt.name";

  /**
   * Variables supplied to the prompt template. The &lt;key&gt; is the variable name, and the value is the variable value serialized as a string.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_PROMPT_VARIABLE_KEY = "gen_ai.prompt.variable.<key>";

  /**
   * Base key for {@link #GEN_AI_PROMPT_VARIABLE_KEY}. Use with a dynamic suffix, e.g. {@code GEN_AI_PROMPT_VARIABLE_KEY_BASE + "." + key}.
   */
  public static final String GEN_AI_PROMPT_VARIABLE_KEY_BASE = "gen_ai.prompt.variable";

  /**
   * The Generative AI provider as identified by the client or server instrumentation.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_PROVIDER_NAME = "gen_ai.provider.name";

  /**
   * The available tools for the model. It has to be a stringified version of an array of objects.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_DEFINITIONS} (gen_ai.tool.definitions) instead
   */
  @Deprecated
  public static final String GEN_AI_REQUEST_AVAILABLE_TOOLS = "gen_ai.request.available_tools";

  /**
   * Used to reduce repetitiveness of generated tokens. The higher the value, the stronger a penalty is applied to previously present tokens, proportional to how many times they have already appeared in the prompt or prior generation.
   *
   * <p>Type: double
   */
  public static final String GEN_AI_REQUEST_FREQUENCY_PENALTY = "gen_ai.request.frequency_penalty";

  /**
   * The maximum number of tokens to generate in the response.
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_REQUEST_MAX_TOKENS = "gen_ai.request.max_tokens";

  /**
   * The messages passed to the model. It has to be a stringified version of an array of objects. The `role` attribute of each object must be `"user"`, `"assistant"`, `"tool"`, or `"system"`. For messages of the role `"tool"`, the `content` can be a string or an arbitrary object with information about the tool call. For other messages the `content` can be either a string or a list of objects in the format `{type: "text", text:"..."}`.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead
   */
  @Deprecated
  public static final String GEN_AI_REQUEST_MESSAGES = "gen_ai.request.messages";

  /**
   * The model identifier being used for the request.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_REQUEST_MODEL = "gen_ai.request.model";

  /**
   * Used to reduce repetitiveness of generated tokens. Similar to frequency_penalty, except that this penalty is applied equally to all tokens that have already appeared, regardless of their exact frequencies.
   *
   * <p>Type: double
   */
  public static final String GEN_AI_REQUEST_PRESENCE_PENALTY = "gen_ai.request.presence_penalty";

  /**
   * The reasoning or thinking effort level requested for a GenAI model. Supported values vary by provider.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_REQUEST_REASONING_LEVEL = "gen_ai.request.reasoning.level";

  /**
   * The stringified JSON schema the model output must conform to.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The Sentry conventions have no replacement for the requested output schema.
   */
  @Deprecated
  public static final String GEN_AI_REQUEST_SCHEMA = "gen_ai.request.schema";

  /**
   * The seed, ideally models given the same seed and same other parameters will produce the exact same output.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_REQUEST_SEED = "gen_ai.request.seed";

  /**
   * List of sequences that the model will use to stop generating further tokens.
   *
   * <p>Type: string[]
   */
  public static final String GEN_AI_REQUEST_STOP_SEQUENCES = "gen_ai.request.stop_sequences";

  /**
   * For an AI model call, the temperature parameter. Temperature essentially means how random the output will be.
   *
   * <p>Type: double
   */
  public static final String GEN_AI_REQUEST_TEMPERATURE = "gen_ai.request.temperature";

  /**
   * Limits the model to only consider the K most likely next tokens, where K is an integer (e.g., top_k=20 means only the 20 highest probability tokens are considered).
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_REQUEST_TOP_K = "gen_ai.request.top_k";

  /**
   * Limits the model to only consider tokens whose cumulative probability mass adds up to p, where p is a float between 0 and 1 (e.g., top_p=0.7 means only tokens that sum up to 70% of the probability mass are considered).
   *
   * <p>Type: double
   */
  public static final String GEN_AI_REQUEST_TOP_P = "gen_ai.request.top_p";

  /**
   * The reason why the model stopped generating (singular form).
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_FINISH_REASONS} (gen_ai.response.finish_reasons) instead
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_FINISH_REASON = "gen_ai.response.finish_reason";

  /**
   * The reason why the model stopped generating.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_RESPONSE_FINISH_REASONS = "gen_ai.response.finish_reasons";

  /**
   * Unique identifier for the completion.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_RESPONSE_ID = "gen_ai.response.id";

  /**
   * The vendor-specific ID of the model used.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_RESPONSE_MODEL = "gen_ai.response.model";

  /**
   * The type of the object returned by the model.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The Sentry conventions have no replacement for the raw response object type.
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_OBJECT = "gen_ai.response.object";

  /**
   * Whether or not the AI model call's response was streamed back asynchronously
   *
   * <p>Type: boolean
   */
  public static final String GEN_AI_RESPONSE_STREAMING = "gen_ai.response.streaming";

  /**
   * The model's response text messages. It has to be a stringified version of an array of response text messages.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_TEXT = "gen_ai.response.text";

  /**
   * Time from the start of a logical inference operation to the first chunk in its streaming response, in seconds.
   *
   * <p>Type: double
   */
  public static final String GEN_AI_RESPONSE_TIME_TO_FIRST_CHUNK = "gen_ai.response.time_to_first_chunk";

  /**
   * Time from the start of a logical inference operation to the first chunk in its streaming response, in seconds.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_TIME_TO_FIRST_CHUNK} (gen_ai.response.time_to_first_chunk) instead
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_TIME_TO_FIRST_TOKEN = "gen_ai.response.time_to_first_token";

  /**
   * The total output tokens per seconds throughput
   *
   * <p>Type: double
   */
  public static final String GEN_AI_RESPONSE_TOKENS_PER_SECOND = "gen_ai.response.tokens_per_second";

  /**
   * The tool calls in the model's response. It has to be a stringified version of an array of objects.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_TOOL_CALLS = "gen_ai.response.tool_calls";

  /**
   * The provider of the model.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_PROVIDER_NAME} (gen_ai.provider.name) instead
   */
  @Deprecated
  public static final String GEN_AI_SYSTEM = "gen_ai.system";

  /**
   * The system instructions passed to the model.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_SYSTEM_INSTRUCTIONS} (gen_ai.system_instructions) instead
   */
  @Deprecated
  public static final String GEN_AI_SYSTEM_MESSAGE = "gen_ai.system.message";

  /**
   * The system message or instructions provided to the GenAI model separately from the chat history.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_SYSTEM_INSTRUCTIONS = "gen_ai.system_instructions";

  /**
   * The arguments of the tool call.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_TOOL_CALL_ARGUMENTS = "gen_ai.tool.call.arguments";

  /**
   * The result of the tool call.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_TOOL_CALL_RESULT = "gen_ai.tool.call.result";

  /**
   * The UTF-8 byte length of the serialized tool call result, measured before truncation.
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_TOOL_CALL_RESULT_SIZE = "gen_ai.tool.call.result.size";

  /**
   * The list of source system tool definitions available to the GenAI agent or model. It has to be a stringified version of an array of objects.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_TOOL_DEFINITIONS = "gen_ai.tool.definitions";

  /**
   * The description of the tool being used.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_TOOL_DESCRIPTION = "gen_ai.tool.description";

  /**
   * The input of the tool being used. It has to be a stringified version of the input to the tool.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_ARGUMENTS} (gen_ai.tool.call.arguments) instead
   */
  @Deprecated
  public static final String GEN_AI_TOOL_INPUT = "gen_ai.tool.input";

  /**
   * The response from a tool or function call passed to the model.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead
   */
  @Deprecated
  public static final String GEN_AI_TOOL_MESSAGE = "gen_ai.tool.message";

  /**
   * Name of the tool utilized by the agent.
   *
   * <p>Type: string
   */
  public static final String GEN_AI_TOOL_NAME = "gen_ai.tool.name";

  /**
   * The output of the tool being used. It has to be a stringified version of the output of the tool.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead
   */
  @Deprecated
  public static final String GEN_AI_TOOL_OUTPUT = "gen_ai.tool.output";

  /**
   * The type of tool being used.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - The gen_ai.tool.type attribute is deprecated and should no longer be set.
   */
  @Deprecated
  public static final String GEN_AI_TOOL_TYPE = "gen_ai.tool.type";

  /**
   * The number of tokens written to the cache when processing the AI input (prompt).
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS = "gen_ai.usage.cache_creation.input_tokens";

  /**
   * The number of tokens written to the cache when processing the AI input (prompt).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS} (gen_ai.usage.cache_creation.input_tokens) instead - This attribute is being deprecated in favor of gen_ai.usage.cache_creation.input_tokens.
   */
  @Deprecated
  public static final String _GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS = "gen_ai.usage.cache_creation_input_tokens";

  /**
   * The number of cached tokens used to process the AI input (prompt).
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS = "gen_ai.usage.cache_read.input_tokens";

  /**
   * The number of cached tokens used to process the AI input (prompt).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS} (gen_ai.usage.cache_read.input_tokens) instead - This attribute is being deprecated in favor of gen_ai.usage.cache_read.input_tokens.
   */
  @Deprecated
  public static final String _GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS = "gen_ai.usage.cache_read_input_tokens";

  /**
   * The number of tokens used in the GenAI response (completion).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_OUTPUT_TOKENS} (gen_ai.usage.output_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_COMPLETION_TOKENS = "gen_ai.usage.completion_tokens";

  /**
   * The number of tokens used to process the AI input (prompt) including cached input tokens.
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_USAGE_INPUT_TOKENS = "gen_ai.usage.input_tokens";

  /**
   * The number of tokens written to the cache when processing the AI input (prompt).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS} (gen_ai.usage.cache_creation.input_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_INPUT_TOKENS_CACHE_WRITE = "gen_ai.usage.input_tokens.cache_write";

  /**
   * The number of cached tokens used to process the AI input (prompt).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS} (gen_ai.usage.cache_read.input_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_INPUT_TOKENS_CACHED = "gen_ai.usage.input_tokens.cached";

  /**
   * The number of tokens used for creating the AI output (including reasoning tokens).
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_USAGE_OUTPUT_TOKENS = "gen_ai.usage.output_tokens";

  /**
   * The number of tokens used for reasoning to create the AI output.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_REASONING_OUTPUT_TOKENS} (gen_ai.usage.reasoning.output_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_OUTPUT_TOKENS_REASONING = "gen_ai.usage.output_tokens.reasoning";

  /**
   * The number of tokens used in the GenAI input (prompt).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #GEN_AI_USAGE_INPUT_TOKENS} (gen_ai.usage.input_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_PROMPT_TOKENS = "gen_ai.usage.prompt_tokens";

  /**
   * The number of tokens used for reasoning to create the AI output.
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_USAGE_REASONING_OUTPUT_TOKENS = "gen_ai.usage.reasoning.output_tokens";

  /**
   * The total number of tokens used to process the prompt. (input tokens plus output tokens)
   *
   * <p>Type: integer
   */
  public static final String GEN_AI_USAGE_TOTAL_TOKENS = "gen_ai.usage.total_tokens";

  /**
   * The GraphQL document being executed.
   *
   * <p>Type: string
   */
  public static final String GRAPHQL_DOCUMENT = "graphql.document";

  /**
   * The name of the operation being executed.
   *
   * <p>Type: string
   */
  public static final String GRAPHQL_OPERATION_NAME = "graphql.operation.name";

  /**
   * The type of the operation being executed.
   *
   * <p>Type: string
   */
  public static final String GRAPHQL_OPERATION_TYPE = "graphql.operation.type";

  /**
   * The type of processing represented by this span.
   *
   * <p>Type: string
   */
  public static final String GRAPHQL_PROCESSING_TYPE = "graphql.processing.type";

  /**
   * The GraphQL document being executed.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GRAPHQL_DOCUMENT} (graphql.document) instead - This attribute is being deprecated in favor of graphql.document, which is the OpenTelemetry name for the same value.
   */
  @Deprecated
  public static final String GRAPHQL_SOURCE = "graphql.source";

  /**
   * The individual field violations from a google.rpc.BadRequest error detail. Each entry is a JSON-encoded object with field, description, reason, and (optional) localized_message keys, mirroring google.rpc.BadRequest.FieldViolation.
   *
   * <p>Type: string[]
   */
  public static final String GRPC_ERROR_BAD_REQUEST_FIELD_VIOLATIONS = "grpc.error.bad_request.field_violations";

  /**
   * Additional debugging information, such as a server-side stack trace, from a google.rpc.DebugInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string
   */
  public static final String GRPC_ERROR_DEBUG_INFO_DETAIL = "grpc.error.debug_info.detail";

  /**
   * The server-side stack trace entries from a google.rpc.DebugInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string[]
   */
  public static final String GRPC_ERROR_DEBUG_INFO_STACK_ENTRIES = "grpc.error.debug_info.stack_entries";

  /**
   * The logical grouping to which the gRPC error reason belongs, from the google.rpc.ErrorInfo error detail.
   *
   * <p>Type: string
   */
  public static final String GRPC_ERROR_ERROR_INFO_DOMAIN = "grpc.error.error_info.domain";

  /**
   * Additional structured metadata attached to a google.rpc.ErrorInfo error detail, with &lt;key&gt; being the metadata key name. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string
   */
  public static final String GRPC_ERROR_ERROR_INFO_METADATA_KEY = "grpc.error.error_info.metadata.<key>";

  /**
   * Base key for {@link #GRPC_ERROR_ERROR_INFO_METADATA_KEY}. Use with a dynamic suffix, e.g. {@code GRPC_ERROR_ERROR_INFO_METADATA_KEY_BASE + "." + key}.
   */
  public static final String GRPC_ERROR_ERROR_INFO_METADATA_KEY_BASE = "grpc.error.error_info.metadata";

  /**
   * The reason for the gRPC error, as defined by the service that generated it, from the google.rpc.ErrorInfo error detail.
   *
   * <p>Type: string
   */
  public static final String GRPC_ERROR_ERROR_INFO_REASON = "grpc.error.error_info.reason";

  /**
   * The individual precondition violations from a google.rpc.PreconditionFailure error detail. Each entry is a JSON-encoded object with type, subject, and description keys. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly, since violation subjects may identify specific resources or users.
   *
   * <p>Type: string[]
   */
  public static final String GRPC_ERROR_PRECONDITION_FAILURE_VIOLATIONS = "grpc.error.precondition_failure.violations";

  /**
   * The individual quota violations from a google.rpc.QuotaFailure error detail. Each entry is a JSON-encoded object with subject, description, api_service, quota_metric, quota_id, quota_dimensions, quota_value, and (optional) future_quota_value keys, mirroring google.rpc.QuotaFailure.Violation. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly, since violation subjects may identify specific resources or users.
   *
   * <p>Type: string[]
   */
  public static final String GRPC_ERROR_QUOTA_FAILURE_VIOLATIONS = "grpc.error.quota_failure.violations";

  /**
   * A description of the error that occurred while accessing the resource, from a google.rpc.ResourceInfo error detail.
   *
   * <p>Type: string
   */
  public static final String GRPC_ERROR_RESOURCE_INFO_DESCRIPTION = "grpc.error.resource_info.description";

  /**
   * The owner of the resource being accessed (e.g. project or account owning it), from a google.rpc.ResourceInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string
   */
  public static final String GRPC_ERROR_RESOURCE_INFO_OWNER = "grpc.error.resource_info.owner";

  /**
   * The name of the resource being accessed, from a google.rpc.ResourceInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string
   */
  public static final String GRPC_ERROR_RESOURCE_INFO_RESOURCE_NAME = "grpc.error.resource_info.resource_name";

  /**
   * The type of resource being accessed, from a google.rpc.ResourceInfo error detail.
   *
   * <p>Type: string
   */
  public static final String GRPC_ERROR_RESOURCE_INFO_RESOURCE_TYPE = "grpc.error.resource_info.resource_type";

  /**
   * How long the client should wait before retrying the gRPC call, in milliseconds, from the google.rpc.RetryInfo error detail.
   *
   * <p>Type: integer
   */
  public static final String GRPC_ERROR_RETRY_INFO_RETRY_DELAY_MS = "grpc.error.retry_info.retry_delay_ms";

  /**
   * The request lifecycle extension point where the Hapi extension function runs.
   *
   * <p>Type: string
   */
  public static final String HAPI_EXT_TYPE = "hapi.ext.type";

  /**
   * The name of the Hapi plugin that registered the route.
   *
   * <p>Type: string
   */
  public static final String HAPI_PLUGIN_NAME = "hapi.plugin.name";

  /**
   * The type of the Hapi layer that the span describes: `router`, `plugin`, or `server.ext`.
   *
   * <p>Type: string
   */
  public static final String HAPI_TYPE = "hapi.type";

  /**
   * The number of logical CPU cores available.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_PROCESSOR_COUNT} (device.processor_count) instead - Old namespace-less attribute, to be replaced with device.processor_count for span-first future
   */
  @Deprecated
  public static final String HARDWARECONCURRENCY = "hardwareConcurrency";

  /**
   * Name of the Heroku dyno serving the request or emitting telemetry
   *
   * <p>Type: string
   */
  public static final String HEROKU_DYNO_NAME = "heroku.dyno.name";

  /**
   * Heroku error code reported by a router or platform log
   *
   * <p>Type: string
   */
  public static final String HEROKU_ERROR_CODE = "heroku.error.code";

  /**
   * Description of the Heroku error reported by a router or platform log
   *
   * <p>Type: string
   */
  public static final String HEROKU_ERROR_DESCRIPTION = "heroku.error.description";

  /**
   * Identifier of the Heroku log drain that delivered the log, from the Logplex-Drain-Token header
   *
   * <p>Type: string
   */
  public static final String HEROKU_LOGPLEX_DRAIN_TOKEN = "heroku.logplex.drain_token";

  /**
   * Time in milliseconds the Heroku router spent establishing a connection to the dyno
   *
   * <p>Type: double
   */
  public static final String HEROKU_ROUTER_CONNECT = "heroku.router.connect";

  /**
   * Request identifier reported by the Heroku router
   *
   * <p>Type: string
   */
  public static final String HEROKU_ROUTER_REQUEST_ID = "heroku.router.request_id";

  /**
   * Time in milliseconds spent proxying data between the backend dyno and the client, as reported by the Heroku router
   *
   * <p>Type: double
   */
  public static final String HEROKU_ROUTER_SERVICE = "heroku.router.service";

  /**
   * Logplex source of a Heroku log line.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `app` - Output written by the application's own processes, such as app[web.1].<br>
   * - `heroku` - Messages from the Heroku platform and router, such as heroku[router].
   */
  public static final String HEROKU_SOURCE = "heroku.source";

  /**
   * Client address - domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #CLIENT_ADDRESS} (client.address) instead
   */
  @Deprecated
  public static final String HTTP_CLIENT_IP = "http.client_ip";

  /**
   * The decoded body size of the response (in bytes).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #HTTP_RESPONSE_BODY_DECODED_SIZE} (http.response.body.decoded_size) instead
   */
  @Deprecated
  public static final String HTTP_DECODED_RESPONSE_CONTENT_LENGTH = "http.decoded_response_content_length";

  /**
   * The actual version of the protocol used for network communication.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_VERSION} (network.protocol.version) instead
   */
  @Deprecated
  public static final String HTTP_FLAVOR = "http.flavor";

  /**
   * The fragments present in the URI. Note that this contains the leading # character, while the `url.fragment` attribute does not.
   *
   * <p>Type: string
   */
  public static final String HTTP_FRAGMENT = "http.fragment";

  /**
   * The domain name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead - Deprecated, use one of `server.address` or `client.address`, depending on the usage
   */
  @Deprecated
  public static final String HTTP_HOST = "http.host";

  /**
   * The HTTP method used.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #HTTP_REQUEST_METHOD} (http.request.method) instead
   */
  @Deprecated
  public static final String HTTP_METHOD = "http.method";

  /**
   * The query string present in the URL. Note that this contains the leading ? character, while the `url.query` attribute does not.
   *
   * <p>Type: string
   */
  public static final String HTTP_QUERY = "http.query";

  /**
   * HTTP request body data. Can be given as string or structural data of any format.
   *
   * <p>Type: string
   */
  public static final String HTTP_REQUEST_BODY_DATA = "http.request.body.data";

  /**
   * The decoded body size of the request (in bytes).
   *
   * <p>Type: integer
   */
  public static final String HTTP_REQUEST_BODY_DECODED_SIZE = "http.request.body.decoded_size";

  /**
   * The encoded body size of the request (in bytes).
   *
   * <p>Type: integer
   */
  public static final String HTTP_REQUEST_BODY_SIZE = "http.request.body.size";

  /**
   * The UNIX timestamp representing the time immediately before the user agent starts establishing the connection to the server to retrieve the resource.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_CONNECT_START = "http.request.connect_start";

  /**
   * The UNIX timestamp representing the time immediately after the browser finishes establishing the connection to the server to retrieve the resource. The timestamp value includes the time interval to establish the transport connection, as well as other time intervals such as TLS handshake and SOCKS authentication.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_CONNECTION_END = "http.request.connection_end";

  /**
   * The UNIX timestamp representing the time immediately after the browser finishes the domain-name lookup for the resource.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_DOMAIN_LOOKUP_END = "http.request.domain_lookup_end";

  /**
   * The UNIX timestamp representing the time immediately before the browser starts the domain name lookup for the resource.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_DOMAIN_LOOKUP_START = "http.request.domain_lookup_start";

  /**
   * The duration of a HTTP request, in milliseconds.
   *
   * <p>Type: integer
   */
  public static final String HTTP_REQUEST_DURATION = "http.request.duration";

  /**
   * The UNIX timestamp representing the time immediately before the browser starts to fetch the resource.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_FETCH_START = "http.request.fetch_start";

  /**
   * HTTP request headers, &lt;key&gt; being the lower-cased, but otherwise unchanged HTTP Header name, the value being the header values.
   *
   * <p>Type: string[]
   */
  public static final String HTTP_REQUEST_HEADER_KEY = "http.request.header.<key>";

  /**
   * Base key for {@link #HTTP_REQUEST_HEADER_KEY}. Use with a dynamic suffix, e.g. {@code HTTP_REQUEST_HEADER_KEY_BASE + "." + key}.
   */
  public static final String HTTP_REQUEST_HEADER_KEY_BASE = "http.request.header";

  /**
   * The HTTP method used.
   *
   * <p>Type: string
   */
  public static final String HTTP_REQUEST_METHOD = "http.request.method";

  /**
   * The UNIX timestamp representing the timestamp immediately after receiving the last byte of the response of the last redirect
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_REDIRECT_END = "http.request.redirect_end";

  /**
   * The UNIX timestamp representing the start time of the fetch which that initiates the redirect.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_REDIRECT_START = "http.request.redirect_start";

  /**
   * The UNIX timestamp representing the time immediately before the browser starts requesting the resource from the server, cache, or local resource. If the transport connection fails and the browser retires the request, the value returned will be the start of the retry request.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_REQUEST_START = "http.request.request_start";

  /**
   * The ordinal number of request resending attempt (for any reason, including redirects).
   *
   * <p>Type: integer
   */
  public static final String HTTP_REQUEST_RESEND_COUNT = "http.request.resend_count";

  /**
   * The UNIX timestamp representing the time immediately after the browser receives the last byte of the resource or immediately before the transport connection is closed, whichever comes first.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_RESPONSE_END = "http.request.response_end";

  /**
   * The UNIX timestamp representing the time immediately before the browser starts requesting the resource from the server, cache, or local resource. If the transport connection fails and the browser retires the request, the value returned will be the start of the retry request.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_RESPONSE_START = "http.request.response_start";

  /**
   * Indicates that a URL has the same origin as the current page's origin in the browser.
   *
   * <p>Type: boolean
   */
  public static final String HTTP_REQUEST_SAME_ORIGIN = "http.request.same_origin";

  /**
   * The UNIX timestamp representing the time immediately before the browser starts the handshake process to secure the current connection. If a secure connection is not used, the property returns zero.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_SECURE_CONNECTION_START = "http.request.secure_connection_start";

  /**
   * The time in seconds from the browser's timeorigin to when the first byte of the request's response was received. See https://web.dev/articles/ttfb#measure-resource-requests
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_TIME_TO_FIRST_BYTE = "http.request.time_to_first_byte";

  /**
   * The UNIX timestamp representing the timestamp immediately before dispatching the FetchEvent if a Service Worker thread is already running, or immediately before starting the Service Worker thread if it is not already running.
   *
   * <p>Type: double
   */
  public static final String HTTP_REQUEST_WORKER_START = "http.request.worker_start";

  /**
   * The encoded body size of the request (in bytes).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #HTTP_REQUEST_BODY_SIZE} (http.request.body.size) instead
   */
  @Deprecated
  public static final String HTTP_REQUEST_CONTENT_LENGTH = "http.request_content_length";

  /**
   * The decoded body size of the request (in bytes).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #HTTP_REQUEST_BODY_DECODED_SIZE} (http.request.body.decoded_size) instead
   */
  @Deprecated
  public static final String HTTP_REQUEST_CONTENT_LENGTH_UNCOMPRESSED = "http.request_content_length_uncompressed";

  /**
   * The HTTP method used.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #HTTP_REQUEST_METHOD} (http.request.method) instead
   */
  @Deprecated
  public static final String _HTTP_REQUEST_METHOD = "http.request_method";

  /**
   * The decoded body size of the response (in bytes).
   *
   * <p>Type: integer
   */
  public static final String HTTP_RESPONSE_BODY_DECODED_SIZE = "http.response.body.decoded_size";

  /**
   * The encoded body size of the response (in bytes).
   *
   * <p>Type: integer
   */
  public static final String HTTP_RESPONSE_BODY_SIZE = "http.response.body.size";

  /**
   * The delivery type of the resource, as reported by the browser's PerformanceResourceTiming.deliveryType property.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `cache` - The resource was retrieved from a cache.<br>
   * - `navigational-prefetch` - The resource was retrieved from a prefetched response, for example one that the Speculation Rules API stored.<br>
   * - `` - The resource was not retrieved from a cache or by navigational prefetch.
   */
  public static final String HTTP_RESPONSE_DELIVERY_TYPE = "http.response.delivery_type";

  /**
   * HTTP response headers, &lt;key&gt; being the lower-cased, but otherwise unchanged HTTP Header name, the value being the header values.
   *
   * <p>Type: string[]
   */
  public static final String HTTP_RESPONSE_HEADER_KEY = "http.response.header.<key>";

  /**
   * Base key for {@link #HTTP_RESPONSE_HEADER_KEY}. Use with a dynamic suffix, e.g. {@code HTTP_RESPONSE_HEADER_KEY_BASE + "." + key}.
   */
  public static final String HTTP_RESPONSE_HEADER_KEY_BASE = "http.response.header";

  /**
   * The size of the message body sent to the recipient (in bytes)
   *
   * <p>Type: string
   */
  public static final String HTTP_RESPONSE_HEADER_CONTENT_LENGTH = "http.response.header.content-length";

  /**
   * The transfer size of the response (in bytes).
   *
   * <p>Type: integer
   */
  public static final String HTTP_RESPONSE_SIZE = "http.response.size";

  /**
   * The status code of the HTTP response.
   *
   * <p>Type: integer
   */
  public static final String HTTP_RESPONSE_STATUS_CODE = "http.response.status_code";

  /**
   * The reason phrase of the HTTP response.
   *
   * <p>Type: string
   */
  public static final String HTTP_RESPONSE_STATUS_TEXT = "http.response.status_text";

  /**
   * The encoded body size of the response (in bytes).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #HTTP_RESPONSE_BODY_SIZE} (http.response.body.size) instead
   */
  @Deprecated
  public static final String HTTP_RESPONSE_CONTENT_LENGTH = "http.response_content_length";

  /**
   * The decoded body size of the response (in bytes).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #HTTP_RESPONSE_BODY_DECODED_SIZE} (http.response.body.decoded_size) instead
   */
  @Deprecated
  public static final String HTTP_RESPONSE_CONTENT_LENGTH_UNCOMPRESSED = "http.response_content_length_uncompressed";

  /**
   * The delivery type of the resource, as reported by the browser's PerformanceResourceTiming.deliveryType property.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #HTTP_RESPONSE_DELIVERY_TYPE} (http.response.delivery_type) instead - Use http.response.delivery_type, which follows the http.response.* namespace.
   */
  @Deprecated
  public static final String _HTTP_RESPONSE_DELIVERY_TYPE = "http.response_delivery_type";

  /**
   * The transfer size of the response (in bytes).
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #HTTP_RESPONSE_SIZE} (http.response.size) instead
   */
  @Deprecated
  public static final String HTTP_RESPONSE_TRANSFER_SIZE = "http.response_transfer_size";

  /**
   * The matched route, that is, the path template in the format used by the respective server framework.
   *
   * <p>Type: string
   */
  public static final String HTTP_ROUTE = "http.route";

  /**
   * The URI scheme component identifying the used protocol.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #URL_SCHEME} (url.scheme) instead
   */
  @Deprecated
  public static final String HTTP_SCHEME = "http.scheme";

  /**
   * The time in milliseconds the request spent in the server queue before processing began. Measured from the X-Request-Start header set by reverse proxies (e.g., Nginx, HAProxy, Heroku) to when the application started handling the request.
   *
   * <p>Type: double
   */
  public static final String HTTP_SERVER_REQUEST_TIME_IN_QUEUE = "http.server.request.time_in_queue";

  /**
   * The server domain name
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead
   */
  @Deprecated
  public static final String HTTP_SERVER_NAME = "http.server_name";

  /**
   * The status code of the HTTP response.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #HTTP_RESPONSE_STATUS_CODE} (http.response.status_code) instead
   */
  @Deprecated
  public static final String HTTP_STATUS_CODE = "http.status_code";

  /**
   * The reason phrase of the HTTP response
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #HTTP_RESPONSE_STATUS_TEXT} (http.response.status_text) instead
   */
  @Deprecated
  public static final String HTTP_STATUS_TEXT = "http.status_text";

  /**
   * The pathname and query string of the URL.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - This attribute is being deprecated in favor of url.path, url.query and url.fragment. The value holds all three parts at once, so it has no single replacement.
   */
  @Deprecated
  public static final String HTTP_TARGET = "http.target";

  /**
   * The URL of the resource that was fetched.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead
   */
  @Deprecated
  public static final String HTTP_URL = "http.url";

  /**
   * Value of the HTTP User-Agent header sent by the client.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #USER_AGENT_ORIGINAL} (user_agent.original) instead
   */
  @Deprecated
  public static final String HTTP_USER_AGENT = "http.user_agent";

  /**
   * A unique identifier for the span.
   *
   * <p>Type: string
   */
  public static final String ID = "id";

  /**
   * The value of the recorded Interaction to Next Paint (INP) web vital
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_INP_VALUE} (browser.web_vital.inp.value) instead - The INP web vital is now recorded as a browser.web_vital.inp.value attribute.
   */
  @Deprecated
  public static final String INP = "inp";

  /**
   * The URL of the resource blocked by the integrity policy.
   *
   * <p>Type: string
   */
  public static final String INTEGRITY_BLOCKED_URL = "integrity.blocked_url";

  /**
   * The destination type of the resource affected by the integrity policy.
   *
   * <p>Type: string
   */
  public static final String INTEGRITY_DESTINATION = "integrity.destination";

  /**
   * The URL of the document where the integrity violation occurred.
   *
   * <p>Type: string
   */
  public static final String INTEGRITY_DOCUMENT_URL = "integrity.document_url";

  /**
   * Whether the integrity violation was generated by a report-only policy.
   *
   * <p>Type: boolean
   */
  public static final String INTEGRITY_REPORT_ONLY = "integrity.report_only";

  /**
   * The version of the JSON-RPC protocol used.
   *
   * <p>Type: string
   */
  public static final String JSONRPC_PROTOCOL_VERSION = "jsonrpc.protocol.version";

  /**
   * The JSON-RPC request identifier, used to correlate a request with its response.
   *
   * <p>Type: string
   */
  public static final String JSONRPC_REQUEST_ID = "jsonrpc.request.id";

  /**
   * Name of the garbage collector action.
   *
   * <p>Type: string
   */
  public static final String JVM_GC_ACTION = "jvm.gc.action";

  /**
   * Name of the garbage collector.
   *
   * <p>Type: string
   */
  public static final String JVM_GC_NAME = "jvm.gc.name";

  /**
   * Name of the memory pool.
   *
   * <p>Type: string
   */
  public static final String JVM_MEMORY_POOL_NAME = "jvm.memory.pool.name";

  /**
   * Name of the memory pool.
   *
   * <p>Type: string
   */
  public static final String JVM_MEMORY_TYPE = "jvm.memory.type";

  /**
   * Whether the thread is daemon or not.
   *
   * <p>Type: boolean
   */
  public static final String JVM_THREAD_DAEMON = "jvm.thread.daemon";

  /**
   * State of the thread.
   *
   * <p>Type: string
   */
  public static final String JVM_THREAD_STATE = "jvm.thread.state";

  /**
   * The name of the Koa middleware or matched route that handled the request.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - No single replacement. SDKs should use http.route for router layers and code.function.name for middleware layers instead.
   */
  @Deprecated
  public static final String KOA_NAME = "koa.name";

  /**
   * The type of the Koa layer that handled the request.
   *
   * <p>Type: string
   */
  public static final String KOA_TYPE = "koa.type";

  /**
   * The name of the LangChain chain being executed.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_PIPELINE_NAME} (gen_ai.pipeline.name) instead - This attribute is being deprecated in favor of gen_ai.pipeline.name, which is the SDK-agnostic replacement for the name of the AI pipeline or chain being executed.
   */
  @Deprecated
  public static final String LANGCHAIN_CHAIN_NAME = "langchain.chain.name";

  /**
   * The dom element responsible for the largest contentful paint.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_ELEMENT} (browser.web_vital.lcp.element) instead - The LCP element is now recorded as a browser.web_vital.lcp.element attribute.
   */
  @Deprecated
  public static final String LCP_ELEMENT = "lcp.element";

  /**
   * The id of the dom element responsible for the largest contentful paint.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_ID} (browser.web_vital.lcp.id) instead - The LCP id is now recorded as a browser.web_vital.lcp.id attribute.
   */
  @Deprecated
  public static final String LCP_ID = "lcp.id";

  /**
   * The time it took for the LCP element to be loaded
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_LOAD_TIME} (browser.web_vital.lcp.load_time) instead - The LCP load time is now recorded as a browser.web_vital.lcp.load_time attribute.
   */
  @Deprecated
  public static final String LCP_LOADTIME = "lcp.loadTime";

  /**
   * The time it took for the LCP element to be rendered
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_RENDER_TIME} (browser.web_vital.lcp.render_time) instead - The LCP render time is now recorded as a browser.web_vital.lcp.render_time attribute.
   */
  @Deprecated
  public static final String LCP_RENDERTIME = "lcp.renderTime";

  /**
   * The size of the largest contentful paint element.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_SIZE} (browser.web_vital.lcp.size) instead - The LCP size is now recorded as a browser.web_vital.lcp.size attribute.
   */
  @Deprecated
  public static final String LCP_SIZE = "lcp.size";

  /**
   * The url of the dom element responsible for the largest contentful paint.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_URL} (browser.web_vital.lcp.url) instead - The LCP url is now recorded as a browser.web_vital.lcp.url attribute.
   */
  @Deprecated
  public static final String LCP_URL = "lcp.url";

  /**
   * The value of the recorded Largest Contentful Paint (LCP) web vital
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_VALUE} (browser.web_vital.lcp.value) instead - The LCP web vital is now recorded as a browser.web_vital.lcp.value attribute.
   */
  @Deprecated
  public static final String LCP = "lcp";

  /**
   * The name of the Litestar middleware.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MIDDLEWARE_NAME} (middleware.name) instead - This attribute is being deprecated in favor of middleware.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String LITESTAR_MIDDLEWARE_NAME = "litestar.middleware_name";

  /**
   * The name of the logger that generated this event.
   *
   * <p>Type: string
   */
  public static final String LOGGER_NAME = "logger.name";

  /**
   * Registered OAuth client application name associated with the authenticated MCP request. Taken from OAuth client registration metadata (client_name) made available by the authentication layer. This is distinct from the MCP implementation name in mcp.client.name; omit it when the OAuth client name is unavailable.
   *
   * <p>Type: string
   */
  public static final String MCP_AUTH_CLIENT_NAME = "mcp.auth.client.name";

  /**
   * Reason for the cancellation of an MCP operation.
   *
   * <p>Type: string
   */
  public static final String MCP_CANCELLED_REASON = "mcp.cancelled.reason";

  /**
   * Request ID of the cancelled MCP operation.
   *
   * <p>Type: string
   */
  public static final String MCP_CANCELLED_REQUEST_ID = "mcp.cancelled.request_id";

  /**
   * Name of the MCP client implementation, as declared in clientInfo. This is distinct from the registered OAuth application name in mcp.auth.client.name.
   *
   * <p>Type: string
   */
  public static final String MCP_CLIENT_NAME = "mcp.client.name";

  /**
   * Display title of the MCP client implementation, as declared in clientInfo.
   *
   * <p>Type: string
   */
  public static final String MCP_CLIENT_TITLE = "mcp.client.title";

  /**
   * Version of the MCP client implementation, as declared in clientInfo.
   *
   * <p>Type: string
   */
  public static final String MCP_CLIENT_VERSION = "mcp.client.version";

  /**
   * Lifecycle phase indicator for MCP operations.
   *
   * <p>Type: string
   */
  public static final String MCP_LIFECYCLE_PHASE = "mcp.lifecycle.phase";

  /**
   * Data type of the logged message content.
   *
   * <p>Type: string
   */
  public static final String MCP_LOGGING_DATA_TYPE = "mcp.logging.data_type";

  /**
   * Log level for MCP logging operations.
   *
   * <p>Type: string
   */
  public static final String MCP_LOGGING_LEVEL = "mcp.logging.level";

  /**
   * Logger name for MCP logging operations.
   *
   * <p>Type: string
   */
  public static final String MCP_LOGGING_LOGGER = "mcp.logging.logger";

  /**
   * Log message content from MCP logging operations.
   *
   * <p>Type: string
   */
  public static final String MCP_LOGGING_MESSAGE = "mcp.logging.message";

  /**
   * The name of the MCP request or notification method being called.
   *
   * <p>Type: string
   */
  public static final String MCP_METHOD_NAME = "mcp.method.name";

  /**
   * Current progress value of an MCP operation.
   *
   * <p>Type: double
   */
  public static final String MCP_PROGRESS_CURRENT = "mcp.progress.current";

  /**
   * Progress message describing the current state of an MCP operation.
   *
   * <p>Type: string
   */
  public static final String MCP_PROGRESS_MESSAGE = "mcp.progress.message";

  /**
   * Calculated progress percentage of an MCP operation. Computed from current/total * 100.
   *
   * <p>Type: double
   */
  public static final String MCP_PROGRESS_PERCENTAGE = "mcp.progress.percentage";

  /**
   * Token for tracking progress of an MCP operation.
   *
   * <p>Type: string
   */
  public static final String MCP_PROGRESS_TOKEN = "mcp.progress.token";

  /**
   * Total progress target value of an MCP operation.
   *
   * <p>Type: double
   */
  public static final String MCP_PROGRESS_TOTAL = "mcp.progress.total";

  /**
   * Name of the MCP prompt template being used.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_PROMPT_NAME} (gen_ai.prompt.name) instead - OTel uses gen_ai.prompt.name for MCP prompt names
   */
  @Deprecated
  public static final String MCP_PROMPT_NAME = "mcp.prompt.name";

  /**
   * Legacy text content of an indexed message in a multi-message MCP prompt result.
   *
   * <p>Type: string
   */
  public static final String MCP_PROMPT_RESULT_KEY_CONTENT = "mcp.prompt.result.<key>.content";

  /**
   * Legacy role of an indexed message in a multi-message MCP prompt result.
   *
   * <p>Type: string
   */
  public static final String MCP_PROMPT_RESULT_KEY_ROLE = "mcp.prompt.result.<key>.role";

  /**
   * Description of the prompt result.
   *
   * <p>Type: string
   */
  public static final String MCP_PROMPT_RESULT_DESCRIPTION = "mcp.prompt.result.description";

  /**
   * Content of the message in the prompt result. Used for single message results only.
   *
   * <p>Type: string
   */
  public static final String MCP_PROMPT_RESULT_MESSAGE_CONTENT = "mcp.prompt.result.message_content";

  /**
   * Number of messages in the prompt result.
   *
   * <p>Type: integer
   */
  public static final String MCP_PROMPT_RESULT_MESSAGE_COUNT = "mcp.prompt.result.message_count";

  /**
   * Role of the message in the prompt result. Used for single message results only.
   *
   * <p>Type: string
   */
  public static final String MCP_PROMPT_RESULT_MESSAGE_ROLE = "mcp.prompt.result.message_role";

  /**
   * Readiness indicator for the legacy MCP initialization handshake. A non-zero value indicates that notifications/initialized has completed initialization. Omit for protocol versions without this handshake.
   *
   * <p>Type: integer
   */
  public static final String MCP_PROTOCOL_READY = "mcp.protocol.ready";

  /**
   * Version of the Model Context Protocol used for the operation.
   *
   * <p>Type: string
   */
  public static final String MCP_PROTOCOL_VERSION = "mcp.protocol.version";

  /**
   * MCP request argument with dynamic key suffix. The &lt;key&gt; is replaced with the actual argument name. The value is a JSON-stringified representation of the argument value.
   *
   * <p>Type: string
   */
  public static final String MCP_REQUEST_ARGUMENT_KEY = "mcp.request.argument.<key>";

  /**
   * Base key for {@link #MCP_REQUEST_ARGUMENT_KEY}. Use with a dynamic suffix, e.g. {@code MCP_REQUEST_ARGUMENT_KEY_BASE + "." + key}.
   */
  public static final String MCP_REQUEST_ARGUMENT_KEY_BASE = "mcp.request.argument";

  /**
   * Name argument from prompts/get MCP request.
   *
   * <p>Type: string
   */
  public static final String MCP_REQUEST_ARGUMENT_NAME = "mcp.request.argument.name";

  /**
   * URI argument from resources/read MCP request.
   *
   * <p>Type: string
   */
  public static final String MCP_REQUEST_ARGUMENT_URI = "mcp.request.argument.uri";

  /**
   * JSON-RPC request identifier for the MCP request, used to correlate the request with its response.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #JSONRPC_REQUEST_ID} (jsonrpc.request.id) instead - OTel models MCP as JSON-RPC, uses jsonrpc.request.id
   */
  @Deprecated
  public static final String MCP_REQUEST_ID = "mcp.request.id";

  /**
   * URI scheme of the MCP resource being accessed, extracted from its URI. This is distinct from the network protocol used to communicate with the MCP server.
   *
   * <p>Type: string
   */
  public static final String MCP_RESOURCE_PROTOCOL = "mcp.resource.protocol";

  /**
   * The resource URI being accessed in an MCP operation.
   *
   * <p>Type: string
   */
  public static final String MCP_RESOURCE_URI = "mcp.resource.uri";

  /**
   * Name of the MCP server implementation, as declared in serverInfo.
   *
   * <p>Type: string
   */
  public static final String MCP_SERVER_NAME = "mcp.server.name";

  /**
   * Display title of the MCP server implementation, as declared in serverInfo.
   *
   * <p>Type: string
   */
  public static final String MCP_SERVER_TITLE = "mcp.server.title";

  /**
   * Version of the MCP server implementation, as declared in serverInfo.
   *
   * <p>Type: string
   */
  public static final String MCP_SERVER_VERSION = "mcp.server.version";

  /**
   * Identifier for an MCP protocol session, when the operation belongs to a session.
   *
   * <p>Type: string
   */
  public static final String MCP_SESSION_ID = "mcp.session.id";

  /**
   * Name of the MCP tool being called.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_NAME} (gen_ai.tool.name) instead - OTel uses gen_ai.tool.name for MCP tool names
   */
  @Deprecated
  public static final String MCP_TOOL_NAME = "mcp.tool.name";

  /**
   * Legacy text content of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_CONTENT = "mcp.tool.result.<key>.content";

  /**
   * Legacy content type of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_CONTENT_TYPE = "mcp.tool.result.<key>.content_type";

  /**
   * Legacy length of the data string in UTF-16 code units of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: integer
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_DATA_SIZE = "mcp.tool.result.<key>.data_size";

  /**
   * Legacy MIME type of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_MIME_TYPE = "mcp.tool.result.<key>.mime_type";

  /**
   * Legacy resource link name of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_NAME = "mcp.tool.result.<key>.name";

  /**
   * Legacy embedded resource MIME type of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_RESOURCE_MIME_TYPE = "mcp.tool.result.<key>.resource_mime_type";

  /**
   * Legacy embedded resource URI of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_RESOURCE_URI = "mcp.tool.result.<key>.resource_uri";

  /**
   * Legacy resource link URI of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_URI = "mcp.tool.result.<key>.uri";

  /**
   * The content of the tool result.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead - OTel uses gen_ai.tool.call.result for MCP tool results
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_CONTENT = "mcp.tool.result.content";

  /**
   * Number of content items in the tool result.
   *
   * <p>Type: integer
   *
   * @deprecated No replacement at this time - A count can be calculated from the value of the gen_ai.tool.call.result attribute.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_CONTENT_COUNT = "mcp.tool.result.content_count";

  /**
   * Legacy content type of the content item in a single-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_CONTENT_TYPE = "mcp.tool.result.content_type";

  /**
   * Legacy length of the data string in UTF-16 code units of the content item in a single-item MCP tool result.
   *
   * <p>Type: integer
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_DATA_SIZE = "mcp.tool.result.data_size";

  /**
   * Whether a tool execution resulted in an error.
   *
   * <p>Type: boolean
   *
   * @deprecated Use {@link #ERROR_TYPE} (error.type) instead - OTel uses error.type set to 'tool_error' when isError is true. Cannot be automatically backfilled due to type mismatch (boolean vs string).
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_IS_ERROR = "mcp.tool.result.is_error";

  /**
   * Legacy MIME type of the content item in a single-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_MIME_TYPE = "mcp.tool.result.mime_type";

  /**
   * Legacy resource link name of the content item in a single-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_NAME = "mcp.tool.result.name";

  /**
   * Legacy embedded resource MIME type of the content item in a single-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_RESOURCE_MIME_TYPE = "mcp.tool.result.resource_mime_type";

  /**
   * Legacy embedded resource URI of the content item in a single-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_RESOURCE_URI = "mcp.tool.result.resource_uri";

  /**
   * Legacy resource link URI of the content item in a single-item MCP tool result.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_URI = "mcp.tool.result.uri";

  /**
   * MCP transport implementation name, such as the transport class name. This identifies the implementation, not the network transport or application protocol.
   *
   * <p>Type: string
   */
  public static final String MCP_TRANSPORT = "mcp.transport";

  /**
   * Attributes from the Mapped Diagnostic Context (MDC) present at the moment the log record was created. The MDC is supported by all the most popular logging solutions in the Java ecosystem, and it's usually implemented as a thread-local map that stores context for e.g. a specific request.
   *
   * <p>Type: string
   */
  public static final String MDC_KEY = "mdc.<key>";

  /**
   * Base key for {@link #MDC_KEY}. Use with a dynamic suffix, e.g. {@code MDC_KEY_BASE + "." + key}.
   */
  public static final String MDC_KEY_BASE = "mdc";

  /**
   * The number of messages sent, received, or processed in the scope of the batching operation.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_BATCH_MESSAGE_COUNT = "messaging.batch.message_count";

  /**
   * The name of the root job of the BullMQ flow that FlowProducer.add() adds.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_BULLMQ_FLOW_NAME = "messaging.bullmq.flow.name";

  /**
   * The time in milliseconds since the Unix epoch when the current attempt of the BullMQ job finished.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_BULLMQ_JOB_ATTEMPT_FINISHED_TIMESTAMP = "messaging.bullmq.job.attempt_finished_timestamp";

  /**
   * The names of the BullMQ jobs or flows that one bulk operation adds, for example Queue.addBulk().
   *
   * <p>Type: string[]
   */
  public static final String MESSAGING_BULLMQ_JOB_BULK_NAMES = "messaging.bullmq.job.bulk.names";

  /**
   * The deduplication ID that Queue.removeDeduplicationKey() removes.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_BULLMQ_JOB_DEDUPLICATION_KEY = "messaging.bullmq.job.deduplication.key";

  /**
   * The IDs of the BullMQ jobs that Queue.clean() removed.
   *
   * <p>Type: string[]
   */
  public static final String MESSAGING_BULLMQ_JOB_IDS = "messaging.bullmq.job.ids";

  /**
   * The key that a BullMQ remove operation for a debounce or repeatable key gets, for example Queue.removeDebounceKey().
   *
   * <p>Type: string
   */
  public static final String MESSAGING_BULLMQ_JOB_KEY = "messaging.bullmq.job.key";

  /**
   * The name of the BullMQ job, which the user passes to Queue.add() to identify the kind of work.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_BULLMQ_JOB_NAME = "messaging.bullmq.job.name";

  /**
   * The time in milliseconds since the Unix epoch when the Worker started to process the BullMQ job.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_BULLMQ_JOB_PROCESSED_TIMESTAMP = "messaging.bullmq.job.processed_timestamp";

  /**
   * The ID of the BullMQ job scheduler that adds the job.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_BULLMQ_JOB_SCHEDULER_ID = "messaging.bullmq.job.scheduler.id";

  /**
   * The state of the BullMQ job that a job metric counts.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_BULLMQ_JOB_STATE = "messaging.bullmq.job.state";

  /**
   * The job state from which Queue.clean() removes BullMQ jobs.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_BULLMQ_JOB_TYPE = "messaging.bullmq.job.type";

  /**
   * The number of BullMQ jobs that Queue.clean() removed.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_BULLMQ_QUEUE_CLEAN_COUNT = "messaging.bullmq.queue.clean.count";

  /**
   * The maximum number of BullMQ jobs that Queue.clean() removes.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_BULLMQ_QUEUE_CLEAN_LIMIT = "messaging.bullmq.queue.clean.limit";

  /**
   * Whether Queue.drain() also removes the delayed BullMQ jobs.
   *
   * <p>Type: boolean
   */
  public static final String MESSAGING_BULLMQ_QUEUE_DRAIN_DELAY = "messaging.bullmq.queue.drain.delay";

  /**
   * The maximum number of events that Queue.trimEvents() keeps in the BullMQ event stream.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_BULLMQ_QUEUE_EVENT_MAX_LENGTH = "messaging.bullmq.queue.event.max_length";

  /**
   * The grace period in milliseconds that Queue.clean() uses. Only BullMQ jobs that are older are removed.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_BULLMQ_QUEUE_GRACE = "messaging.bullmq.queue.grace";

  /**
   * The BullMQ job state that the queue job count metric counts.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_BULLMQ_QUEUE_JOBS_STATE = "messaging.bullmq.queue.jobs.state";

  /**
   * The time in milliseconds for which Queue.rateLimit() rate-limits the BullMQ queue.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_BULLMQ_QUEUE_RATE_LIMIT = "messaging.bullmq.queue.rate_limit";

  /**
   * Whether Worker.pause() returns without waiting for the active BullMQ jobs to finish.
   *
   * <p>Type: boolean
   */
  public static final String MESSAGING_BULLMQ_WORKER_DO_NOT_WAIT_ACTIVE = "messaging.bullmq.worker.do_not_wait_active";

  /**
   * Whether Worker.close() closes the Worker without waiting for the active BullMQ jobs to finish.
   *
   * <p>Type: boolean
   */
  public static final String MESSAGING_BULLMQ_WORKER_FORCE_CLOSE = "messaging.bullmq.worker.force_close";

  /**
   * The IDs of the BullMQ jobs whose locks the Worker extends.
   *
   * <p>Type: string[]
   */
  public static final String MESSAGING_BULLMQ_WORKER_JOBS_TO_EXTEND_LOCKS = "messaging.bullmq.worker.jobs_to_extend_locks";

  /**
   * The name that the user gives to the BullMQ Worker in its options.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_BULLMQ_WORKER_NAME = "messaging.bullmq.worker.name";

  /**
   * The time in milliseconds for which Worker.rateLimit() rate-limits the BullMQ Worker.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_BULLMQ_WORKER_RATE_LIMIT = "messaging.bullmq.worker.rate_limit";

  /**
   * The IDs of the stalled BullMQ jobs that the Worker moved back to the wait state.
   *
   * <p>Type: string[]
   */
  public static final String MESSAGING_BULLMQ_WORKER_STALLED_JOBS = "messaging.bullmq.worker.stalled_jobs";

  /**
   * A unique identifier for the client that consumes or produces a message.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_CLIENT_ID = "messaging.client.id";

  /**
   * The conversation ID identifying the conversation to which the message belongs, represented as a string. Sometimes called "Correlation ID".
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MESSAGING_MESSAGE_CONVERSATION_ID} (messaging.message.conversation_id) instead - This attribute is being deprecated in favor of messaging.message.conversation_id.
   */
  @Deprecated
  public static final String MESSAGING_CONVERSATION_ID = "messaging.conversation_id";

  /**
   * The message destination name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MESSAGING_DESTINATION_NAME} (messaging.destination.name) instead - This attribute is being deprecated in favor of messaging.destination.name, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String MESSAGING_DESTINATION = "messaging.destination";

  /**
   * The message destination connection.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_DESTINATION_CONNECTION = "messaging.destination.connection";

  /**
   * The message destination name.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_DESTINATION_NAME = "messaging.destination.name";

  /**
   * The identifier of the partition messages are sent to or received from, unique within the messaging.destination.name.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_DESTINATION_PARTITION_ID = "messaging.destination.partition.id";

  /**
   * The kind of message destination.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Deprecated from OTEL, which now models the destination kind via messaging.operation.type and messaging.destination.name.
   */
  @Deprecated
  public static final String MESSAGING_DESTINATION_KIND = "messaging.destination_kind";

  /**
   * Message keys in Kafka are used for grouping alike messages to ensure they're processed on the same partition. They differ from messaging.message.id in that they're not unique. If the key is null, the attribute MUST NOT be set.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_KAFKA_MESSAGE_KEY = "messaging.kafka.message.key";

  /**
   * A boolean that is true if the message is a tombstone.
   *
   * <p>Type: boolean
   */
  public static final String MESSAGING_KAFKA_MESSAGE_TOMBSTONE = "messaging.kafka.message.tombstone";

  /**
   * The offset of a record in the corresponding Kafka partition.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_KAFKA_OFFSET = "messaging.kafka.offset";

  /**
   * The size of the message body in bytes.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_MESSAGE_BODY_SIZE = "messaging.message.body.size";

  /**
   * The conversation ID identifying the conversation to which the message belongs, represented as a string. Sometimes called "Correlation ID".
   *
   * <p>Type: string
   */
  public static final String MESSAGING_MESSAGE_CONVERSATION_ID = "messaging.message.conversation_id";

  /**
   * The size of the message body and metadata in bytes.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_MESSAGE_ENVELOPE_SIZE = "messaging.message.envelope.size";

  /**
   * A value used by the messaging system as an identifier for the message, represented as a string.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_MESSAGE_ID = "messaging.message.id";

  /**
   * The latency between when the message was published and received.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_MESSAGE_RECEIVE_LATENCY = "messaging.message.receive.latency";

  /**
   * The amount of attempts to send the message.
   *
   * <p>Type: integer
   */
  public static final String MESSAGING_MESSAGE_RETRY_COUNT = "messaging.message.retry.count";

  /**
   * The messaging system as identified by the client instrumentation.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MESSAGING_SYSTEM} (messaging.system) instead - The correct name of this attribute is messaging.system
   */
  @Deprecated
  public static final String MESSAGING_MESSAGE_SYSTEM = "messaging.message.system";

  /**
   * A value used by the messaging system as an identifier for the message, represented as a string.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MESSAGING_MESSAGE_ID} (messaging.message.id) instead - This attribute is being deprecated in favor of messaging.message.id.
   */
  @Deprecated
  public static final String _MESSAGING_MESSAGE_ID = "messaging.message_id";

  /**
   * The name of the messaging operation being performed.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MESSAGING_OPERATION_NAME} (messaging.operation.name) instead - This attribute is being deprecated in favor of messaging.operation.name.
   */
  @Deprecated
  public static final String MESSAGING_OPERATION = "messaging.operation";

  /**
   * The name of the messaging operation being performed
   *
   * <p>Type: string
   */
  public static final String MESSAGING_OPERATION_NAME = "messaging.operation.name";

  /**
   * A string identifying the type of the messaging operation
   *
   * <p>Type: string
   */
  public static final String MESSAGING_OPERATION_TYPE = "messaging.operation.type";

  /**
   * OSI application layer or non-OSI equivalent.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_NAME} (network.protocol.name) instead - This attribute is being deprecated in favor of network.protocol.name.
   */
  @Deprecated
  public static final String MESSAGING_PROTOCOL = "messaging.protocol";

  /**
   * The actual version of the protocol used for network communication.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_VERSION} (network.protocol.version) instead - This attribute is being deprecated in favor of network.protocol.version.
   */
  @Deprecated
  public static final String MESSAGING_PROTOCOL_VERSION = "messaging.protocol_version";

  /**
   * RabbitMQ message routing key.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_RABBITMQ_DESTINATION_ROUTING_KEY = "messaging.rabbitmq.destination.routing_key";

  /**
   * RabbitMQ message routing key.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MESSAGING_RABBITMQ_DESTINATION_ROUTING_KEY} (messaging.rabbitmq.destination.routing_key) instead - This attribute is being deprecated in favor of messaging.rabbitmq.destination.routing_key.
   */
  @Deprecated
  public static final String MESSAGING_RABBITMQ_ROUTING_KEY = "messaging.rabbitmq.routing_key";

  /**
   * The messaging system as identified by the client instrumentation.
   *
   * <p>Type: string
   */
  public static final String MESSAGING_SYSTEM = "messaging.system";

  /**
   * The connection string of the messaging broker.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead - This attribute is being deprecated in favor of url.full.
   */
  @Deprecated
  public static final String MESSAGING_URL = "messaging.url";

  /**
   * The HTTP method used.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #HTTP_REQUEST_METHOD} (http.request.method) instead
   */
  @Deprecated
  public static final String METHOD = "method";

  /**
   * The name of the middleware.
   *
   * <p>Type: string
   */
  public static final String MIDDLEWARE_NAME = "middleware.name";

  /**
   * The origin of the navigation (usually client side router navigations). Should preferably be a parameterized template (like url.template) or a URL path otherwise.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_ORIGIN} (router.navigation.origin) instead - Moved to the router.* namespace to separate client-side router navigations from browser navigations.
   */
  @Deprecated
  public static final String NAVIGATION_ORIGIN = "navigation.origin";

  /**
   * The identifier of the matched client-side route, as assigned by the routing framework (e.g., vue-router name, react-router id).
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_ROUTE_ID} (router.navigation.route.id) instead - Moved to the router.* namespace to separate client-side router navigations from browser navigations.
   */
  @Deprecated
  public static final String NAVIGATION_ROUTE_ID = "navigation.route.id";

  /**
   * The type of navigation done by a client-side router.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_TYPE} (router.navigation.type) instead - Moved to the router.* namespace to separate client-side router navigations from browser navigations.
   */
  @Deprecated
  public static final String NAVIGATION_TYPE = "navigation.type";

  /**
   * The elapsed number of milliseconds between the start of the resource fetch and when it was completed or aborted by the user agent.
   *
   * <p>Type: integer
   */
  public static final String NEL_ELAPSED_TIME = "nel.elapsed_time";

  /**
   * If request failed, the phase of its network error. If request succeeded, "application".
   *
   * <p>Type: string
   */
  public static final String NEL_PHASE = "nel.phase";

  /**
   * request's referrer, as determined by the referrer policy associated with its client.
   *
   * <p>Type: string
   */
  public static final String NEL_REFERRER = "nel.referrer";

  /**
   * The sampling fraction used to determine if the request should be sampled.
   *
   * <p>Type: double
   */
  public static final String NEL_SAMPLING_FRACTION = "nel.sampling_fraction";

  /**
   * The sampling function used to determine if the request should be sampled.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #NEL_SAMPLING_FRACTION} (nel.sampling_fraction) instead - The correct name of this attribute is nel.sampling_fraction
   */
  @Deprecated
  public static final String NEL_SAMPLING_FUNCTION = "nel.sampling_function";

  /**
   * If request failed, the type of its network error. If request succeeded, "ok".
   *
   * <p>Type: string
   */
  public static final String NEL_TYPE = "nel.type";

  /**
   * Local address of the network connection - IP address or Unix domain socket name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_LOCAL_ADDRESS} (network.local.address) instead
   */
  @Deprecated
  public static final String NET_HOST_IP = "net.host.ip";

  /**
   * Server domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead
   */
  @Deprecated
  public static final String NET_HOST_NAME = "net.host.name";

  /**
   * Server port number.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #SERVER_PORT} (server.port) instead
   */
  @Deprecated
  public static final String NET_HOST_PORT = "net.host.port";

  /**
   * Peer address of the network connection - IP address or Unix domain socket name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_PEER_ADDRESS} (network.peer.address) instead
   */
  @Deprecated
  public static final String NET_PEER_IP = "net.peer.ip";

  /**
   * Server domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead - Deprecated, use server.address on client spans and client.address on server spans.
   */
  @Deprecated
  public static final String NET_PEER_NAME = "net.peer.name";

  /**
   * Peer port number.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #SERVER_PORT} (server.port) instead - Deprecated, use server.port on client spans and client.port on server spans.
   */
  @Deprecated
  public static final String NET_PEER_PORT = "net.peer.port";

  /**
   * OSI application layer or non-OSI equivalent.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_NAME} (network.protocol.name) instead
   */
  @Deprecated
  public static final String NET_PROTOCOL_NAME = "net.protocol.name";

  /**
   * The actual version of the protocol used for network communication.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_VERSION} (network.protocol.version) instead
   */
  @Deprecated
  public static final String NET_PROTOCOL_VERSION = "net.protocol.version";

  /**
   * OSI transport and network layer
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_TRANSPORT} (network.transport) instead - Deprecated, use network.transport and network.type.
   */
  @Deprecated
  public static final String NET_SOCK_FAMILY = "net.sock.family";

  /**
   * Local address of the network connection mapping to Unix domain socket name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_LOCAL_ADDRESS} (network.local.address) instead
   */
  @Deprecated
  public static final String NET_SOCK_HOST_ADDR = "net.sock.host.addr";

  /**
   * Local port number of the network connection.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #NETWORK_LOCAL_PORT} (network.local.port) instead
   */
  @Deprecated
  public static final String NET_SOCK_HOST_PORT = "net.sock.host.port";

  /**
   * Peer address of the network connection - IP address
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_PEER_ADDRESS} (network.peer.address) instead
   */
  @Deprecated
  public static final String NET_SOCK_PEER_ADDR = "net.sock.peer.addr";

  /**
   * Peer address of the network connection - Unix domain socket name
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - Deprecated from OTEL, no replacement at this time
   */
  @Deprecated
  public static final String NET_SOCK_PEER_NAME = "net.sock.peer.name";

  /**
   * Peer port number of the network connection.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #NETWORK_PEER_PORT} (network.peer.port) instead
   */
  @Deprecated
  public static final String NET_SOCK_PEER_PORT = "net.sock.peer.port";

  /**
   * OSI transport layer or inter-process communication method.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_TRANSPORT} (network.transport) instead - This attribute is being deprecated in favor of network.transport. The values change from ip_tcp and ip_udp to tcp and udp, so the old value cannot be copied over.
   */
  @Deprecated
  public static final String NET_TRANSPORT = "net.transport";

  /**
   * Specifies the effective type of the current connection (e.g. slow-2g, 2g, 3g, 4g).
   *
   * <p>Type: string
   */
  public static final String NETWORK_CONNECTION_EFFECTIVE_TYPE = "network.connection.effective_type";

  /**
   * Specifies the estimated effective round-trip time of the current connection, in milliseconds.
   *
   * <p>Type: integer
   */
  public static final String NETWORK_CONNECTION_RTT = "network.connection.rtt";

  /**
   * Specifies the type of the current connection (e.g. wifi, ethernet, cellular , etc).
   *
   * <p>Type: string
   */
  public static final String NETWORK_CONNECTION_TYPE = "network.connection.type";

  /**
   * Local address of the network connection - IP address or Unix domain socket name.
   *
   * <p>Type: string
   */
  public static final String NETWORK_LOCAL_ADDRESS = "network.local.address";

  /**
   * Local port number of the network connection.
   *
   * <p>Type: integer
   */
  public static final String NETWORK_LOCAL_PORT = "network.local.port";

  /**
   * Peer address of the network connection - IP address or Unix domain socket name.
   *
   * <p>Type: string
   */
  public static final String NETWORK_PEER_ADDRESS = "network.peer.address";

  /**
   * Peer port number of the network connection.
   *
   * <p>Type: integer
   */
  public static final String NETWORK_PEER_PORT = "network.peer.port";

  /**
   * OSI application layer or non-OSI equivalent.
   *
   * <p>Type: string
   */
  public static final String NETWORK_PROTOCOL_NAME = "network.protocol.name";

  /**
   * The actual version of the protocol used for network communication.
   *
   * <p>Type: string
   */
  public static final String NETWORK_PROTOCOL_VERSION = "network.protocol.version";

  /**
   * OSI transport layer or inter-process communication method.
   *
   * <p>Type: string
   */
  public static final String NETWORK_TRANSPORT = "network.transport";

  /**
   * OSI network layer or non-OSI equivalent.
   *
   * <p>Type: string
   */
  public static final String NETWORK_TYPE = "network.type";

  /**
   * The build ID of the operating system.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #OS_BUILD_ID} (os.build_id) instead
   */
  @Deprecated
  public static final String OS_BUILD = "os.build";

  /**
   * The build ID of the operating system.
   *
   * <p>Type: string
   */
  public static final String OS_BUILD_ID = "os.build_id";

  /**
   * Human readable (not intended to be parsed) OS version information, like e.g. reported by ver or lsb_release -a commands.
   *
   * <p>Type: string
   */
  public static final String OS_DESCRIPTION = "os.description";

  /**
   * An independent kernel version string. Typically the entire output of the `uname` syscall.
   *
   * <p>Type: string
   */
  public static final String OS_KERNEL_VERSION = "os.kernel_version";

  /**
   * Human readable operating system name.
   *
   * <p>Type: string
   */
  public static final String OS_NAME = "os.name";

  /**
   * An unprocessed description string obtained by the operating system. For some well-known runtimes, Sentry will attempt to parse `name` and `version` from this string, if they are not explicitly given.
   *
   * <p>Type: string
   */
  public static final String OS_RAW_DESCRIPTION = "os.raw_description";

  /**
   * Whether the operating system has been jailbroken or rooted.
   *
   * <p>Type: boolean
   */
  public static final String OS_ROOTED = "os.rooted";

  /**
   * Whether the OS runs in dark mode or light mode.
   *
   * <p>Type: string
   */
  public static final String OS_THEME = "os.theme";

  /**
   * The operating system type.
   *
   * <p>Type: string
   */
  public static final String OS_TYPE = "os.type";

  /**
   * The version of the operating system.
   *
   * <p>Type: string
   */
  public static final String OS_VERSION = "os.version";

  /**
   * The span kind (https://opentelemetry.io/docs/concepts/signals/traces/#span-kind). Deprecated, use `sentry.kind` instead.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_KIND} (sentry.kind) instead - Deprecated in favor of sentry.kind
   */
  @Deprecated
  public static final String OTEL_KIND = "otel.kind";

  /**
   * The name of the instrumentation scope - (InstrumentationScope.Name in OTLP).
   *
   * <p>Type: string
   */
  public static final String OTEL_SCOPE_NAME = "otel.scope.name";

  /**
   * The version of the instrumentation scope - (InstrumentationScope.Version in OTLP).
   *
   * <p>Type: string
   */
  public static final String OTEL_SCOPE_VERSION = "otel.scope.version";

  /**
   * Name of the code, either “OK” or “ERROR”. MUST NOT be set if the status code is UNSET.
   *
   * <p>Type: string
   */
  public static final String OTEL_STATUS_CODE = "otel.status_code";

  /**
   * Description of the Status if it has a value, otherwise not set.
   *
   * <p>Type: string
   */
  public static final String OTEL_STATUS_DESCRIPTION = "otel.status_description";

  /**
   * Set on a pageload span. The time in seconds from the start of the server render of the reused part of the page to the start of the span.
   *
   * <p>Type: integer
   */
  public static final String PAGE_SERVER_RENDERING_AGE = "page.server_rendering.age";

  /**
   * Set on a pageload span. Describes how the server rendered the content of the page: to reuse it for other requests, only for this request, or a mix of both.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `static` - The server rendered the whole page to reuse it for other requests, for example a page from the build, a Next.js ISR page, or a Nuxt `swr` route.<br>
   * - `partially_static` - The server reuses a static part of the page, and renders the other parts for this request in the same response (Next.js Partial Prerendering).<br>
   * - `dynamic` - The server rendered the whole page only for this request. Set only when the SDK knows that the server reused no part of the page. If the SDK cannot tell `dynamic` from `partially_static`, it leaves the attribute unset.
   */
  public static final String PAGE_SERVER_RENDERING_TYPE = "page.server_rendering.type";

  /**
   * Decoded parameters extracted from a URL path. Usually added by client-side routing frameworks like vue-router.
   *
   * <p>Type: string
   */
  public static final String PARAMS_KEY = "params.<key>";

  /**
   * Base key for {@link #PARAMS_KEY}. Use with a dynamic suffix, e.g. {@code PARAMS_KEY_BASE + "." + key}.
   */
  public static final String PARAMS_KEY_BASE = "params";

  /**
   * The time between initiating a navigation to a page and the browser activating the page
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #BROWSER_PERFORMANCE_NAVIGATION_ACTIVATION_START} (browser.performance.navigation.activation_start) instead - The activationStart is now recorded as the browser.performance.navigation.activation_start attribute.
   */
  @Deprecated
  public static final String PERFORMANCE_ACTIVATIONSTART = "performance.activationStart";

  /**
   * The browser's performance.timeOrigin timestamp representing the time when the pageload was initiated
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #BROWSER_PERFORMANCE_TIME_ORIGIN} (browser.performance.time_origin) instead - The timeOrigin is now recorded as the browser.performance.time_origin attribute.
   */
  @Deprecated
  public static final String PERFORMANCE_TIMEORIGIN = "performance.timeOrigin";

  /**
   * The destination port for a TCP connection.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #SERVER_PORT} (server.port) instead - Old namespace-less attribute, to be replaced with server.port for span-first future
   */
  @Deprecated
  public static final String PORT = "port";

  /**
   * Also used by mobile SDKs to indicate the previous route in the application.
   *
   * <p>Type: string
   */
  public static final String PREVIOUS_ROUTE = "previous_route";

  /**
   * All the command arguments (including the command/executable itself) as received by the process.
   *
   * <p>Type: string[]
   */
  public static final String PROCESS_COMMAND_ARGS = "process.command_args";

  /**
   * The name of the executable that started the process.
   *
   * <p>Type: string
   */
  public static final String PROCESS_EXECUTABLE_NAME = "process.executable.name";

  /**
   * The process ID of the running process.
   *
   * <p>Type: integer
   */
  public static final String PROCESS_PID = "process.pid";

  /**
   * An additional description about the runtime of the process, for example a specific vendor customization of the runtime environment. Equivalent to `raw_description` in the Sentry runtime context.
   *
   * <p>Type: string
   */
  public static final String PROCESS_RUNTIME_DESCRIPTION = "process.runtime.description";

  /**
   * The kind of BEAM memory a measurement covers: processes, atom, binary, code, ets, or other for the rest of the VM total.
   *
   * <p>Type: string
   */
  public static final String PROCESS_RUNTIME_ELIXIR_MEMORY_TYPE = "process.runtime.elixir.memory.type";

  /**
   * The kind of BEAM run queue a measurement covers: cpu for the normal and dirty CPU scheduler run queues, io for the dirty IO run queue.
   *
   * <p>Type: string
   */
  public static final String PROCESS_RUNTIME_ELIXIR_RUN_QUEUE_TYPE = "process.runtime.elixir.run_queue.type";

  /**
   * The name of the runtime engine.
   *
   * <p>Type: string
   */
  public static final String PROCESS_RUNTIME_ENGINE_NAME = "process.runtime.engine.name";

  /**
   * The version of the runtime engine.
   *
   * <p>Type: string
   */
  public static final String PROCESS_RUNTIME_ENGINE_VERSION = "process.runtime.engine.version";

  /**
   * The name of the runtime. Equivalent to `name` in the Sentry runtime context.
   *
   * <p>Type: string
   */
  public static final String PROCESS_RUNTIME_NAME = "process.runtime.name";

  /**
   * The version of the runtime of this process, as returned by the runtime without modification. Equivalent to `version` in the Sentry runtime context.
   *
   * <p>Type: string
   */
  public static final String PROCESS_RUNTIME_VERSION = "process.runtime.version";

  /**
   * The ID of the Sentry profile the span is associated with. This is only meaningful for transaction-based profiling.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_PROFILE_ID} (sentry.profile_id) instead
   */
  @Deprecated
  public static final String PROFILE_ID = "profile_id";

  /**
   * An item in a query string. Usually added by client-side routing frameworks like vue-router.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #URL_QUERY} (url.query) instead - Instead of sending items individually in query.&lt;key&gt;, they should be sent all together with url.query.
   */
  @Deprecated
  public static final String QUERY_KEY = "query.<key>";

  /**
   * Base key for {@link #QUERY_KEY}. Use with a dynamic suffix, e.g. {@code QUERY_KEY_BASE + "." + key}.
   *
   * @deprecated Use {@link #URL_QUERY} (url.query) instead - Instead of sending items individually in query.&lt;key&gt;, they should be sent all together with url.query.
   */
  @Deprecated
  public static final String QUERY_KEY_BASE = "query";

  /**
   * The database query being executed.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_QUERY_TEXT} (db.query.text) instead - While this attribute never specifically required parameterization, the replacement, db.query.text, does.
   */
  @Deprecated
  public static final String QUERY = "query";

  /**
   * The version of the React framework
   *
   * <p>Type: string
   */
  public static final String REACT_VERSION = "react.version";

  /**
   * The React Native architecture the app is running on. `new` for the New Architecture, where native modules are resolved as TurboModules through `TurboModuleRegistry`, `legacy` for the Old Architecture bridge.
   *
   * <p>Type: string
   */
  public static final String REACT_NATIVE_ARCHITECTURE = "react_native.architecture";

  /**
   * The number of native module calls observed during the lifetime of the span.
   *
   * <p>Type: integer
   */
  public static final String REACT_NATIVE_MODULE_CALL_COUNT = "react_native.module.call.count";

  /**
   * The number of distinct native module and method pairs called during the lifetime of the span. Useful as a cardinality signal when the per-method breakdown has been truncated.
   *
   * <p>Type: integer
   */
  public static final String REACT_NATIVE_MODULE_CALL_DISTINCT_COUNT = "react_native.module.call.distinct_count";

  /**
   * The duration of the slowest single native module call observed during the lifetime of the span, in milliseconds.
   *
   * <p>Type: double
   */
  public static final String REACT_NATIVE_MODULE_DURATION_MAX = "react_native.module.duration.max";

  /**
   * The combined wall-clock duration of all native module calls observed during the lifetime of the span, in milliseconds. Calls overlap, so this can exceed the span duration.
   *
   * <p>Type: double
   */
  public static final String REACT_NATIVE_MODULE_DURATION_TOTAL = "react_native.module.duration.total";

  /**
   * The number of native module calls that failed during the lifetime of the span. A call counts as failed when it threw, rejected, or — on the Old Architecture bridge only — invoked its failure callback.
   *
   * <p>Type: integer
   */
  public static final String REACT_NATIVE_MODULE_ERROR_COUNT = "react_native.module.error.count";

  /**
   * Whether the native module call completed synchronously or reported completion later through a Promise or a callback. One of `sync` or `async`.
   *
   * <p>Type: string
   */
  public static final String REACT_NATIVE_MODULE_KIND = "react_native.module.kind";

  /**
   * The name of the native module method that was called.
   *
   * <p>Type: string
   */
  public static final String REACT_NATIVE_MODULE_METHOD = "react_native.module.method";

  /**
   * The name of the native module the call was dispatched to. On the New Architecture this is the TurboModule name, on the Old Architecture the `NativeModules` key.
   *
   * <p>Type: string
   */
  public static final String REACT_NATIVE_MODULE_NAME = "react_native.module.name";

  /**
   * The total duration attributed to `react_native.module.top.name`, in milliseconds.
   *
   * <p>Type: double
   */
  public static final String REACT_NATIVE_MODULE_TOP_DURATION = "react_native.module.top.duration";

  /**
   * The native module and method that accounted for the most total duration during the lifetime of the span, formatted as `&lt;module&gt;.&lt;method&gt;`.
   *
   * <p>Type: string
   */
  public static final String REACT_NATIVE_MODULE_TOP_NAME = "react_native.module.top.name";

  /**
   * The name of the Redis operation being executed.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_OPERATION_NAME} (db.operation.name) instead
   */
  @Deprecated
  public static final String REDIS_COMMAND = "redis.command";

  /**
   * The key the Redis command is operating on.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DB_REDIS_KEY} (db.redis.key) instead - This attribute is being deprecated in favor of db.redis.key, which is the preferred replacement.
   */
  @Deprecated
  public static final String REDIS_KEY = "redis.key";

  /**
   * The sentry release.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_RELEASE} (sentry.release) instead
   */
  @Deprecated
  public static final String RELEASE = "release";

  /**
   * Remix form data, &lt;key&gt; being the form data key, the value being the form data value.
   *
   * <p>Type: string
   */
  public static final String REMIX_ACTION_FORM_DATA_KEY = "remix.action_form_data.<key>";

  /**
   * Base key for {@link #REMIX_ACTION_FORM_DATA_KEY}. Use with a dynamic suffix, e.g. {@code REMIX_ACTION_FORM_DATA_KEY_BASE + "." + key}.
   */
  public static final String REMIX_ACTION_FORM_DATA_KEY_BASE = "remix.action_form_data";

  /**
   * The id of the sentry replay.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_REPLAY_ID} (sentry.replay_id) instead
   */
  @Deprecated
  public static final String REPLAYID = "replayId";

  /**
   * The id of the sentry replay.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_REPLAY_ID} (sentry.replay_id) instead
   */
  @Deprecated
  public static final String REPLAY_ID = "replay_id";

  /**
   * The software deployment environment name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_ENVIRONMENT} (sentry.environment) instead
   */
  @Deprecated
  public static final String RESOURCE_DEPLOYMENT_ENVIRONMENT = "resource.deployment.environment";

  /**
   * The software deployment environment name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_ENVIRONMENT} (sentry.environment) instead
   */
  @Deprecated
  public static final String RESOURCE_DEPLOYMENT_ENVIRONMENT_NAME = "resource.deployment.environment.name";

  /**
   * The render blocking status of the resource.
   *
   * <p>Type: string
   */
  public static final String RESOURCE_RENDER_BLOCKING_STATUS = "resource.render_blocking_status";

  /**
   * The matched route, that is, the path template in the format used by the respective server framework. Also used by mobile SDKs to indicate the current route in the application.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #HTTP_ROUTE} (http.route) instead
   */
  @Deprecated
  public static final String ROUTE = "route";

  /**
   * The origin of the navigation (usually client side router navigations). Should preferably be a parameterized template (like url.template) or a URL path otherwise.
   *
   * <p>Type: string
   */
  public static final String ROUTER_NAVIGATION_ORIGIN = "router.navigation.origin";

  /**
   * The identifier of the matched client-side route, as assigned by the routing framework (e.g., vue-router name, react-router id).
   *
   * <p>Type: string
   */
  public static final String ROUTER_NAVIGATION_ROUTE_ID = "router.navigation.route.id";

  /**
   * The type of navigation done by a client-side router.
   *
   * <p>Type: string
   */
  public static final String ROUTER_NAVIGATION_TYPE = "router.navigation.type";

  /**
   * The numeric status code of the gRPC request.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #RPC_RESPONSE_STATUS_CODE} (rpc.response.status_code) instead - Cannot be automatically backfilled due to type mismatch (integer vs string); rpc.grpc.status_code is a numeric gRPC status code while rpc.response.status_code is the string status name.
   */
  @Deprecated
  public static final String RPC_GRPC_STATUS_CODE = "rpc.grpc.status_code";

  /**
   * The fully-qualified logical name of the method from the RPC interface perspective.
   *
   * <p>Type: string
   */
  public static final String RPC_METHOD = "rpc.method";

  /**
   * Status code of the RPC returned by the RPC server or generated by the client.
   *
   * <p>Type: string
   */
  public static final String RPC_RESPONSE_STATUS_CODE = "rpc.response.status_code";

  /**
   * The full (logical) name of the service being called, including its package name, if applicable.
   *
   * <p>Type: string
   */
  public static final String RPC_SERVICE = "rpc.service";

  /**
   * A string identifying the remoting system.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #RPC_SYSTEM_NAME} (rpc.system.name) instead - This attribute is being deprecated in favor of rpc.system.name, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String RPC_SYSTEM = "rpc.system";

  /**
   * A string identifying the remoting system.
   *
   * <p>Type: string
   */
  public static final String RPC_SYSTEM_NAME = "rpc.system.name";

  /**
   * The application build string, when it is separate from the version.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - The runtime.* namespace is deprecated in favor of process.runtime.*. No direct OTel equivalent exists for this attribute.
   */
  @Deprecated
  public static final String RUNTIME_BUILD = "runtime.build";

  /**
   * The name of the runtime. For example node, CPython, or rustc.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #PROCESS_RUNTIME_NAME} (process.runtime.name) instead - Prefer OTel-aligned process.runtime.name
   */
  @Deprecated
  public static final String RUNTIME_NAME = "runtime.name";

  /**
   * Unprocessed description string as obtained from the runtime. Used to extract name and version for well-known runtimes.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #PROCESS_RUNTIME_DESCRIPTION} (process.runtime.description) instead - Prefer OTel-aligned process.runtime.description
   */
  @Deprecated
  public static final String RUNTIME_RAW_DESCRIPTION = "runtime.raw_description";

  /**
   * The version of the runtime.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #PROCESS_RUNTIME_VERSION} (process.runtime.version) instead - Prefer OTel-aligned process.runtime.version
   */
  @Deprecated
  public static final String RUNTIME_VERSION = "runtime.version";

  /**
   * The weighted performance score for a web vital. This is defined as `score.weight.&lt;key&gt;` * `score.ratio.&lt;key&gt;`.
   *
   * <p>Type: double
   */
  public static final String SCORE_KEY = "score.<key>";

  /**
   * Base key for {@link #SCORE_KEY}. Use with a dynamic suffix, e.g. {@code SCORE_KEY_BASE + "." + key}.
   */
  public static final String SCORE_KEY_BASE = "score";

  /**
   * The score for a web vital, normalized to a number between 0 and 1.
   *
   * <p>Type: double
   */
  public static final String SCORE_RATIO_KEY = "score.ratio.<key>";

  /**
   * Base key for {@link #SCORE_RATIO_KEY}. Use with a dynamic suffix, e.g. {@code SCORE_RATIO_KEY_BASE + "." + key}.
   */
  public static final String SCORE_RATIO_KEY_BASE = "score.ratio";

  /**
   * The total performance score of a span. This is the sum of individual weighted web vital scores (see `score.&lt;key&gt;`).
   *
   * <p>Type: double
   */
  public static final String SCORE_TOTAL = "score.total";

  /**
   * The relative weight of a web vital in a span's performance score.
   *
   * <p>Type: double
   */
  public static final String SCORE_WEIGHT_KEY = "score.weight.<key>";

  /**
   * Base key for {@link #SCORE_WEIGHT_KEY}. Use with a dynamic suffix, e.g. {@code SCORE_WEIGHT_KEY_BASE + "." + key}.
   */
  public static final String SCORE_WEIGHT_KEY_BASE = "score.weight";

  /**
   * Used as a generic attribute representing the action depending on the type of span. For instance, this is the database query operation for DB spans, and the request method for HTTP spans.
   *
   * <p>Type: string
   */
  public static final String SENTRY_ACTION = "sentry.action";

  /**
   * The name of the browser.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #BROWSER_NAME} (browser.name) instead
   */
  @Deprecated
  public static final String SENTRY_BROWSER_NAME = "sentry.browser.name";

  /**
   * The version of the browser.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #BROWSER_VERSION} (browser.version) instead
   */
  @Deprecated
  public static final String SENTRY_BROWSER_VERSION = "sentry.browser.version";

  /**
   * The reason why a span ended early.
   *
   * <p>Type: string
   */
  public static final String SENTRY_CANCELLATION_REASON = "sentry.cancellation_reason";

  /**
   * The high-level category of a span, derived from the span operation or span attributes. This categorizes spans by their general purpose (e.g., database, HTTP, UI).
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `ai`<br>
   * - `ai.pipeline`<br>
   * - `app`<br>
   * - `browser`<br>
   * - `cache`<br>
   * - `console`<br>
   * - `db`<br>
   * - `event`<br>
   * - `file`<br>
   * - `function.aws`<br>
   * - `function.azure`<br>
   * - `function.gcp`<br>
   * - `function.nextjs`<br>
   * - `function.remix`<br>
   * - `graphql`<br>
   * - `grpc`<br>
   * - `http`<br>
   * - `measure`<br>
   * - `middleware`<br>
   * - `navigation`<br>
   * - `object`<br>
   * - `pageload`<br>
   * - `queue`<br>
   * - `resource`<br>
   * - `rpc`<br>
   * - `serialize`<br>
   * - `subprocess`<br>
   * - `template`<br>
   * - `topic`<br>
   * - `ui`<br>
   * - `ui.angular`<br>
   * - `ui.ember`<br>
   * - `ui.react`<br>
   * - `ui.svelte`<br>
   * - `ui.vue`<br>
   * - `view`<br>
   * - `websocket`
   */
  public static final String SENTRY_CATEGORY = "sentry.category";

  /**
   * Rate at which a telemetry item (e.g. a span, or metric) was sampled in the SDK.
   *
   * <p>Type: double
   */
  public static final String SENTRY_CLIENT_SAMPLE_RATE = "sentry.client_sample_rate";

  /**
   * The human-readable description of a span.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DESCRIPTION = "sentry.description";

  /**
   * The battery level of the device as a percentage (0-100).
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #DEVICE_BATTERY_LEVEL} (device.battery_level) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_BATTERY_LEVEL = "sentry.device.battery_level";

  /**
   * The brand of the device.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_BRAND} (device.brand) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_BRAND = "sentry.device.brand";

  /**
   * Whether the device was charging or not.
   *
   * <p>Type: boolean
   *
   * @deprecated Use {@link #DEVICE_CHARGING} (device.charging) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_CHARGING = "sentry.device.charging";

  /**
   * The classification of the device. For example, `low`, `medium`, or `high`. Typically inferred by Relay - SDKs generally do not need to set this directly.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_CLASS} (device.class) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_CLASS = "sentry.device.class";

  /**
   * The family of the device.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_FAMILY} (device.family) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_FAMILY = "sentry.device.family";

  /**
   * The locale of the device.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_LOCALE} (device.locale) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_LOCALE = "sentry.device.locale";

  /**
   * The model of the device.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_MODEL} (device.model) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_MODEL = "sentry.device.model";

  /**
   * An internal hardware revision to identify the device exactly.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_MODEL_ID} (device.model_id) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_MODEL_ID = "sentry.device.model_id";

  /**
   * The user-assigned name of the mobile device.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_NAME} (device.name) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_NAME = "sentry.device.name";

  /**
   * Whether the device was online or not.
   *
   * <p>Type: boolean
   *
   * @deprecated Use {@link #DEVICE_ONLINE} (device.online) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_ONLINE = "sentry.device.online";

  /**
   * The orientation of the device, either "portrait" or "landscape".
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #DEVICE_ORIENTATION} (device.orientation) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_ORIENTATION = "sentry.device.orientation";

  /**
   * The screen density of the device.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #DEVICE_SCREEN_DENSITY} (device.screen_density) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SCREEN_DENSITY = "sentry.device.screen_density";

  /**
   * The screen density in dots-per-inch (DPI) of the device.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #DEVICE_SCREEN_DPI} (device.screen_dpi) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SCREEN_DPI = "sentry.device.screen_dpi";

  /**
   * The height of the device screen in pixels.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #DEVICE_SCREEN_HEIGHT_PIXELS} (device.screen_height_pixels) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SCREEN_HEIGHT_PIXELS = "sentry.device.screen_height_pixels";

  /**
   * The width of the device screen in pixels.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #DEVICE_SCREEN_WIDTH_PIXELS} (device.screen_width_pixels) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SCREEN_WIDTH_PIXELS = "sentry.device.screen_width_pixels";

  /**
   * Whether the device is a simulator or an actual device.
   *
   * <p>Type: boolean
   *
   * @deprecated Use {@link #DEVICE_SIMULATOR} (device.simulator) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SIMULATOR = "sentry.device.simulator";

  /**
   * The sentry dist.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DIST = "sentry.dist";

  /**
   * Used as a generic attribute representing the domain depending on the type of span. For instance, this is the collection/table name for database spans, and the server address for HTTP spans.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DOMAIN = "sentry.domain";

  /**
   * The environment from the dynamic sampling context.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DSC_ENVIRONMENT = "sentry.dsc.environment";

  /**
   * The ID of the project where the trace originated (i.e. the project of the SDK that started the trace). Propagated through the dynamic sampling context and set by Relay during ingestion.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DSC_PROJECT_ID = "sentry.dsc.project_id";

  /**
   * The public key from the dynamic sampling context.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DSC_PUBLIC_KEY = "sentry.dsc.public_key";

  /**
   * The release identifier from the dynamic sampling context.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DSC_RELEASE = "sentry.dsc.release";

  /**
   * The sample rate from the dynamic sampling context.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DSC_SAMPLE_RATE = "sentry.dsc.sample_rate";

  /**
   * Whether the event was sampled according to the dynamic sampling context.
   *
   * <p>Type: boolean
   */
  public static final String SENTRY_DSC_SAMPLED = "sentry.dsc.sampled";

  /**
   * The trace ID from the dynamic sampling context.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DSC_TRACE_ID = "sentry.dsc.trace_id";

  /**
   * The transaction name from the dynamic sampling context.
   *
   * <p>Type: string
   */
  public static final String SENTRY_DSC_TRANSACTION = "sentry.dsc.transaction";

  /**
   * The sentry environment.
   *
   * <p>Type: string
   */
  public static final String SENTRY_ENVIRONMENT = "sentry.environment";

  /**
   * JSON-serialized `breadcrumbs` property from a Sentry event.
   *
   * <p>Type: string
   */
  public static final String SENTRY_EVENT_SERIALIZED_BREADCRUMBS = "sentry.event.serialized_breadcrumbs";

  /**
   * JSON-serialized `contexts` property from a Sentry event.
   *
   * <p>Type: string
   */
  public static final String SENTRY_EVENT_SERIALIZED_CONTEXTS = "sentry.event.serialized_contexts";

  /**
   * JSON-serialized `extra` property from a Sentry event.
   *
   * <p>Type: string
   */
  public static final String SENTRY_EVENT_SERIALIZED_EXTRA = "sentry.event.serialized_extra";

  /**
   * JSON-serialized `_meta` for the `sentry.event.serialized_*` properties from a Sentry event.
   *
   * <p>Type: string
   */
  public static final String SENTRY_EVENT_SERIALIZED_META = "sentry.event.serialized_meta";

  /**
   * The exclusive time duration of the span in milliseconds.
   *
   * <p>Type: double
   */
  public static final String SENTRY_EXCLUSIVE_TIME = "sentry.exclusive_time";

  /**
   * The number of frozen frames rendered during the lifetime of the span.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_FROZEN_COUNT} (app.vitals.frames.frozen.count) instead - Replaced by app.vitals.frames.frozen.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String SENTRY_FRAMES_FROZEN = "sentry.frames.frozen";

  /**
   * The number of slow frames rendered during the lifetime of the span.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_SLOW_COUNT} (app.vitals.frames.slow.count) instead - Replaced by app.vitals.frames.slow.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String SENTRY_FRAMES_SLOW = "sentry.frames.slow";

  /**
   * The number of total frames rendered during the lifetime of the span.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_TOTAL_COUNT} (app.vitals.frames.total.count) instead - Replaced by app.vitals.frames.total.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String SENTRY_FRAMES_TOTAL = "sentry.frames.total";

  /**
   * Indicates the type of graphql operation, emitted by the Javascript SDK.
   *
   * <p>Type: string
   */
  public static final String SENTRY_GRAPHQL_OPERATION = "sentry.graphql.operation";

  /**
   * Stores the hash of `sentry.normalized_description`. This is primarily used for grouping spans in the product end.
   *
   * <p>Type: string
   */
  public static final String SENTRY_GROUP = "sentry.group";

  /**
   * If an http request was a prefetch request.
   *
   * <p>Type: boolean
   */
  public static final String SENTRY_HTTP_PREFETCH = "sentry.http.prefetch";

  /**
   * The reason why an idle span ended early.
   *
   * <p>Type: string
   */
  public static final String SENTRY_IDLE_SPAN_FINISH_REASON = "sentry.idle_span_finish_reason";

  /**
   * Indicates whether a telemetry item was sent on a host, device or browser on a localhost URL or IP address.
   *
   * <p>Type: boolean
   */
  public static final String SENTRY_IS_LOCALHOST = "sentry.is_localhost";

  /**
   * Indicates whether a span's parent is remote, i.e. created in another process, typically another service. See OpenTelemetry's [`SpanContext.IsRemote`](https://opentelemetry.io/docs/specs/otel/trace/api/#isremote).
   *
   * <p>Type: boolean
   */
  public static final String SENTRY_IS_REMOTE = "sentry.is_remote";

  /**
   * Used to clarify the relationship between parents and children, or to distinguish between spans, e.g. a `server` and `client` span with the same name.
   *
   * <p>Type: string
   */
  public static final String SENTRY_KIND = "sentry.kind";

  /**
   * Set on a span link. Describes the relationship between the span and the linked span.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `previous_trace` - The linked span is the root span of the trace before this trace, for example the pageload span before a navigation span.<br>
   * - `cache_origin` - The linked span produced the cached value that this span uses. For example, a `cache.get` span links the `cache.put` span that wrote the cache entry. A pageload span links the span that rendered the reused part of the page (see `page.server_rendering.type`).<br>
   * - `message_origin` - The linked span published the queue message that this span processes.<br>
   * - `server_request` - The linked span handled the request for the document of this pageload span. Set only when the trace context of that request arrived too late, so the pageload span could not continue the trace. For a part of the page that the server reused from an earlier request, use `cache_origin`.
   */
  public static final String SENTRY_LINK_TYPE = "sentry.link.type";

  /**
   * Whether the span or event occurred on the main thread. Computed by Relay and should not be set by SDKs.
   *
   * <p>Type: boolean
   */
  public static final String SENTRY_MAIN_THREAD = "sentry.main_thread";

  /**
   * A parameter used in the message template. &lt;key&gt; can either be the number that represent the parameter's position in the template string (sentry.message.parameter.0, sentry.message.parameter.1, etc) or the parameter's name (sentry.message.parameter.item_id, sentry.message.parameter.user_id, etc)
   *
   * <p>Type: string
   */
  public static final String SENTRY_MESSAGE_PARAMETER_KEY = "sentry.message.parameter.<key>";

  /**
   * The parameterized template string.
   *
   * <p>Type: string
   */
  public static final String SENTRY_MESSAGE_TEMPLATE = "sentry.message.template";

  /**
   * The message destination name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MESSAGING_DESTINATION_NAME} (messaging.destination.name) instead
   */
  @Deprecated
  public static final String SENTRY_MESSAGING_DESTINATION_NAME = "sentry.messaging.destination.name";

  /**
   * A value used by the messaging system as an identifier for the message, represented as a string.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MESSAGING_MESSAGE_ID} (messaging.message.id) instead
   */
  @Deprecated
  public static final String SENTRY_MESSAGING_MESSAGE_ID = "sentry.messaging.message.id";

  /**
   * The provenance of a metric.  For example, this can be set to indicate if a metric was generated by Relay from a span.
   *
   * <p>Type: string
   */
  public static final String SENTRY_METRIC_SOURCE = "sentry.metric.source";

  /**
   * Whether the application is using a mobile SDK. Computed by Relay and should not be set by SDKs.
   *
   * <p>Type: boolean
   */
  public static final String SENTRY_MOBILE = "sentry.mobile";

  /**
   * A module that was loaded in the process. The key is the name of the module.
   *
   * <p>Type: string
   */
  public static final String SENTRY_MODULE_KEY = "sentry.module.<key>";

  /**
   * Base key for {@link #SENTRY_MODULE_KEY}. Use with a dynamic suffix, e.g. {@code SENTRY_MODULE_KEY_BASE + "." + key}.
   */
  public static final String SENTRY_MODULE_KEY_BASE = "sentry.module";

  /**
   * A parameterized route for a function in Next.js that contributes to Server-Side Rendering. Should be present on spans that track such functions when the file location of the function is known.
   *
   * <p>Type: string
   */
  public static final String SENTRY_NEXTJS_SSR_FUNCTION_ROUTE = "sentry.nextjs.ssr.function.route";

  /**
   * A descriptor for a for a function in Next.js that contributes to Server-Side Rendering. Should be present on spans that track such functions.
   *
   * <p>Type: string
   */
  public static final String SENTRY_NEXTJS_SSR_FUNCTION_TYPE = "sentry.nextjs.ssr.function.type";

  /**
   * The normalized version of `db.query.text`.
   *
   * <p>Type: string
   */
  public static final String SENTRY_NORMALIZED_DB_QUERY = "sentry.normalized_db_query";

  /**
   * The hash of `sentry.normalized_db_query`.
   *
   * <p>Type: string
   */
  public static final String SENTRY_NORMALIZED_DB_QUERY_HASH = "sentry.normalized_db_query.hash";

  /**
   * Used as a generic attribute representing the normalized `sentry.description`. This refers to the legacy use case of `sentry.description` where it holds relevant data depending on the type of span (e.g. database query, resource url, http request description, etc).
   *
   * <p>Type: string
   */
  public static final String SENTRY_NORMALIZED_DESCRIPTION = "sentry.normalized_description";

  /**
   * The timestamp at which an envelope was received by Relay, in nanoseconds.
   *
   * <p>Type: string
   */
  public static final String SENTRY_OBSERVED_TIMESTAMP_NANOS = "sentry.observed_timestamp_nanos";

  /**
   * The operation of a span.
   *
   * <p>Type: string
   */
  public static final String SENTRY_OP = "sentry.op";

  /**
   * The origin of the instrumentation (e.g. span, log, etc.)
   *
   * <p>Type: string
   */
  public static final String SENTRY_ORIGIN = "sentry.origin";

  /**
   * Human readable operating system name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #OS_NAME} (os.name) instead
   */
  @Deprecated
  public static final String SENTRY_OS_NAME = "sentry.os.name";

  /**
   * Whether the operating system has been jailbroken or rooted.
   *
   * <p>Type: boolean
   *
   * @deprecated Use {@link #OS_ROOTED} (os.rooted) instead
   */
  @Deprecated
  public static final String SENTRY_OS_ROOTED = "sentry.os.rooted";

  /**
   * The id of the pageload span, set by web vital spans and metrics
   *
   * <p>Type: string
   */
  public static final String SENTRY_PAGELOAD_SPAN_ID = "sentry.pageload.span_id";

  /**
   * The sdk platform that generated the event.
   *
   * <p>Type: string
   */
  public static final String SENTRY_PLATFORM = "sentry.platform";

  /**
   * The ID of the Sentry profile the span is associated with. This is only meaningful for transaction-based profiling.
   *
   * <p>Type: string
   */
  public static final String SENTRY_PROFILE_ID = "sentry.profile_id";

  /**
   * The id of the currently running profiler (continuous profiling)
   *
   * <p>Type: string
   */
  public static final String SENTRY_PROFILER_ID = "sentry.profiler_id";

  /**
   * How an item (span, log, &amp;c.) entered Relay.
   *
   * <p>Type: string
   */
  public static final String SENTRY_RELAY_INGRESS = "sentry.relay.ingress";

  /**
   * An internal descriptor of which processing pipeline an item went through in Relay.
   *
   * <p>Type: string
   */
  public static final String SENTRY_RELAY_PIPELINE = "sentry.relay.pipeline";

  /**
   * The sentry release.
   *
   * <p>Type: string
   */
  public static final String SENTRY_RELEASE = "sentry.release";

  /**
   * The id of the sentry replay.
   *
   * <p>Type: string
   */
  public static final String SENTRY_REPLAY_ID = "sentry.replay_id";

  /**
   * A sentinel attribute on log events indicating whether the current Session Replay is being buffered (onErrorSampleRate).
   *
   * <p>Type: boolean
   */
  public static final String SENTRY_REPLAY_IS_BUFFERING = "sentry.replay_is_buffering";

  /**
   * (Deprecated) The event that caused the SDK to report CLS or LCP (pagehide or navigation)
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - The report event moved to browser.web_vital.lcp.report_event and browser.web_vital.cls.report_event, which are themselves deprecated without a replacement. No backfill required.
   */
  @Deprecated
  public static final String SENTRY_REPORT_EVENT = "sentry.report_event";

  /**
   * The HTTP method used.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #HTTP_REQUEST_METHOD} (http.request.method) instead
   */
  @Deprecated
  public static final String SENTRY_REQUEST_METHOD = "sentry.request.method";

  /**
   * The URL of the resource that was fetched.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead
   */
  @Deprecated
  public static final String SENTRY_REQUEST_URL = "sentry.request.url";

  /**
   * The name of the runtime. Equivalent to `name` in the Sentry runtime context.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #PROCESS_RUNTIME_NAME} (process.runtime.name) instead
   */
  @Deprecated
  public static final String SENTRY_RUNTIME_NAME = "sentry.runtime.name";

  /**
   * A list of names identifying enabled integrations. The list shouldhave all enabled integrations, including default integrations. Defaultintegrations are included because different SDK releases may contain differentdefault integrations.
   *
   * <p>Type: string[]
   */
  public static final String SENTRY_SDK_INTEGRATIONS = "sentry.sdk.integrations";

  /**
   * The sentry sdk name.
   *
   * <p>Type: string
   */
  public static final String SENTRY_SDK_NAME = "sentry.sdk.name";

  /**
   * The sentry sdk version.
   *
   * <p>Type: string
   */
  public static final String SENTRY_SDK_VERSION = "sentry.sdk.version";

  /**
   * The segment ID of a span
   *
   * <p>Type: string
   */
  public static final String SENTRY_SEGMENT_ID = "sentry.segment.id";

  /**
   * The segment name of a span
   *
   * <p>Type: string
   */
  public static final String SENTRY_SEGMENT_NAME = "sentry.segment.name";

  /**
   * The source of the segment span name. Should only be set on segment spans.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `custom` - Describes a name set by the user, not derived from the URL or a route pattern<br>
   * - `url` - Describes the full URL, potentially containing identifiers<br>
   * - `route` - Describes a parametrized route<br>
   * - `component`<br>
   * - `view`<br>
   * - `task`
   */
  public static final String SENTRY_SEGMENT_NAME_SOURCE = "sentry.segment.name.source";

  /**
   * The segment ID of a span
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_SEGMENT_ID} (sentry.segment.id) instead
   */
  @Deprecated
  public static final String _SENTRY_SEGMENT_ID = "sentry.segment_id";

  /**
   * Rate at which a span was sampled in Relay.
   *
   * <p>Type: double
   */
  public static final String SENTRY_SERVER_SAMPLE_RATE = "sentry.server_sample_rate";

  /**
   * The severity of a log, as an OpenTelemetry severity number from 1 to 24. Higher numbers are more severe.
   *
   * <p>Type: integer
   */
  public static final String SENTRY_SEVERITY_NUMBER = "sentry.severity_number";

  /**
   * The severity level of a log, as text.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `trace`<br>
   * - `debug`<br>
   * - `info`<br>
   * - `warn`<br>
   * - `error`<br>
   * - `fatal`
   */
  public static final String SENTRY_SEVERITY_TEXT = "sentry.severity_text";

  /**
   * The source of a span, also referred to as transaction source.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `custom`<br>
   * - `url` - Describes the full URL, potentially containing identifiers<br>
   * - `route` - Describes a parametrized route<br>
   * - `component`<br>
   * - `view`<br>
   * - `task`
   *
   * @deprecated No replacement at this time - This attribute is superseded by sentry.segment.name.source, which only needs to be set on segment spans.
   */
  @Deprecated
  public static final String SENTRY_SOURCE = "sentry.source";

  /**
   * The source of a span, also referred to as transaction source.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `custom`<br>
   * - `url` - Describes the full URL, potentially containing identifiers<br>
   * - `route` - Describes a parametrized route<br>
   * - `component`<br>
   * - `view`<br>
   * - `task`
   *
   * @deprecated No replacement at this time - This attribute is superseded by sentry.segment.name.source, which only needs to be set on segment spans.
   */
  @Deprecated
  public static final String SENTRY_SPAN_SOURCE = "sentry.span.source";

  /**
   * The span's status (either "ok" or "error"). Older SDKs may set this to a more specific error, but this behaviour is deprecated.
   *
   * <p>Type: string
   */
  public static final String SENTRY_STATUS = "sentry.status";

  /**
   * The from OTLP extracted status message.
   *
   * <p>Type: string
   */
  public static final String SENTRY_STATUS_MESSAGE = "sentry.status.message";

  /**
   * The HTTP status code used in Sentry Insights. Typically set by Sentry during ingestion, rather than by clients.
   *
   * <p>Type: integer
   */
  public static final String SENTRY_STATUS_CODE = "sentry.status_code";

  /**
   * the navigation origin (sveltekit router)
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_ORIGIN} (router.navigation.origin) instead - Use the more generic attribute instead
   */
  @Deprecated
  public static final String SENTRY_SVELTEKIT_NAVIGATION_FROM = "sentry.sveltekit.navigation.from";

  /**
   * the navigation destination
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time - the navigation destination is already covered by url.* attributes
   */
  @Deprecated
  public static final String SENTRY_SVELTEKIT_NAVIGATION_TO = "sentry.sveltekit.navigation.to";

  /**
   * The type of navigation event emitted from the sveltekit client router
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_TYPE} (router.navigation.type) instead - Use the more generic attribute instead
   */
  @Deprecated
  public static final String SENTRY_SVELTEKIT_NAVIGATION_TYPE = "sentry.sveltekit.navigation.type";

  /**
   * Current "managed" thread ID.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #THREAD_ID} (thread.id) instead - This attribute is being deprecated in favor of the OTel-standard thread.id
   */
  @Deprecated
  public static final String SENTRY_THREAD_ID = "sentry.thread.id";

  /**
   * Current thread name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #THREAD_NAME} (thread.name) instead
   */
  @Deprecated
  public static final String SENTRY_THREAD_NAME = "sentry.thread.name";

  /**
   * A sequencing counter for deterministic ordering of logs or metrics when timestamps share the same integer millisecond. Starts at 0 on SDK initialization, increments by 1 for each captured item, and resets to 0 when the integer millisecond of the current item differs from the previous one.
   *
   * <p>Type: integer
   */
  public static final String SENTRY_TIMESTAMP_SEQUENCE = "sentry.timestamp.sequence";

  /**
   * The span id of the span that was active when the log was collected. This should not be set if there was no active span.
   *
   * <p>Type: string
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String SENTRY_TRACE_PARENT_SPAN_ID = "sentry.trace.parent_span_id";

  /**
   * The segment's status (either "ok" or "error"). Older SDKs may set this to a more specific error, but this behaviour is deprecated.
   *
   * <p>Type: string
   */
  public static final String SENTRY_TRACE_STATUS = "sentry.trace.status";

  /**
   * Indicates the chosen trace lifecycle mode of the SDK (stream or static)
   *
   * <p>Type: string
   */
  public static final String SENTRY_TRACE_LIFECYCLE = "sentry.trace_lifecycle";

  /**
   * The sentry transaction (segment name).
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_SEGMENT_NAME} (sentry.segment.name) instead - This attribute is being deprecated in favor of sentry.segment.name
   */
  @Deprecated
  public static final String SENTRY_TRANSACTION = "sentry.transaction";

  /**
   * Combined identifier of the user, used for the `user` tag and for counting unique users. Set to the first available of the user's ID, username, email address, or IP address, prefixed with which one it is: `id:`, `username:`, `email:`, or `ip:`.
   *
   * <p>Type: string
   */
  public static final String SENTRY_USER = "sentry.user";

  /**
   * User email address.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #USER_EMAIL} (user.email) instead
   */
  @Deprecated
  public static final String SENTRY_USER_EMAIL = "sentry.user.email";

  /**
   * Human readable city name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #USER_GEO_CITY} (user.geo.city) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_CITY = "sentry.user.geo.city";

  /**
   * Two-letter country code (ISO 3166-1 alpha-2).
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #USER_GEO_COUNTRY_CODE} (user.geo.country_code) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_COUNTRY_CODE = "sentry.user.geo.country_code";

  /**
   * Human readable region name or code.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #USER_GEO_REGION} (user.geo.region) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_REGION = "sentry.user.geo.region";

  /**
   * Human readable subdivision name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #USER_GEO_SUBDIVISION} (user.geo.subdivision) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_SUBDIVISION = "sentry.user.geo.subdivision";

  /**
   * UN M49 subregion code of the user's location, derived from user.geo.country_code. Sub-Saharan Africa and Latin America and the Caribbean are split into their M49 intermediate regions.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `5` - South America<br>
   * - `11` - Western Africa<br>
   * - `13` - Central America<br>
   * - `14` - Eastern Africa<br>
   * - `15` - Northern Africa<br>
   * - `17` - Middle Africa<br>
   * - `18` - Southern Africa<br>
   * - `21` - Northern America<br>
   * - `29` - Caribbean<br>
   * - `30` - Eastern Asia<br>
   * - `34` - Southern Asia<br>
   * - `35` - South-Eastern Asia<br>
   * - `39` - Southern Europe<br>
   * - `53` - Australia and New Zealand<br>
   * - `54` - Melanesia<br>
   * - `57` - Micronesia<br>
   * - `61` - Polynesia<br>
   * - `143` - Central Asia<br>
   * - `145` - Western Asia<br>
   * - `151` - Eastern Europe<br>
   * - `154` - Northern Europe<br>
   * - `155` - Western Europe
   *
   * @deprecated Use {@link #USER_GEO_SUBREGION} (user.geo.subregion) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_SUBREGION = "sentry.user.geo.subregion";

  /**
   * Unique identifier of the user.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #USER_ID} (user.id) instead
   */
  @Deprecated
  public static final String SENTRY_USER_ID = "sentry.user.id";

  /**
   * The IP address of the user.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #USER_IP_ADDRESS} (user.ip_address) instead
   */
  @Deprecated
  public static final String SENTRY_USER_IP = "sentry.user.ip";

  /**
   * Short name or login/username of the user.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #USER_NAME} (user.name) instead
   */
  @Deprecated
  public static final String SENTRY_USER_USERNAME = "sentry.user.username";

  /**
   * Preferably the server domain name if available without reverse DNS lookup, or an IP address or Unix domain socket name. For compatibility, it may contain what the hostname command returns on UNIX systems, the fully qualified hostname, or another name specified by the user.
   *
   * <p>Type: string
   */
  public static final String SERVER_ADDRESS = "server.address";

  /**
   * The request lifecycle extension point where the Hapi extension function runs.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #HAPI_EXT_TYPE} (hapi.ext.type) instead - Name from the OpenTelemetry Hapi instrumentation. The `server` namespace describes the network endpoint of the server, so the attribute moves to the `hapi` namespace.
   */
  @Deprecated
  public static final String SERVER_EXT_TYPE = "server.ext.type";

  /**
   * Server port number.
   *
   * <p>Type: integer
   */
  public static final String SERVER_PORT = "server.port";

  /**
   * Server address of the socket connection - IP address or Unix domain socket name.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #NETWORK_PEER_ADDRESS} (network.peer.address) instead - Deprecated, use network.peer.address on client spans and network.local.address on server spans.
   */
  @Deprecated
  public static final String SERVER_SOCKET_ADDRESS = "server.socket.address";

  /**
   * The name of the device. On servers and desktops, this is typically the hostname.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead - This attribute is being deprecated in favor of server.address.
   */
  @Deprecated
  public static final String SERVER_NAME = "server_name";

  /**
   * Logical name of the service.
   *
   * <p>Type: string
   */
  public static final String SERVICE_NAME = "service.name";

  /**
   * The version string of the service API or implementation. The format is not defined by these conventions.
   *
   * <p>Type: string
   */
  public static final String SERVICE_VERSION = "service.version";

  /**
   * A unique id identifying the active session at the time of setting this attribute
   *
   * <p>Type: string
   */
  public static final String SESSION_ID = "session.id";

  /**
   * The fraction of time the app was stalled. Only applies to React Native. This is computed by Relay.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #APP_VITALS_STALL_PERCENTAGE} (app.vitals.stall.percentage) instead - Replaced by app.vitals.stall.percentage to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String STALL_PERCENTAGE = "stall_percentage";

  /**
   * The combined duration of all stalls in milliseconds. Only applies to React Native. This is computed by Relay.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #APP_VITALS_STALL_DURATION} (app.vitals.stall.duration) instead - Replaced by app.vitals.stall.duration to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String STALL_TOTAL_TIME = "stall_total_time";

  /**
   * The name of the Starlette middleware.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MIDDLEWARE_NAME} (middleware.name) instead - This attribute is being deprecated in favor of middleware.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String STARLETTE_MIDDLEWARE_NAME = "starlette.middleware_name";

  /**
   * The name of the Starlite middleware.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #MIDDLEWARE_NAME} (middleware.name) instead - This attribute is being deprecated in favor of middleware.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String STARLITE_MIDDLEWARE_NAME = "starlite.middleware_name";

  /**
   * The type of state management library
   *
   * <p>Type: string
   */
  public static final String STATE_TYPE = "state.type";

  /**
   * The process ID of a subprocess.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #PROCESS_PID} (process.pid) instead - This attribute is being deprecated in favor of process.pid, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String SUBPROCESS_PID = "subprocess.pid";

  /**
   * The runtime environment in which the SvelteKit load function was executed. Known values are `'server'` and `'client'`.
   *
   * <p>Type: string
   */
  public static final String SVELTEKIT_LOAD_ENVIRONMENT = "sveltekit.load.environment";

  /**
   * The path to the SvelteKit load function.
   *
   * <p>Type: string
   */
  public static final String SVELTEKIT_LOAD_NODE_ID = "sveltekit.load.node_id";

  /**
   * The kind of SvelteKit load function that was executed, distinguishing page from layout and universal from server load functions.
   *
   * <p>Type: string
   */
  public static final String SVELTEKIT_LOAD_NODE_TYPE = "sveltekit.load.node_type";

  /**
   * The original span name as emitted by SvelteKit.
   *
   * <p>Type: string
   */
  public static final String SVELTEKIT_TRACING_ORIGINAL_NAME = "sveltekit.tracing.original_name";

  /**
   * Current “managed” thread ID.
   *
   * <p>Type: integer
   */
  public static final String THREAD_ID = "thread.id";

  /**
   * Current thread name.
   *
   * <p>Type: string
   */
  public static final String THREAD_NAME = "thread.name";

  /**
   * The log tag provided by the timber logging framework.
   *
   * <p>Type: string
   */
  public static final String TIMBER_TAG = "timber.tag";

  /**
   * The duration of time to full display in milliseconds
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #APP_VITALS_TTFD_VALUE} (app.vitals.ttfd.value) instead - Replaced by app.vitals.ttfd.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String TIME_TO_FULL_DISPLAY = "time_to_full_display";

  /**
   * The duration of time to initial display in milliseconds
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #APP_VITALS_TTID_VALUE} (app.vitals.ttid.value) instead - Replaced by app.vitals.ttid.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String TIME_TO_INITIAL_DISPLAY = "time_to_initial_display";

  /**
   * Normalized lowercase protocol name parsed from the negotiated SSL/TLS protocol version
   *
   * <p>Type: string
   */
  public static final String TLS_PROTOCOL_NAME = "tls.protocol.name";

  /**
   * Numeric part of the version parsed from the negotiated SSL/TLS protocol version
   *
   * <p>Type: string
   */
  public static final String TLS_PROTOCOL_VERSION = "tls.protocol.version";

  /**
   * The sentry transaction (segment name).
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #SENTRY_SEGMENT_NAME} (sentry.segment.name) instead
   */
  @Deprecated
  public static final String TRANSACTION = "transaction";

  /**
   * The path of the tRPC procedure being called
   *
   * <p>Type: string
   */
  public static final String TRPC_PROCEDURE_PATH = "trpc.procedure_path";

  /**
   * The type of the tRPC procedure
   *
   * <p>Type: string
   */
  public static final String TRPC_PROCEDURE_TYPE = "trpc.procedure_type";

  /**
   * The time it takes for the server to process the initial request and send the first byte of a response to the user's browser
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_TTFB_REQUEST_TIME} (browser.web_vital.ttfb.request_time) instead - This attribute is being deprecated in favor of browser.web_vital.ttfb.request_time
   */
  @Deprecated
  public static final String TTFB_REQUESTTIME = "ttfb.requestTime";

  /**
   * The value of the recorded Time To First Byte (TTFB) web vital in milliseconds
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_TTFB_VALUE} (browser.web_vital.ttfb.value) instead - This attribute is being deprecated in favor of browser.web_vital.ttfb.value
   */
  @Deprecated
  public static final String TTFB = "ttfb";

  /**
   * The React Native architecture the call was observed on. `new` for a TurboModule resolved through `TurboModuleRegistry`, `legacy` for a module reached over the Old Architecture bridge. Only applies to React Native.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #REACT_NATIVE_ARCHITECTURE} (react_native.architecture) instead - Replaced by the `react_native.*` namespace, which also covers native module calls made over the Old Architecture bridge, which are not TurboModules
   */
  @Deprecated
  public static final String TURBO_MODULE_ARCH = "turbo_module.arch";

  /**
   * The name of the native module method that was called. Only applies to React Native.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_METHOD} (react_native.module.method) instead - Replaced by the `react_native.*` namespace, which also covers native module calls made over the Old Architecture bridge, which are not TurboModules
   */
  @Deprecated
  public static final String TURBO_MODULE_METHOD = "turbo_module.method";

  /**
   * The name of the native module the call was dispatched to. On the New Architecture this is the TurboModule name, on the Old Architecture the `NativeModules` key. Only applies to React Native.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_NAME} (react_native.module.name) instead - Replaced by the `react_native.*` namespace, which also covers native module calls made over the Old Architecture bridge, which are not TurboModules
   */
  @Deprecated
  public static final String TURBO_MODULE_NAME = "turbo_module.name";

  /**
   * The native module and method that accounted for the most total duration during the lifetime of the span. Only applies to React Native.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_TOP_NAME} (react_native.module.top.name) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOP_MODULE = "turbo_module.top_module";

  /**
   * The total duration attributed to the top native module method, in milliseconds. Only applies to React Native.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_TOP_DURATION} (react_native.module.top.duration) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOP_MODULE_DURATION_MS = "turbo_module.top_module_duration_ms";

  /**
   * The number of native module calls observed during the lifetime of the span. Only applies to React Native.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_CALL_COUNT} (react_native.module.call.count) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOTAL_CALL_COUNT = "turbo_module.total_call_count";

  /**
   * The combined duration of all native module calls observed during the lifetime of the span, in milliseconds. Only applies to React Native.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_DURATION_TOTAL} (react_native.module.duration.total) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOTAL_DURATION_MS = "turbo_module.total_duration_ms";

  /**
   * The number of native module calls that failed during the lifetime of the span. Only applies to React Native.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_ERROR_COUNT} (react_native.module.error.count) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOTAL_ERROR_COUNT = "turbo_module.total_error_count";

  /**
   * The number of distinct native module and method pairs called during the lifetime of the span. Only applies to React Native.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_CALL_DISTINCT_COUNT} (react_native.module.call.distinct_count) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_UNIQUE_METHODS = "turbo_module.unique_methods";

  /**
   * The number of native module calls in the flushed call aggregate. Only applies to React Native.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_CALL_COUNT} (react_native.module.call.count) instead - Replaced by the `react_native.module.*` namespace; the SDK emitted the same values under both a singular `turbo_module.*` and a plural `turbo_modules.*` prefix
   */
  @Deprecated
  public static final String TURBO_MODULES_TOTAL_CALL_COUNT = "turbo_modules.total_call_count";

  /**
   * The combined duration of all native module calls in the flushed call aggregate, in milliseconds. Only applies to React Native.
   *
   * <p>Type: double
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_DURATION_TOTAL} (react_native.module.duration.total) instead - Replaced by the `react_native.module.*` namespace; the SDK emitted the same values under both a singular `turbo_module.*` and a plural `turbo_modules.*` prefix
   */
  @Deprecated
  public static final String TURBO_MODULES_TOTAL_DURATION_MS = "turbo_modules.total_duration_ms";

  /**
   * The number of failed native module calls in the flushed call aggregate. Only applies to React Native.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_ERROR_COUNT} (react_native.module.error.count) instead - Replaced by the `react_native.module.*` namespace; the SDK emitted the same values under both a singular `turbo_module.*` and a plural `turbo_modules.*` prefix
   */
  @Deprecated
  public static final String TURBO_MODULES_TOTAL_ERROR_COUNT = "turbo_modules.total_error_count";

  /**
   * The number of distinct native module and method pairs in the flushed call aggregate. Only applies to React Native.
   *
   * <p>Type: integer
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_CALL_DISTINCT_COUNT} (react_native.module.call.distinct_count) instead - Replaced by the `react_native.module.*` namespace; the SDK emitted the same values under both a singular `turbo_module.*` and a plural `turbo_modules.*` prefix
   */
  @Deprecated
  public static final String TURBO_MODULES_UNIQUE_METHODS = "turbo_modules.unique_methods";

  /**
   * More granular type of the operation happening.
   *
   * <p>Type: string
   */
  public static final String TYPE = "type";

  /**
   * The name of the associated component.
   *
   * <p>Type: string
   */
  public static final String UI_COMPONENT_NAME = "ui.component_name";

  /**
   * Whether the span execution contributed to the TTFD (time to fully drawn) metric.
   *
   * <p>Type: boolean
   */
  public static final String UI_CONTRIBUTES_TO_TTFD = "ui.contributes_to_ttfd";

  /**
   * Whether the span execution contributed to the TTID (time to initial display) metric.
   *
   * <p>Type: boolean
   */
  public static final String UI_CONTRIBUTES_TO_TTID = "ui.contributes_to_ttid";

  /**
   * The height of the UI element (for Html in pixels)
   *
   * <p>Type: integer
   */
  public static final String UI_ELEMENT_HEIGHT = "ui.element.height";

  /**
   * The id of the UI element
   *
   * <p>Type: string
   */
  public static final String UI_ELEMENT_ID = "ui.element.id";

  /**
   * The identifier used to measure the UI element timing
   *
   * <p>Type: string
   */
  public static final String UI_ELEMENT_IDENTIFIER = "ui.element.identifier";

  /**
   * The loading time of a UI element (from time origin to finished loading)
   *
   * <p>Type: double
   */
  public static final String UI_ELEMENT_LOAD_TIME = "ui.element.load_time";

  /**
   * The type of element paint. Can either be 'image-paint' or 'text-paint'
   *
   * <p>Type: string
   */
  public static final String UI_ELEMENT_PAINT_TYPE = "ui.element.paint_type";

  /**
   * The rendering time of the UI element (from time origin to finished rendering)
   *
   * <p>Type: double
   */
  public static final String UI_ELEMENT_RENDER_TIME = "ui.element.render_time";

  /**
   * type of the UI element
   *
   * <p>Type: string
   */
  public static final String UI_ELEMENT_TYPE = "ui.element.type";

  /**
   * The URL of the UI element (e.g. an img src)
   *
   * <p>Type: string
   */
  public static final String UI_ELEMENT_URL = "ui.element.url";

  /**
   * The width of the UI element (for HTML in pixels)
   *
   * <p>Type: integer
   */
  public static final String UI_ELEMENT_WIDTH = "ui.element.width";

  /**
   * Server domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string
   */
  public static final String URL_DOMAIN = "url.domain";

  /**
   * The fragments present in the URI. Note that this does not contain the leading # character, while the `http.fragment` attribute does.
   *
   * <p>Type: string
   */
  public static final String URL_FRAGMENT = "url.fragment";

  /**
   * The URL of the resource that was fetched.
   *
   * <p>Type: string
   */
  public static final String URL_FULL = "url.full";

  /**
   * The URI path component.
   *
   * <p>Type: string
   */
  public static final String URL_PATH = "url.path";

  /**
   * Decoded parameters extracted from a URL path. Usually added by client-side routing frameworks like vue-router.
   *
   * <p>Type: string
   */
  public static final String URL_PATH_PARAMETER_KEY = "url.path.parameter.<key>";

  /**
   * Base key for {@link #URL_PATH_PARAMETER_KEY}. Use with a dynamic suffix, e.g. {@code URL_PATH_PARAMETER_KEY_BASE + "." + key}.
   */
  public static final String URL_PATH_PARAMETER_KEY_BASE = "url.path.parameter";

  /**
   * Decoded parameters extracted from a URL path. Usually added by client-side routing frameworks like vue-router.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #URL_PATH_PARAMETER_KEY} (url.path.parameter.&lt;key&gt;) instead - This attribute is being deprecated in favor of url.path.parameter.&lt;key&gt;.
   */
  @Deprecated
  public static final String URL_PATH_PARAMS_KEY = "url.path.params.<key>";

  /**
   * Base key for {@link #URL_PATH_PARAMS_KEY}. Use with a dynamic suffix, e.g. {@code URL_PATH_PARAMS_KEY_BASE + "." + key}.
   *
   * @deprecated Use {@link #URL_PATH_PARAMETER_KEY_BASE} (url.path.parameter) instead - This attribute is being deprecated in favor of url.path.parameter.&lt;key&gt;.
   */
  @Deprecated
  public static final String URL_PATH_PARAMS_KEY_BASE = "url.path.params";

  /**
   * Server port number.
   *
   * <p>Type: integer
   */
  public static final String URL_PORT = "url.port";

  /**
   * The query string present in the URL. Note that this does not contain the leading ? character, while the `http.query` attribute does.
   *
   * <p>Type: string
   */
  public static final String URL_QUERY = "url.query";

  /**
   * Indicates that a URL has the same origin as the current page's origin in the browser.
   *
   * <p>Type: boolean
   *
   * @deprecated Use {@link #HTTP_REQUEST_SAME_ORIGIN} (http.request.same_origin) instead - This attribute is being deprecated in favor of http.request.same_origin.
   */
  @Deprecated
  public static final String URL_SAME_ORIGIN = "url.same_origin";

  /**
   * The URI scheme component identifying the used protocol.
   *
   * <p>Type: string
   */
  public static final String URL_SCHEME = "url.scheme";

  /**
   * The low-cardinality template of an absolute URL path reference.
   *
   * <p>Type: string
   */
  public static final String URL_TEMPLATE = "url.template";

  /**
   * The URL of the resource that was fetched.
   *
   * <p>Type: string
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead
   */
  @Deprecated
  public static final String URL = "url";

  /**
   * User email address.
   *
   * <p>Type: string
   */
  public static final String USER_EMAIL = "user.email";

  /**
   * User's full name.
   *
   * <p>Type: string
   */
  public static final String USER_FULL_NAME = "user.full_name";

  /**
   * Human readable city name.
   *
   * <p>Type: string
   */
  public static final String USER_GEO_CITY = "user.geo.city";

  /**
   * Two-letter country code (ISO 3166-1 alpha-2).
   *
   * <p>Type: string
   */
  public static final String USER_GEO_COUNTRY_CODE = "user.geo.country_code";

  /**
   * Human readable region name or code.
   *
   * <p>Type: string
   */
  public static final String USER_GEO_REGION = "user.geo.region";

  /**
   * Human readable subdivision name.
   *
   * <p>Type: string
   */
  public static final String USER_GEO_SUBDIVISION = "user.geo.subdivision";

  /**
   * UN M49 subregion code of the user's location, derived from user.geo.country_code. Sub-Saharan Africa and Latin America and the Caribbean are split into their M49 intermediate regions.
   *
   * <p>Type: string<br>
   * Well-defined Values:<br>
   * - `5` - South America<br>
   * - `11` - Western Africa<br>
   * - `13` - Central America<br>
   * - `14` - Eastern Africa<br>
   * - `15` - Northern Africa<br>
   * - `17` - Middle Africa<br>
   * - `18` - Southern Africa<br>
   * - `21` - Northern America<br>
   * - `29` - Caribbean<br>
   * - `30` - Eastern Asia<br>
   * - `34` - Southern Asia<br>
   * - `35` - South-Eastern Asia<br>
   * - `39` - Southern Europe<br>
   * - `53` - Australia and New Zealand<br>
   * - `54` - Melanesia<br>
   * - `57` - Micronesia<br>
   * - `61` - Polynesia<br>
   * - `143` - Central Asia<br>
   * - `145` - Western Asia<br>
   * - `151` - Eastern Europe<br>
   * - `154` - Northern Europe<br>
   * - `155` - Western Europe
   */
  public static final String USER_GEO_SUBREGION = "user.geo.subregion";

  /**
   * Unique user hash to correlate information for a user in anonymized form.
   *
   * <p>Type: string
   */
  public static final String USER_HASH = "user.hash";

  /**
   * Unique identifier of the user.
   *
   * <p>Type: string
   */
  public static final String USER_ID = "user.id";

  /**
   * The IP address of the user.
   *
   * <p>Type: string
   */
  public static final String USER_IP_ADDRESS = "user.ip_address";

  /**
   * Short name or login/username of the user.
   *
   * <p>Type: string
   */
  public static final String USER_NAME = "user.name";

  /**
   * Array of user roles at the time of the event.
   *
   * <p>Type: string[]
   */
  public static final String USER_ROLES = "user.roles";

  /**
   * Value of the HTTP User-Agent header sent by the client.
   *
   * <p>Type: string
   */
  public static final String USER_AGENT_ORIGINAL = "user_agent.original";

  /**
   * A runtime context property of a Vercel AI SDK call that the app included in telemetry through `telemetry.includeRuntimeContext`, with &lt;key&gt; being the top-level context property name.
   *
   * <p>Type: string
   */
  public static final String VERCEL_AI_SETTINGS_CONTEXT_KEY = "vercel.ai.settings.context.<key>";

  /**
   * Base key for {@link #VERCEL_AI_SETTINGS_CONTEXT_KEY}. Use with a dynamic suffix, e.g. {@code VERCEL_AI_SETTINGS_CONTEXT_KEY_BASE + "." + key}.
   */
  public static final String VERCEL_AI_SETTINGS_CONTEXT_KEY_BASE = "vercel.ai.settings.context";

  /**
   * Metadata passed to a Vercel AI SDK call through `experimental_telemetry.metadata`, with &lt;key&gt; being the metadata key name.
   *
   * <p>Type: string
   */
  public static final String VERCEL_AI_TELEMETRY_METADATA_KEY = "vercel.ai.telemetry.metadata.<key>";

  /**
   * Base key for {@link #VERCEL_AI_TELEMETRY_METADATA_KEY}. Use with a dynamic suffix, e.g. {@code VERCEL_AI_TELEMETRY_METADATA_KEY_BASE + "." + key}.
   */
  public static final String VERCEL_AI_TELEMETRY_METADATA_KEY_BASE = "vercel.ai.telemetry.metadata";

  /**
   * A tool context property of a Vercel AI SDK tool call that the app included in telemetry through `telemetry.includeToolsContext`, with &lt;key&gt; being the top-level context property name.
   *
   * <p>Type: string
   */
  public static final String VERCEL_AI_TOOL_CALL_CONTEXT_KEY = "vercel.ai.tool_call.context.<key>";

  /**
   * Base key for {@link #VERCEL_AI_TOOL_CALL_CONTEXT_KEY}. Use with a dynamic suffix, e.g. {@code VERCEL_AI_TOOL_CALL_CONTEXT_KEY_BASE + "." + key}.
   */
  public static final String VERCEL_AI_TOOL_CALL_CONTEXT_KEY_BASE = "vercel.ai.tool_call.context";

  /**
   * Git branch name for Vercel project
   *
   * <p>Type: string
   */
  public static final String VERCEL_BRANCH = "vercel.branch";

  /**
   * Identifier for the Vercel build (only present on build logs)
   *
   * <p>Type: string
   */
  public static final String VERCEL_BUILD_ID = "vercel.build_id";

  /**
   * Identifier for the Vercel deployment
   *
   * <p>Type: string
   */
  public static final String VERCEL_DEPLOYMENT_ID = "vercel.deployment_id";

  /**
   * Origin of the external content in Vercel (only on external logs)
   *
   * <p>Type: string
   */
  public static final String VERCEL_DESTINATION = "vercel.destination";

  /**
   * Type of edge runtime in Vercel
   *
   * <p>Type: string
   */
  public static final String VERCEL_EDGE_TYPE = "vercel.edge_type";

  /**
   * Entrypoint for the request in Vercel
   *
   * <p>Type: string
   */
  public static final String VERCEL_ENTRYPOINT = "vercel.entrypoint";

  /**
   * Region where the request is executed
   *
   * <p>Type: string
   */
  public static final String VERCEL_EXECUTION_REGION = "vercel.execution_region";

  /**
   * Unique identifier for the log entry in Vercel
   *
   * <p>Type: string
   */
  public static final String VERCEL_ID = "vercel.id";

  /**
   * JA3 fingerprint digest of Vercel request
   *
   * <p>Type: string
   */
  public static final String VERCEL_JA3_DIGEST = "vercel.ja3_digest";

  /**
   * JA4 fingerprint digest
   *
   * <p>Type: string
   */
  public static final String VERCEL_JA4_DIGEST = "vercel.ja4_digest";

  /**
   * Vercel log output type
   *
   * <p>Type: string
   */
  public static final String VERCEL_LOG_TYPE = "vercel.log_type";

  /**
   * Function or dynamic path of the request in Vercel.
   *
   * <p>Type: string
   */
  public static final String VERCEL_PATH = "vercel.path";

  /**
   * Identifier for the Vercel project
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROJECT_ID = "vercel.project_id";

  /**
   * Name of the Vercel project
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROJECT_NAME = "vercel.project_name";

  /**
   * Original request ID when request is served from cache
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_CACHE_ID = "vercel.proxy.cache_id";

  /**
   * Client IP address
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_CLIENT_IP = "vercel.proxy.client_ip";

  /**
   * Hostname of the request
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_HOST = "vercel.proxy.host";

  /**
   * Region where lambda function executed
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_LAMBDA_REGION = "vercel.proxy.lambda_region";

  /**
   * HTTP method of the request
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_METHOD = "vercel.proxy.method";

  /**
   * Request path with query parameters
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_PATH = "vercel.proxy.path";

  /**
   * How the request was served based on its path and project configuration
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_PATH_TYPE = "vercel.proxy.path_type";

  /**
   * Variant of the path type
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_PATH_TYPE_VARIANT = "vercel.proxy.path_type_variant";

  /**
   * Referer of the request
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_REFERER = "vercel.proxy.referer";

  /**
   * Region where the request is processed
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_REGION = "vercel.proxy.region";

  /**
   * Size of the response in bytes
   *
   * <p>Type: integer
   */
  public static final String VERCEL_PROXY_RESPONSE_BYTE_SIZE = "vercel.proxy.response_byte_size";

  /**
   * Protocol of the request
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_SCHEME = "vercel.proxy.scheme";

  /**
   * HTTP status code of the proxy request
   *
   * <p>Type: integer
   */
  public static final String VERCEL_PROXY_STATUS_CODE = "vercel.proxy.status_code";

  /**
   * Unix timestamp when the proxy request was made
   *
   * <p>Type: integer
   */
  public static final String VERCEL_PROXY_TIMESTAMP = "vercel.proxy.timestamp";

  /**
   * User agent strings of the request
   *
   * <p>Type: string[]
   */
  public static final String VERCEL_PROXY_USER_AGENT = "vercel.proxy.user_agent";

  /**
   * Cache status sent to the browser
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_VERCEL_CACHE = "vercel.proxy.vercel_cache";

  /**
   * Vercel-specific identifier
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_VERCEL_ID = "vercel.proxy.vercel_id";

  /**
   * Action taken by firewall rules
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_WAF_ACTION = "vercel.proxy.waf_action";

  /**
   * ID of the firewall rule that matched
   *
   * <p>Type: string
   */
  public static final String VERCEL_PROXY_WAF_RULE_ID = "vercel.proxy.waf_rule_id";

  /**
   * Identifier of the Vercel request
   *
   * <p>Type: string
   */
  public static final String VERCEL_REQUEST_ID = "vercel.request_id";

  /**
   * Origin of the Vercel log (build, edge, lambda, static, external, or firewall)
   *
   * <p>Type: string
   */
  public static final String VERCEL_SOURCE = "vercel.source";

  /**
   * HTTP status code of the request (-1 means no response returned and the lambda crashed)
   *
   * <p>Type: integer
   */
  public static final String VERCEL_STATUS_CODE = "vercel.status_code";

  /**
   * The name of the event a WebSocket message is dispatched on.
   *
   * <p>Type: string
   */
  public static final String WEBSOCKET_EVENT_NAME = "websocket.event.name";

  /**
   * The namespace a WebSocket message is received on, for protocols that support namespaces, such as Socket.IO.
   *
   * <p>Type: string
   */
  public static final String WEBSOCKET_NAMESPACE = "websocket.namespace";
}
