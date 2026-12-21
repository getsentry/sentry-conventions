// This is an auto-generated file. Do not edit!

package io.sentry.conventions;

import org.jetbrains.annotations.ApiStatus;

/** Contains all attribute names, as defined in the Sentry Semantic Conventions registry. */
@ApiStatus.Internal
public final class SentryAttributes {

  private SentryAttributes() {}

  // Path: model/attributes/address.json
  /**
   * The destination hostname or IP address for a TCP connection.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: server.address, http.server_name, net.host.name, http.host, server_name, net.peer.name<br>
   * Example: "example.com"
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead - Old namespace-less attribute, to be replaced with server.address for span-first future
   */
  @Deprecated
  public static final String ADDRESS = "address";

  // Path: model/attributes/ai/ai__citations.json
  /**
   * References or sources cited by the AI model in its response.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["Citation 1","Citation 2"]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_CITATIONS = "ai.citations";

  // Path: model/attributes/ai/ai__completion_tokens__used.json
  /**
   * The number of tokens used to respond to the message.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.output_tokens, gen_ai.usage.completion_tokens<br>
   * Example: 10
   *
   * @deprecated Use {@link #GEN_AI_USAGE_OUTPUT_TOKENS} (gen_ai.usage.output_tokens) instead
   */
  @Deprecated
  public static final String AI_COMPLETION_TOKENS_USED = "ai.completion_tokens.used";

  // Path: model/attributes/ai/ai__documents.json
  /**
   * Documents or content chunks used as context for the AI model.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["document1.txt","document2.pdf"]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_DOCUMENTS = "ai.documents";

  // Path: model/attributes/ai/ai__finish_reason.json
  /**
   * The reason why the model stopped generating.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.response.finish_reasons<br>
   * Example: "COMPLETE"
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_FINISH_REASONS} (gen_ai.response.finish_reasons) instead
   */
  @Deprecated
  public static final String AI_FINISH_REASON = "ai.finish_reason";

  // Path: model/attributes/ai/ai__frequency_penalty.json
  /**
   * Used to reduce repetitiveness of generated tokens. The higher the value, the stronger a penalty is applied to previously present tokens, proportional to how many times they have already appeared in the prompt or prior generation.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.frequency_penalty<br>
   * Example: 0.5
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_FREQUENCY_PENALTY} (gen_ai.request.frequency_penalty) instead
   */
  @Deprecated
  public static final String AI_FREQUENCY_PENALTY = "ai.frequency_penalty";

  // Path: model/attributes/ai/ai__function_call.json
  /**
   * For an AI model call, the function that was called. This is deprecated for OpenAI, and replaced by tool_calls
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.name, mcp.tool.name<br>
   * Example: "function_name"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_NAME} (gen_ai.tool.name) instead
   */
  @Deprecated
  public static final String AI_FUNCTION_CALL = "ai.function_call";

  // Path: model/attributes/ai/ai__generation_id.json
  /**
   * Unique identifier for the completion.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.response.id, ai.response.id<br>
   * Example: "gen_123abc"
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_ID} (gen_ai.response.id) instead
   */
  @Deprecated
  public static final String AI_GENERATION_ID = "ai.generation_id";

  // Path: model/attributes/ai/ai__input_messages.json
  /**
   * The input messages sent to the model
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.messages<br>
   * Example: "[{\"role\": \"user\", \"message\": \"hello\"}]"
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead
   */
  @Deprecated
  public static final String AI_INPUT_MESSAGES = "ai.input_messages";

  // Path: model/attributes/ai/ai__is_search_required.json
  /**
   * Boolean indicating if the model needs to perform a search.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: false
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_IS_SEARCH_REQUIRED = "ai.is_search_required";

  // Path: model/attributes/ai/ai__metadata.json
  /**
   * Extra metadata passed to an AI pipeline step.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "{\"user_id\": 123, \"session_id\": \"abc123\"}"
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_METADATA = "ai.metadata";

  // Path: model/attributes/ai/ai__model__id.json
  /**
   * The id of the model used by the Vercel AI SDK.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.model, ai.model_id<br>
   * Example: "gpt-4o"
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_MODEL} (gen_ai.request.model) instead - This attribute is being deprecated in favor of gen_ai.request.model.
   */
  @Deprecated
  public static final String AI_MODEL_ID = "ai.model.id";

  // Path: model/attributes/ai/ai__model__provider.json
  /**
   * The provider of the model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.provider.name, gen_ai.system<br>
   * Example: "openai"
   *
   * @deprecated Use {@link #GEN_AI_PROVIDER_NAME} (gen_ai.provider.name) instead
   */
  @Deprecated
  public static final String AI_MODEL_PROVIDER = "ai.model.provider";

  // Path: model/attributes/ai/ai__model_id.json
  /**
   * The vendor-specific ID of the model used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.model, ai.model.id<br>
   * Example: "gpt-4"
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_MODEL} (gen_ai.request.model) instead
   */
  @Deprecated
  public static final String _AI_MODEL_ID = "ai.model_id";

  // Path: model/attributes/ai/ai__pipeline__name.json
  /**
   * The name of the AI pipeline.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.pipeline.name, langchain.chain.name<br>
   * Example: "Autofix Pipeline"
   *
   * @deprecated Use {@link #GEN_AI_PIPELINE_NAME} (gen_ai.pipeline.name) instead
   */
  @Deprecated
  public static final String AI_PIPELINE_NAME = "ai.pipeline.name";

  // Path: model/attributes/ai/ai__preamble.json
  /**
   * For an AI model call, the preamble parameter. Preambles are a part of the prompt used to adjust the model's overall behavior and conversation style.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.system_instructions<br>
   * Example: "You are now a clown."
   *
   * @deprecated Use {@link #GEN_AI_SYSTEM_INSTRUCTIONS} (gen_ai.system_instructions) instead
   */
  @Deprecated
  public static final String AI_PREAMBLE = "ai.preamble";

  // Path: model/attributes/ai/ai__presence_penalty.json
  /**
   * Used to reduce repetitiveness of generated tokens. Similar to frequency_penalty, except that this penalty is applied equally to all tokens that have already appeared, regardless of their exact frequencies.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.presence_penalty<br>
   * Example: 0.5
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_PRESENCE_PENALTY} (gen_ai.request.presence_penalty) instead
   */
  @Deprecated
  public static final String AI_PRESENCE_PENALTY = "ai.presence_penalty";

  // Path: model/attributes/ai/ai__prompt.json
  /**
   * The prompt passed to the Vercel AI SDK, as a stringified object.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.input.messages, ai.texts, ai.prompt.messages, gen_ai.prompt<br>
   * Example: "{\"prompt\":\"What is the weather in Paris?\"}"
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead - This attribute is being deprecated in favor of gen_ai.input.messages.
   */
  @Deprecated
  public static final String AI_PROMPT = "ai.prompt";

  // Path: model/attributes/ai/ai__prompt__messages.json
  /**
   * The input messages sent to the AI model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.input.messages, ai.texts, gen_ai.prompt, ai.prompt<br>
   * Example: "[{\"role\": \"user\", \"message\": \"hello\"}]"
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead
   */
  @Deprecated
  public static final String AI_PROMPT_MESSAGES = "ai.prompt.messages";

  // Path: model/attributes/ai/ai__prompt__tools.json
  /**
   * The tools made available to the model, as an array of stringified tool definitions.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["{\"type\":\"function\",\"name\":\"get_weather\"}"]
   *
   * @deprecated Use {@link #GEN_AI_TOOL_DEFINITIONS} (gen_ai.tool.definitions) instead - This attribute is being deprecated in favor of gen_ai.tool.definitions.
   */
  @Deprecated
  public static final String AI_PROMPT_TOOLS = "ai.prompt.tools";

  // Path: model/attributes/ai/ai__prompt_tokens__used.json
  /**
   * The number of tokens used to process just the prompt.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.prompt_tokens, gen_ai.usage.input_tokens<br>
   * Example: 20
   *
   * @deprecated Use {@link #GEN_AI_USAGE_INPUT_TOKENS} (gen_ai.usage.input_tokens) instead
   */
  @Deprecated
  public static final String AI_PROMPT_TOKENS_USED = "ai.prompt_tokens.used";

  // Path: model/attributes/ai/ai__raw_prompting.json
  /**
   * When enabled, the user’s prompt will be sent to the model without any pre-processing.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_RAW_PROMPTING = "ai.raw_prompting";

  // Path: model/attributes/ai/ai__response__id.json
  /**
   * The id of the response returned by the model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.response.id, ai.generation_id<br>
   * Example: "chatcmpl-BuKJgVSKAMTUYbBSjHTMUuNGKzOPY"
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_ID} (gen_ai.response.id) instead - This attribute is being deprecated in favor of gen_ai.response.id.
   */
  @Deprecated
  public static final String AI_RESPONSE_ID = "ai.response.id";

  // Path: model/attributes/ai/ai__response__model.json
  /**
   * The id of the model that produced the response.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.response.model<br>
   * Example: "gpt-4o-2024-08-06"
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_MODEL} (gen_ai.response.model) instead - This attribute is being deprecated in favor of gen_ai.response.model.
   */
  @Deprecated
  public static final String AI_RESPONSE_MODEL = "ai.response.model";

  // Path: model/attributes/ai/ai__response__object.json
  /**
   * The type of the object returned by the model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "chat.completion"
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The Sentry conventions have no replacement for the raw Vercel AI response object type.
   */
  @Deprecated
  public static final String AI_RESPONSE_OBJECT = "ai.response.object";

  // Path: model/attributes/ai/ai__response__text.json
  /**
   * The text response from the AI model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.output.messages, ai.response.toolCalls<br>
   * Example: "The weather in Paris is currently rainy."
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String AI_RESPONSE_TEXT = "ai.response.text";

  // Path: model/attributes/ai/ai__response__timestamp.json
  /**
   * The ISO 8601 timestamp at which the response was produced.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "2026-02-19T15:32:11.000Z"
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The span start and end timestamps carry the same information.
   */
  @Deprecated
  public static final String AI_RESPONSE_TIMESTAMP = "ai.response.timestamp";

  // Path: model/attributes/ai/ai__response__toolCalls.json
  /**
   * The tool calls in the AI model response.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.output.messages, ai.response.text<br>
   * Example: "[{\"name\": \"get_weather\", \"arguments\": {\"location\": \"Paris\"}}]"
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String AI_RESPONSE_TOOLCALLS = "ai.response.toolCalls";

  // Path: model/attributes/ai/ai__response_format.json
  /**
   * For an AI model call, the format of the response
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "json_object"
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_RESPONSE_FORMAT = "ai.response_format";

  // Path: model/attributes/ai/ai__responses.json
  /**
   * The response messages sent back by the AI model.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["hello","world"]
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String AI_RESPONSES = "ai.responses";

  // Path: model/attributes/ai/ai__schema.json
  /**
   * The stringified JSON schema the model output must conform to.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "{\"type\":\"object\",\"properties\":{\"city\":{\"type\":\"string\"}}}"
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The Sentry conventions have no replacement for the requested output schema.
   */
  @Deprecated
  public static final String AI_SCHEMA = "ai.schema";

  // Path: model/attributes/ai/ai__search_queries.json
  /**
   * Queries used to search for relevant context or documents.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["climate change effects","renewable energy"]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_SEARCH_QUERIES = "ai.search_queries";

  // Path: model/attributes/ai/ai__search_results.json
  /**
   * Results returned from search queries for context.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["search_result_1, search_result_2"]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_SEARCH_RESULTS = "ai.search_results";

  // Path: model/attributes/ai/ai__seed.json
  /**
   * The seed, ideally models given the same seed and same other parameters will produce the exact same output.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.seed<br>
   * Example: "1234567890"
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_SEED} (gen_ai.request.seed) instead
   */
  @Deprecated
  public static final String AI_SEED = "ai.seed";

  // Path: model/attributes/ai/ai__streaming.json
  /**
   * Whether the request was streamed back.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.response.streaming<br>
   * Example: true
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_STREAMING} (gen_ai.response.streaming) instead
   */
  @Deprecated
  public static final String AI_STREAMING = "ai.streaming";

  // Path: model/attributes/ai/ai__tags.json
  /**
   * Tags that describe an AI pipeline step.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "{\"executed_function\": \"add_integers\"}"
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_TAGS = "ai.tags";

  // Path: model/attributes/ai/ai__temperature.json
  /**
   * For an AI model call, the temperature parameter. Temperature essentially means how random the output will be.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.temperature<br>
   * Example: 0.1
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_TEMPERATURE} (gen_ai.request.temperature) instead
   */
  @Deprecated
  public static final String AI_TEMPERATURE = "ai.temperature";

  // Path: model/attributes/ai/ai__texts.json
  /**
   * Raw text inputs provided to the model.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.input.messages, ai.prompt.messages, gen_ai.prompt, ai.prompt<br>
   * Example: ["Hello, how are you?","What is the capital of France?"]
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead
   */
  @Deprecated
  public static final String AI_TEXTS = "ai.texts";

  // Path: model/attributes/ai/ai__toolCall__args.json
  /**
   * The arguments of the tool call.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.call.arguments, gen_ai.tool.input<br>
   * Example: "{\"location\": \"Paris\"}"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_ARGUMENTS} (gen_ai.tool.call.arguments) instead
   */
  @Deprecated
  public static final String AI_TOOLCALL_ARGS = "ai.toolCall.args";

  // Path: model/attributes/ai/ai__toolCall__result.json
  /**
   * The result of the tool call.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.call.result, gen_ai.tool.output, gen_ai.tool.message, mcp.tool.result.content, anthropic.tool_result.content<br>
   * Example: "rainy, 57°F"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead
   */
  @Deprecated
  public static final String AI_TOOLCALL_RESULT = "ai.toolCall.result";

  // Path: model/attributes/ai/ai__tool_calls.json
  /**
   * For an AI model call, the tool calls that were made.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["tool_call_1","tool_call_2"]
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String AI_TOOL_CALLS = "ai.tool_calls";

  // Path: model/attributes/ai/ai__tools.json
  /**
   * For an AI model call, the functions that are available
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["function_1","function_2"]
   *
   * @deprecated Use {@link #GEN_AI_TOOL_DEFINITIONS} (gen_ai.tool.definitions) instead
   */
  @Deprecated
  public static final String AI_TOOLS = "ai.tools";

  // Path: model/attributes/ai/ai__top_k.json
  /**
   * Limits the model to only consider the K most likely next tokens, where K is an integer (e.g., top_k=20 means only the 20 highest probability tokens are considered).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.top_k<br>
   * Example: 35
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_TOP_K} (gen_ai.request.top_k) instead
   */
  @Deprecated
  public static final String AI_TOP_K = "ai.top_k";

  // Path: model/attributes/ai/ai__top_p.json
  /**
   * Limits the model to only consider tokens whose cumulative probability mass adds up to p, where p is a float between 0 and 1 (e.g., top_p=0.7 means only tokens that sum up to 70% of the probability mass are considered).
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.top_p<br>
   * Example: 0.7
   *
   * @deprecated Use {@link #GEN_AI_REQUEST_TOP_P} (gen_ai.request.top_p) instead
   */
  @Deprecated
  public static final String AI_TOP_P = "ai.top_p";

  // Path: model/attributes/ai/ai__total_cost.json
  /**
   * The total cost for the tokens used.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.cost.total_tokens<br>
   * Example: 12.34
   *
   * @deprecated Use {@link #GEN_AI_COST_TOTAL_TOKENS} (gen_ai.cost.total_tokens) instead
   */
  @Deprecated
  public static final String AI_TOTAL_COST = "ai.total_cost";

  // Path: model/attributes/ai/ai__total_tokens__used.json
  /**
   * The total number of tokens used to process the prompt.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.total_tokens, ai.usage.tokens<br>
   * Example: 30
   *
   * @deprecated Use {@link #GEN_AI_USAGE_TOTAL_TOKENS} (gen_ai.usage.total_tokens) instead
   */
  @Deprecated
  public static final String AI_TOTAL_TOKENS_USED = "ai.total_tokens.used";

  // Path: model/attributes/ai/ai__usage__tokens.json
  /**
   * The total number of tokens used for the request and the response.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.total_tokens, ai.total_tokens.used<br>
   * Example: 150
   *
   * @deprecated Use {@link #GEN_AI_USAGE_TOTAL_TOKENS} (gen_ai.usage.total_tokens) instead - This attribute is being deprecated in favor of gen_ai.usage.total_tokens.
   */
  @Deprecated
  public static final String AI_USAGE_TOKENS = "ai.usage.tokens";

  // Path: model/attributes/ai/ai__values.json
  /**
   * The stringified values produced by a Vercel AI SDK object or array generation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "[{\"city\":\"Paris\"}]"
   *
   * @deprecated No replacement at this time - This attribute is deprecated. Use gen_ai.output.messages for model output instead.
   */
  @Deprecated
  public static final String AI_VALUES = "ai.values";

  // Path: model/attributes/ai/ai__warnings.json
  /**
   * Warning messages generated during model execution.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["Token limit exceeded"]
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String AI_WARNINGS = "ai.warnings";

  // Path: model/attributes/angular/angular__version.json
  /**
   * The version of the Angular framework
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "17.1.0"
   */
  public static final String ANGULAR_VERSION = "angular.version";

  // Path: model/attributes/anthropic/anthropic__tool_result__content.json
  /**
   * The content of the tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.call.result, gen_ai.tool.output, gen_ai.tool.message, mcp.tool.result.content, ai.toolCall.result<br>
   * Example: "rainy, 57°F"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead - Use gen_ai.tool.call.result for tool results.
   */
  @Deprecated
  public static final String ANTHROPIC_TOOL_RESULT_CONTENT = "anthropic.tool_result.content";

  // Path: model/attributes/app/app__app_build.json
  /**
   * Internal build identifier, as it appears on the platform.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.build<br>
   * Example: "1"
   *
   * @deprecated Use {@link #APP_BUILD} (app.build) instead - Deprecated in favor of app.build
   */
  @Deprecated
  public static final String APP_APP_BUILD = "app.app_build";

  // Path: model/attributes/app/app__app_identifier.json
  /**
   * Version-independent application identifier, often a dotted bundle ID.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.identifier<br>
   * Example: "com.example.myapp"
   *
   * @deprecated Use {@link #APP_IDENTIFIER} (app.identifier) instead - Deprecated in favor of app.identifier
   */
  @Deprecated
  public static final String APP_APP_IDENTIFIER = "app.app_identifier";

  // Path: model/attributes/app/app__app_name.json
  /**
   * Human readable application name, as it appears on the platform.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.name<br>
   * Example: "My App"
   *
   * @deprecated Use {@link #APP_NAME} (app.name) instead - Deprecated in favor of app.name
   */
  @Deprecated
  public static final String APP_APP_NAME = "app.app_name";

  // Path: model/attributes/app/app__app_start_time.json
  /**
   * Formatted UTC timestamp when the user started the application.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.start_time<br>
   * Example: "2025-01-01T00:00:00.000Z"
   *
   * @deprecated Use {@link #APP_START_TIME} (app.start_time) instead - Deprecated in favor of app.start_time
   */
  @Deprecated
  public static final String APP_APP_START_TIME = "app.app_start_time";

  // Path: model/attributes/app/app__app_version.json
  /**
   * Human readable application version, as it appears on the platform.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.version<br>
   * Example: "1.0.0"
   *
   * @deprecated Use {@link #APP_VERSION} (app.version) instead - Deprecated in favor of app.version
   */
  @Deprecated
  public static final String APP_APP_VERSION = "app.app_version";

  // Path: model/attributes/app/app__build.json
  /**
   * Internal build identifier, as it appears on the platform.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.app_build<br>
   * Example: "1"
   */
  public static final String APP_BUILD = "app.build";

  // Path: model/attributes/app/app__identifier.json
  /**
   * Version-independent application identifier, often a dotted bundle ID.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.app_identifier<br>
   * Example: "com.example.myapp"
   */
  public static final String APP_IDENTIFIER = "app.identifier";

  // Path: model/attributes/app/app__in_foreground.json
  /**
   * Whether the application is currently in the foreground.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String APP_IN_FOREGROUND = "app.in_foreground";

  // Path: model/attributes/app/app__name.json
  /**
   * Human readable application name, as it appears on the platform.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.app_name<br>
   * Example: "My App"
   */
  public static final String APP_NAME = "app.name";

  // Path: model/attributes/app/app__start_phase.json
  /**
   * Whether the app was still starting or had finished starting when the data was recorded.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `starting` - The data was recorded before the app start ended.<br>
   * - `steady_state` - The data was recorded after the app start ended.<br>
   * Example: "starting"<br>
   * Example: "steady_state"
   */
  public static final String APP_START_PHASE = "app.start_phase";

  // Path: model/attributes/app/app__start_time.json
  /**
   * Formatted UTC timestamp when the user started the application.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.app_start_time<br>
   * Example: "2025-01-01T00:00:00.000Z"
   */
  public static final String APP_START_TIME = "app.start_time";

  // Path: model/attributes/app/app__version.json
  /**
   * Human readable application version, as it appears on the platform.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.app_version<br>
   * Example: "1.0.0"
   */
  public static final String APP_VERSION = "app.version";

  // Path: model/attributes/app/app__vitals__frames__delay__value.json
  /**
   * The sum of all delayed frame durations in seconds during the lifetime of the span. For more information see [frames delay](https://develop.sentry.dev/sdk/performance/frames-delay/).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: frames.delay<br>
   * Example: 5
   */
  public static final String APP_VITALS_FRAMES_DELAY_VALUE = "app.vitals.frames.delay.value";

  // Path: model/attributes/app/app__vitals__frames__frozen__count.json
  /**
   * The number of frozen frames rendered during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: frames.frozen, sentry.frames.frozen<br>
   * Example: 3
   */
  public static final String APP_VITALS_FRAMES_FROZEN_COUNT = "app.vitals.frames.frozen.count";

  // Path: model/attributes/app/app__vitals__frames__frozen__rate.json
  /**
   * The fraction of rendered frames that were frozen, calculated as `app.vitals.frames.frozen.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: frames_frozen_rate<br>
   * Example: 0.5
   */
  public static final String APP_VITALS_FRAMES_FROZEN_RATE = "app.vitals.frames.frozen.rate";

  // Path: model/attributes/app/app__vitals__frames__slow__count.json
  /**
   * The number of slow frames rendered during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: frames.slow, sentry.frames.slow<br>
   * Example: 1
   */
  public static final String APP_VITALS_FRAMES_SLOW_COUNT = "app.vitals.frames.slow.count";

  // Path: model/attributes/app/app__vitals__frames__slow__rate.json
  /**
   * The fraction of rendered frames that were slow, calculated as `app.vitals.frames.slow.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: frames_slow_rate<br>
   * Example: 0.25
   */
  public static final String APP_VITALS_FRAMES_SLOW_RATE = "app.vitals.frames.slow.rate";

  // Path: model/attributes/app/app__vitals__frames__total__count.json
  /**
   * The number of total frames rendered during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: frames.total, sentry.frames.total<br>
   * Example: 60
   */
  public static final String APP_VITALS_FRAMES_TOTAL_COUNT = "app.vitals.frames.total.count";

  // Path: model/attributes/app/app__vitals__stall__duration.json
  /**
   * The combined duration of all stalls in milliseconds. Only applies to React Native. This is computed by Relay.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: stall_total_time<br>
   * Example: 4000
   */
  public static final String APP_VITALS_STALL_DURATION = "app.vitals.stall.duration";

  // Path: model/attributes/app/app__vitals__stall__percentage.json
  /**
   * The fraction of transaction duration during which the app was stalled, between 0.0 and 1.0. For example, 0.8 represents 80%. Only applies to React Native. This is computed by Relay.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: stall_percentage<br>
   * Example: 0.8
   */
  public static final String APP_VITALS_STALL_PERCENTAGE = "app.vitals.stall.percentage";

  // Path: model/attributes/app/app__vitals__start__cold__value.json
  /**
   * The duration of a cold app start in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app_start_cold<br>
   * Example: 1234.56
   */
  public static final String APP_VITALS_START_COLD_VALUE = "app.vitals.start.cold.value";

  // Path: model/attributes/app/app__vitals__start__prewarmed.json
  /**
   * Whether the app start was prewarmed.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String APP_VITALS_START_PREWARMED = "app.vitals.start.prewarmed";

  // Path: model/attributes/app/app__vitals__start__reason.json
  /**
   * The reason that triggered the app start.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "push"
   */
  public static final String APP_VITALS_START_REASON = "app.vitals.start.reason";

  // Path: model/attributes/app/app__vitals__start__screen.json
  /**
   * The screen that is rendered when the app start is complete. This is the screen the user first sees and can interact with after launch. The absence of this attribute on the app start span indicates a background app start where no UI was rendered.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "MainActivity"
   */
  public static final String APP_VITALS_START_SCREEN = "app.vitals.start.screen";

  // Path: model/attributes/app/app__vitals__start__type.json
  /**
   * The type of app start, for example `cold` or `warm`
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app_start_type<br>
   * Example: "cold"
   */
  public static final String APP_VITALS_START_TYPE = "app.vitals.start.type";

  // Path: model/attributes/app/app__vitals__start__warm__value.json
  /**
   * The duration of a warm app start in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app_start_warm<br>
   * Example: 1234.56
   */
  public static final String APP_VITALS_START_WARM_VALUE = "app.vitals.start.warm.value";

  // Path: model/attributes/app/app__vitals__ttfd__value.json
  /**
   * The duration of time to full display in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: time_to_full_display<br>
   * Example: 1234.56
   */
  public static final String APP_VITALS_TTFD_VALUE = "app.vitals.ttfd.value";

  // Path: model/attributes/app/app__vitals__ttid__value.json
  /**
   * The duration of time to initial display in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: time_to_initial_display<br>
   * Example: 1234.56
   */
  public static final String APP_VITALS_TTID_VALUE = "app.vitals.ttid.value";

  // Path: model/attributes/app_start_cold.json
  /**
   * The duration of a cold app start in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.start.cold.value<br>
   * Example: 1234.56
   *
   * @deprecated Use {@link #APP_VITALS_START_COLD_VALUE} (app.vitals.start.cold.value) instead - Replaced by app.vitals.start.cold.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String APP_START_COLD = "app_start_cold";

  // Path: model/attributes/app_start_type.json
  /**
   * Mobile app start variant. Either cold or warm.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.start.type<br>
   * Example: "cold"
   *
   * @deprecated Use {@link #APP_VITALS_START_TYPE} (app.vitals.start.type) instead - Replaced by app.vitals.start.type to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String APP_START_TYPE = "app_start_type";

  // Path: model/attributes/app_start_warm.json
  /**
   * The duration of a warm app start in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.start.warm.value<br>
   * Example: 1234.56
   *
   * @deprecated Use {@link #APP_VITALS_START_WARM_VALUE} (app.vitals.start.warm.value) instead - Replaced by app.vitals.start.warm.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String APP_START_WARM = "app_start_warm";

  // Path: model/attributes/art/art__gc__blocking_count.json
  /**
   * Total number of blocking (stop-the-world) garbage collections performed by the Android Runtime
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1
   */
  public static final String ART_GC_BLOCKING_COUNT = "art.gc.blocking_count";

  // Path: model/attributes/art/art__gc__blocking_time.json
  /**
   * Total time spent in blocking (stop-the-world) garbage collections by the Android Runtime, in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 11.873
   */
  public static final String ART_GC_BLOCKING_TIME = "art.gc.blocking_time";

  // Path: model/attributes/art/art__gc__pre_oome_count.json
  /**
   * Total number of garbage collections triggered as a last resort before an OutOfMemoryError by the Android Runtime
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0
   */
  public static final String ART_GC_PRE_OOME_COUNT = "art.gc.pre_oome_count";

  // Path: model/attributes/art/art__gc__total_count.json
  /**
   * Total number of garbage collections performed by the Android Runtime
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1
   */
  public static final String ART_GC_TOTAL_COUNT = "art.gc.total_count";

  // Path: model/attributes/art/art__gc__total_time.json
  /**
   * Total time spent in garbage collection by the Android Runtime, in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 11.807
   */
  public static final String ART_GC_TOTAL_TIME = "art.gc.total_time";

  // Path: model/attributes/art/art__gc__waiting_time.json
  /**
   * Total time threads spent waiting for garbage collection to complete in the Android Runtime, in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 8.054
   */
  public static final String ART_GC_WAITING_TIME = "art.gc.waiting_time";

  // Path: model/attributes/art/art__memory__free.json
  /**
   * Free memory available to the process as reported by the Android Runtime, in bytes
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 3181568
   */
  public static final String ART_MEMORY_FREE = "art.memory.free";

  // Path: model/attributes/art/art__memory__free_until_gc.json
  /**
   * Free memory available before a garbage collection would be triggered by the Android Runtime, in bytes
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 3181568
   */
  public static final String ART_MEMORY_FREE_UNTIL_GC = "art.memory.free_until_gc";

  // Path: model/attributes/art/art__memory__free_until_oome.json
  /**
   * Free memory available before an OutOfMemoryError would be thrown by the Android Runtime, in bytes
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 196083712
   */
  public static final String ART_MEMORY_FREE_UNTIL_OOME = "art.memory.free_until_oome";

  // Path: model/attributes/art/art__memory__max.json
  /**
   * Maximum memory the process is allowed to use as reported by the Android Runtime, in bytes
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 201326592
   */
  public static final String ART_MEMORY_MAX = "art.memory.max";

  // Path: model/attributes/art/art__memory__total.json
  /**
   * Total memory currently allocated to the process by the Android Runtime, in bytes
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 7774208
   */
  public static final String ART_MEMORY_TOTAL = "art.memory.total";

  // Path: model/attributes/aws/aws__cloudwatch__logs__log_group.json
  /**
   * The name of the CloudWatch Logs log group
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "/aws/lambda/my-function"
   */
  public static final String AWS_CLOUDWATCH_LOGS_LOG_GROUP = "aws.cloudwatch.logs.log_group";

  // Path: model/attributes/aws/aws__cloudwatch__logs__log_stream.json
  /**
   * The name of the CloudWatch Logs log stream
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "2024/01/01/[$LATEST]abcdef1234567890"
   */
  public static final String AWS_CLOUDWATCH_LOGS_LOG_STREAM = "aws.cloudwatch.logs.log_stream";

  // Path: model/attributes/aws/aws__cloudwatch__logs__url.json
  /**
   * The URL to the CloudWatch Logs log group
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "https://console.aws.amazon.com/cloudwatch/home?region=us-east-1#logsV2:log-groups/log-group/my-log-group"
   */
  public static final String AWS_CLOUDWATCH_LOGS_URL = "aws.cloudwatch.logs.url";

  // Path: model/attributes/aws/aws__dynamodb__attribute_definitions.json
  /**
   * The JSON-serialized value of each item in the `AttributeDefinitions` request field.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["{ \"AttributeName\": \"string\", \"AttributeType\": \"string\" }"]
   */
  public static final String AWS_DYNAMODB_ATTRIBUTE_DEFINITIONS = "aws.dynamodb.attribute_definitions";

  // Path: model/attributes/aws/aws__dynamodb__attributes_to_get.json
  /**
   * The value of the `AttributesToGet` request parameter.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["lives","id"]
   */
  public static final String AWS_DYNAMODB_ATTRIBUTES_TO_GET = "aws.dynamodb.attributes_to_get";

  // Path: model/attributes/aws/aws__dynamodb__consistent_read.json
  /**
   * The value of the `ConsistentRead` request parameter.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String AWS_DYNAMODB_CONSISTENT_READ = "aws.dynamodb.consistent_read";

  // Path: model/attributes/aws/aws__dynamodb__consumed_capacity.json
  /**
   * The JSON-serialized value of each item in the `ConsumedCapacity` response field.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["{ \"CapacityUnits\": number, \"GlobalSecondaryIndexes\": { \"string\" : { \"CapacityUnits\": number, \"ReadCapacityUnits\": number, \"WriteCapacityUnits\": number } }, \"LocalSecondaryIndexes\": { \"string\" : { \"CapacityUnits\": number, \"ReadCapacityUnits\": number, \"WriteCapacityUnits\": number } }, \"ReadCapacityUnits\": number, \"Table\": { \"CapacityUnits\": number, \"ReadCapacityUnits\": number, \"WriteCapacityUnits\": number }, \"TableName\": \"string\", \"WriteCapacityUnits\": number }"]
   */
  public static final String AWS_DYNAMODB_CONSUMED_CAPACITY = "aws.dynamodb.consumed_capacity";

  // Path: model/attributes/aws/aws__dynamodb__count.json
  /**
   * The value of the `Count` response parameter.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 10
   */
  public static final String AWS_DYNAMODB_COUNT = "aws.dynamodb.count";

  // Path: model/attributes/aws/aws__dynamodb__exclusive_start_table.json
  /**
   * The value of the `ExclusiveStartTableName` request parameter.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "Users"
   */
  public static final String AWS_DYNAMODB_EXCLUSIVE_START_TABLE = "aws.dynamodb.exclusive_start_table";

  // Path: model/attributes/aws/aws__dynamodb__global_secondary_index_updates.json
  /**
   * The JSON-serialized value of each item in the `GlobalSecondaryIndexUpdates` request field.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["{ \"Create\": { \"IndexName\": \"string\", \"KeySchema\": [ { \"AttributeName\": \"string\", \"KeyType\": \"string\" } ], \"Projection\": { \"NonKeyAttributes\": [ \"string\" ], \"ProjectionType\": \"string\" }, \"ProvisionedThroughput\": { \"ReadCapacityUnits\": number, \"WriteCapacityUnits\": number } }"]
   */
  public static final String AWS_DYNAMODB_GLOBAL_SECONDARY_INDEX_UPDATES = "aws.dynamodb.global_secondary_index_updates";

  // Path: model/attributes/aws/aws__dynamodb__global_secondary_indexes.json
  /**
   * The JSON-serialized value of each item of the `GlobalSecondaryIndexes` request field.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["{ \"IndexName\": \"string\", \"KeySchema\": [ { \"AttributeName\": \"string\", \"KeyType\": \"string\" } ], \"Projection\": { \"NonKeyAttributes\": [ \"string\" ], \"ProjectionType\": \"string\" }, \"ProvisionedThroughput\": { \"ReadCapacityUnits\": number, \"WriteCapacityUnits\": number } }"]
   */
  public static final String AWS_DYNAMODB_GLOBAL_SECONDARY_INDEXES = "aws.dynamodb.global_secondary_indexes";

  // Path: model/attributes/aws/aws__dynamodb__index_name.json
  /**
   * The value of the `IndexName` request parameter.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "name_to_group"
   */
  public static final String AWS_DYNAMODB_INDEX_NAME = "aws.dynamodb.index_name";

  // Path: model/attributes/aws/aws__dynamodb__item_collection_metrics.json
  /**
   * The JSON-serialized value of the `ItemCollectionMetrics` response field.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "{ \"string\" : [ { \"ItemCollectionKey\": { \"string\" : { \"B\": blob, \"BOOL\": boolean, \"BS\": [ blob ], \"L\": [ \"AttributeValue\" ], \"M\": { \"string\" : \"AttributeValue\" }, \"N\": \"string\", \"NS\": [ \"string\" ], \"NULL\": boolean, \"S\": \"string\", \"SS\": [ \"string\" ] } }, \"SizeEstimateRangeGB\": [ number ] } ] }"
   */
  public static final String AWS_DYNAMODB_ITEM_COLLECTION_METRICS = "aws.dynamodb.item_collection_metrics";

  // Path: model/attributes/aws/aws__dynamodb__limit.json
  /**
   * The value of the `Limit` request parameter.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 10
   */
  public static final String AWS_DYNAMODB_LIMIT = "aws.dynamodb.limit";

  // Path: model/attributes/aws/aws__dynamodb__local_secondary_indexes.json
  /**
   * The JSON-serialized value of each item of the `LocalSecondaryIndexes` request field.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["{ \"IndexArn\": \"string\", \"IndexName\": \"string\", \"IndexSizeBytes\": number, \"ItemCount\": number, \"KeySchema\": [ { \"AttributeName\": \"string\", \"KeyType\": \"string\" } ], \"Projection\": { \"NonKeyAttributes\": [ \"string\" ], \"ProjectionType\": \"string\" } }"]
   */
  public static final String AWS_DYNAMODB_LOCAL_SECONDARY_INDEXES = "aws.dynamodb.local_secondary_indexes";

  // Path: model/attributes/aws/aws__dynamodb__projection.json
  /**
   * The value of the `ProjectionExpression` request parameter.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "Title, Price, Color"
   */
  public static final String AWS_DYNAMODB_PROJECTION = "aws.dynamodb.projection";

  // Path: model/attributes/aws/aws__dynamodb__provisioned_read_capacity.json
  /**
   * The value of the `ProvisionedThroughput.ReadCapacityUnits` request parameter.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 1
   */
  public static final String AWS_DYNAMODB_PROVISIONED_READ_CAPACITY = "aws.dynamodb.provisioned_read_capacity";

  // Path: model/attributes/aws/aws__dynamodb__provisioned_write_capacity.json
  /**
   * The value of the `ProvisionedThroughput.WriteCapacityUnits` request parameter.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 2
   */
  public static final String AWS_DYNAMODB_PROVISIONED_WRITE_CAPACITY = "aws.dynamodb.provisioned_write_capacity";

  // Path: model/attributes/aws/aws__dynamodb__scan_forward.json
  /**
   * The value of the `ScanIndexForward` request parameter.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String AWS_DYNAMODB_SCAN_FORWARD = "aws.dynamodb.scan_forward";

  // Path: model/attributes/aws/aws__dynamodb__scanned_count.json
  /**
   * The value of the `ScannedCount` response parameter.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 50
   */
  public static final String AWS_DYNAMODB_SCANNED_COUNT = "aws.dynamodb.scanned_count";

  // Path: model/attributes/aws/aws__dynamodb__segment.json
  /**
   * The value of the `Segment` request parameter.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 10
   */
  public static final String AWS_DYNAMODB_SEGMENT = "aws.dynamodb.segment";

  // Path: model/attributes/aws/aws__dynamodb__select.json
  /**
   * The value of the `Select` request parameter.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "ALL_ATTRIBUTES"
   */
  public static final String AWS_DYNAMODB_SELECT = "aws.dynamodb.select";

  // Path: model/attributes/aws/aws__dynamodb__table_count.json
  /**
   * The number of items in the `TableNames` response parameter.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 20
   */
  public static final String AWS_DYNAMODB_TABLE_COUNT = "aws.dynamodb.table_count";

  // Path: model/attributes/aws/aws__dynamodb__table_names.json
  /**
   * The keys in the `RequestItems` object field.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["Users","Cats"]
   */
  public static final String AWS_DYNAMODB_TABLE_NAMES = "aws.dynamodb.table_names";

  // Path: model/attributes/aws/aws__dynamodb__total_segments.json
  /**
   * The value of the `TotalSegments` request parameter.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 100
   */
  public static final String AWS_DYNAMODB_TOTAL_SEGMENTS = "aws.dynamodb.total_segments";

  // Path: model/attributes/aws/aws__extended_request_id.json
  /**
   * The AWS extended request ID as returned in the response headers.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: aws.request.extended_id<br>
   * Example: "wzHcyEWfmOGDIE5QOhTAqFDoDWP3y8IUvpNINCwL9N4TEHbUw0/gZJ+VZTmCNCWR7fezEN3eCiQ="
   */
  public static final String AWS_EXTENDED_REQUEST_ID = "aws.extended_request_id";

  // Path: model/attributes/aws/aws__kinesis__stream__name.json
  /**
   * The name of the AWS Kinesis stream the request refers to.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: aws.kinesis.stream_name<br>
   * Example: "some-stream-name"
   *
   * @deprecated Use {@link #AWS_KINESIS_STREAM_NAME} (aws.kinesis.stream_name) instead - This attribute is being deprecated in favor of aws.kinesis.stream_name, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String _AWS_KINESIS_STREAM_NAME = "aws.kinesis.stream.name";

  // Path: model/attributes/aws/aws__kinesis__stream_name.json
  /**
   * The name of the AWS Kinesis stream the request refers to.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: aws.kinesis.stream.name<br>
   * Example: "some-stream-name"
   */
  public static final String AWS_KINESIS_STREAM_NAME = "aws.kinesis.stream_name";

  // Path: model/attributes/aws/aws__lambda__aws_request_id.json
  /**
   * The AWS request ID as received by the Lambda function runtime
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: faas.invocation_id, faas.execution<br>
   * Example: "8476a536-e9f4-11e8-9739-2dfe598c3fcd"
   *
   * @deprecated Use {@link #FAAS_INVOCATION_ID} (faas.invocation_id) instead - This attribute is being deprecated in favor of faas.invocation_id
   */
  @Deprecated
  public static final String AWS_LAMBDA_AWS_REQUEST_ID = "aws.lambda.aws_request_id";

  // Path: model/attributes/aws/aws__lambda__execution_duration_in_millis.json
  /**
   * The execution duration of the Lambda function invocation in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1234.56
   */
  public static final String AWS_LAMBDA_EXECUTION_DURATION_IN_MILLIS = "aws.lambda.execution_duration_in_millis";

  // Path: model/attributes/aws/aws__lambda__function_name.json
  /**
   * The name of the Lambda function
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: faas.name<br>
   * Example: "my-function"
   *
   * @deprecated Use {@link #FAAS_NAME} (faas.name) instead - Use the OTel-aligned faas.name attribute instead
   */
  @Deprecated
  public static final String AWS_LAMBDA_FUNCTION_NAME = "aws.lambda.function_name";

  // Path: model/attributes/aws/aws__lambda__function_version.json
  /**
   * The version of the Lambda function
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: faas.version<br>
   * Example: "$LATEST"
   *
   * @deprecated Use {@link #FAAS_VERSION} (faas.version) instead - Use the OTel-aligned faas.version attribute instead
   */
  @Deprecated
  public static final String AWS_LAMBDA_FUNCTION_VERSION = "aws.lambda.function_version";

  // Path: model/attributes/aws/aws__lambda__initialization_type.json
  /**
   * How AWS Lambda initialized the execution environment, as reported by AWS_LAMBDA_INITIALIZATION_TYPE.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "native-http"<br>
   * Example: "on-demand"<br>
   * Example: "provisioned-concurrency"<br>
   * Example: "snap-start"
   */
  public static final String AWS_LAMBDA_INITIALIZATION_TYPE = "aws.lambda.initialization_type";

  // Path: model/attributes/aws/aws__lambda__invoked_arn.json
  /**
   * The full ARN of the Lambda function that was invoked
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: aws.lambda.invoked_function_arn<br>
   * Example: "arn:aws:lambda:us-east-1:123456789012:function:my-function"
   */
  public static final String AWS_LAMBDA_INVOKED_ARN = "aws.lambda.invoked_arn";

  // Path: model/attributes/aws/aws__lambda__invoked_function_arn.json
  /**
   * The full ARN of the Lambda function that was invoked
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: aws.lambda.invoked_arn<br>
   * Example: "arn:aws:lambda:us-east-1:123456789012:function:my-function"
   *
   * @deprecated Use {@link #AWS_LAMBDA_INVOKED_ARN} (aws.lambda.invoked_arn) instead - This attribute is being deprecated in favor of aws.lambda.invoked_arn
   */
  @Deprecated
  public static final String AWS_LAMBDA_INVOKED_FUNCTION_ARN = "aws.lambda.invoked_function_arn";

  // Path: model/attributes/aws/aws__lambda__remaining_time_in_millis.json
  /**
   * The remaining time in milliseconds before the Lambda function times out
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 5000
   */
  public static final String AWS_LAMBDA_REMAINING_TIME_IN_MILLIS = "aws.lambda.remaining_time_in_millis";

  // Path: model/attributes/aws/aws__lambda__resource_mapping__id.json
  /**
   * The UUID of the [AWS Lambda EventSource Mapping](https://docs.aws.amazon.com/AWSCloudFormation/latest/UserGuide/aws-resource-lambda-eventsourcemapping.html). An event source is mapped to a lambda function. Its contents are read by Lambda and used to trigger a function. This isn't available in the lambda execution context or the lambda runtime environment. This is going to be populated by the AWS SDK for each language when that UUID is present. Some of these operations are Create/Delete/Get/List/Update EventSourceMapping.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "587ad24b-03b9-4413-8202-bbd56b36e5b7"
   */
  public static final String AWS_LAMBDA_RESOURCE_MAPPING_ID = "aws.lambda.resource_mapping.id";

  // Path: model/attributes/aws/aws__lambda__target_function__name.json
  /**
   * The name of the AWS Lambda function that an AWS SDK call acts on.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "billing"
   */
  public static final String AWS_LAMBDA_TARGET_FUNCTION_NAME = "aws.lambda.target_function.name";

  // Path: model/attributes/aws/aws__lambda__web__endpoint_name.json
  /**
   * The name of the AWS Lambda Web Function endpoint that received the request, as reported by the lambda-web-endpoint-name request header.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "prod"<br>
   * Example: "canary"
   */
  public static final String AWS_LAMBDA_WEB_ENDPOINT_NAME = "aws.lambda.web.endpoint_name";

  // Path: model/attributes/aws/aws__log__group__names.json
  /**
   * The name(s) of the AWS log group(s) an application is writing to.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["/aws/lambda/my-function","opentelemetry-service"]
   */
  public static final String AWS_LOG_GROUP_NAMES = "aws.log.group.names";

  // Path: model/attributes/aws/aws__log__stream__names.json
  /**
   * The name(s) of the AWS log stream(s) an application is writing to.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["logs/main/10838bed-421f-43ef-870a-f43feacbbb5b"]
   */
  public static final String AWS_LOG_STREAM_NAMES = "aws.log.stream.names";

  // Path: model/attributes/aws/aws__operation_name.json
  /**
   * The name of the API operation invoked on an AWS service.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: rpc.method<br>
   * Example: "PutObject"
   *
   * @deprecated Use {@link #RPC_METHOD} (rpc.method) instead - This attribute is being deprecated in favor of rpc.method, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String AWS_OPERATION_NAME = "aws.operation_name";

  // Path: model/attributes/aws/aws__request__extended_id.json
  /**
   * The AWS extended request ID as returned in the response headers.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: aws.extended_request_id<br>
   * Example: "wzHcyEWfmOGDIE5QOhTAqFDoDWP3y8IUvpNINCwL9N4TEHbUw0/gZJ+VZTmCNCWR7fezEN3eCiQ="
   *
   * @deprecated Use {@link #AWS_EXTENDED_REQUEST_ID} (aws.extended_request_id) instead - This attribute is being deprecated in favor of aws.extended_request_id, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String AWS_REQUEST_EXTENDED_ID = "aws.request.extended_id";

  // Path: model/attributes/aws/aws__request__id.json
  /**
   * The AWS request ID as returned in the response headers.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: aws.request_id<br>
   * Example: "79b9da39-b7ae-508a-a6bc-864b2829c622"
   *
   * @deprecated Use {@link #AWS_REQUEST_ID} (aws.request_id) instead - This attribute is being deprecated in favor of aws.request_id, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String _AWS_REQUEST_ID = "aws.request.id";

  // Path: model/attributes/aws/aws__request__url.json
  /**
   * The URL of the AWS API request.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: url.full, http.url, url, messaging.url, sentry.request.url<br>
   * Example: "https://sqs.us-east-1.amazonaws.com/123456789/my-queue"
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead - This attribute is being deprecated in favor of url.full, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String AWS_REQUEST_URL = "aws.request.url";

  // Path: model/attributes/aws/aws__request_id.json
  /**
   * The AWS request ID as returned in the response headers.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: aws.request.id<br>
   * Example: "79b9da39-b7ae-508a-a6bc-864b2829c622"
   */
  public static final String AWS_REQUEST_ID = "aws.request_id";

  // Path: model/attributes/aws/aws__s3__bucket.json
  /**
   * The S3 bucket name the request refers to.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "ot-demo-test"
   */
  public static final String AWS_S3_BUCKET = "aws.s3.bucket";

  // Path: model/attributes/aws/aws__s3__copy_source.json
  /**
   * The source object (in the form bucket/key) for the copy operation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "someFile.yml"
   */
  public static final String AWS_S3_COPY_SOURCE = "aws.s3.copy_source";

  // Path: model/attributes/aws/aws__s3__delete.json
  /**
   * The JSON-serialized value of Delete request field, which specifies the objects to be deleted.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "{\"Objects\":[{\"Key\":\"someFile.yml\",\"VersionId\":\"3HL4kqtJlcpXroDTDmJ\"}],\"Quiet\":false}"
   */
  public static final String AWS_S3_DELETE = "aws.s3.delete";

  // Path: model/attributes/aws/aws__s3__key.json
  /**
   * The S3 object key the request refers to. Corresponds to the --key parameter of the S3 API operations.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "someFile.yml"
   */
  public static final String AWS_S3_KEY = "aws.s3.key";

  // Path: model/attributes/aws/aws__s3__part_number.json
  /**
   * The part number of the part being uploaded in a multipart-upload operation. This is a positive integer between 1 and 10,000.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 3456
   */
  public static final String AWS_S3_PART_NUMBER = "aws.s3.part_number";

  // Path: model/attributes/aws/aws__s3__upload_id.json
  /**
   * Upload ID that identifies the multipart upload.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "dfRtDYWFbkRONycy.Yxwh66Yjlx.cph0gtNBtJ"
   */
  public static final String AWS_S3_UPLOAD_ID = "aws.s3.upload_id";

  // Path: model/attributes/aws/aws__secretsmanager__secret__arn.json
  /**
   * The ARN of the Secret stored in Secrets Manager.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "arn:aws:secretsmanager:us-east-1:123456789012:secret:SecretName-6RandomCharacters"
   */
  public static final String AWS_SECRETSMANAGER_SECRET_ARN = "aws.secretsmanager.secret.arn";

  // Path: model/attributes/aws/aws__secretsmanager__secret__name.json
  /**
   * The name of the secret stored in AWS Secrets Manager.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "db-password"<br>
   * Example: "prod/billing/api-key"
   */
  public static final String AWS_SECRETSMANAGER_SECRET_NAME = "aws.secretsmanager.secret.name";

  // Path: model/attributes/aws/aws__sns__topic__arn.json
  /**
   * The ARN of the AWS SNS Topic. An Amazon SNS topic is a logical access point that acts as a communication channel.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "arn:aws:sns:us-east-1:123456789012:mystack-mytopic-NZJ5JSMVGFIE"
   */
  public static final String AWS_SNS_TOPIC_ARN = "aws.sns.topic.arn";

  // Path: model/attributes/aws/aws__sqs__queue__url.json
  /**
   * The URL of the AWS SQS Queue. It’s a unique identifier for a queue in Amazon Simple Queue Service (SQS) and is used to access the queue and perform actions on it.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "https://sqs.us-east-1.amazonaws.com/123456789012/MyQueue"
   */
  public static final String AWS_SQS_QUEUE_URL = "aws.sqs.queue.url";

  // Path: model/attributes/aws/aws__step_functions__activity__arn.json
  /**
   * The ARN of the AWS Step Functions Activity.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "arn:aws:states:us-east-1:123456789012:activity:get-greeting"
   */
  public static final String AWS_STEP_FUNCTIONS_ACTIVITY_ARN = "aws.step_functions.activity.arn";

  // Path: model/attributes/aws/aws__step_functions__activity__name.json
  /**
   * The name of the AWS Step Functions activity.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "resize-image"
   */
  public static final String AWS_STEP_FUNCTIONS_ACTIVITY_NAME = "aws.step_functions.activity.name";

  // Path: model/attributes/aws/aws__step_functions__execution__arn.json
  /**
   * The ARN of the AWS Step Functions Execution.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "arn:aws:states:us-east-1:123456789012:execution:myStateMachine:myExecution"
   */
  public static final String AWS_STEP_FUNCTIONS_EXECUTION_ARN = "aws.step_functions.execution.arn";

  // Path: model/attributes/aws/aws__step_functions__state_machine__arn.json
  /**
   * The ARN of the AWS Step Functions State Machine.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "arn:aws:states:us-east-1:123456789012:stateMachine:myStateMachine:1"
   */
  public static final String AWS_STEP_FUNCTIONS_STATE_MACHINE_ARN = "aws.step_functions.state_machine.arn";

  // Path: model/attributes/aws/aws__step_functions__state_machine__name.json
  /**
   * The name of the AWS Step Functions state machine.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "orders"
   */
  public static final String AWS_STEP_FUNCTIONS_STATE_MACHINE_NAME = "aws.step_functions.state_machine.name";

  // Path: model/attributes/aws_region.json
  /**
   * The geographical region the AWS resource is running
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: cloud.region, gcp_region<br>
   * Example: "us-east-1"
   *
   * @deprecated Use {@link #CLOUD_REGION} (cloud.region) instead
   */
  @Deprecated
  public static final String AWS_REGION = "aws_region";

  // Path: model/attributes/blocked_main_thread.json
  /**
   * Whether the main thread was blocked by the span.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String BLOCKED_MAIN_THREAD = "blocked_main_thread";

  // Path: model/attributes/browser/browser__bfcache__frame.json
  /**
   * Which frame in the page's frame tree a back/forward cache not-restored reason originated from: the top document or a child frame.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "top"<br>
   * Example: "child"
   */
  public static final String BROWSER_BFCACHE_FRAME = "browser.bfcache.frame";

  // Path: model/attributes/browser/browser__bfcache__not_restored_reason_count.json
  /**
   * The number of reported reasons a page was not restored from the back/forward cache on a back/forward navigation. 0 when the browser reported no reasons (e.g. non-Chromium browsers).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 2
   */
  public static final String BROWSER_BFCACHE_NOT_RESTORED_REASON_COUNT = "browser.bfcache.not_restored_reason_count";

  // Path: model/attributes/browser/browser__bfcache__outcome.json
  /**
   * Whether a back/forward navigation was restored from the browser's back/forward cache (bfcache). 'hit' means the page was restored; 'miss' means it was reloaded.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "hit"<br>
   * Example: "miss"
   */
  public static final String BROWSER_BFCACHE_OUTCOME = "browser.bfcache.outcome";

  // Path: model/attributes/browser/browser__bfcache__reason.json
  /**
   * A browser-reported reason a page was not restored from the back/forward cache on a back/forward navigation, taken from the notRestoredReasons API. Reported per reason (a single miss can have several). Currently Chromium-only.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "unload-listener"<br>
   * Example: "websocket"<br>
   * Example: "idbversionchangeevent"<br>
   * Example: "response-cache-control-no-store"
   */
  public static final String BROWSER_BFCACHE_REASON = "browser.bfcache.reason";

  // Path: model/attributes/browser/browser__name.json
  /**
   * The name of the browser.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.browser.name<br>
   * Example: "Chrome"
   */
  public static final String BROWSER_NAME = "browser.name";

  // Path: model/attributes/browser/browser__navigation__id.json
  /**
   * The identifier of the navigation the measurement belongs to, incremented by the browser for each navigation within a page's lifetime.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1<br>
   * Example: 3<br>
   * Example: 0
   */
  public static final String BROWSER_NAVIGATION_ID = "browser.navigation.id";

  // Path: model/attributes/browser/browser__navigation__type.json
  /**
   * The type of navigation the browser performed to arrive at the page the metrics were measured on.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "navigate"<br>
   * Example: "reload"<br>
   * Example: "back-forward"<br>
   * Example: "back-forward-cache"<br>
   * Example: "prerender"<br>
   * Example: "restore"<br>
   * Example: "soft-navigation"
   */
  public static final String BROWSER_NAVIGATION_TYPE = "browser.navigation.type";

  // Path: model/attributes/browser/browser__paint__type.json
  /**
   * The type of paint timing entry reported by the browser.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "first-paint"<br>
   * Example: "first-contentful-paint"
   */
  public static final String BROWSER_PAINT_TYPE = "browser.paint.type";

  // Path: model/attributes/browser/browser__performance__navigation__activation_start.json
  /**
   * The time between initiating a navigation to a page and the browser activating the page
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: performance.activationStart<br>
   * Example: 1.983
   */
  public static final String BROWSER_PERFORMANCE_NAVIGATION_ACTIVATION_START = "browser.performance.navigation.activation_start";

  // Path: model/attributes/browser/browser__performance__time_origin.json
  /**
   * The browser's performance.timeOrigin timestamp representing the time when the pageload was initiated
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: performance.timeOrigin<br>
   * Example: 1776185678.886
   */
  public static final String BROWSER_PERFORMANCE_TIME_ORIGIN = "browser.performance.time_origin";

  // Path: model/attributes/browser/browser__report__type.json
  /**
   * A browser report sent via reporting API..
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "network-error"
   */
  public static final String BROWSER_REPORT_TYPE = "browser.report.type";

  // Path: model/attributes/browser/browser__script__invoker.json
  /**
   * How a script was called in the browser.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Window.requestAnimationFrame"
   */
  public static final String BROWSER_SCRIPT_INVOKER = "browser.script.invoker";

  // Path: model/attributes/browser/browser__script__invoker_type.json
  /**
   * Browser script entry point type.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "event-listener"
   */
  public static final String BROWSER_SCRIPT_INVOKER_TYPE = "browser.script.invoker_type";

  // Path: model/attributes/browser/browser__script__source_char_position.json
  /**
   * A number representing the script character position of the script.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 678
   */
  public static final String BROWSER_SCRIPT_SOURCE_CHAR_POSITION = "browser.script.source_char_position";

  // Path: model/attributes/browser/browser__version.json
  /**
   * The version of the browser.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.browser.version<br>
   * Example: "120.0.6099.130"
   */
  public static final String BROWSER_VERSION = "browser.version";

  // Path: model/attributes/browser/browser__web_vital__cls__report_event.json
  /**
   * The event that caused the SDK to report CLS (pagehide or navigation)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "navigation"
   *
   * @deprecated No replacement at this time - The JavaScript SDK stopped setting this in v11. With per-navigation web vitals, web-vitals decides when the CLS value is final, so there is no report event to record. No replacement.
   */
  @Deprecated
  public static final String BROWSER_WEB_VITAL_CLS_REPORT_EVENT = "browser.web_vital.cls.report_event";

  // Path: model/attributes/browser/browser__web_vital__cls__source__[key].json
  /**
   * The HTML elements or components responsible for the layout shift. &lt;key&gt; is a numeric index from 1 to N
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Aliases: cls.source.&lt;key&gt;<br>
   * Example: "body &gt; div#app"
   */
  public static final String BROWSER_WEB_VITAL_CLS_SOURCE_KEY = "browser.web_vital.cls.source.<key>";

  /**
   * Base key for {@link #BROWSER_WEB_VITAL_CLS_SOURCE_KEY}. Use with a dynamic suffix, e.g. {@code BROWSER_WEB_VITAL_CLS_SOURCE_KEY_BASE + "." + key}.
   */
  public static final String BROWSER_WEB_VITAL_CLS_SOURCE_KEY_BASE = "browser.web_vital.cls.source";

  // Path: model/attributes/browser/browser__web_vital__cls__value.json
  /**
   * The value of the recorded Cumulative Layout Shift (CLS) web vital
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: cls<br>
   * Example: 0.2361
   */
  public static final String BROWSER_WEB_VITAL_CLS_VALUE = "browser.web_vital.cls.value";

  // Path: model/attributes/browser/browser__web_vital__fcp__value.json
  /**
   * The time it takes for the browser to render the first piece of meaningful content on the screen
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: fcp<br>
   * Example: 547.6951
   */
  public static final String BROWSER_WEB_VITAL_FCP_VALUE = "browser.web_vital.fcp.value";

  // Path: model/attributes/browser/browser__web_vital__fp__value.json
  /**
   * The time in milliseconds it takes for the browser to render the first pixel on the screen
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: fp<br>
   * Example: 477.1926
   */
  public static final String BROWSER_WEB_VITAL_FP_VALUE = "browser.web_vital.fp.value";

  // Path: model/attributes/browser/browser__web_vital__inp__input_delay.json
  /**
   * The time between the user interacting with the page and the browser starting to run the event handlers, for the interaction INP was reported on, in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 120
   */
  public static final String BROWSER_WEB_VITAL_INP_INPUT_DELAY = "browser.web_vital.inp.input_delay";

  // Path: model/attributes/browser/browser__web_vital__inp__interaction_type.json
  /**
   * The kind of user interaction INP was reported on
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "click"<br>
   * Example: "hover"<br>
   * Example: "drag"<br>
   * Example: "press"
   */
  public static final String BROWSER_WEB_VITAL_INP_INTERACTION_TYPE = "browser.web_vital.inp.interaction_type";

  // Path: model/attributes/browser/browser__web_vital__inp__presentation_delay.json
  /**
   * The time between the event handlers finishing and the browser presenting the next frame, for the interaction INP was reported on, in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 100
   */
  public static final String BROWSER_WEB_VITAL_INP_PRESENTATION_DELAY = "browser.web_vital.inp.presentation_delay";

  // Path: model/attributes/browser/browser__web_vital__inp__processing_duration.json
  /**
   * The time it took the event handlers to run, for the interaction INP was reported on, in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 140
   */
  public static final String BROWSER_WEB_VITAL_INP_PROCESSING_DURATION = "browser.web_vital.inp.processing_duration";

  // Path: model/attributes/browser/browser__web_vital__inp__target.json
  /**
   * The HTML element selector or component name of the element the user interacted with, for the interaction INP was reported on
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "body &gt; div#app &gt; button.submit"<br>
   * Example: "SubmitButton"
   */
  public static final String BROWSER_WEB_VITAL_INP_TARGET = "browser.web_vital.inp.target";

  // Path: model/attributes/browser/browser__web_vital__inp__value.json
  /**
   * The value of the recorded Interaction to Next Paint (INP) web vital
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: inp<br>
   * Example: 200
   */
  public static final String BROWSER_WEB_VITAL_INP_VALUE = "browser.web_vital.inp.value";

  // Path: model/attributes/browser/browser__web_vital__lcp__element.json
  /**
   * The HTML element selector or component name for which LCP was reported
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: lcp.element<br>
   * Example: "body &gt; div#app &gt; div#container &gt; div"
   */
  public static final String BROWSER_WEB_VITAL_LCP_ELEMENT = "browser.web_vital.lcp.element";

  // Path: model/attributes/browser/browser__web_vital__lcp__element_render_delay.json
  /**
   * The time between the LCP resource finishing loading and the LCP element being rendered, in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 410
   */
  public static final String BROWSER_WEB_VITAL_LCP_ELEMENT_RENDER_DELAY = "browser.web_vital.lcp.element_render_delay";

  // Path: model/attributes/browser/browser__web_vital__lcp__id.json
  /**
   * The id of the dom element responsible for the largest contentful paint
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: lcp.id<br>
   * Example: "#gero"
   */
  public static final String BROWSER_WEB_VITAL_LCP_ID = "browser.web_vital.lcp.id";

  // Path: model/attributes/browser/browser__web_vital__lcp__load_time.json
  /**
   * The time it took for the LCP element to be loaded
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: lcp.loadTime<br>
   * Example: 1402
   */
  public static final String BROWSER_WEB_VITAL_LCP_LOAD_TIME = "browser.web_vital.lcp.load_time";

  // Path: model/attributes/browser/browser__web_vital__lcp__render_time.json
  /**
   * The time it took for the LCP element to be rendered
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: lcp.renderTime<br>
   * Example: 1685
   */
  public static final String BROWSER_WEB_VITAL_LCP_RENDER_TIME = "browser.web_vital.lcp.render_time";

  // Path: model/attributes/browser/browser__web_vital__lcp__report_event.json
  /**
   * The event that caused the SDK to report LCP (pagehide or navigation)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "pagehide"
   *
   * @deprecated No replacement at this time - The JavaScript SDK stopped setting this in v11. With per-navigation web vitals, web-vitals decides when the LCP value is final, so there is no report event to record. No replacement.
   */
  @Deprecated
  public static final String BROWSER_WEB_VITAL_LCP_REPORT_EVENT = "browser.web_vital.lcp.report_event";

  // Path: model/attributes/browser/browser__web_vital__lcp__resource_load_delay.json
  /**
   * The time between the first byte of the document arriving and the browser starting to load the LCP resource, in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 320.5
   */
  public static final String BROWSER_WEB_VITAL_LCP_RESOURCE_LOAD_DELAY = "browser.web_vital.lcp.resource_load_delay";

  // Path: model/attributes/browser/browser__web_vital__lcp__resource_load_duration.json
  /**
   * The time it took to load the LCP resource, in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 780.2
   */
  public static final String BROWSER_WEB_VITAL_LCP_RESOURCE_LOAD_DURATION = "browser.web_vital.lcp.resource_load_duration";

  // Path: model/attributes/browser/browser__web_vital__lcp__size.json
  /**
   * The size of the largest contentful paint element
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: lcp.size<br>
   * Example: 1024
   */
  public static final String BROWSER_WEB_VITAL_LCP_SIZE = "browser.web_vital.lcp.size";

  // Path: model/attributes/browser/browser__web_vital__lcp__url.json
  /**
   * The url of the dom element responsible for the largest contentful paint
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: lcp.url<br>
   * Example: "https://example.com/static/img.png"
   */
  public static final String BROWSER_WEB_VITAL_LCP_URL = "browser.web_vital.lcp.url";

  // Path: model/attributes/browser/browser__web_vital__lcp__value.json
  /**
   * The value of the recorded Largest Contentful Paint (LCP) web vital
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: lcp<br>
   * Example: 2500
   */
  public static final String BROWSER_WEB_VITAL_LCP_VALUE = "browser.web_vital.lcp.value";

  // Path: model/attributes/browser/browser__web_vital__ttfb__request_time.json
  /**
   * The time it takes for the server to process the initial request and send the first byte of a response to the user's browser
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: ttfb.requestTime<br>
   * Example: 1554.5814
   */
  public static final String BROWSER_WEB_VITAL_TTFB_REQUEST_TIME = "browser.web_vital.ttfb.request_time";

  // Path: model/attributes/browser/browser__web_vital__ttfb__value.json
  /**
   * The value of the recorded Time To First Byte (TTFB) web vital in Milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: ttfb<br>
   * Example: 194.3322
   */
  public static final String BROWSER_WEB_VITAL_TTFB_VALUE = "browser.web_vital.ttfb.value";

  // Path: model/attributes/cache/cache__hit.json
  /**
   * If the cache was hit during this span.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String CACHE_HIT = "cache.hit";

  // Path: model/attributes/cache/cache__item_age.json
  /**
   * The age of the cache entry in seconds, measured at read time.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 5<br>
   * Example: 3600
   */
  public static final String CACHE_ITEM_AGE = "cache.item_age";

  // Path: model/attributes/cache/cache__item_size.json
  /**
   * The size of the requested item in the cache. In bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 58
   */
  public static final String CACHE_ITEM_SIZE = "cache.item_size";

  // Path: model/attributes/cache/cache__key.json
  /**
   * The key of the cache accessed.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["my-cache-key","my-other-cache-key"]
   */
  public static final String CACHE_KEY = "cache.key";

  // Path: model/attributes/cache/cache__operation.json
  /**
   * The operation being performed on the cache.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "get"<br>
   * Example: "put"<br>
   * Example: "remove"
   */
  public static final String CACHE_OPERATION = "cache.operation";

  // Path: model/attributes/cache/cache__tags.json
  /**
   * The tags attached to the cache entry. Tags group entries so a cache can invalidate them together.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto - Applications pick tag values freely and often build them from record identifiers such as a user id.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["blog-posts","post-42"]<br>
   * Example: ["products"]
   */
  public static final String CACHE_TAGS = "cache.tags";

  // Path: model/attributes/cache/cache__ttl.json
  /**
   * The TTL (maximum lifetime) of the cache entry in seconds
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 120
   */
  public static final String CACHE_TTL = "cache.ttl";

  // Path: model/attributes/cache/cache__write.json
  /**
   * If the cache operation resulted in a write to the cache.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String CACHE_WRITE = "cache.write";

  // Path: model/attributes/channel.json
  /**
   * The channel name that is being used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "mail"
   */
  public static final String CHANNEL = "channel";

  // Path: model/attributes/client/client__address.json
  /**
   * Client address - domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.client_ip<br>
   * Example: "example.com"
   */
  public static final String CLIENT_ADDRESS = "client.address";

  // Path: model/attributes/client/client__as__number.json
  /**
   * Autonomous system number (ASN) associated with the client IP address.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 64496
   */
  public static final String CLIENT_AS_NUMBER = "client.as.number";

  // Path: model/attributes/client/client__as__organization.json
  /**
   * The name of the organization associated with the autonomous system of the client IP address.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "Example Networks Inc."
   */
  public static final String CLIENT_AS_ORGANIZATION = "client.as.organization";

  // Path: model/attributes/client/client__port.json
  /**
   * Client port number.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 5432
   */
  public static final String CLIENT_PORT = "client.port";

  // Path: model/attributes/cloud/cloud__account__id.json
  /**
   * The cloud account ID the resource is assigned to
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "123456789012"
   */
  public static final String CLOUD_ACCOUNT_ID = "cloud.account.id";

  // Path: model/attributes/cloud/cloud__availability_zone.json
  /**
   * Cloud regions often have multiple, isolated locations known as zones to increase availability
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "us-east-1c"
   */
  public static final String CLOUD_AVAILABILITY_ZONE = "cloud.availability_zone";

  // Path: model/attributes/cloud/cloud__platform.json
  /**
   * The cloud platform in use
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "aws_lambda"
   */
  public static final String CLOUD_PLATFORM = "cloud.platform";

  // Path: model/attributes/cloud/cloud__provider.json
  /**
   * Name of the cloud provider
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "aws"
   */
  public static final String CLOUD_PROVIDER = "cloud.provider";

  // Path: model/attributes/cloud/cloud__region.json
  /**
   * The geographical region the resource is running
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: aws_region, gcp_region<br>
   * Example: "us-east-1"
   */
  public static final String CLOUD_REGION = "cloud.region";

  // Path: model/attributes/cloud/cloud__resource_id.json
  /**
   * Cloud provider-specific native identifier of the monitored cloud resource
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: faas.id<br>
   * Example: "arn:aws:lambda:REGION:ACCOUNT_ID:function:my-function"
   */
  public static final String CLOUD_RESOURCE_ID = "cloud.resource_id";

  // Path: model/attributes/cloudflare/cloudflare__d1__duration.json
  /**
   * The duration of a Cloudflare D1 operation.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 543
   */
  public static final String CLOUDFLARE_D1_DURATION = "cloudflare.d1.duration";

  // Path: model/attributes/cloudflare/cloudflare__d1__query_type.json
  /**
   * The type of query executed in a Cloudflare D1 operation
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: db.operation.name, db.operation, redis.command<br>
   * Example: "run"
   *
   * @deprecated Use {@link #DB_OPERATION_NAME} (db.operation.name) instead
   */
  @Deprecated
  public static final String CLOUDFLARE_D1_QUERY_TYPE = "cloudflare.d1.query_type";

  // Path: model/attributes/cloudflare/cloudflare__d1__rows_read.json
  /**
   * The number of rows read in a Cloudflare D1 operation.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 12
   */
  public static final String CLOUDFLARE_D1_ROWS_READ = "cloudflare.d1.rows_read";

  // Path: model/attributes/cloudflare/cloudflare__d1__rows_written.json
  /**
   * The number of rows written in a Cloudflare D1 operation.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 12
   */
  public static final String CLOUDFLARE_D1_ROWS_WRITTEN = "cloudflare.d1.rows_written";

  // Path: model/attributes/cloudflare/cloudflare__durable_object__query__bindings.json
  /**
   * The number of bound parameters passed to the SQL exec call.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 2
   */
  public static final String CLOUDFLARE_DURABLE_OBJECT_QUERY_BINDINGS = "cloudflare.durable_object.query.bindings";

  // Path: model/attributes/cloudflare/cloudflare__durable_object__response__rows_read.json
  /**
   * The number of rows read by a Cloudflare Durable Object SQL operation.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 12
   */
  public static final String CLOUDFLARE_DURABLE_OBJECT_RESPONSE_ROWS_READ = "cloudflare.durable_object.response.rows_read";

  // Path: model/attributes/cloudflare/cloudflare__durable_object__response__rows_written.json
  /**
   * The number of rows written by a Cloudflare Durable Object SQL operation.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1
   */
  public static final String CLOUDFLARE_DURABLE_OBJECT_RESPONSE_ROWS_WRITTEN = "cloudflare.durable_object.response.rows_written";

  // Path: model/attributes/cloudflare/cloudflare__r2__bucket.json
  /**
   * The name of the Cloudflare R2 bucket binding
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "MY_BUCKET"
   */
  public static final String CLOUDFLARE_R2_BUCKET = "cloudflare.r2.bucket";

  // Path: model/attributes/cloudflare/cloudflare__r2__operation.json
  /**
   * The R2 API operation being performed
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "GetObject"
   */
  public static final String CLOUDFLARE_R2_OPERATION = "cloudflare.r2.operation";

  // Path: model/attributes/cloudflare/cloudflare__r2__request__delimiter.json
  /**
   * The delimiter used to group objects in an R2 list operation
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "/"
   */
  public static final String CLOUDFLARE_R2_REQUEST_DELIMITER = "cloudflare.r2.request.delimiter";

  // Path: model/attributes/cloudflare/cloudflare__r2__request__key.json
  /**
   * The object key used in the R2 operation
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "my-file.txt"
   */
  public static final String CLOUDFLARE_R2_REQUEST_KEY = "cloudflare.r2.request.key";

  // Path: model/attributes/cloudflare/cloudflare__r2__request__part_number.json
  /**
   * The part number in a multipart upload operation
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1
   */
  public static final String CLOUDFLARE_R2_REQUEST_PART_NUMBER = "cloudflare.r2.request.part_number";

  // Path: model/attributes/cloudflare/cloudflare__r2__request__prefix.json
  /**
   * The prefix used to filter objects in an R2 list operation
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "images/"
   */
  public static final String CLOUDFLARE_R2_REQUEST_PREFIX = "cloudflare.r2.request.prefix";

  // Path: model/attributes/cloudflare/cloudflare__workflow__attempt.json
  /**
   * The current attempt number for a Cloudflare Workflow step
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1
   */
  public static final String CLOUDFLARE_WORKFLOW_ATTEMPT = "cloudflare.workflow.attempt";

  // Path: model/attributes/cloudflare/cloudflare__workflow__retries__backoff.json
  /**
   * The backoff strategy for Cloudflare Workflow step retries
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "exponential"
   */
  public static final String CLOUDFLARE_WORKFLOW_RETRIES_BACKOFF = "cloudflare.workflow.retries.backoff";

  // Path: model/attributes/cloudflare/cloudflare__workflow__retries__delay.json
  /**
   * The delay between Cloudflare Workflow step retries
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "5 seconds"
   */
  public static final String CLOUDFLARE_WORKFLOW_RETRIES_DELAY = "cloudflare.workflow.retries.delay";

  // Path: model/attributes/cloudflare/cloudflare__workflow__retries__limit.json
  /**
   * The maximum number of retries for a Cloudflare Workflow step
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 3
   */
  public static final String CLOUDFLARE_WORKFLOW_RETRIES_LIMIT = "cloudflare.workflow.retries.limit";

  // Path: model/attributes/cloudflare/cloudflare__workflow__timeout.json
  /**
   * The timeout duration for a Cloudflare Workflow step
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "1 minute"
   */
  public static final String CLOUDFLARE_WORKFLOW_TIMEOUT = "cloudflare.workflow.timeout";

  // Path: model/attributes/cls/cls__source__[key].json
  /**
   * The HTML elements or components responsible for the layout shift. &lt;key&gt; is a numeric index from 1 to N
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Aliases: browser.web_vital.cls.source.&lt;key&gt;<br>
   * Example: "body &gt; div#app"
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

  // Path: model/attributes/cls.json
  /**
   * The value of the recorded Cumulative Layout Shift (CLS) web vital
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.cls.value<br>
   * Example: 0.2361
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_CLS_VALUE} (browser.web_vital.cls.value) instead - The CLS web vital is now recorded as a browser.web_vital.cls.value attribute.
   */
  @Deprecated
  public static final String CLS = "cls";

  // Path: model/attributes/code/code__file__path.json
  /**
   * The source code file name that identifies the code unit as uniquely as possible (preferably an absolute file path).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: code.filepath, sveltekit.load.node_id<br>
   * Example: "/app/myapplication/http/handler/server.py"
   */
  public static final String CODE_FILE_PATH = "code.file.path";

  // Path: model/attributes/code/code__filepath.json
  /**
   * The source code file name that identifies the code unit as uniquely as possible (preferably an absolute file path).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: code.file.path, sveltekit.load.node_id<br>
   * Example: "/app/myapplication/http/handler/server.py"
   *
   * @deprecated Use {@link #CODE_FILE_PATH} (code.file.path) instead
   */
  @Deprecated
  public static final String CODE_FILEPATH = "code.filepath";

  // Path: model/attributes/code/code__function.json
  /**
   * The method or function name, or equivalent (usually rightmost part of the code unit's name).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: code.function.name, django.function_name<br>
   * Example: "server_request"
   */
  public static final String CODE_FUNCTION = "code.function";

  // Path: model/attributes/code/code__function__name.json
  /**
   * The method or function fully-qualified name without arguments.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: code.function, django.function_name<br>
   * Example: "server_request"
   */
  public static final String CODE_FUNCTION_NAME = "code.function.name";

  // Path: model/attributes/code/code__line__number.json
  /**
   * The line number in code.filepath best representing the operation. It SHOULD point within the code unit named in code.function
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: code.lineno<br>
   * Example: 42
   */
  public static final String CODE_LINE_NUMBER = "code.line.number";

  // Path: model/attributes/code/code__lineno.json
  /**
   * The line number in code.filepath best representing the operation. It SHOULD point within the code unit named in code.function
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: code.line.number<br>
   * Example: 42
   *
   * @deprecated Use {@link #CODE_LINE_NUMBER} (code.line.number) instead
   */
  @Deprecated
  public static final String CODE_LINENO = "code.lineno";

  // Path: model/attributes/code/code__namespace.json
  /**
   * The 'namespace' within which code.function is defined. Usually the qualified class or module name, such that code.namespace + some separator + code.function form a unique identifier for the code unit.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "http.handler"
   */
  public static final String CODE_NAMESPACE = "code.namespace";

  // Path: model/attributes/code.json
  /**
   * Status code of the RPC returned by the RPC server or generated by the client.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: rpc.grpc.status_code, rpc.response.status_code<br>
   * Example: "DEADLINE_EXCEEDED"
   *
   * @deprecated Use {@link #RPC_RESPONSE_STATUS_CODE} (rpc.response.status_code) instead
   */
  @Deprecated
  public static final String CODE = "code";

  // Path: model/attributes/connection/connection__rtt.json
  /**
   * Specifies the estimated effective round-trip time of the current connection, in milliseconds.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: network.connection.rtt<br>
   * Example: 100
   *
   * @deprecated Use {@link #NETWORK_CONNECTION_RTT} (network.connection.rtt) instead - Old attribute name (no official namespace), to be replaced with network.connection.rtt for span-first future
   */
  @Deprecated
  public static final String CONNECTION_RTT = "connection.rtt";

  // Path: model/attributes/connectionType.json
  /**
   * Specifies the type of the current connection (e.g. wifi, ethernet, cellular , etc).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: network.connection.type, device.connection_type<br>
   * Example: "wifi"
   *
   * @deprecated Use {@link #NETWORK_CONNECTION_TYPE} (network.connection.type) instead - Old namespace-less attribute, to be replaced with network.connection.type for span-first future
   */
  @Deprecated
  public static final String CONNECTIONTYPE = "connectionType";

  // Path: model/attributes/culture/culture__calendar.json
  /**
   * The calendar system used by the culture.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "GregorianCalendar"
   */
  public static final String CULTURE_CALENDAR = "culture.calendar";

  // Path: model/attributes/culture/culture__display_name.json
  /**
   * Human readable name of the culture.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "English (United States)"
   */
  public static final String CULTURE_DISPLAY_NAME = "culture.display_name";

  // Path: model/attributes/culture/culture__is_24_hour_format.json
  /**
   * Whether the culture uses 24-hour time format.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String CULTURE_IS_24_HOUR_FORMAT = "culture.is_24_hour_format";

  // Path: model/attributes/culture/culture__locale.json
  /**
   * The locale identifier following RFC 4646.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "en-US"
   */
  public static final String CULTURE_LOCALE = "culture.locale";

  // Path: model/attributes/culture/culture__timezone.json
  /**
   * The timezone of the culture, as a geographic timezone identifier.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Europe/Vienna"
   */
  public static final String CULTURE_TIMEZONE = "culture.timezone";

  // Path: model/attributes/db/db__collection__name.json
  /**
   * The name of a collection (table, container) within the database.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: db.mongodb.collection<br>
   * Example: "users"<br>
   * Example: ",customers,orders,"
   */
  public static final String DB_COLLECTION_NAME = "db.collection.name";

  // Path: model/attributes/db/db__connection_string.json
  /**
   * The connection string used to connect to the database.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "redis://localhost:6379"
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The connection is described by server.address and server.port instead, so the value cannot be copied to a single replacement attribute.
   */
  @Deprecated
  public static final String DB_CONNECTION_STRING = "db.connection_string";

  // Path: model/attributes/db/db__driver__name.json
  /**
   * The name of the driver used for the database connection.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "psycopg2"
   */
  public static final String DB_DRIVER_NAME = "db.driver.name";

  // Path: model/attributes/db/db__mongodb__collection.json
  /**
   * The MongoDB collection being accessed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: db.collection.name<br>
   * Example: "users"
   *
   * @deprecated Use {@link #DB_COLLECTION_NAME} (db.collection.name) instead - This attribute is being deprecated in favor of db.collection.name, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String DB_MONGODB_COLLECTION = "db.mongodb.collection";

  // Path: model/attributes/db/db__name.json
  /**
   * The name of the database being accessed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: db.namespace<br>
   * Example: "customers"
   *
   * @deprecated Use {@link #DB_NAMESPACE} (db.namespace) instead
   */
  @Deprecated
  public static final String DB_NAME = "db.name";

  // Path: model/attributes/db/db__namespace.json
  /**
   * The name of the database being accessed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: db.name<br>
   * Example: "customers"
   */
  public static final String DB_NAMESPACE = "db.namespace";

  // Path: model/attributes/db/db__operation.json
  /**
   * The name of the operation being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: db.operation.name, cloudflare.d1.query_type, redis.command<br>
   * Example: "SELECT"
   *
   * @deprecated Use {@link #DB_OPERATION_NAME} (db.operation.name) instead
   */
  @Deprecated
  public static final String DB_OPERATION = "db.operation";

  // Path: model/attributes/db/db__operation__batch__size.json
  /**
   * The number of queries included in a batch operation. Operations are only considered batches when they contain two or more operations, and so db.operation.batch.size SHOULD never be 1.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 3
   */
  public static final String DB_OPERATION_BATCH_SIZE = "db.operation.batch.size";

  // Path: model/attributes/db/db__operation__name.json
  /**
   * The name of the operation being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: db.operation, cloudflare.d1.query_type, redis.command<br>
   * Example: "SELECT"
   */
  public static final String DB_OPERATION_NAME = "db.operation.name";

  // Path: model/attributes/db/db__params.json
  /**
   * The query bindings for a database request.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "[{\"x\": 100}]"
   *
   * @deprecated Use {@link #DB_QUERY_PARAMETER_KEY} (db.query.parameter.&lt;key&gt;) instead - Instead of adding every binding in the db.params attribute, add them as individual entries with db.query.parameter.&lt;key&gt;.
   */
  @Deprecated
  public static final String DB_PARAMS = "db.params";

  // Path: model/attributes/db/db__query__parameter__[key].json
  /**
   * A query parameter used in db.query.text, with &lt;key&gt; being the parameter name, and the attribute value being a string representation of the parameter value.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "db.query.parameter.foo='123'"
   */
  public static final String DB_QUERY_PARAMETER_KEY = "db.query.parameter.<key>";

  /**
   * Base key for {@link #DB_QUERY_PARAMETER_KEY}. Use with a dynamic suffix, e.g. {@code DB_QUERY_PARAMETER_KEY_BASE + "." + key}.
   */
  public static final String DB_QUERY_PARAMETER_KEY_BASE = "db.query.parameter";

  // Path: model/attributes/db/db__query__summary.json
  /**
   * A shortened representation of operation(s) in the full query. This attribute must be low-cardinality and should only contain the operation table names.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "SELECT users"<br>
   * Example: "INSERT products; UPDATE orders"
   */
  public static final String DB_QUERY_SUMMARY = "db.query.summary";

  // Path: model/attributes/db/db__query__text.json
  /**
   * The database parameterized query being executed. Any parameter values (filters, insertion values, etc) should be replaced with parameter placeholders. If applicable, use `db.query.parameter.&lt;key&gt;` to add the parameter value.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: db.statement, query<br>
   * Example: "SELECT * FROM users WHERE id = $1"
   */
  public static final String DB_QUERY_TEXT = "db.query.text";

  // Path: model/attributes/db/db__redis__connection.json
  /**
   * The redis connection name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "my-redis-instance"
   */
  public static final String DB_REDIS_CONNECTION = "db.redis.connection";

  // Path: model/attributes/db/db__redis__key.json
  /**
   * The key the Redis command is operating on.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: redis.key<br>
   * Example: "user:2047:city"
   */
  public static final String DB_REDIS_KEY = "db.redis.key";

  // Path: model/attributes/db/db__redis__parameters.json
  /**
   * The array of command parameters given to a redis command.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["test","*"]
   */
  public static final String DB_REDIS_PARAMETERS = "db.redis.parameters";

  // Path: model/attributes/db/db__response__returned_rows.json
  /**
   * The number of rows returned by the database operation.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 10
   */
  public static final String DB_RESPONSE_RETURNED_ROWS = "db.response.returned_rows";

  // Path: model/attributes/db/db__response__status_code.json
  /**
   * Database response status code. The status code returned by the database. Usually it represents an error code, but may also represent partial success, warning, or differentiate between various types of successful outcomes.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "ORA-17002"
   */
  public static final String DB_RESPONSE_STATUS_CODE = "db.response.status_code";

  // Path: model/attributes/db/db__sql__bindings.json
  /**
   * The array of query bindings.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["1","foo"]
   *
   * @deprecated Use {@link #DB_QUERY_PARAMETER_KEY} (db.query.parameter.&lt;key&gt;) instead - Instead of adding every binding in the db.sql.bindings attribute, add them as individual entries with db.query.parameter.&lt;key&gt;.
   */
  @Deprecated
  public static final String DB_SQL_BINDINGS = "db.sql.bindings";

  // Path: model/attributes/db/db__statement.json
  /**
   * The database statement being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: db.query.text, query<br>
   * Example: "SELECT * FROM users WHERE id = $1"
   *
   * @deprecated Use {@link #DB_QUERY_TEXT} (db.query.text) instead - While this attribute never specifically required parameterization, the replacement, db.query.text, does.
   */
  @Deprecated
  public static final String DB_STATEMENT = "db.statement";

  // Path: model/attributes/db/db__stored_procedure__name.json
  /**
   * The name of a stored procedure being called.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "GetUserById"
   */
  public static final String DB_STORED_PROCEDURE_NAME = "db.stored_procedure.name";

  // Path: model/attributes/db/db__system.json
  /**
   * An identifier for the database management system (DBMS) product being used. See [OpenTelemetry docs](https://github.com/open-telemetry/semantic-conventions/blob/main/docs/database/database-spans.md#notes-and-well-known-identifiers-for-dbsystem) for a list of well-known identifiers.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: db.system.name<br>
   * Example: "postgresql"
   *
   * @deprecated Use {@link #DB_SYSTEM_NAME} (db.system.name) instead
   */
  @Deprecated
  public static final String DB_SYSTEM = "db.system";

  // Path: model/attributes/db/db__system__name.json
  /**
   * An identifier for the database management system (DBMS) product being used. See [OpenTelemetry docs](https://github.com/open-telemetry/semantic-conventions/blob/main/docs/database/database-spans.md#notes-and-well-known-identifiers-for-dbsystem) for a list of well-known identifiers.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: db.system<br>
   * Example: "postgresql"
   */
  public static final String DB_SYSTEM_NAME = "db.system.name";

  // Path: model/attributes/db/db__user.json
  /**
   * The database user.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "fancy_user"
   */
  public static final String DB_USER = "db.user";

  // Path: model/attributes/device/device__archs.json
  /**
   * The CPU architectures of the device.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["arm64-v8a","armeabi-v7a","armeabi"]
   */
  public static final String DEVICE_ARCHS = "device.archs";

  // Path: model/attributes/device/device__battery_level.json
  /**
   * The battery level of the device as a percentage (0-100).
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.battery_level<br>
   * Example: 100
   */
  public static final String DEVICE_BATTERY_LEVEL = "device.battery_level";

  // Path: model/attributes/device/device__battery_temperature.json
  /**
   * The battery temperature of the device in Celsius.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 25
   */
  public static final String DEVICE_BATTERY_TEMPERATURE = "device.battery_temperature";

  // Path: model/attributes/device/device__boot_time.json
  /**
   * A formatted UTC timestamp when the system was booted.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "2018-02-08T12:52:12Z"
   */
  public static final String DEVICE_BOOT_TIME = "device.boot_time";

  // Path: model/attributes/device/device__brand.json
  /**
   * The brand of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.brand<br>
   * Example: "Apple"
   */
  public static final String DEVICE_BRAND = "device.brand";

  // Path: model/attributes/device/device__charging.json
  /**
   * Whether the device was charging or not.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.charging<br>
   * Example: false
   */
  public static final String DEVICE_CHARGING = "device.charging";

  // Path: model/attributes/device/device__chipset.json
  /**
   * The chipset of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Qualcomm SM8550"
   */
  public static final String DEVICE_CHIPSET = "device.chipset";

  // Path: model/attributes/device/device__class.json
  /**
   * The classification of the device. For example, `low`, `medium`, or `high`. Typically inferred by Relay - SDKs generally do not need to set this directly.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.class<br>
   * Example: "medium"
   */
  public static final String DEVICE_CLASS = "device.class";

  // Path: model/attributes/device/device__connection_type.json
  /**
   * The internet connection type currently being used by the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: network.connection.type, connectionType<br>
   * Example: "wifi"
   *
   * @deprecated Use {@link #NETWORK_CONNECTION_TYPE} (network.connection.type) instead - This attribute is being deprecated in favor of network.connection.type
   */
  @Deprecated
  public static final String DEVICE_CONNECTION_TYPE = "device.connection_type";

  // Path: model/attributes/device/device__cpu_description.json
  /**
   * A description of the CPU of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Intel(R) Core(TM)2 Quad CPU Q6600 @ 2.40GHz"
   */
  public static final String DEVICE_CPU_DESCRIPTION = "device.cpu_description";

  // Path: model/attributes/device/device__external_free_storage.json
  /**
   * External storage free size in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 67108864000
   */
  public static final String DEVICE_EXTERNAL_FREE_STORAGE = "device.external_free_storage";

  // Path: model/attributes/device/device__external_storage_size.json
  /**
   * External storage total size in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 134217728000
   */
  public static final String DEVICE_EXTERNAL_STORAGE_SIZE = "device.external_storage_size";

  // Path: model/attributes/device/device__family.json
  /**
   * The family of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.family<br>
   * Example: "iPhone"
   */
  public static final String DEVICE_FAMILY = "device.family";

  // Path: model/attributes/device/device__free_memory.json
  /**
   * Free system memory in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 2147483648
   */
  public static final String DEVICE_FREE_MEMORY = "device.free_memory";

  // Path: model/attributes/device/device__free_storage.json
  /**
   * Free device storage in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 107374182400
   */
  public static final String DEVICE_FREE_STORAGE = "device.free_storage";

  // Path: model/attributes/device/device__id.json
  /**
   * Unique device identifier.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "a1b2c3d4-e5f6-7890-abcd-ef1234567890"
   */
  public static final String DEVICE_ID = "device.id";

  // Path: model/attributes/device/device__locale.json
  /**
   * The locale of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.locale<br>
   * Example: "en-US"
   */
  public static final String DEVICE_LOCALE = "device.locale";

  // Path: model/attributes/device/device__low_memory.json
  /**
   * Whether the device was low on memory.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: false
   */
  public static final String DEVICE_LOW_MEMORY = "device.low_memory";

  // Path: model/attributes/device/device__low_power_mode.json
  /**
   * Whether the device is in Low Power Mode.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String DEVICE_LOW_POWER_MODE = "device.low_power_mode";

  // Path: model/attributes/device/device__manufacturer.json
  /**
   * The manufacturer of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "Google"
   */
  public static final String DEVICE_MANUFACTURER = "device.manufacturer";

  // Path: model/attributes/device/device__memory__estimated_capacity.json
  /**
   * The estimated total memory capacity of the device, only a rough estimation in gigabytes. Browsers report estimations in buckets of powers of 2, mostly capped at 8 GB
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: deviceMemory<br>
   * Example: 8
   */
  public static final String DEVICE_MEMORY_ESTIMATED_CAPACITY = "device.memory.estimated_capacity";

  // Path: model/attributes/device/device__memory_size.json
  /**
   * Total system memory available in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 17179869184
   */
  public static final String DEVICE_MEMORY_SIZE = "device.memory_size";

  // Path: model/attributes/device/device__model.json
  /**
   * The model of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.model<br>
   * Example: "iPhone 15 Pro Max"
   */
  public static final String DEVICE_MODEL = "device.model";

  // Path: model/attributes/device/device__model_id.json
  /**
   * An internal hardware revision to identify the device exactly.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.model_id<br>
   * Example: "N861AP"
   */
  public static final String DEVICE_MODEL_ID = "device.model_id";

  // Path: model/attributes/device/device__name.json
  /**
   * The user-assigned name of the mobile device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.name<br>
   * Example: "localhost"
   */
  public static final String DEVICE_NAME = "device.name";

  // Path: model/attributes/device/device__online.json
  /**
   * Whether the device was online or not.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.online<br>
   * Example: true
   */
  public static final String DEVICE_ONLINE = "device.online";

  // Path: model/attributes/device/device__orientation.json
  /**
   * The orientation of the device, either "portrait" or "landscape".
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.orientation<br>
   * Example: "portrait"
   */
  public static final String DEVICE_ORIENTATION = "device.orientation";

  // Path: model/attributes/device/device__processor_count.json
  /**
   * Number of "logical processors".
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: hardwareConcurrency<br>
   * Example: 8
   */
  public static final String DEVICE_PROCESSOR_COUNT = "device.processor_count";

  // Path: model/attributes/device/device__processor_frequency.json
  /**
   * Processor frequency in MHz.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 2400
   */
  public static final String DEVICE_PROCESSOR_FREQUENCY = "device.processor_frequency";

  // Path: model/attributes/device/device__screen_density.json
  /**
   * The screen density of the device.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.screen_density<br>
   * Example: 2.625
   */
  public static final String DEVICE_SCREEN_DENSITY = "device.screen_density";

  // Path: model/attributes/device/device__screen_dpi.json
  /**
   * The screen density in dots-per-inch (DPI) of the device.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.screen_dpi<br>
   * Example: 420
   */
  public static final String DEVICE_SCREEN_DPI = "device.screen_dpi";

  // Path: model/attributes/device/device__screen_height_pixels.json
  /**
   * The height of the device screen in pixels.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.screen_height_pixels<br>
   * Example: 2400
   */
  public static final String DEVICE_SCREEN_HEIGHT_PIXELS = "device.screen_height_pixels";

  // Path: model/attributes/device/device__screen_width_pixels.json
  /**
   * The width of the device screen in pixels.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.screen_width_pixels<br>
   * Example: 1080
   */
  public static final String DEVICE_SCREEN_WIDTH_PIXELS = "device.screen_width_pixels";

  // Path: model/attributes/device/device__simulator.json
  /**
   * Whether the device is a simulator or an actual device.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.device.simulator<br>
   * Example: false
   */
  public static final String DEVICE_SIMULATOR = "device.simulator";

  // Path: model/attributes/device/device__storage_size.json
  /**
   * Total device storage in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 274877906944
   */
  public static final String DEVICE_STORAGE_SIZE = "device.storage_size";

  // Path: model/attributes/device/device__thermal_state.json
  /**
   * The thermal state of the device. Based on Apple's `ProcessInfo.ThermalState` enum.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `nominal`<br>
   * - `fair`<br>
   * - `serious`<br>
   * - `critical`<br>
   * Example: "nominal"
   */
  public static final String DEVICE_THERMAL_STATE = "device.thermal_state";

  // Path: model/attributes/device/device__timezone.json
  /**
   * The timezone of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Europe/Vienna"
   */
  public static final String DEVICE_TIMEZONE = "device.timezone";

  // Path: model/attributes/device/device__usable_memory.json
  /**
   * Memory usable for the app in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 2147483648
   */
  public static final String DEVICE_USABLE_MEMORY = "device.usable_memory";

  // Path: model/attributes/deviceMemory.json
  /**
   * The estimated total memory capacity of the device, only a rough estimation in gigabytes.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.memory.estimated_capacity<br>
   * Example: "8 GB"
   *
   * @deprecated Use {@link #DEVICE_MEMORY_ESTIMATED_CAPACITY} (device.memory.estimated_capacity) instead - Old namespace-less attribute, to be replaced with device.memory.estimated_capacity for span-first future
   */
  @Deprecated
  public static final String DEVICEMEMORY = "deviceMemory";

  // Path: model/attributes/dist.json
  /**
   * The sentry dist.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.dist<br>
   * Example: "1.0"
   *
   * @deprecated Use {@link #SENTRY_DIST} (sentry.dist) instead - This attribute is being deprecated in favor of sentry.dist.
   */
  @Deprecated
  public static final String DIST = "dist";

  // Path: model/attributes/django/django__function_name.json
  /**
   * The fully qualified name of a function used in a Django context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: code.function.name, code.function<br>
   * Example: "django.contrib.sessions.middleware.SessionMiddleware"
   *
   * @deprecated Use {@link #CODE_FUNCTION_NAME} (code.function.name) instead - This attribute is being deprecated in favor of code.function.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String DJANGO_FUNCTION_NAME = "django.function_name";

  // Path: model/attributes/django/django__middleware_name.json
  /**
   * The name of the Django middleware.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: middleware.name<br>
   * Example: "AuthenticationMiddleware"
   *
   * @deprecated Use {@link #MIDDLEWARE_NAME} (middleware.name) instead - This attribute is being deprecated in favor of middleware.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String DJANGO_MIDDLEWARE_NAME = "django.middleware_name";

  // Path: model/attributes/effectiveConnectionType.json
  /**
   * Specifies the estimated effective type of the current connection (e.g. slow-2g, 2g, 3g, 4g).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: network.connection.effective_type<br>
   * Example: "4g"
   *
   * @deprecated Use {@link #NETWORK_CONNECTION_EFFECTIVE_TYPE} (network.connection.effective_type) instead - Old namespace-less attribute, to be replaced with network.connection.effective_type for span-first future
   */
  @Deprecated
  public static final String EFFECTIVECONNECTIONTYPE = "effectiveConnectionType";

  // Path: model/attributes/environment.json
  /**
   * The sentry environment.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.environment<br>
   * Example: "production"
   *
   * @deprecated Use {@link #SENTRY_ENVIRONMENT} (sentry.environment) instead
   */
  @Deprecated
  public static final String ENVIRONMENT = "environment";

  // Path: model/attributes/error/error__type.json
  /**
   * Describes a class of error the operation ended with.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "timeout"
   */
  public static final String ERROR_TYPE = "error.type";

  // Path: model/attributes/event/event__id.json
  /**
   * The unique identifier for this event (log record)
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1234567890
   */
  public static final String EVENT_ID = "event.id";

  // Path: model/attributes/event/event__name.json
  /**
   * The name that uniquely identifies this event (log record)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Process Payload"
   */
  public static final String EVENT_NAME = "event.name";

  // Path: model/attributes/exception/exception__escaped.json
  /**
   * SHOULD be set to true if the exception event is recorded at a point where it is known that the exception is escaping the scope of the span.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String EXCEPTION_ESCAPED = "exception.escaped";

  // Path: model/attributes/exception/exception__message.json
  /**
   * The error message.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "ENOENT: no such file or directory"
   */
  public static final String EXCEPTION_MESSAGE = "exception.message";

  // Path: model/attributes/exception/exception__stacktrace.json
  /**
   * A stacktrace as a string in the natural representation for the language runtime. The representation is to be determined and documented by each language SIG.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "Exception in thread \"main\" java.lang.RuntimeException: Test exception\n at com.example.GenerateTrace.methodB(GenerateTrace.java:13)\n at com.example.GenerateTrace.methodA(GenerateTrace.java:9)\n at com.example.GenerateTrace.main(GenerateTrace.java:5)"
   */
  public static final String EXCEPTION_STACKTRACE = "exception.stacktrace";

  // Path: model/attributes/exception/exception__type.json
  /**
   * The type of the exception (its fully-qualified class name, if applicable). The dynamic type of the exception should be preferred over the static type in languages that support it.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "OSError"
   */
  public static final String EXCEPTION_TYPE = "exception.type";

  // Path: model/attributes/faas/faas__coldstart.json
  /**
   * A boolean that is true if the serverless function is executed for the first time (aka cold-start).
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String FAAS_COLDSTART = "faas.coldstart";

  // Path: model/attributes/faas/faas__cron.json
  /**
   * A string containing the schedule period as Cron Expression.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "0/5 * * * ? *"
   */
  public static final String FAAS_CRON = "faas.cron";

  // Path: model/attributes/faas/faas__document__collection.json
  /**
   * The name of the source on which the triggering operation was performed. For example, in Cloud Storage or S3 corresponds to the bucket name, and in Cosmos DB to the database name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "myBucketName"<br>
   * Example: "myDbName"
   */
  public static final String FAAS_DOCUMENT_COLLECTION = "faas.document.collection";

  // Path: model/attributes/faas/faas__document__name.json
  /**
   * The document name/table subjected to the operation. For example, in Cloud Storage or S3 is the name of the file, and in Cosmos DB the table name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "myFile.txt"<br>
   * Example: "myTableName"
   */
  public static final String FAAS_DOCUMENT_NAME = "faas.document.name";

  // Path: model/attributes/faas/faas__document__operation.json
  /**
   * Describes the type of the operation that was performed on the data.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "insert"<br>
   * Example: "edit"<br>
   * Example: "delete"
   */
  public static final String FAAS_DOCUMENT_OPERATION = "faas.document.operation";

  // Path: model/attributes/faas/faas__document__time.json
  /**
   * A string containing the time when the data was accessed in the ISO 8601 format expressed in UTC.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "2020-01-23T13:47:06Z"
   */
  public static final String FAAS_DOCUMENT_TIME = "faas.document.time";

  // Path: model/attributes/faas/faas__duration_in_ms.json
  /**
   * The duration a function took to run, in milliseconds.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 120
   */
  public static final String FAAS_DURATION_IN_MS = "faas.duration_in_ms";

  // Path: model/attributes/faas/faas__entry_point.json
  /**
   * The code that's run when the cloud provider invokes your function.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "my_main_function"
   */
  public static final String FAAS_ENTRY_POINT = "faas.entry_point";

  // Path: model/attributes/faas/faas__execution.json
  /**
   * The execution ID of the current function execution.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: faas.invocation_id, aws.lambda.aws_request_id<br>
   * Example: "af9d5aa4-a685-4c5f-a22b-444f80b3cc28"
   *
   * @deprecated Use {@link #FAAS_INVOCATION_ID} (faas.invocation_id) instead - This attribute is being deprecated in favor of faas.invocation_id, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String FAAS_EXECUTION = "faas.execution";

  // Path: model/attributes/faas/faas__id.json
  /**
   * The unique ID of the single function that this runtime instance executes.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: cloud.resource_id<br>
   * Example: "arn:aws:lambda:REGION:ACCOUNT_ID:function:my-function"
   *
   * @deprecated Use {@link #CLOUD_RESOURCE_ID} (cloud.resource_id) instead - This attribute is being deprecated in favor of cloud.resource_id, which is the OTel-aligned replacement (renamed in OTel semantic conventions v1.19.0).
   */
  @Deprecated
  public static final String FAAS_ID = "faas.id";

  // Path: model/attributes/faas/faas__identity.json
  /**
   * The Service Account (GCP), IAM Execution Role (AWS), or Managed Identity (Azure) used by the serverless function when interacting with other cloud services
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "name@project.iam.gserviceaccount.com (GCP), arn:aws:iam::123456789012:role/role-name (AWS), 00000000-0000-0000-0000-000000000000 (Azure)"
   */
  public static final String FAAS_IDENTITY = "faas.identity";

  // Path: model/attributes/faas/faas__instance.json
  /**
   * The execution environment ID as a string, that will be potentially reused for other invocations to the same function/function version.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "2021/06/28/[$LATEST]2f399eb14537447da05ab2a2e39309de"
   */
  public static final String FAAS_INSTANCE = "faas.instance";

  // Path: model/attributes/faas/faas__invocation_id.json
  /**
   * The invocation ID of the current function invocation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: aws.lambda.aws_request_id, faas.execution<br>
   * Example: "af9d5aa4-a685-4c5f-a22b-444f80b3cc28"
   */
  public static final String FAAS_INVOCATION_ID = "faas.invocation_id";

  // Path: model/attributes/faas/faas__invoked_name.json
  /**
   * The name of the invoked function.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "my-function"
   */
  public static final String FAAS_INVOKED_NAME = "faas.invoked_name";

  // Path: model/attributes/faas/faas__invoked_provider.json
  /**
   * The cloud provider of the invoked function.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "aws"
   */
  public static final String FAAS_INVOKED_PROVIDER = "faas.invoked_provider";

  // Path: model/attributes/faas/faas__invoked_region.json
  /**
   * The cloud region of the invoked function.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "eu-central-1"
   */
  public static final String FAAS_INVOKED_REGION = "faas.invoked_region";

  // Path: model/attributes/faas/faas__max_memory.json
  /**
   * The amount of memory available to the serverless function, in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 134217728<br>
   * Example: 1073741824
   */
  public static final String FAAS_MAX_MEMORY = "faas.max_memory";

  // Path: model/attributes/faas/faas__name.json
  /**
   * The name of the serverless function
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: aws.lambda.function_name<br>
   * Example: "my_function"
   */
  public static final String FAAS_NAME = "faas.name";

  // Path: model/attributes/faas/faas__time.json
  /**
   * A string containing the function invocation time in the ISO 8601 format expressed in UTC.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "2020-01-23T13:47:06Z"
   */
  public static final String FAAS_TIME = "faas.time";

  // Path: model/attributes/faas/faas__trigger.json
  /**
   * Type of the trigger which caused this function invocation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "timer"
   */
  public static final String FAAS_TRIGGER = "faas.trigger";

  // Path: model/attributes/faas/faas__version.json
  /**
   * The version of the function that was invoked
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: aws.lambda.function_version<br>
   * Example: "$LATEST"
   */
  public static final String FAAS_VERSION = "faas.version";

  // Path: model/attributes/fcp.json
  /**
   * The time it takes for the browser to render the first piece of meaningful content on the screen
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.fcp.value<br>
   * Example: 547.6951
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_FCP_VALUE} (browser.web_vital.fcp.value) instead - This attribute is being deprecated in favor of browser.web_vital.fcp.value
   */
  @Deprecated
  public static final String FCP = "fcp";

  // Path: model/attributes/file/file__path.json
  /**
   * Path to the file.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - File paths can contain end-user paths (e.g. from stack traces) that may be sensitive.<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "/home/user/example.txt"
   */
  public static final String FILE_PATH = "file.path";

  // Path: model/attributes/file/file__size.json
  /**
   * File size in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 1024
   */
  public static final String FILE_SIZE = "file.size";

  // Path: model/attributes/flag/flag__evaluation__[key].json
  /**
   * An instance of a feature flag evaluation. The value of this attribute is the boolean representing the evaluation result. The &lt;key&gt; suffix is the name of the feature flag.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "flag.evaluation.is_new_ui=true"
   */
  public static final String FLAG_EVALUATION_KEY = "flag.evaluation.<key>";

  /**
   * Base key for {@link #FLAG_EVALUATION_KEY}. Use with a dynamic suffix, e.g. {@code FLAG_EVALUATION_KEY_BASE + "." + key}.
   */
  public static final String FLAG_EVALUATION_KEY_BASE = "flag.evaluation";

  // Path: model/attributes/fp.json
  /**
   * The time it takes for the browser to render the first pixel on the screen
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.fp.value<br>
   * Example: 477.1926
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_FP_VALUE} (browser.web_vital.fp.value) instead - This attribute is being deprecated in favor of browser.web_vital.fp.value
   */
  @Deprecated
  public static final String FP = "fp";

  // Path: model/attributes/frames/frames__delay.json
  /**
   * The sum of all delayed frame durations in seconds during the lifetime of the span. For more information see [frames delay](https://develop.sentry.dev/sdk/performance/frames-delay/).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.frames.delay.value<br>
   * Example: 5
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_DELAY_VALUE} (app.vitals.frames.delay.value) instead - Replaced by app.vitals.frames.delay.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_DELAY = "frames.delay";

  // Path: model/attributes/frames/frames__frozen.json
  /**
   * The number of frozen frames rendered during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.frames.frozen.count, sentry.frames.frozen<br>
   * Example: 3
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_FROZEN_COUNT} (app.vitals.frames.frozen.count) instead - Replaced by app.vitals.frames.frozen.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_FROZEN = "frames.frozen";

  // Path: model/attributes/frames/frames__slow.json
  /**
   * The number of slow frames rendered during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.frames.slow.count, sentry.frames.slow<br>
   * Example: 1
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_SLOW_COUNT} (app.vitals.frames.slow.count) instead - Replaced by app.vitals.frames.slow.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_SLOW = "frames.slow";

  // Path: model/attributes/frames/frames__total.json
  /**
   * The number of total frames rendered during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.frames.total.count, sentry.frames.total<br>
   * Example: 60
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_TOTAL_COUNT} (app.vitals.frames.total.count) instead - Replaced by app.vitals.frames.total.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_TOTAL = "frames.total";

  // Path: model/attributes/frames_frozen_rate.json
  /**
   * The rate of frozen frames, or `app.vitals.frames.frozen.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.frames.frozen.rate
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_FROZEN_RATE} (app.vitals.frames.frozen.rate) instead - Replaced by app.vitals.frames.frozen.rate to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_FROZEN_RATE = "frames_frozen_rate";

  // Path: model/attributes/frames_slow_rate.json
  /**
   * The rate of slow frames, or `app.vitals.frames.slow.count` divided by `app.vitals.frames.total.count`. This is computed by Relay.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.frames.slow.rate
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_SLOW_RATE} (app.vitals.frames.slow.rate) instead - Replaced by app.vitals.frames.slow.rate to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String FRAMES_SLOW_RATE = "frames_slow_rate";

  // Path: model/attributes/fs_error.json
  /**
   * The error message of a file system error.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "ENOENT: no such file or directory"
   *
   * @deprecated Use {@link #ERROR_TYPE} (error.type) instead - This attribute is not part of the OpenTelemetry specification and error.type fits much better. The value changes from the full error message to the syscall error code, so the old value cannot be copied over.
   */
  @Deprecated
  public static final String FS_ERROR = "fs_error";

  // Path: model/attributes/gcp/gcp__function__context__event_id.json
  /**
   * The event ID from the legacy GCP Cloud Function context (1st gen)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "1234567890"
   */
  public static final String GCP_FUNCTION_CONTEXT_EVENT_ID = "gcp.function.context.event_id";

  // Path: model/attributes/gcp/gcp__function__context__event_type.json
  /**
   * The type of the GCP Cloud Function event
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "google.pubsub.topic.publish"
   */
  public static final String GCP_FUNCTION_CONTEXT_EVENT_TYPE = "gcp.function.context.event_type";

  // Path: model/attributes/gcp/gcp__function__context__id.json
  /**
   * The unique event ID from the GCP CloudEvents context (2nd gen Cloud Functions)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "1234567890"
   */
  public static final String GCP_FUNCTION_CONTEXT_ID = "gcp.function.context.id";

  // Path: model/attributes/gcp/gcp__function__context__resource.json
  /**
   * The resource that triggered the GCP Cloud Function event
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "projects/my-project/topics/my-topic"
   */
  public static final String GCP_FUNCTION_CONTEXT_RESOURCE = "gcp.function.context.resource";

  // Path: model/attributes/gcp/gcp__function__context__source.json
  /**
   * The source of the GCP Cloud Function event
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "//pubsub.googleapis.com/projects/my-project/topics/my-topic"
   */
  public static final String GCP_FUNCTION_CONTEXT_SOURCE = "gcp.function.context.source";

  // Path: model/attributes/gcp/gcp__function__context__specversion.json
  /**
   * The CloudEvents specification version of the GCP Cloud Function event
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "1.0"
   */
  public static final String GCP_FUNCTION_CONTEXT_SPECVERSION = "gcp.function.context.specversion";

  // Path: model/attributes/gcp/gcp__function__context__time.json
  /**
   * The timestamp of the GCP Cloud Function event
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "2024-01-01T00:00:00.000Z"
   */
  public static final String GCP_FUNCTION_CONTEXT_TIME = "gcp.function.context.time";

  // Path: model/attributes/gcp/gcp__function__context__timestamp.json
  /**
   * The legacy timestamp of the GCP Cloud Function event
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "2024-01-01T00:00:00.000Z"
   */
  public static final String GCP_FUNCTION_CONTEXT_TIMESTAMP = "gcp.function.context.timestamp";

  // Path: model/attributes/gcp/gcp__function__context__type.json
  /**
   * The type of the GCP Cloud Function event context
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "cloud_functions.context"
   */
  public static final String GCP_FUNCTION_CONTEXT_TYPE = "gcp.function.context.type";

  // Path: model/attributes/gcp/gcp__project__id.json
  /**
   * The ID of the project in GCP that this resource is associated with
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "my-project-123"
   */
  public static final String GCP_PROJECT_ID = "gcp.project.id";

  // Path: model/attributes/gcp_region.json
  /**
   * The geographical region the GCP resource is running
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: cloud.region, aws_region<br>
   * Example: "us-east-1"
   *
   * @deprecated Use {@link #CLOUD_REGION} (cloud.region) instead
   */
  @Deprecated
  public static final String GCP_REGION = "gcp_region";

  // Path: model/attributes/gen_ai/gen_ai__agent__name.json
  /**
   * The name of the agent being used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "ResearchAssistant"
   */
  public static final String GEN_AI_AGENT_NAME = "gen_ai.agent.name";

  // Path: model/attributes/gen_ai/gen_ai__context__utilization.json
  /**
   * The fraction of the model context window utilized by this generation.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0.75
   */
  public static final String GEN_AI_CONTEXT_UTILIZATION = "gen_ai.context.utilization";

  // Path: model/attributes/gen_ai/gen_ai__context__window_size.json
  /**
   * The maximum context window size supported by the model for this generation.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 128000
   */
  public static final String GEN_AI_CONTEXT_WINDOW_SIZE = "gen_ai.context.window_size";

  // Path: model/attributes/gen_ai/gen_ai__conversation__id.json
  /**
   * The unique identifier for a conversation (session, thread), used to store and correlate messages within this conversation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "conv_5j66UpCpwteGg4YSxUnt7lPY"
   */
  public static final String GEN_AI_CONVERSATION_ID = "gen_ai.conversation.id";

  // Path: model/attributes/gen_ai/gen_ai__cost__cache_creation__input_tokens.json
  /**
   * The cost of input tokens written to cache in USD.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 12.34
   */
  public static final String GEN_AI_COST_CACHE_CREATION_INPUT_TOKENS = "gen_ai.cost.cache_creation.input_tokens";

  // Path: model/attributes/gen_ai/gen_ai__cost__cache_read__input_tokens.json
  /**
   * The cost of cached input tokens in USD.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 12.34
   */
  public static final String GEN_AI_COST_CACHE_READ_INPUT_TOKENS = "gen_ai.cost.cache_read.input_tokens";

  // Path: model/attributes/gen_ai/gen_ai__cost__input_tokens.json
  /**
   * The total cost of all input tokens in USD (includes cached and cache creation tokens).
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 123.45
   */
  public static final String GEN_AI_COST_INPUT_TOKENS = "gen_ai.cost.input_tokens";

  // Path: model/attributes/gen_ai/gen_ai__cost__output_tokens.json
  /**
   * The total cost of all output tokens in USD (includes reasoning tokens).
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 123.45
   */
  public static final String GEN_AI_COST_OUTPUT_TOKENS = "gen_ai.cost.output_tokens";

  // Path: model/attributes/gen_ai/gen_ai__cost__reasoning__output_tokens.json
  /**
   * The cost of reasoning output tokens in USD.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 12.34
   */
  public static final String GEN_AI_COST_REASONING_OUTPUT_TOKENS = "gen_ai.cost.reasoning.output_tokens";

  // Path: model/attributes/gen_ai/gen_ai__cost__total_tokens.json
  /**
   * The total cost for the tokens used.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: ai.total_cost<br>
   * Example: 12.34
   */
  public static final String GEN_AI_COST_TOTAL_TOKENS = "gen_ai.cost.total_tokens";

  // Path: model/attributes/gen_ai/gen_ai__embeddings__input.json
  /**
   * The input to the embeddings model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "What's the weather in Paris?"
   */
  public static final String GEN_AI_EMBEDDINGS_INPUT = "gen_ai.embeddings.input";

  // Path: model/attributes/gen_ai/gen_ai__function_id.json
  /**
   * Framework-specific tracing label for the execution of a function or other unit of execution in a generative AI system.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "my-awesome-function"
   */
  public static final String GEN_AI_FUNCTION_ID = "gen_ai.function_id";

  // Path: model/attributes/gen_ai/gen_ai__input__messages.json
  /**
   * The messages passed to the model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.texts, ai.prompt.messages, gen_ai.prompt, ai.prompt<br>
   * Example: "[{\"role\": \"user\", \"parts\": [{\"type\": \"text\", \"content\": \"Weather in Paris?\"}]}, {\"role\": \"assistant\", \"parts\": [{\"type\": \"tool_call\", \"id\": \"call_VSPygqKTWdrhaFErNvMV18Yl\", \"name\": \"get_weather\", \"arguments\": {\"location\": \"Paris\"}}]}, {\"role\": \"tool\", \"parts\": [{\"type\": \"tool_call_response\", \"id\": \"call_VSPygqKTWdrhaFErNvMV18Yl\", \"response\": \"rainy, 57°F\"}]}]"<br>
   * Example: "[{\"state\": \"I cannot log in, and I also want a refund for last month.\", \"questions\": {\"authIssue\": {\"type\": \"noul\", \"instructions\": \"Is there a login problem?\"}, \"department\": {\"type\": \"choice\", \"instructions\": \"Which team should handle this?\", \"criteria\": {\"billing\": \"Charges and refunds\", \"technical\": \"Bugs and outages\"}}}}]"<br>
   * Example: "[{\"state\": \"Invoice INV-2291 from Northwind Supply, issued 2026-09-02, net 30. 4 pallets at $250.00 each, shipping $80.00. Contact: Dana Ruiz, Priya Shah.\", \"fields\": {\"invoice_number\": {\"type\": \"text\"}, \"due_date\": {\"type\": \"date\", \"instructions\": \"Issue date plus the net payment days\"}, \"total\": {\"type\": \"number\", \"decimals\": 2, \"unit\": \"USD\", \"instructions\": \"Amount due including shipping\"}, \"contacts\": {\"type\": \"list\", \"items\": \"text\"}, \"po_number\": {\"type\": \"text\", \"instructions\": \"Purchase order number\"}, \"days_to_pay\": {\"type\": \"estimate\", \"min\": 0, \"max\": 120, \"step\": 1, \"instructions\": \"Days after issue until this invoice is paid\"}}}]"
   */
  public static final String GEN_AI_INPUT_MESSAGES = "gen_ai.input.messages";

  // Path: model/attributes/gen_ai/gen_ai__memory__query__text.json
  /**
   * The search query used to retrieve memories. Only applicable to 'search_memory'. Opt-in: instrumentations SHOULD NOT capture this by default and SHOULD gate it behind explicit user opt-in, as it may contain sensitive information.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "user dietary preferences"<br>
   * Example: "past flight bookings"
   */
  public static final String GEN_AI_MEMORY_QUERY_TEXT = "gen_ai.memory.query.text";

  // Path: model/attributes/gen_ai/gen_ai__memory__record__count.json
  /**
   * The number of memory records relevant to the operation. For 'search_memory' this is the number returned; for 'create_memory', 'update_memory', 'upsert_memory' and 'delete_memory' it is the number the operation attempted to create, modify, create-or-update, or delete respectively.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 3
   */
  public static final String GEN_AI_MEMORY_RECORD_COUNT = "gen_ai.memory.record.count";

  // Path: model/attributes/gen_ai/gen_ai__memory__record__id.json
  /**
   * The unique identifier of the memory record. Set when the operation applies to a specific memory record. For 'delete_memory', its absence may indicate the operation intends to delete all memory records in the store.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "mem_5j66UpCpwteGg4YSxUnt7lPY"
   */
  public static final String GEN_AI_MEMORY_RECORD_ID = "gen_ai.memory.record.id";

  // Path: model/attributes/gen_ai/gen_ai__memory__records.json
  /**
   * The memory records stored or retrieved in a memory operation. Stringified JSON array; each element follows the OTel MemoryRecord schema: {content (required), id, metadata, score}. Opt-in: instrumentations SHOULD NOT capture this by default and SHOULD gate it behind explicit user opt-in, as it may contain sensitive information including user/PII data.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "[{\"content\": \"User prefers dark mode\", \"id\": \"mem_123\", \"score\": 0.95}, {\"content\": {\"preference\": \"vegetarian meals\", \"confidence\": 0.9}, \"metadata\": {\"source\": \"profile\"}}]"
   */
  public static final String GEN_AI_MEMORY_RECORDS = "gen_ai.memory.records";

  // Path: model/attributes/gen_ai/gen_ai__memory__store__id.json
  /**
   * The unique identifier of the memory store the operation targets. What this maps to is implementation-specific (e.g. a collection, namespace, or vector index) and SHOULD be documented per integration.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "ms_abc123"<br>
   * Example: "user-preferences-store"<br>
   * Example: "seer-knowledge"
   */
  public static final String GEN_AI_MEMORY_STORE_ID = "gen_ai.memory.store.id";

  // Path: model/attributes/gen_ai/gen_ai__operation__name.json
  /**
   * The name of the operation being performed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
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
   * - `upsert_memory`<br>
   * Example: "chat"
   */
  public static final String GEN_AI_OPERATION_NAME = "gen_ai.operation.name";

  // Path: model/attributes/gen_ai/gen_ai__operation__type.json
  /**
   * The type of AI operation. Added during ingestion based on span.op and gen_ai.operation.type. Used to filter and aggregate data in the UI
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `agent` - invoke_agent and create_agent spans<br>
   * - `ai_client` - any LLM call<br>
   * - `tool` - execute_tool spans<br>
   * - `handoff` - handoff spans<br>
   * - `memory` - gen_ai.memory.client spans<br>
   * - `other` - input and output processors, skill loading, guardrails etc.<br>
   * Example: "tool"
   */
  public static final String GEN_AI_OPERATION_TYPE = "gen_ai.operation.type";

  // Path: model/attributes/gen_ai/gen_ai__output__messages.json
  /**
   * Messages returned by the model where each message represents a specific model response (choice, candidate).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.response.toolCalls, ai.response.text<br>
   * Example: "[{\"role\": \"assistant\", \"parts\": [{\"type\": \"text\", \"content\": \"The weather in Paris is currently rainy with a temperature of 57°F.\"}]}]"<br>
   * Example: "[{\"answers\": {\"authIssue\": {\"type\": \"noul\", \"noul\": 0.98}, \"department\": {\"type\": \"choice\", \"choice\": \"billing\", \"confidence\": 0.28, \"probabilities\": {\"billing\": 0.64, \"technical\": 0.36}}}}]"<br>
   * Example: "[{\"answers\": {\"invoice_number\": {\"type\": \"text\", \"p_null\": 3.8e-10, \"span\": [8, 16], \"guess\": \"INV-2291\", \"confidence\": 1, \"value\": \"INV-2291\"}, \"due_date\": {\"type\": \"date\", \"p_null\": 1.9e-08, \"guess\": \"2026-10-02\", \"confidence\": 0.9999, \"value\": \"2026-10-02\"}, \"total\": {\"type\": \"number\", \"p_null\": 2.3e-08, \"guess\": 1080, \"confidence\": 0.9999, \"value\": 1080}, \"contacts\": {\"type\": \"list\", \"value\": [\"Dana Ruiz\", \"Priya Shah\"], \"spans\": [[120, 129], [131, 141]], \"confidence\": 0.9999}, \"po_number\": {\"type\": \"text\", \"p_null\": 1, \"span\": [8, 16], \"guess\": \"INV-2291\", \"confidence\": 0.9995, \"value\": null}, \"days_to_pay\": {\"type\": \"estimate\", \"value\": 30, \"mean\": 29.535, \"median\": 30, \"p10\": 21, \"p90\": 38, \"p_below\": 5.9e-06, \"p_above\": 1.2e-05}}, \"truncated\": false}]"
   */
  public static final String GEN_AI_OUTPUT_MESSAGES = "gen_ai.output.messages";

  // Path: model/attributes/gen_ai/gen_ai__pipeline__name.json
  /**
   * Name of the AI pipeline or chain being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: ai.pipeline.name, langchain.chain.name<br>
   * Example: "Autofix Pipeline"
   */
  public static final String GEN_AI_PIPELINE_NAME = "gen_ai.pipeline.name";

  // Path: model/attributes/gen_ai/gen_ai__prompt.json
  /**
   * The input messages sent to the model
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: gen_ai.input.messages, ai.texts, ai.prompt.messages, ai.prompt<br>
   * Example: "[{\"role\": \"user\", \"message\": \"hello\"}]"
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead - Deprecated from OTEL, use gen_ai.input.messages with the new format instead.
   */
  @Deprecated
  public static final String GEN_AI_PROMPT = "gen_ai.prompt";

  // Path: model/attributes/gen_ai/gen_ai__prompt__name.json
  /**
   * The name of the prompt that uniquely identifies it.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Prompt names may reveal user behavior patterns or sensitive operations<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: mcp.prompt.name<br>
   * Example: "summarize_text"
   */
  public static final String GEN_AI_PROMPT_NAME = "gen_ai.prompt.name";

  // Path: model/attributes/gen_ai/gen_ai__prompt__variable__[key].json
  /**
   * Variables supplied to the prompt template. The &lt;key&gt; is the variable name, and the value is the variable value serialized as a string.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Prompt variables contain user input and may include sensitive information<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "gen_ai.prompt.variable.language='French'"<br>
   * Example: "gen_ai.prompt.variable.topic='weather'"
   */
  public static final String GEN_AI_PROMPT_VARIABLE_KEY = "gen_ai.prompt.variable.<key>";

  /**
   * Base key for {@link #GEN_AI_PROMPT_VARIABLE_KEY}. Use with a dynamic suffix, e.g. {@code GEN_AI_PROMPT_VARIABLE_KEY_BASE + "." + key}.
   */
  public static final String GEN_AI_PROMPT_VARIABLE_KEY_BASE = "gen_ai.prompt.variable";

  // Path: model/attributes/gen_ai/gen_ai__provider__name.json
  /**
   * The Generative AI provider as identified by the client or server instrumentation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.model.provider, gen_ai.system<br>
   * Example: "openai"
   */
  public static final String GEN_AI_PROVIDER_NAME = "gen_ai.provider.name";

  // Path: model/attributes/gen_ai/gen_ai__request__available_tools.json
  /**
   * The available tools for the model. It has to be a stringified version of an array of objects.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.definitions<br>
   * Example: "[{\"name\": \"get_weather\", \"description\": \"Get the weather for a given location\"}, {\"name\": \"get_news\", \"description\": \"Get the news for a given topic\"}]"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_DEFINITIONS} (gen_ai.tool.definitions) instead
   */
  @Deprecated
  public static final String GEN_AI_REQUEST_AVAILABLE_TOOLS = "gen_ai.request.available_tools";

  // Path: model/attributes/gen_ai/gen_ai__request__frequency_penalty.json
  /**
   * Used to reduce repetitiveness of generated tokens. The higher the value, the stronger a penalty is applied to previously present tokens, proportional to how many times they have already appeared in the prompt or prior generation.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.frequency_penalty<br>
   * Example: 0.5
   */
  public static final String GEN_AI_REQUEST_FREQUENCY_PENALTY = "gen_ai.request.frequency_penalty";

  // Path: model/attributes/gen_ai/gen_ai__request__max_tokens.json
  /**
   * The maximum number of tokens to generate in the response.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 2048
   */
  public static final String GEN_AI_REQUEST_MAX_TOKENS = "gen_ai.request.max_tokens";

  // Path: model/attributes/gen_ai/gen_ai__request__messages.json
  /**
   * The messages passed to the model. It has to be a stringified version of an array of objects. The `role` attribute of each object must be `"user"`, `"assistant"`, `"tool"`, or `"system"`. For messages of the role `"tool"`, the `content` can be a string or an arbitrary object with information about the tool call. For other messages the `content` can be either a string or a list of objects in the format `{type: "text", text:"..."}`.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: ai.input_messages<br>
   * Example: "[{\"role\": \"system\", \"content\": \"Generate a random number.\"}, {\"role\": \"user\", \"content\": [{\"text\": \"Generate a random number between 0 and 10.\", \"type\": \"text\"}]}, {\"role\": \"tool\", \"content\": {\"toolCallId\": \"1\", \"toolName\": \"Weather\", \"output\": \"rainy\"}}]"
   *
   * @deprecated Use {@link #GEN_AI_INPUT_MESSAGES} (gen_ai.input.messages) instead
   */
  @Deprecated
  public static final String GEN_AI_REQUEST_MESSAGES = "gen_ai.request.messages";

  // Path: model/attributes/gen_ai/gen_ai__request__model.json
  /**
   * The model identifier being used for the request.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.model_id, ai.model.id<br>
   * Example: "gpt-4-turbo-preview"
   */
  public static final String GEN_AI_REQUEST_MODEL = "gen_ai.request.model";

  // Path: model/attributes/gen_ai/gen_ai__request__presence_penalty.json
  /**
   * Used to reduce repetitiveness of generated tokens. Similar to frequency_penalty, except that this penalty is applied equally to all tokens that have already appeared, regardless of their exact frequencies.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.presence_penalty<br>
   * Example: 0.5
   */
  public static final String GEN_AI_REQUEST_PRESENCE_PENALTY = "gen_ai.request.presence_penalty";

  // Path: model/attributes/gen_ai/gen_ai__request__reasoning__level.json
  /**
   * The reasoning or thinking effort level requested for a GenAI model. Supported values vary by provider.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "high"
   */
  public static final String GEN_AI_REQUEST_REASONING_LEVEL = "gen_ai.request.reasoning.level";

  // Path: model/attributes/gen_ai/gen_ai__request__schema.json
  /**
   * The stringified JSON schema the model output must conform to.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "{\"type\":\"object\",\"properties\":{\"city\":{\"type\":\"string\"}}}"
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The Sentry conventions have no replacement for the requested output schema.
   */
  @Deprecated
  public static final String GEN_AI_REQUEST_SCHEMA = "gen_ai.request.schema";

  // Path: model/attributes/gen_ai/gen_ai__request__seed.json
  /**
   * The seed, ideally models given the same seed and same other parameters will produce the exact same output.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.seed<br>
   * Example: "1234567890"
   */
  public static final String GEN_AI_REQUEST_SEED = "gen_ai.request.seed";

  // Path: model/attributes/gen_ai/gen_ai__request__stop_sequences.json
  /**
   * List of sequences that the model will use to stop generating further tokens.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["forest","lived"]
   */
  public static final String GEN_AI_REQUEST_STOP_SEQUENCES = "gen_ai.request.stop_sequences";

  // Path: model/attributes/gen_ai/gen_ai__request__temperature.json
  /**
   * For an AI model call, the temperature parameter. Temperature essentially means how random the output will be.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.temperature<br>
   * Example: 0.1
   */
  public static final String GEN_AI_REQUEST_TEMPERATURE = "gen_ai.request.temperature";

  // Path: model/attributes/gen_ai/gen_ai__request__top_k.json
  /**
   * Limits the model to only consider the K most likely next tokens, where K is an integer (e.g., top_k=20 means only the 20 highest probability tokens are considered).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.top_k<br>
   * Example: 35
   */
  public static final String GEN_AI_REQUEST_TOP_K = "gen_ai.request.top_k";

  // Path: model/attributes/gen_ai/gen_ai__request__top_p.json
  /**
   * Limits the model to only consider tokens whose cumulative probability mass adds up to p, where p is a float between 0 and 1 (e.g., top_p=0.7 means only tokens that sum up to 70% of the probability mass are considered).
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.top_p<br>
   * Example: 0.7
   */
  public static final String GEN_AI_REQUEST_TOP_P = "gen_ai.request.top_p";

  // Path: model/attributes/gen_ai/gen_ai__response__finish_reason.json
  /**
   * The reason why the model stopped generating (singular form).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.response.finish_reasons<br>
   * Example: "COMPLETE"
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_FINISH_REASONS} (gen_ai.response.finish_reasons) instead
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_FINISH_REASON = "gen_ai.response.finish_reason";

  // Path: model/attributes/gen_ai/gen_ai__response__finish_reasons.json
  /**
   * The reason why the model stopped generating.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.finish_reason, gen_ai.response.finish_reason<br>
   * Example: "COMPLETE"
   */
  public static final String GEN_AI_RESPONSE_FINISH_REASONS = "gen_ai.response.finish_reasons";

  // Path: model/attributes/gen_ai/gen_ai__response__id.json
  /**
   * Unique identifier for the completion.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.generation_id, ai.response.id<br>
   * Example: "gen_123abc"
   */
  public static final String GEN_AI_RESPONSE_ID = "gen_ai.response.id";

  // Path: model/attributes/gen_ai/gen_ai__response__model.json
  /**
   * The vendor-specific ID of the model used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.response.model<br>
   * Example: "gpt-4"
   */
  public static final String GEN_AI_RESPONSE_MODEL = "gen_ai.response.model";

  // Path: model/attributes/gen_ai/gen_ai__response__object.json
  /**
   * The type of the object returned by the model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "chat.completion"
   *
   * @deprecated No replacement at this time - This attribute is deprecated. The Sentry conventions have no replacement for the raw response object type.
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_OBJECT = "gen_ai.response.object";

  // Path: model/attributes/gen_ai/gen_ai__response__streaming.json
  /**
   * Whether or not the AI model call's response was streamed back asynchronously
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: ai.streaming<br>
   * Example: true
   */
  public static final String GEN_AI_RESPONSE_STREAMING = "gen_ai.response.streaming";

  // Path: model/attributes/gen_ai/gen_ai__response__text.json
  /**
   * The model's response text messages. It has to be a stringified version of an array of response text messages.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "[\"The weather in Paris is rainy and overcast, with temperatures around 57°F\", \"The weather in London is sunny and warm, with temperatures around 65°F\"]"
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_TEXT = "gen_ai.response.text";

  // Path: model/attributes/gen_ai/gen_ai__response__time_to_first_chunk.json
  /**
   * Time from the start of a logical inference operation to the first chunk in its streaming response, in seconds.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: gen_ai.response.time_to_first_token<br>
   * Example: 0.6853435
   */
  public static final String GEN_AI_RESPONSE_TIME_TO_FIRST_CHUNK = "gen_ai.response.time_to_first_chunk";

  // Path: model/attributes/gen_ai/gen_ai__response__time_to_first_token.json
  /**
   * Time from the start of a logical inference operation to the first chunk in its streaming response, in seconds.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.response.time_to_first_chunk<br>
   * Example: 0.6853435
   *
   * @deprecated Use {@link #GEN_AI_RESPONSE_TIME_TO_FIRST_CHUNK} (gen_ai.response.time_to_first_chunk) instead
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_TIME_TO_FIRST_TOKEN = "gen_ai.response.time_to_first_token";

  // Path: model/attributes/gen_ai/gen_ai__response__tokens_per_second.json
  /**
   * The total output tokens per seconds throughput
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 12345.67
   */
  public static final String GEN_AI_RESPONSE_TOKENS_PER_SECOND = "gen_ai.response.tokens_per_second";

  // Path: model/attributes/gen_ai/gen_ai__response__tool_calls.json
  /**
   * The tool calls in the model's response. It has to be a stringified version of an array of objects.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "[{\"name\": \"get_weather\", \"arguments\": {\"location\": \"Paris\"}}]"
   *
   * @deprecated Use {@link #GEN_AI_OUTPUT_MESSAGES} (gen_ai.output.messages) instead
   */
  @Deprecated
  public static final String GEN_AI_RESPONSE_TOOL_CALLS = "gen_ai.response.tool_calls";

  // Path: model/attributes/gen_ai/gen_ai__system.json
  /**
   * The provider of the model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.model.provider, gen_ai.provider.name<br>
   * Example: "openai"
   *
   * @deprecated Use {@link #GEN_AI_PROVIDER_NAME} (gen_ai.provider.name) instead
   */
  @Deprecated
  public static final String GEN_AI_SYSTEM = "gen_ai.system";

  // Path: model/attributes/gen_ai/gen_ai__system__message.json
  /**
   * The system instructions passed to the model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "You are a helpful assistant"
   *
   * @deprecated Use {@link #GEN_AI_SYSTEM_INSTRUCTIONS} (gen_ai.system_instructions) instead
   */
  @Deprecated
  public static final String GEN_AI_SYSTEM_MESSAGE = "gen_ai.system.message";

  // Path: model/attributes/gen_ai/gen_ai__system_instructions.json
  /**
   * The system message or instructions provided to the GenAI model separately from the chat history.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.preamble<br>
   * Example: "[{\"type\": \"text\", \"content\": \"You are a helpful assistant.\"}, {\"type\": \"text\", \"content\": \"Be concise and clear.\"}]"
   */
  public static final String GEN_AI_SYSTEM_INSTRUCTIONS = "gen_ai.system_instructions";

  // Path: model/attributes/gen_ai/gen_ai__tool__call__arguments.json
  /**
   * The arguments of the tool call.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.input, ai.toolCall.args<br>
   * Example: "{\"location\": \"Paris\"}"
   */
  public static final String GEN_AI_TOOL_CALL_ARGUMENTS = "gen_ai.tool.call.arguments";

  // Path: model/attributes/gen_ai/gen_ai__tool__call__result.json
  /**
   * The result of the tool call.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.output, gen_ai.tool.message, mcp.tool.result.content, ai.toolCall.result, anthropic.tool_result.content<br>
   * Example: "rainy, 57°F"
   */
  public static final String GEN_AI_TOOL_CALL_RESULT = "gen_ai.tool.call.result";

  // Path: model/attributes/gen_ai/gen_ai__tool__call__result__size.json
  /**
   * The UTF-8 byte length of the serialized tool call result, measured before truncation.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0<br>
   * Example: 1024
   */
  public static final String GEN_AI_TOOL_CALL_RESULT_SIZE = "gen_ai.tool.call.result.size";

  // Path: model/attributes/gen_ai/gen_ai__tool__definitions.json
  /**
   * The list of source system tool definitions available to the GenAI agent or model. It has to be a stringified version of an array of objects.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: gen_ai.request.available_tools<br>
   * Example: "[{\"type\": \"function\", \"name\": \"get_current_weather\", \"description\": \"Get the current weather in a given location\", \"parameters\": {\"type\": \"object\", \"properties\": {\"location\": {\"type\": \"string\", \"description\": \"The city and state, e.g. San Francisco, CA\"}, \"unit\": {\"type\": \"string\", \"enum\": [\"celsius\", \"fahrenheit\"]}}, \"required\": [\"location\", \"unit\"]}}]"
   */
  public static final String GEN_AI_TOOL_DEFINITIONS = "gen_ai.tool.definitions";

  // Path: model/attributes/gen_ai/gen_ai__tool__description.json
  /**
   * The description of the tool being used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "Searches the web for current information about a topic"
   */
  public static final String GEN_AI_TOOL_DESCRIPTION = "gen_ai.tool.description";

  // Path: model/attributes/gen_ai/gen_ai__tool__input.json
  /**
   * The input of the tool being used. It has to be a stringified version of the input to the tool.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.call.arguments, ai.toolCall.args<br>
   * Example: "{\"location\": \"Paris\"}"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_ARGUMENTS} (gen_ai.tool.call.arguments) instead
   */
  @Deprecated
  public static final String GEN_AI_TOOL_INPUT = "gen_ai.tool.input";

  // Path: model/attributes/gen_ai/gen_ai__tool__message.json
  /**
   * The response from a tool or function call passed to the model.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.call.result, gen_ai.tool.output, mcp.tool.result.content, ai.toolCall.result, anthropic.tool_result.content<br>
   * Example: "rainy, 57°F"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead
   */
  @Deprecated
  public static final String GEN_AI_TOOL_MESSAGE = "gen_ai.tool.message";

  // Path: model/attributes/gen_ai/gen_ai__tool__name.json
  /**
   * Name of the tool utilized by the agent.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.function_call, mcp.tool.name<br>
   * Example: "Flights"
   */
  public static final String GEN_AI_TOOL_NAME = "gen_ai.tool.name";

  // Path: model/attributes/gen_ai/gen_ai__tool__output.json
  /**
   * The output of the tool being used. It has to be a stringified version of the output of the tool.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.call.result, gen_ai.tool.message, mcp.tool.result.content, ai.toolCall.result, anthropic.tool_result.content<br>
   * Example: "rainy, 57°F"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead
   */
  @Deprecated
  public static final String GEN_AI_TOOL_OUTPUT = "gen_ai.tool.output";

  // Path: model/attributes/gen_ai/gen_ai__tool__type.json
  /**
   * The type of tool being used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "function"
   *
   * @deprecated No replacement at this time - The gen_ai.tool.type attribute is deprecated and should no longer be set.
   */
  @Deprecated
  public static final String GEN_AI_TOOL_TYPE = "gen_ai.tool.type";

  // Path: model/attributes/gen_ai/gen_ai__usage__cache_creation__input_tokens.json
  /**
   * The number of tokens written to the cache when processing the AI input (prompt).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.input_tokens.cache_write, gen_ai.usage.cache_creation_input_tokens<br>
   * Example: 20
   */
  public static final String GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS = "gen_ai.usage.cache_creation.input_tokens";

  // Path: model/attributes/gen_ai/gen_ai__usage__cache_creation_input_tokens.json
  /**
   * The number of tokens written to the cache when processing the AI input (prompt).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.cache_creation.input_tokens, gen_ai.usage.input_tokens.cache_write<br>
   * Example: 100
   *
   * @deprecated Use {@link #GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS} (gen_ai.usage.cache_creation.input_tokens) instead - This attribute is being deprecated in favor of gen_ai.usage.cache_creation.input_tokens.
   */
  @Deprecated
  public static final String _GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS = "gen_ai.usage.cache_creation_input_tokens";

  // Path: model/attributes/gen_ai/gen_ai__usage__cache_read__input_tokens.json
  /**
   * The number of cached tokens used to process the AI input (prompt).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.input_tokens.cached, gen_ai.usage.cache_read_input_tokens<br>
   * Example: 50
   */
  public static final String GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS = "gen_ai.usage.cache_read.input_tokens";

  // Path: model/attributes/gen_ai/gen_ai__usage__cache_read_input_tokens.json
  /**
   * The number of cached tokens used to process the AI input (prompt).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.cache_read.input_tokens, gen_ai.usage.input_tokens.cached<br>
   * Example: 50
   *
   * @deprecated Use {@link #GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS} (gen_ai.usage.cache_read.input_tokens) instead - This attribute is being deprecated in favor of gen_ai.usage.cache_read.input_tokens.
   */
  @Deprecated
  public static final String _GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS = "gen_ai.usage.cache_read_input_tokens";

  // Path: model/attributes/gen_ai/gen_ai__usage__completion_tokens.json
  /**
   * The number of tokens used in the GenAI response (completion).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.completion_tokens.used, gen_ai.usage.output_tokens<br>
   * Example: 10
   *
   * @deprecated Use {@link #GEN_AI_USAGE_OUTPUT_TOKENS} (gen_ai.usage.output_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_COMPLETION_TOKENS = "gen_ai.usage.completion_tokens";

  // Path: model/attributes/gen_ai/gen_ai__usage__input_tokens.json
  /**
   * The number of tokens used to process the AI input (prompt) including cached input tokens.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.prompt_tokens.used, gen_ai.usage.prompt_tokens<br>
   * Example: 100
   */
  public static final String GEN_AI_USAGE_INPUT_TOKENS = "gen_ai.usage.input_tokens";

  // Path: model/attributes/gen_ai/gen_ai__usage__input_tokens__cache_write.json
  /**
   * The number of tokens written to the cache when processing the AI input (prompt).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.cache_creation.input_tokens, gen_ai.usage.cache_creation_input_tokens<br>
   * Example: 100
   *
   * @deprecated Use {@link #GEN_AI_USAGE_CACHE_CREATION_INPUT_TOKENS} (gen_ai.usage.cache_creation.input_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_INPUT_TOKENS_CACHE_WRITE = "gen_ai.usage.input_tokens.cache_write";

  // Path: model/attributes/gen_ai/gen_ai__usage__input_tokens__cached.json
  /**
   * The number of cached tokens used to process the AI input (prompt).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.cache_read.input_tokens, gen_ai.usage.cache_read_input_tokens<br>
   * Example: 50
   *
   * @deprecated Use {@link #GEN_AI_USAGE_CACHE_READ_INPUT_TOKENS} (gen_ai.usage.cache_read.input_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_INPUT_TOKENS_CACHED = "gen_ai.usage.input_tokens.cached";

  // Path: model/attributes/gen_ai/gen_ai__usage__output_tokens.json
  /**
   * The number of tokens used for creating the AI output (including reasoning tokens).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.completion_tokens.used, gen_ai.usage.completion_tokens<br>
   * Example: 130
   */
  public static final String GEN_AI_USAGE_OUTPUT_TOKENS = "gen_ai.usage.output_tokens";

  // Path: model/attributes/gen_ai/gen_ai__usage__output_tokens__reasoning.json
  /**
   * The number of tokens used for reasoning to create the AI output.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.reasoning.output_tokens<br>
   * Example: 75
   *
   * @deprecated Use {@link #GEN_AI_USAGE_REASONING_OUTPUT_TOKENS} (gen_ai.usage.reasoning.output_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_OUTPUT_TOKENS_REASONING = "gen_ai.usage.output_tokens.reasoning";

  // Path: model/attributes/gen_ai/gen_ai__usage__prompt_tokens.json
  /**
   * The number of tokens used in the GenAI input (prompt).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: ai.prompt_tokens.used, gen_ai.usage.input_tokens<br>
   * Example: 20
   *
   * @deprecated Use {@link #GEN_AI_USAGE_INPUT_TOKENS} (gen_ai.usage.input_tokens) instead
   */
  @Deprecated
  public static final String GEN_AI_USAGE_PROMPT_TOKENS = "gen_ai.usage.prompt_tokens";

  // Path: model/attributes/gen_ai/gen_ai__usage__reasoning__output_tokens.json
  /**
   * The number of tokens used for reasoning to create the AI output.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: gen_ai.usage.output_tokens.reasoning<br>
   * Example: 30
   */
  public static final String GEN_AI_USAGE_REASONING_OUTPUT_TOKENS = "gen_ai.usage.reasoning.output_tokens";

  // Path: model/attributes/gen_ai/gen_ai__usage__total_tokens.json
  /**
   * The total number of tokens used to process the prompt. (input tokens plus output tokens)
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: ai.total_tokens.used, ai.usage.tokens<br>
   * Example: 230
   */
  public static final String GEN_AI_USAGE_TOTAL_TOKENS = "gen_ai.usage.total_tokens";

  // Path: model/attributes/graphql/graphql__document.json
  /**
   * The GraphQL document being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - The document may contain sensitive information in arguments or variables. Instrumentation should redact sensitive information when possible.<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: graphql.source<br>
   * Example: "query findBookById { bookById(id: ?) { name } }"
   */
  public static final String GRAPHQL_DOCUMENT = "graphql.document";

  // Path: model/attributes/graphql/graphql__operation__name.json
  /**
   * The name of the operation being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "findBookById"
   */
  public static final String GRAPHQL_OPERATION_NAME = "graphql.operation.name";

  // Path: model/attributes/graphql/graphql__operation__type.json
  /**
   * The type of the operation being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "query"
   */
  public static final String GRAPHQL_OPERATION_TYPE = "graphql.operation.type";

  // Path: model/attributes/graphql/graphql__processing__type.json
  /**
   * The type of processing represented by this span.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "parse"<br>
   * Example: "validate"<br>
   * Example: "execute"<br>
   * Example: "resolve"
   */
  public static final String GRAPHQL_PROCESSING_TYPE = "graphql.processing.type";

  // Path: model/attributes/graphql/graphql__source.json
  /**
   * The GraphQL document being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: graphql.document<br>
   * Example: "query findBookById { bookById(id: ?) { name } }"
   *
   * @deprecated Use {@link #GRAPHQL_DOCUMENT} (graphql.document) instead - This attribute is being deprecated in favor of graphql.document, which is the OpenTelemetry name for the same value.
   */
  @Deprecated
  public static final String GRAPHQL_SOURCE = "graphql.source";

  // Path: model/attributes/grpc/grpc__error__bad_request__field_violations.json
  /**
   * The individual field violations from a google.rpc.BadRequest error detail. Each entry is a JSON-encoded object with field, description, reason, and (optional) localized_message keys, mirroring google.rpc.BadRequest.FieldViolation.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["{\"field\":\"email\",\"description\":\"must be a valid email address\",\"reason\":\"FIELD_INVALID\",\"localized_message\":{\"locale\":\"en-US\",\"message\":\"Must be a valid email address\"}}"]
   */
  public static final String GRPC_ERROR_BAD_REQUEST_FIELD_VIOLATIONS = "grpc.error.bad_request.field_violations";

  // Path: model/attributes/grpc/grpc__error__debug_info__detail.json
  /**
   * Additional debugging information, such as a server-side stack trace, from a google.rpc.DebugInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "at com.example.Service.method(Service.java:42)"
   */
  public static final String GRPC_ERROR_DEBUG_INFO_DETAIL = "grpc.error.debug_info.detail";

  // Path: model/attributes/grpc/grpc__error__debug_info__stack_entries.json
  /**
   * The server-side stack trace entries from a google.rpc.DebugInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["com.example.Service.method(Service.java:42)","com.example.Server.handle(Server.java:100)"]
   */
  public static final String GRPC_ERROR_DEBUG_INFO_STACK_ENTRIES = "grpc.error.debug_info.stack_entries";

  // Path: model/attributes/grpc/grpc__error__error_info__domain.json
  /**
   * The logical grouping to which the gRPC error reason belongs, from the google.rpc.ErrorInfo error detail.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "example.sentry.io"
   */
  public static final String GRPC_ERROR_ERROR_INFO_DOMAIN = "grpc.error.error_info.domain";

  // Path: model/attributes/grpc/grpc__error__error_info__metadata__[key].json
  /**
   * Additional structured metadata attached to a google.rpc.ErrorInfo error detail, with &lt;key&gt; being the metadata key name. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "grpc.error.error_info.metadata.user_id='123'"
   */
  public static final String GRPC_ERROR_ERROR_INFO_METADATA_KEY = "grpc.error.error_info.metadata.<key>";

  /**
   * Base key for {@link #GRPC_ERROR_ERROR_INFO_METADATA_KEY}. Use with a dynamic suffix, e.g. {@code GRPC_ERROR_ERROR_INFO_METADATA_KEY_BASE + "." + key}.
   */
  public static final String GRPC_ERROR_ERROR_INFO_METADATA_KEY_BASE = "grpc.error.error_info.metadata";

  // Path: model/attributes/grpc/grpc__error__error_info__reason.json
  /**
   * The reason for the gRPC error, as defined by the service that generated it, from the google.rpc.ErrorInfo error detail.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "FIELD_INVALID"
   */
  public static final String GRPC_ERROR_ERROR_INFO_REASON = "grpc.error.error_info.reason";

  // Path: model/attributes/grpc/grpc__error__precondition_failure__violations.json
  /**
   * The individual precondition violations from a google.rpc.PreconditionFailure error detail. Each entry is a JSON-encoded object with type, subject, and description keys. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly, since violation subjects may identify specific resources or users.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["{\"type\":\"TOS\",\"subject\":\"example.com/user/123\",\"description\":\"User must accept the terms of service\"}"]
   */
  public static final String GRPC_ERROR_PRECONDITION_FAILURE_VIOLATIONS = "grpc.error.precondition_failure.violations";

  // Path: model/attributes/grpc/grpc__error__quota_failure__violations.json
  /**
   * The individual quota violations from a google.rpc.QuotaFailure error detail. Each entry is a JSON-encoded object with subject, description, api_service, quota_metric, quota_id, quota_dimensions, quota_value, and (optional) future_quota_value keys, mirroring google.rpc.QuotaFailure.Violation. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly, since violation subjects may identify specific resources or users.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["{\"subject\":\"clientip:127.0.0.1\",\"description\":\"Limit checks failed.\",\"api_service\":\"example.googleapis.com\",\"quota_metric\":\"example.googleapis.com/read_requests\",\"quota_id\":\"ReadRequestsPerMinutePerProject\",\"quota_dimensions\":{\"region\":\"us-central1\"},\"quota_value\":1000}"]
   */
  public static final String GRPC_ERROR_QUOTA_FAILURE_VIOLATIONS = "grpc.error.quota_failure.violations";

  // Path: model/attributes/grpc/grpc__error__resource_info__description.json
  /**
   * A description of the error that occurred while accessing the resource, from a google.rpc.ResourceInfo error detail.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Instance is not ready for the request."
   */
  public static final String GRPC_ERROR_RESOURCE_INFO_DESCRIPTION = "grpc.error.resource_info.description";

  // Path: model/attributes/grpc/grpc__error__resource_info__owner.json
  /**
   * The owner of the resource being accessed (e.g. project or account owning it), from a google.rpc.ResourceInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "user@example.com"
   */
  public static final String GRPC_ERROR_RESOURCE_INFO_OWNER = "grpc.error.resource_info.owner";

  // Path: model/attributes/grpc/grpc__error__resource_info__resource_name.json
  /**
   * The name of the resource being accessed, from a google.rpc.ResourceInfo error detail. SDKs should only send this attribute when sendDefaultPii is enabled or dataCollection is configured accordingly.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "projects/example/instances/example-instance"
   */
  public static final String GRPC_ERROR_RESOURCE_INFO_RESOURCE_NAME = "grpc.error.resource_info.resource_name";

  // Path: model/attributes/grpc/grpc__error__resource_info__resource_type.json
  /**
   * The type of resource being accessed, from a google.rpc.ResourceInfo error detail.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "database"
   */
  public static final String GRPC_ERROR_RESOURCE_INFO_RESOURCE_TYPE = "grpc.error.resource_info.resource_type";

  // Path: model/attributes/grpc/grpc__error__retry_info__retry_delay_ms.json
  /**
   * How long the client should wait before retrying the gRPC call, in milliseconds, from the google.rpc.RetryInfo error detail.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 5000
   */
  public static final String GRPC_ERROR_RETRY_INFO_RETRY_DELAY_MS = "grpc.error.retry_info.retry_delay_ms";

  // Path: model/attributes/hapi/hapi__ext__type.json
  /**
   * The request lifecycle extension point where the Hapi extension function runs.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: server.ext.type<br>
   * Example: "onRequest"<br>
   * Example: "onPreResponse"
   */
  public static final String HAPI_EXT_TYPE = "hapi.ext.type";

  // Path: model/attributes/hapi/hapi__plugin__name.json
  /**
   * The name of the Hapi plugin that registered the route.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "hapi-swagger"
   */
  public static final String HAPI_PLUGIN_NAME = "hapi.plugin.name";

  // Path: model/attributes/hapi/hapi__type.json
  /**
   * The type of the Hapi layer that the span describes: `router`, `plugin`, or `server.ext`.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "router"<br>
   * Example: "plugin"<br>
   * Example: "server.ext"
   */
  public static final String HAPI_TYPE = "hapi.type";

  // Path: model/attributes/hardwareConcurrency.json
  /**
   * The number of logical CPU cores available.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.processor_count<br>
   * Example: "14"
   *
   * @deprecated Use {@link #DEVICE_PROCESSOR_COUNT} (device.processor_count) instead - Old namespace-less attribute, to be replaced with device.processor_count for span-first future
   */
  @Deprecated
  public static final String HARDWARECONCURRENCY = "hardwareConcurrency";

  // Path: model/attributes/heroku/heroku__dyno__name.json
  /**
   * Name of the Heroku dyno serving the request or emitting telemetry
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "web.1"<br>
   * Example: "web-12a34bcd56-7efgh"
   */
  public static final String HEROKU_DYNO_NAME = "heroku.dyno.name";

  // Path: model/attributes/heroku/heroku__error__code.json
  /**
   * Heroku error code reported by a router or platform log
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "H12"<br>
   * Example: "R14"<br>
   * Example: "L10"
   */
  public static final String HEROKU_ERROR_CODE = "heroku.error.code";

  // Path: model/attributes/heroku/heroku__error__description.json
  /**
   * Description of the Heroku error reported by a router or platform log
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Request timeout"<br>
   * Example: "Memory quota exceeded"
   */
  public static final String HEROKU_ERROR_DESCRIPTION = "heroku.error.description";

  // Path: model/attributes/heroku/heroku__logplex__drain_token.json
  /**
   * Identifier of the Heroku log drain that delivered the log, from the Logplex-Drain-Token header
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "d.73ea7440-270a-435a-a0ea-adf50b4e5f5a"
   */
  public static final String HEROKU_LOGPLEX_DRAIN_TOKEN = "heroku.logplex.drain_token";

  // Path: model/attributes/heroku/heroku__router__connect.json
  /**
   * Time in milliseconds the Heroku router spent establishing a connection to the dyno
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0<br>
   * Example: 0.5<br>
   * Example: 6
   */
  public static final String HEROKU_ROUTER_CONNECT = "heroku.router.connect";

  // Path: model/attributes/heroku/heroku__router__request_id.json
  /**
   * Request identifier reported by the Heroku router
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "6903a168-b79b-ec27-03c8-b8f64d8d8792"
   */
  public static final String HEROKU_ROUTER_REQUEST_ID = "heroku.router.request_id";

  // Path: model/attributes/heroku/heroku__router__service.json
  /**
   * Time in milliseconds spent proxying data between the backend dyno and the client, as reported by the Heroku router
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0<br>
   * Example: 12.5<br>
   * Example: 30001
   */
  public static final String HEROKU_ROUTER_SERVICE = "heroku.router.service";

  // Path: model/attributes/heroku/heroku__source.json
  /**
   * Logplex source of a Heroku log line.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `app` - Output written by the application's own processes, such as app[web.1].<br>
   * - `heroku` - Messages from the Heroku platform and router, such as heroku[router].<br>
   * Example: "app"<br>
   * Example: "heroku"
   */
  public static final String HEROKU_SOURCE = "heroku.source";

  // Path: model/attributes/http/http__client_ip.json
  /**
   * Client address - domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: client.address<br>
   * Example: "example.com"
   *
   * @deprecated Use {@link #CLIENT_ADDRESS} (client.address) instead
   */
  @Deprecated
  public static final String HTTP_CLIENT_IP = "http.client_ip";

  // Path: model/attributes/http/http__decoded_response_content_length.json
  /**
   * The decoded body size of the response (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.response.body.decoded_size, http.response_content_length_uncompressed<br>
   * Example: 456
   *
   * @deprecated Use {@link #HTTP_RESPONSE_BODY_DECODED_SIZE} (http.response.body.decoded_size) instead
   */
  @Deprecated
  public static final String HTTP_DECODED_RESPONSE_CONTENT_LENGTH = "http.decoded_response_content_length";

  // Path: model/attributes/http/http__flavor.json
  /**
   * The actual version of the protocol used for network communication.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.protocol.version, net.protocol.version, messaging.protocol_version<br>
   * Example: "1.1"
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_VERSION} (network.protocol.version) instead
   */
  @Deprecated
  public static final String HTTP_FLAVOR = "http.flavor";

  // Path: model/attributes/http/http__fragment.json
  /**
   * The fragments present in the URI. Note that this contains the leading # character, while the `url.fragment` attribute does not.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "#details"
   */
  public static final String HTTP_FRAGMENT = "http.fragment";

  // Path: model/attributes/http/http__host.json
  /**
   * The domain name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: address, server.address, client.address, http.server_name, net.host.name, server_name, net.peer.name<br>
   * Example: "example.com"
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead - Deprecated, use one of `server.address` or `client.address`, depending on the usage
   */
  @Deprecated
  public static final String HTTP_HOST = "http.host";

  // Path: model/attributes/http/http__method.json
  /**
   * The HTTP method used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.request.method, http.request_method, method, sentry.request.method<br>
   * Example: "GET"
   *
   * @deprecated Use {@link #HTTP_REQUEST_METHOD} (http.request.method) instead
   */
  @Deprecated
  public static final String HTTP_METHOD = "http.method";

  // Path: model/attributes/http/http__query.json
  /**
   * The query string present in the URL. Note that this contains the leading ? character, while the `url.query` attribute does not.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Query string values can contain sensitive information. Clients should attempt to scrub parameters that might contain sensitive information.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "?foo=bar&amp;bar=baz"
   */
  public static final String HTTP_QUERY = "http.query";

  // Path: model/attributes/http/http__request__body__data.json
  /**
   * HTTP request body data. Can be given as string or structural data of any format.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "[{\"role\": \"user\", \"message\": \"hello\"}]"
   */
  public static final String HTTP_REQUEST_BODY_DATA = "http.request.body.data";

  // Path: model/attributes/http/http__request__body__decoded_size.json
  /**
   * The decoded body size of the request (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.request_content_length_uncompressed<br>
   * Example: 456
   */
  public static final String HTTP_REQUEST_BODY_DECODED_SIZE = "http.request.body.decoded_size";

  // Path: model/attributes/http/http__request__body__size.json
  /**
   * The encoded body size of the request (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.request_content_length<br>
   * Example: 123
   */
  public static final String HTTP_REQUEST_BODY_SIZE = "http.request.body.size";

  // Path: model/attributes/http/http__request__connect_start.json
  /**
   * The UNIX timestamp representing the time immediately before the user agent starts establishing the connection to the server to retrieve the resource.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.111
   */
  public static final String HTTP_REQUEST_CONNECT_START = "http.request.connect_start";

  // Path: model/attributes/http/http__request__connection_end.json
  /**
   * The UNIX timestamp representing the time immediately after the browser finishes establishing the connection to the server to retrieve the resource. The timestamp value includes the time interval to establish the transport connection, as well as other time intervals such as TLS handshake and SOCKS authentication.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.15
   */
  public static final String HTTP_REQUEST_CONNECTION_END = "http.request.connection_end";

  // Path: model/attributes/http/http__request__domain_lookup_end.json
  /**
   * The UNIX timestamp representing the time immediately after the browser finishes the domain-name lookup for the resource.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.201
   */
  public static final String HTTP_REQUEST_DOMAIN_LOOKUP_END = "http.request.domain_lookup_end";

  // Path: model/attributes/http/http__request__domain_lookup_start.json
  /**
   * The UNIX timestamp representing the time immediately before the browser starts the domain name lookup for the resource.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.322
   */
  public static final String HTTP_REQUEST_DOMAIN_LOOKUP_START = "http.request.domain_lookup_start";

  // Path: model/attributes/http/http__request__duration.json
  /**
   * The duration of a HTTP request, in milliseconds.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 5000
   */
  public static final String HTTP_REQUEST_DURATION = "http.request.duration";

  // Path: model/attributes/http/http__request__fetch_start.json
  /**
   * The UNIX timestamp representing the time immediately before the browser starts to fetch the resource.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.389
   */
  public static final String HTTP_REQUEST_FETCH_START = "http.request.fetch_start";

  // Path: model/attributes/http/http__request__header__[key].json
  /**
   * HTTP request headers, &lt;key&gt; being the lower-cased, but otherwise unchanged HTTP Header name, the value being the header values.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "http.request.header.custom-header=['foo', 'bar']"<br>
   * Example: "http.request.header.content-length=['123']"
   */
  public static final String HTTP_REQUEST_HEADER_KEY = "http.request.header.<key>";

  /**
   * Base key for {@link #HTTP_REQUEST_HEADER_KEY}. Use with a dynamic suffix, e.g. {@code HTTP_REQUEST_HEADER_KEY_BASE + "." + key}.
   */
  public static final String HTTP_REQUEST_HEADER_KEY_BASE = "http.request.header";

  // Path: model/attributes/http/http__request__method.json
  /**
   * The HTTP method used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: method, http.method, http.request_method, sentry.request.method<br>
   * Example: "GET"
   */
  public static final String HTTP_REQUEST_METHOD = "http.request.method";

  // Path: model/attributes/http/http__request__redirect_end.json
  /**
   * The UNIX timestamp representing the timestamp immediately after receiving the last byte of the response of the last redirect
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829558.502
   */
  public static final String HTTP_REQUEST_REDIRECT_END = "http.request.redirect_end";

  // Path: model/attributes/http/http__request__redirect_start.json
  /**
   * The UNIX timestamp representing the start time of the fetch which that initiates the redirect.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.495
   */
  public static final String HTTP_REQUEST_REDIRECT_START = "http.request.redirect_start";

  // Path: model/attributes/http/http__request__request_start.json
  /**
   * The UNIX timestamp representing the time immediately before the browser starts requesting the resource from the server, cache, or local resource. If the transport connection fails and the browser retires the request, the value returned will be the start of the retry request.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.51
   */
  public static final String HTTP_REQUEST_REQUEST_START = "http.request.request_start";

  // Path: model/attributes/http/http__request__resend_count.json
  /**
   * The ordinal number of request resending attempt (for any reason, including redirects).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 2
   */
  public static final String HTTP_REQUEST_RESEND_COUNT = "http.request.resend_count";

  // Path: model/attributes/http/http__request__response_end.json
  /**
   * The UNIX timestamp representing the time immediately after the browser receives the last byte of the resource or immediately before the transport connection is closed, whichever comes first.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.89
   */
  public static final String HTTP_REQUEST_RESPONSE_END = "http.request.response_end";

  // Path: model/attributes/http/http__request__response_start.json
  /**
   * The UNIX timestamp representing the time immediately before the browser starts requesting the resource from the server, cache, or local resource. If the transport connection fails and the browser retires the request, the value returned will be the start of the retry request.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.7
   */
  public static final String HTTP_REQUEST_RESPONSE_START = "http.request.response_start";

  // Path: model/attributes/http/http__request__same_origin.json
  /**
   * Indicates that a URL has the same origin as the current page's origin in the browser.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: url.same_origin<br>
   * Example: true
   */
  public static final String HTTP_REQUEST_SAME_ORIGIN = "http.request.same_origin";

  // Path: model/attributes/http/http__request__secure_connection_start.json
  /**
   * The UNIX timestamp representing the time immediately before the browser starts the handshake process to secure the current connection. If a secure connection is not used, the property returns zero.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829555.73
   */
  public static final String HTTP_REQUEST_SECURE_CONNECTION_START = "http.request.secure_connection_start";

  // Path: model/attributes/http/http__request__time_to_first_byte.json
  /**
   * The time in seconds from the browser's timeorigin to when the first byte of the request's response was received. See https://web.dev/articles/ttfb#measure-resource-requests
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1.032
   */
  public static final String HTTP_REQUEST_TIME_TO_FIRST_BYTE = "http.request.time_to_first_byte";

  // Path: model/attributes/http/http__request__worker_start.json
  /**
   * The UNIX timestamp representing the timestamp immediately before dispatching the FetchEvent if a Service Worker thread is already running, or immediately before starting the Service Worker thread if it is not already running.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732829553.68
   */
  public static final String HTTP_REQUEST_WORKER_START = "http.request.worker_start";

  // Path: model/attributes/http/http__request_content_length.json
  /**
   * The encoded body size of the request (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.request.body.size<br>
   * Example: 123
   *
   * @deprecated Use {@link #HTTP_REQUEST_BODY_SIZE} (http.request.body.size) instead
   */
  @Deprecated
  public static final String HTTP_REQUEST_CONTENT_LENGTH = "http.request_content_length";

  // Path: model/attributes/http/http__request_content_length_uncompressed.json
  /**
   * The decoded body size of the request (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.request.body.decoded_size<br>
   * Example: 456
   *
   * @deprecated Use {@link #HTTP_REQUEST_BODY_DECODED_SIZE} (http.request.body.decoded_size) instead
   */
  @Deprecated
  public static final String HTTP_REQUEST_CONTENT_LENGTH_UNCOMPRESSED = "http.request_content_length_uncompressed";

  // Path: model/attributes/http/http__request_method.json
  /**
   * The HTTP method used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: method, http.method, http.request.method, sentry.request.method<br>
   * Example: "GET"
   *
   * @deprecated Use {@link #HTTP_REQUEST_METHOD} (http.request.method) instead
   */
  @Deprecated
  public static final String _HTTP_REQUEST_METHOD = "http.request_method";

  // Path: model/attributes/http/http__response__body__decoded_size.json
  /**
   * The decoded body size of the response (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.decoded_response_content_length, http.response_content_length_uncompressed<br>
   * Example: 456
   */
  public static final String HTTP_RESPONSE_BODY_DECODED_SIZE = "http.response.body.decoded_size";

  // Path: model/attributes/http/http__response__body__size.json
  /**
   * The encoded body size of the response (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.response_content_length, http.response.header.content-length<br>
   * Example: 123
   */
  public static final String HTTP_RESPONSE_BODY_SIZE = "http.response.body.size";

  // Path: model/attributes/http/http__response__delivery_type.json
  /**
   * The delivery type of the resource, as reported by the browser's PerformanceResourceTiming.deliveryType property.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `cache` - The resource was retrieved from a cache.<br>
   * - `navigational-prefetch` - The resource was retrieved from a prefetched response, for example one that the Speculation Rules API stored.<br>
   * - `` - The resource was not retrieved from a cache or by navigational prefetch.<br>
   * Aliases: http.response_delivery_type<br>
   * Example: "cache"<br>
   * Example: "navigational-prefetch"<br>
   * Example: ""
   */
  public static final String HTTP_RESPONSE_DELIVERY_TYPE = "http.response.delivery_type";

  // Path: model/attributes/http/http__response__header__[key].json
  /**
   * HTTP response headers, &lt;key&gt; being the lower-cased, but otherwise unchanged HTTP Header name, the value being the header values.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "http.response.header.custom-header=['foo', 'bar']"<br>
   * Example: "http.response.header.content-length=['123']"
   */
  public static final String HTTP_RESPONSE_HEADER_KEY = "http.response.header.<key>";

  /**
   * Base key for {@link #HTTP_RESPONSE_HEADER_KEY}. Use with a dynamic suffix, e.g. {@code HTTP_RESPONSE_HEADER_KEY_BASE + "." + key}.
   */
  public static final String HTTP_RESPONSE_HEADER_KEY_BASE = "http.response.header";

  // Path: model/attributes/http/http__response__header__content-length.json
  /**
   * The size of the message body sent to the recipient (in bytes)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.response_content_length, http.response.body.size<br>
   * Example: "http.response.header.custom-header=['foo', 'bar']"
   */
  public static final String HTTP_RESPONSE_HEADER_CONTENT_LENGTH = "http.response.header.content-length";

  // Path: model/attributes/http/http__response__size.json
  /**
   * The transfer size of the response (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.response_transfer_size<br>
   * Example: 456
   */
  public static final String HTTP_RESPONSE_SIZE = "http.response.size";

  // Path: model/attributes/http/http__response__status_code.json
  /**
   * The status code of the HTTP response.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.status_code<br>
   * Example: 404
   */
  public static final String HTTP_RESPONSE_STATUS_CODE = "http.response.status_code";

  // Path: model/attributes/http/http__response__status_text.json
  /**
   * The reason phrase of the HTTP response.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.status_text<br>
   * Example: "NOT FOUND"
   */
  public static final String HTTP_RESPONSE_STATUS_TEXT = "http.response.status_text";

  // Path: model/attributes/http/http__response_content_length.json
  /**
   * The encoded body size of the response (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.response.body.size, http.response.header.content-length<br>
   * Example: 123
   *
   * @deprecated Use {@link #HTTP_RESPONSE_BODY_SIZE} (http.response.body.size) instead
   */
  @Deprecated
  public static final String HTTP_RESPONSE_CONTENT_LENGTH = "http.response_content_length";

  // Path: model/attributes/http/http__response_content_length_uncompressed.json
  /**
   * The decoded body size of the response (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.response.body.decoded_size, http.decoded_response_content_length<br>
   * Example: 456
   *
   * @deprecated Use {@link #HTTP_RESPONSE_BODY_DECODED_SIZE} (http.response.body.decoded_size) instead
   */
  @Deprecated
  public static final String HTTP_RESPONSE_CONTENT_LENGTH_UNCOMPRESSED = "http.response_content_length_uncompressed";

  // Path: model/attributes/http/http__response_delivery_type.json
  /**
   * The delivery type of the resource, as reported by the browser's PerformanceResourceTiming.deliveryType property.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.response.delivery_type<br>
   * Example: "cache"<br>
   * Example: "navigational-prefetch"<br>
   * Example: ""
   *
   * @deprecated Use {@link #HTTP_RESPONSE_DELIVERY_TYPE} (http.response.delivery_type) instead - Use http.response.delivery_type, which follows the http.response.* namespace.
   */
  @Deprecated
  public static final String _HTTP_RESPONSE_DELIVERY_TYPE = "http.response_delivery_type";

  // Path: model/attributes/http/http__response_transfer_size.json
  /**
   * The transfer size of the response (in bytes).
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.response.size<br>
   * Example: 456
   *
   * @deprecated Use {@link #HTTP_RESPONSE_SIZE} (http.response.size) instead
   */
  @Deprecated
  public static final String HTTP_RESPONSE_TRANSFER_SIZE = "http.response_transfer_size";

  // Path: model/attributes/http/http__route.json
  /**
   * The matched route, that is, the path template in the format used by the respective server framework.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: route<br>
   * Example: "/users/:id"<br>
   * Example: "my-controller/my-action/{id}"<br>
   * Example: "/posts"
   */
  public static final String HTTP_ROUTE = "http.route";

  // Path: model/attributes/http/http__scheme.json
  /**
   * The URI scheme component identifying the used protocol.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: url.scheme<br>
   * Example: "https"
   *
   * @deprecated Use {@link #URL_SCHEME} (url.scheme) instead
   */
  @Deprecated
  public static final String HTTP_SCHEME = "http.scheme";

  // Path: model/attributes/http/http__server__request__time_in_queue.json
  /**
   * The time in milliseconds the request spent in the server queue before processing began. Measured from the X-Request-Start header set by reverse proxies (e.g., Nginx, HAProxy, Heroku) to when the application started handling the request.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 50
   */
  public static final String HTTP_SERVER_REQUEST_TIME_IN_QUEUE = "http.server.request.time_in_queue";

  // Path: model/attributes/http/http__server_name.json
  /**
   * The server domain name
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: address, server.address, net.host.name, http.host, server_name, net.peer.name<br>
   * Example: "example.com"
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead
   */
  @Deprecated
  public static final String HTTP_SERVER_NAME = "http.server_name";

  // Path: model/attributes/http/http__status_code.json
  /**
   * The status code of the HTTP response.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.response.status_code<br>
   * Example: 404
   *
   * @deprecated Use {@link #HTTP_RESPONSE_STATUS_CODE} (http.response.status_code) instead
   */
  @Deprecated
  public static final String HTTP_STATUS_CODE = "http.status_code";

  // Path: model/attributes/http/http__status_text.json
  /**
   * The reason phrase of the HTTP response
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.response.status_text<br>
   * Example: "NOT FOUND"
   *
   * @deprecated Use {@link #HTTP_RESPONSE_STATUS_TEXT} (http.response.status_text) instead
   */
  @Deprecated
  public static final String HTTP_STATUS_TEXT = "http.status_text";

  // Path: model/attributes/http/http__target.json
  /**
   * The pathname and query string of the URL.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "/test?foo=bar#buzz"
   *
   * @deprecated No replacement at this time - This attribute is being deprecated in favor of url.path, url.query and url.fragment. The value holds all three parts at once, so it has no single replacement.
   */
  @Deprecated
  public static final String HTTP_TARGET = "http.target";

  // Path: model/attributes/http/http__url.json
  /**
   * The URL of the resource that was fetched.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: url.full, url, aws.request.url, messaging.url, sentry.request.url<br>
   * Example: "https://example.com/test?foo=bar#buzz"
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead
   */
  @Deprecated
  public static final String HTTP_URL = "http.url";

  // Path: model/attributes/http/http__user_agent.json
  /**
   * Value of the HTTP User-Agent header sent by the client.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: user_agent.original<br>
   * Example: "Mozilla/5.0 (iPhone; CPU iPhone OS 14_7_1 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/14.1.2 Mobile/15E148 Safari/604.1"
   *
   * @deprecated Use {@link #USER_AGENT_ORIGINAL} (user_agent.original) instead
   */
  @Deprecated
  public static final String HTTP_USER_AGENT = "http.user_agent";

  // Path: model/attributes/id.json
  /**
   * A unique identifier for the span.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "f47ac10b58cc4372a5670e02b2c3d479"
   */
  public static final String ID = "id";

  // Path: model/attributes/inp.json
  /**
   * The value of the recorded Interaction to Next Paint (INP) web vital
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.inp.value<br>
   * Example: 200
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_INP_VALUE} (browser.web_vital.inp.value) instead - The INP web vital is now recorded as a browser.web_vital.inp.value attribute.
   */
  @Deprecated
  public static final String INP = "inp";

  // Path: model/attributes/integrity/integrity__blocked_url.json
  /**
   * The URL of the resource blocked by the integrity policy.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "https://example.com/app.js"
   */
  public static final String INTEGRITY_BLOCKED_URL = "integrity.blocked_url";

  // Path: model/attributes/integrity/integrity__destination.json
  /**
   * The destination type of the resource affected by the integrity policy.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "script"
   */
  public static final String INTEGRITY_DESTINATION = "integrity.destination";

  // Path: model/attributes/integrity/integrity__document_url.json
  /**
   * The URL of the document where the integrity violation occurred.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "https://example.com/index.html"
   */
  public static final String INTEGRITY_DOCUMENT_URL = "integrity.document_url";

  // Path: model/attributes/integrity/integrity__report_only.json
  /**
   * Whether the integrity violation was generated by a report-only policy.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String INTEGRITY_REPORT_ONLY = "integrity.report_only";

  // Path: model/attributes/jsonrpc/jsonrpc__protocol__version.json
  /**
   * The version of the JSON-RPC protocol used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "2.0"
   */
  public static final String JSONRPC_PROTOCOL_VERSION = "jsonrpc.protocol.version";

  // Path: model/attributes/jsonrpc/jsonrpc__request__id.json
  /**
   * The JSON-RPC request identifier, used to correlate a request with its response.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: mcp.request.id<br>
   * Example: "1"
   */
  public static final String JSONRPC_REQUEST_ID = "jsonrpc.request.id";

  // Path: model/attributes/jvm/jvm__gc__action.json
  /**
   * Name of the garbage collector action.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "end of minor GC"
   */
  public static final String JVM_GC_ACTION = "jvm.gc.action";

  // Path: model/attributes/jvm/jvm__gc__name.json
  /**
   * Name of the garbage collector.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "G1 Young Generation"
   */
  public static final String JVM_GC_NAME = "jvm.gc.name";

  // Path: model/attributes/jvm/jvm__memory__pool__name.json
  /**
   * Name of the memory pool.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "G1 Old Gen"
   */
  public static final String JVM_MEMORY_POOL_NAME = "jvm.memory.pool.name";

  // Path: model/attributes/jvm/jvm__memory__type.json
  /**
   * Name of the memory pool.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "G1 Old Gen"
   */
  public static final String JVM_MEMORY_TYPE = "jvm.memory.type";

  // Path: model/attributes/jvm/jvm__thread__daemon.json
  /**
   * Whether the thread is daemon or not.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String JVM_THREAD_DAEMON = "jvm.thread.daemon";

  // Path: model/attributes/jvm/jvm__thread__state.json
  /**
   * State of the thread.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "blocked"
   */
  public static final String JVM_THREAD_STATE = "jvm.thread.state";

  // Path: model/attributes/koa/koa__name.json
  /**
   * The name of the Koa middleware or matched route that handled the request.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "/users/:id"
   *
   * @deprecated No replacement at this time - No single replacement. SDKs should use http.route for router layers and code.function.name for middleware layers instead.
   */
  @Deprecated
  public static final String KOA_NAME = "koa.name";

  // Path: model/attributes/koa/koa__type.json
  /**
   * The type of the Koa layer that handled the request.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "router"
   */
  public static final String KOA_TYPE = "koa.type";

  // Path: model/attributes/langchain/langchain__chain__name.json
  /**
   * The name of the LangChain chain being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.pipeline.name, ai.pipeline.name<br>
   * Example: "format_prompt"<br>
   * Example: "RunnableSequence"
   *
   * @deprecated Use {@link #GEN_AI_PIPELINE_NAME} (gen_ai.pipeline.name) instead - This attribute is being deprecated in favor of gen_ai.pipeline.name, which is the SDK-agnostic replacement for the name of the AI pipeline or chain being executed.
   */
  @Deprecated
  public static final String LANGCHAIN_CHAIN_NAME = "langchain.chain.name";

  // Path: model/attributes/lcp/lcp__element.json
  /**
   * The dom element responsible for the largest contentful paint.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.lcp.element<br>
   * Example: "img"
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_ELEMENT} (browser.web_vital.lcp.element) instead - The LCP element is now recorded as a browser.web_vital.lcp.element attribute.
   */
  @Deprecated
  public static final String LCP_ELEMENT = "lcp.element";

  // Path: model/attributes/lcp/lcp__id.json
  /**
   * The id of the dom element responsible for the largest contentful paint.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.lcp.id<br>
   * Example: "#hero"
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_ID} (browser.web_vital.lcp.id) instead - The LCP id is now recorded as a browser.web_vital.lcp.id attribute.
   */
  @Deprecated
  public static final String LCP_ID = "lcp.id";

  // Path: model/attributes/lcp/lcp__loadTime.json
  /**
   * The time it took for the LCP element to be loaded
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.lcp.load_time<br>
   * Example: 1402
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_LOAD_TIME} (browser.web_vital.lcp.load_time) instead - The LCP load time is now recorded as a browser.web_vital.lcp.load_time attribute.
   */
  @Deprecated
  public static final String LCP_LOADTIME = "lcp.loadTime";

  // Path: model/attributes/lcp/lcp__renderTime.json
  /**
   * The time it took for the LCP element to be rendered
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.lcp.render_time<br>
   * Example: 1685
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_RENDER_TIME} (browser.web_vital.lcp.render_time) instead - The LCP render time is now recorded as a browser.web_vital.lcp.render_time attribute.
   */
  @Deprecated
  public static final String LCP_RENDERTIME = "lcp.renderTime";

  // Path: model/attributes/lcp/lcp__size.json
  /**
   * The size of the largest contentful paint element.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.lcp.size<br>
   * Example: 1234
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_SIZE} (browser.web_vital.lcp.size) instead - The LCP size is now recorded as a browser.web_vital.lcp.size attribute.
   */
  @Deprecated
  public static final String LCP_SIZE = "lcp.size";

  // Path: model/attributes/lcp/lcp__url.json
  /**
   * The url of the dom element responsible for the largest contentful paint.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.lcp.url<br>
   * Example: "https://example.com"
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_URL} (browser.web_vital.lcp.url) instead - The LCP url is now recorded as a browser.web_vital.lcp.url attribute.
   */
  @Deprecated
  public static final String LCP_URL = "lcp.url";

  // Path: model/attributes/lcp.json
  /**
   * The value of the recorded Largest Contentful Paint (LCP) web vital
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.lcp.value<br>
   * Example: 2500
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_LCP_VALUE} (browser.web_vital.lcp.value) instead - The LCP web vital is now recorded as a browser.web_vital.lcp.value attribute.
   */
  @Deprecated
  public static final String LCP = "lcp";

  // Path: model/attributes/litestar/litestar__middleware_name.json
  /**
   * The name of the Litestar middleware.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: middleware.name<br>
   * Example: "AuthenticationMiddleware"
   *
   * @deprecated Use {@link #MIDDLEWARE_NAME} (middleware.name) instead - This attribute is being deprecated in favor of middleware.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String LITESTAR_MIDDLEWARE_NAME = "litestar.middleware_name";

  // Path: model/attributes/logger/logger__name.json
  /**
   * The name of the logger that generated this event.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "myLogger"
   */
  public static final String LOGGER_NAME = "logger.name";

  // Path: model/attributes/mcp/mcp__auth__client__name.json
  /**
   * Registered OAuth client application name associated with the authenticated MCP request. Taken from OAuth client registration metadata (client_name) made available by the authentication layer. This is distinct from the MCP implementation name in mcp.client.name; omit it when the OAuth client name is unavailable.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Example Desktop"<br>
   * Example: "Example CLI"
   */
  public static final String MCP_AUTH_CLIENT_NAME = "mcp.auth.client.name";

  // Path: model/attributes/mcp/mcp__cancelled__reason.json
  /**
   * Reason for the cancellation of an MCP operation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Cancellation reasons may contain user-specific or sensitive information<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "User cancelled the request"
   */
  public static final String MCP_CANCELLED_REASON = "mcp.cancelled.reason";

  // Path: model/attributes/mcp/mcp__cancelled__request_id.json
  /**
   * Request ID of the cancelled MCP operation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "123"
   */
  public static final String MCP_CANCELLED_REQUEST_ID = "mcp.cancelled.request_id";

  // Path: model/attributes/mcp/mcp__client__name.json
  /**
   * Name of the MCP client implementation, as declared in clientInfo. This is distinct from the registered OAuth application name in mcp.auth.client.name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "example-mcp-client"
   */
  public static final String MCP_CLIENT_NAME = "mcp.client.name";

  // Path: model/attributes/mcp/mcp__client__title.json
  /**
   * Display title of the MCP client implementation, as declared in clientInfo.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Client titles may reveal user-specific application configurations or custom setups<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Example MCP Client"
   */
  public static final String MCP_CLIENT_TITLE = "mcp.client.title";

  // Path: model/attributes/mcp/mcp__client__version.json
  /**
   * Version of the MCP client implementation, as declared in clientInfo.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "1.0.0"
   */
  public static final String MCP_CLIENT_VERSION = "mcp.client.version";

  // Path: model/attributes/mcp/mcp__lifecycle__phase.json
  /**
   * Lifecycle phase indicator for MCP operations.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "initialization_complete"
   */
  public static final String MCP_LIFECYCLE_PHASE = "mcp.lifecycle.phase";

  // Path: model/attributes/mcp/mcp__logging__data_type.json
  /**
   * Data type of the logged message content.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "string"
   */
  public static final String MCP_LOGGING_DATA_TYPE = "mcp.logging.data_type";

  // Path: model/attributes/mcp/mcp__logging__level.json
  /**
   * Log level for MCP logging operations.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "info"
   */
  public static final String MCP_LOGGING_LEVEL = "mcp.logging.level";

  // Path: model/attributes/mcp/mcp__logging__logger.json
  /**
   * Logger name for MCP logging operations.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Logger names may be user-defined and could contain sensitive information<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "mcp_server"
   */
  public static final String MCP_LOGGING_LOGGER = "mcp.logging.logger";

  // Path: model/attributes/mcp/mcp__logging__message.json
  /**
   * Log message content from MCP logging operations.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Log messages can contain user data<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Tool execution completed successfully"
   */
  public static final String MCP_LOGGING_MESSAGE = "mcp.logging.message";

  // Path: model/attributes/mcp/mcp__method__name.json
  /**
   * The name of the MCP request or notification method being called.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "tools/call"
   */
  public static final String MCP_METHOD_NAME = "mcp.method.name";

  // Path: model/attributes/mcp/mcp__progress__current.json
  /**
   * Current progress value of an MCP operation.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0.2<br>
   * Example: 50
   */
  public static final String MCP_PROGRESS_CURRENT = "mcp.progress.current";

  // Path: model/attributes/mcp/mcp__progress__message.json
  /**
   * Progress message describing the current state of an MCP operation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Progress messages may contain user-specific or sensitive information<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Processing 50 of 100 items"
   */
  public static final String MCP_PROGRESS_MESSAGE = "mcp.progress.message";

  // Path: model/attributes/mcp/mcp__progress__percentage.json
  /**
   * Calculated progress percentage of an MCP operation. Computed from current/total * 100.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 50
   */
  public static final String MCP_PROGRESS_PERCENTAGE = "mcp.progress.percentage";

  // Path: model/attributes/mcp/mcp__progress__token.json
  /**
   * Token for tracking progress of an MCP operation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "progress-token-123"
   */
  public static final String MCP_PROGRESS_TOKEN = "mcp.progress.token";

  // Path: model/attributes/mcp/mcp__progress__total.json
  /**
   * Total progress target value of an MCP operation.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1<br>
   * Example: 100
   */
  public static final String MCP_PROGRESS_TOTAL = "mcp.progress.total";

  // Path: model/attributes/mcp/mcp__prompt__name.json
  /**
   * Name of the MCP prompt template being used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Prompt names may reveal user behavior patterns or sensitive operations<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.prompt.name<br>
   * Example: "summarize"
   *
   * @deprecated Use {@link #GEN_AI_PROMPT_NAME} (gen_ai.prompt.name) instead - OTel uses gen_ai.prompt.name for MCP prompt names
   */
  @Deprecated
  public static final String MCP_PROMPT_NAME = "mcp.prompt.name";

  // Path: model/attributes/mcp/mcp__prompt__result__[key]__content.json
  /**
   * Legacy text content of an indexed message in a multi-message MCP prompt result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Summarize the document."
   */
  public static final String MCP_PROMPT_RESULT_KEY_CONTENT = "mcp.prompt.result.<key>.content";

  // Path: model/attributes/mcp/mcp__prompt__result__[key]__role.json
  /**
   * Legacy role of an indexed message in a multi-message MCP prompt result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "user"<br>
   * Example: "assistant"
   */
  public static final String MCP_PROMPT_RESULT_KEY_ROLE = "mcp.prompt.result.<key>.role";

  // Path: model/attributes/mcp/mcp__prompt__result__description.json
  /**
   * Description of the prompt result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "A summary of the requested information"
   */
  public static final String MCP_PROMPT_RESULT_DESCRIPTION = "mcp.prompt.result.description";

  // Path: model/attributes/mcp/mcp__prompt__result__message_content.json
  /**
   * Content of the message in the prompt result. Used for single message results only.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Please provide a summary of the document"
   */
  public static final String MCP_PROMPT_RESULT_MESSAGE_CONTENT = "mcp.prompt.result.message_content";

  // Path: model/attributes/mcp/mcp__prompt__result__message_count.json
  /**
   * Number of messages in the prompt result.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 3
   */
  public static final String MCP_PROMPT_RESULT_MESSAGE_COUNT = "mcp.prompt.result.message_count";

  // Path: model/attributes/mcp/mcp__prompt__result__message_role.json
  /**
   * Role of the message in the prompt result. Used for single message results only.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "user"
   */
  public static final String MCP_PROMPT_RESULT_MESSAGE_ROLE = "mcp.prompt.result.message_role";

  // Path: model/attributes/mcp/mcp__protocol__ready.json
  /**
   * Readiness indicator for the legacy MCP initialization handshake. A non-zero value indicates that notifications/initialized has completed initialization. Omit for protocol versions without this handshake.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1
   */
  public static final String MCP_PROTOCOL_READY = "mcp.protocol.ready";

  // Path: model/attributes/mcp/mcp__protocol__version.json
  /**
   * Version of the Model Context Protocol used for the operation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "2024-11-05"
   */
  public static final String MCP_PROTOCOL_VERSION = "mcp.protocol.version";

  // Path: model/attributes/mcp/mcp__request__argument__[key].json
  /**
   * MCP request argument with dynamic key suffix. The &lt;key&gt; is replaced with the actual argument name. The value is a JSON-stringified representation of the argument value.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Arguments contain user input<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "mcp.request.argument.query='weather in Paris'"
   */
  public static final String MCP_REQUEST_ARGUMENT_KEY = "mcp.request.argument.<key>";

  /**
   * Base key for {@link #MCP_REQUEST_ARGUMENT_KEY}. Use with a dynamic suffix, e.g. {@code MCP_REQUEST_ARGUMENT_KEY_BASE + "." + key}.
   */
  public static final String MCP_REQUEST_ARGUMENT_KEY_BASE = "mcp.request.argument";

  // Path: model/attributes/mcp/mcp__request__argument__name.json
  /**
   * Name argument from prompts/get MCP request.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Prompt names can contain user input<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "summarize"
   */
  public static final String MCP_REQUEST_ARGUMENT_NAME = "mcp.request.argument.name";

  // Path: model/attributes/mcp/mcp__request__argument__uri.json
  /**
   * URI argument from resources/read MCP request.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - URIs can contain user file paths<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "file:///path/to/resource"
   */
  public static final String MCP_REQUEST_ARGUMENT_URI = "mcp.request.argument.uri";

  // Path: model/attributes/mcp/mcp__request__id.json
  /**
   * JSON-RPC request identifier for the MCP request, used to correlate the request with its response.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: jsonrpc.request.id<br>
   * Example: "1"
   *
   * @deprecated Use {@link #JSONRPC_REQUEST_ID} (jsonrpc.request.id) instead - OTel models MCP as JSON-RPC, uses jsonrpc.request.id
   */
  @Deprecated
  public static final String MCP_REQUEST_ID = "mcp.request.id";

  // Path: model/attributes/mcp/mcp__resource__protocol.json
  /**
   * URI scheme of the MCP resource being accessed, extracted from its URI. This is distinct from the network protocol used to communicate with the MCP server.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "file"<br>
   * Example: "postgres"
   */
  public static final String MCP_RESOURCE_PROTOCOL = "mcp.resource.protocol";

  // Path: model/attributes/mcp/mcp__resource__uri.json
  /**
   * The resource URI being accessed in an MCP operation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - URIs can contain sensitive file paths<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "file:///path/to/file.txt"
   */
  public static final String MCP_RESOURCE_URI = "mcp.resource.uri";

  // Path: model/attributes/mcp/mcp__server__name.json
  /**
   * Name of the MCP server implementation, as declared in serverInfo.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "example-mcp-server"
   */
  public static final String MCP_SERVER_NAME = "mcp.server.name";

  // Path: model/attributes/mcp/mcp__server__title.json
  /**
   * Display title of the MCP server implementation, as declared in serverInfo.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Server titles may reveal user-specific application configurations or custom setups<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Example MCP Server"
   */
  public static final String MCP_SERVER_TITLE = "mcp.server.title";

  // Path: model/attributes/mcp/mcp__server__version.json
  /**
   * Version of the MCP server implementation, as declared in serverInfo.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "0.1.0"
   */
  public static final String MCP_SERVER_VERSION = "mcp.server.version";

  // Path: model/attributes/mcp/mcp__session__id.json
  /**
   * Identifier for an MCP protocol session, when the operation belongs to a session.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "550e8400-e29b-41d4-a716-446655440000"
   */
  public static final String MCP_SESSION_ID = "mcp.session.id";

  // Path: model/attributes/mcp/mcp__tool__name.json
  /**
   * Name of the MCP tool being called.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.name, ai.function_call<br>
   * Example: "calculator"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_NAME} (gen_ai.tool.name) instead - OTel uses gen_ai.tool.name for MCP tool names
   */
  @Deprecated
  public static final String MCP_TOOL_NAME = "mcp.tool.name";

  // Path: model/attributes/mcp/mcp__tool__result__[key]__content.json
  /**
   * Legacy text content of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "The operation completed."
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_CONTENT = "mcp.tool.result.<key>.content";

  // Path: model/attributes/mcp/mcp__tool__result__[key]__content_type.json
  /**
   * Legacy content type of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "text"<br>
   * Example: "image"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_CONTENT_TYPE = "mcp.tool.result.<key>.content_type";

  // Path: model/attributes/mcp/mcp__tool__result__[key]__data_size.json
  /**
   * Legacy length of the data string in UTF-16 code units of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual - The length contains no result content.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 4<br>
   * Example: 1024
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_DATA_SIZE = "mcp.tool.result.<key>.data_size";

  // Path: model/attributes/mcp/mcp__tool__result__[key]__mime_type.json
  /**
   * Legacy MIME type of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "image/png"<br>
   * Example: "audio/wav"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_MIME_TYPE = "mcp.tool.result.<key>.mime_type";

  // Path: model/attributes/mcp/mcp__tool__result__[key]__name.json
  /**
   * Legacy resource link name of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "report.txt"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_NAME = "mcp.tool.result.<key>.name";

  // Path: model/attributes/mcp/mcp__tool__result__[key]__resource_mime_type.json
  /**
   * Legacy embedded resource MIME type of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "text/plain"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_RESOURCE_MIME_TYPE = "mcp.tool.result.<key>.resource_mime_type";

  // Path: model/attributes/mcp/mcp__tool__result__[key]__resource_uri.json
  /**
   * Legacy embedded resource URI of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "file:///project/report.txt"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_RESOURCE_URI = "mcp.tool.result.<key>.resource_uri";

  // Path: model/attributes/mcp/mcp__tool__result__[key]__uri.json
  /**
   * Legacy resource link URI of an indexed content item in a multi-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "file:///project/report.txt"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_KEY_URI = "mcp.tool.result.<key>.uri";

  // Path: model/attributes/mcp/mcp__tool__result__content.json
  /**
   * The content of the tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Tool results can contain user data<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: gen_ai.tool.call.result, gen_ai.tool.message, gen_ai.tool.output, ai.toolCall.result, anthropic.tool_result.content<br>
   * Example: "{\"output\": \"rainy\", \"toolCallId\": \"1\"}"
   *
   * @deprecated Use {@link #GEN_AI_TOOL_CALL_RESULT} (gen_ai.tool.call.result) instead - OTel uses gen_ai.tool.call.result for MCP tool results
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_CONTENT = "mcp.tool.result.content";

  // Path: model/attributes/mcp/mcp__tool__result__content_count.json
  /**
   * Number of content items in the tool result.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1
   *
   * @deprecated No replacement at this time - A count can be calculated from the value of the gen_ai.tool.call.result attribute.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_CONTENT_COUNT = "mcp.tool.result.content_count";

  // Path: model/attributes/mcp/mcp__tool__result__content_type.json
  /**
   * Legacy content type of the content item in a single-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "text"<br>
   * Example: "image"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_CONTENT_TYPE = "mcp.tool.result.content_type";

  // Path: model/attributes/mcp/mcp__tool__result__data_size.json
  /**
   * Legacy length of the data string in UTF-16 code units of the content item in a single-item MCP tool result.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual - The length contains no result content.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 4<br>
   * Example: 1024
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_DATA_SIZE = "mcp.tool.result.data_size";

  // Path: model/attributes/mcp/mcp__tool__result__is_error.json
  /**
   * Whether a tool execution resulted in an error.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: false
   *
   * @deprecated Use {@link #ERROR_TYPE} (error.type) instead - OTel uses error.type set to 'tool_error' when isError is true. Cannot be automatically backfilled due to type mismatch (boolean vs string).
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_IS_ERROR = "mcp.tool.result.is_error";

  // Path: model/attributes/mcp/mcp__tool__result__mime_type.json
  /**
   * Legacy MIME type of the content item in a single-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "image/png"<br>
   * Example: "audio/wav"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_MIME_TYPE = "mcp.tool.result.mime_type";

  // Path: model/attributes/mcp/mcp__tool__result__name.json
  /**
   * Legacy resource link name of the content item in a single-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "report.txt"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_NAME = "mcp.tool.result.name";

  // Path: model/attributes/mcp/mcp__tool__result__resource_mime_type.json
  /**
   * Legacy embedded resource MIME type of the content item in a single-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "text/plain"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_RESOURCE_MIME_TYPE = "mcp.tool.result.resource_mime_type";

  // Path: model/attributes/mcp/mcp__tool__result__resource_uri.json
  /**
   * Legacy embedded resource URI of the content item in a single-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "file:///project/report.txt"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_RESOURCE_URI = "mcp.tool.result.resource_uri";

  // Path: model/attributes/mcp/mcp__tool__result__uri.json
  /**
   * Legacy resource link URI of the content item in a single-item MCP tool result.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Preserve automatic scrubbing of server-provided result fields.<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "file:///project/report.txt"
   *
   * @deprecated No replacement at this time - Capture the complete tool result in gen_ai.tool.call.result instead. This attribute describes only part of the result and cannot be directly backfilled.
   */
  @Deprecated
  public static final String MCP_TOOL_RESULT_URI = "mcp.tool.result.uri";

  // Path: model/attributes/mcp/mcp__transport.json
  /**
   * MCP transport implementation name, such as the transport class name. This identifies the implementation, not the network transport or application protocol.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "StdioServerTransport"<br>
   * Example: "CustomHTTPTransport"
   */
  public static final String MCP_TRANSPORT = "mcp.transport";

  // Path: model/attributes/mdc/mdc__[key].json
  /**
   * Attributes from the Mapped Diagnostic Context (MDC) present at the moment the log record was created. The MDC is supported by all the most popular logging solutions in the Java ecosystem, and it's usually implemented as a thread-local map that stores context for e.g. a specific request.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "mdc.some_key='some_value'"
   */
  public static final String MDC_KEY = "mdc.<key>";

  /**
   * Base key for {@link #MDC_KEY}. Use with a dynamic suffix, e.g. {@code MDC_KEY_BASE + "." + key}.
   */
  public static final String MDC_KEY_BASE = "mdc";

  // Path: model/attributes/messaging/messaging__batch__message_count.json
  /**
   * The number of messages sent, received, or processed in the scope of the batching operation.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 10
   */
  public static final String MESSAGING_BATCH_MESSAGE_COUNT = "messaging.batch.message_count";

  // Path: model/attributes/messaging/messaging__bullmq__flow__name.json
  /**
   * The name of the root job of the BullMQ flow that FlowProducer.add() adds.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "build-report"
   */
  public static final String MESSAGING_BULLMQ_FLOW_NAME = "messaging.bullmq.flow.name";

  // Path: model/attributes/messaging/messaging__bullmq__job__attempt_finished_timestamp.json
  /**
   * The time in milliseconds since the Unix epoch when the current attempt of the BullMQ job finished.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1791184722406
   */
  public static final String MESSAGING_BULLMQ_JOB_ATTEMPT_FINISHED_TIMESTAMP = "messaging.bullmq.job.attempt_finished_timestamp";

  // Path: model/attributes/messaging/messaging__bullmq__job__bulk__names.json
  /**
   * The names of the BullMQ jobs or flows that one bulk operation adds, for example Queue.addBulk().
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["send-welcome-email","generate-report"]
   */
  public static final String MESSAGING_BULLMQ_JOB_BULK_NAMES = "messaging.bullmq.job.bulk.names";

  // Path: model/attributes/messaging/messaging__bullmq__job__deduplication__key.json
  /**
   * The deduplication ID that Queue.removeDeduplicationKey() removes.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "user-42-sync"
   */
  public static final String MESSAGING_BULLMQ_JOB_DEDUPLICATION_KEY = "messaging.bullmq.job.deduplication.key";

  // Path: model/attributes/messaging/messaging__bullmq__job__ids.json
  /**
   * The IDs of the BullMQ jobs that Queue.clean() removed.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["1","2","3"]
   */
  public static final String MESSAGING_BULLMQ_JOB_IDS = "messaging.bullmq.job.ids";

  // Path: model/attributes/messaging/messaging__bullmq__job__key.json
  /**
   * The key that a BullMQ remove operation for a debounce or repeatable key gets, for example Queue.removeDebounceKey().
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "user-42-sync"
   */
  public static final String MESSAGING_BULLMQ_JOB_KEY = "messaging.bullmq.job.key";

  // Path: model/attributes/messaging/messaging__bullmq__job__name.json
  /**
   * The name of the BullMQ job, which the user passes to Queue.add() to identify the kind of work.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "send-welcome-email"<br>
   * Example: "generate-report"
   */
  public static final String MESSAGING_BULLMQ_JOB_NAME = "messaging.bullmq.job.name";

  // Path: model/attributes/messaging/messaging__bullmq__job__processed_timestamp.json
  /**
   * The time in milliseconds since the Unix epoch when the Worker started to process the BullMQ job.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1791184722281
   */
  public static final String MESSAGING_BULLMQ_JOB_PROCESSED_TIMESTAMP = "messaging.bullmq.job.processed_timestamp";

  // Path: model/attributes/messaging/messaging__bullmq__job__scheduler__id.json
  /**
   * The ID of the BullMQ job scheduler that adds the job.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "daily-report"
   */
  public static final String MESSAGING_BULLMQ_JOB_SCHEDULER_ID = "messaging.bullmq.job.scheduler.id";

  // Path: model/attributes/messaging/messaging__bullmq__job__state.json
  /**
   * The state of the BullMQ job that a job metric counts.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "completed"<br>
   * Example: "failed"<br>
   * Example: "delayed"
   */
  public static final String MESSAGING_BULLMQ_JOB_STATE = "messaging.bullmq.job.state";

  // Path: model/attributes/messaging/messaging__bullmq__job__type.json
  /**
   * The job state from which Queue.clean() removes BullMQ jobs.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "completed"<br>
   * Example: "failed"
   */
  public static final String MESSAGING_BULLMQ_JOB_TYPE = "messaging.bullmq.job.type";

  // Path: model/attributes/messaging/messaging__bullmq__queue__clean__count.json
  /**
   * The number of BullMQ jobs that Queue.clean() removed.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 25
   */
  public static final String MESSAGING_BULLMQ_QUEUE_CLEAN_COUNT = "messaging.bullmq.queue.clean.count";

  // Path: model/attributes/messaging/messaging__bullmq__queue__clean__limit.json
  /**
   * The maximum number of BullMQ jobs that Queue.clean() removes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1000
   */
  public static final String MESSAGING_BULLMQ_QUEUE_CLEAN_LIMIT = "messaging.bullmq.queue.clean.limit";

  // Path: model/attributes/messaging/messaging__bullmq__queue__drain__delay.json
  /**
   * Whether Queue.drain() also removes the delayed BullMQ jobs.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String MESSAGING_BULLMQ_QUEUE_DRAIN_DELAY = "messaging.bullmq.queue.drain.delay";

  // Path: model/attributes/messaging/messaging__bullmq__queue__event__max_length.json
  /**
   * The maximum number of events that Queue.trimEvents() keeps in the BullMQ event stream.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 10000
   */
  public static final String MESSAGING_BULLMQ_QUEUE_EVENT_MAX_LENGTH = "messaging.bullmq.queue.event.max_length";

  // Path: model/attributes/messaging/messaging__bullmq__queue__grace.json
  /**
   * The grace period in milliseconds that Queue.clean() uses. Only BullMQ jobs that are older are removed.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 60000
   */
  public static final String MESSAGING_BULLMQ_QUEUE_GRACE = "messaging.bullmq.queue.grace";

  // Path: model/attributes/messaging/messaging__bullmq__queue__jobs__state.json
  /**
   * The BullMQ job state that the queue job count metric counts.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "waiting"<br>
   * Example: "active"<br>
   * Example: "completed"
   */
  public static final String MESSAGING_BULLMQ_QUEUE_JOBS_STATE = "messaging.bullmq.queue.jobs.state";

  // Path: model/attributes/messaging/messaging__bullmq__queue__rate_limit.json
  /**
   * The time in milliseconds for which Queue.rateLimit() rate-limits the BullMQ queue.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 5000
   */
  public static final String MESSAGING_BULLMQ_QUEUE_RATE_LIMIT = "messaging.bullmq.queue.rate_limit";

  // Path: model/attributes/messaging/messaging__bullmq__worker__do_not_wait_active.json
  /**
   * Whether Worker.pause() returns without waiting for the active BullMQ jobs to finish.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: false
   */
  public static final String MESSAGING_BULLMQ_WORKER_DO_NOT_WAIT_ACTIVE = "messaging.bullmq.worker.do_not_wait_active";

  // Path: model/attributes/messaging/messaging__bullmq__worker__force_close.json
  /**
   * Whether Worker.close() closes the Worker without waiting for the active BullMQ jobs to finish.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: false
   */
  public static final String MESSAGING_BULLMQ_WORKER_FORCE_CLOSE = "messaging.bullmq.worker.force_close";

  // Path: model/attributes/messaging/messaging__bullmq__worker__jobs_to_extend_locks.json
  /**
   * The IDs of the BullMQ jobs whose locks the Worker extends.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["1","2"]
   */
  public static final String MESSAGING_BULLMQ_WORKER_JOBS_TO_EXTEND_LOCKS = "messaging.bullmq.worker.jobs_to_extend_locks";

  // Path: model/attributes/messaging/messaging__bullmq__worker__name.json
  /**
   * The name that the user gives to the BullMQ Worker in its options.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "email-worker"
   */
  public static final String MESSAGING_BULLMQ_WORKER_NAME = "messaging.bullmq.worker.name";

  // Path: model/attributes/messaging/messaging__bullmq__worker__rate_limit.json
  /**
   * The time in milliseconds for which Worker.rateLimit() rate-limits the BullMQ Worker.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 5000
   */
  public static final String MESSAGING_BULLMQ_WORKER_RATE_LIMIT = "messaging.bullmq.worker.rate_limit";

  // Path: model/attributes/messaging/messaging__bullmq__worker__stalled_jobs.json
  /**
   * The IDs of the stalled BullMQ jobs that the Worker moved back to the wait state.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["1","2"]
   */
  public static final String MESSAGING_BULLMQ_WORKER_STALLED_JOBS = "messaging.bullmq.worker.stalled_jobs";

  // Path: model/attributes/messaging/messaging__client__id.json
  /**
   * A unique identifier for the client that consumes or produces a message.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "client-5"<br>
   * Example: "myhost@8742@s8083jm"
   */
  public static final String MESSAGING_CLIENT_ID = "messaging.client.id";

  // Path: model/attributes/messaging/messaging__conversation_id.json
  /**
   * The conversation ID identifying the conversation to which the message belongs, represented as a string. Sometimes called "Correlation ID".
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: messaging.message.conversation_id<br>
   * Example: "MyConversationId"
   *
   * @deprecated Use {@link #MESSAGING_MESSAGE_CONVERSATION_ID} (messaging.message.conversation_id) instead - This attribute is being deprecated in favor of messaging.message.conversation_id.
   */
  @Deprecated
  public static final String MESSAGING_CONVERSATION_ID = "messaging.conversation_id";

  // Path: model/attributes/messaging/messaging__destination.json
  /**
   * The message destination name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: messaging.destination.name, sentry.messaging.destination.name<br>
   * Example: "BestTopic"
   *
   * @deprecated Use {@link #MESSAGING_DESTINATION_NAME} (messaging.destination.name) instead - This attribute is being deprecated in favor of messaging.destination.name, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String MESSAGING_DESTINATION = "messaging.destination";

  // Path: model/attributes/messaging/messaging__destination__connection.json
  /**
   * The message destination connection.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "BestTopic"
   */
  public static final String MESSAGING_DESTINATION_CONNECTION = "messaging.destination.connection";

  // Path: model/attributes/messaging/messaging__destination__name.json
  /**
   * The message destination name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: messaging.destination, sentry.messaging.destination.name<br>
   * Example: "BestTopic"
   */
  public static final String MESSAGING_DESTINATION_NAME = "messaging.destination.name";

  // Path: model/attributes/messaging/messaging__destination__partition__id.json
  /**
   * The identifier of the partition messages are sent to or received from, unique within the messaging.destination.name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "1"
   */
  public static final String MESSAGING_DESTINATION_PARTITION_ID = "messaging.destination.partition.id";

  // Path: model/attributes/messaging/messaging__destination_kind.json
  /**
   * The kind of message destination.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "topic"
   *
   * @deprecated No replacement at this time - Deprecated from OTEL, which now models the destination kind via messaging.operation.type and messaging.destination.name.
   */
  @Deprecated
  public static final String MESSAGING_DESTINATION_KIND = "messaging.destination_kind";

  // Path: model/attributes/messaging/messaging__kafka__message__key.json
  /**
   * Message keys in Kafka are used for grouping alike messages to ensure they're processed on the same partition. They differ from messaging.message.id in that they're not unique. If the key is null, the attribute MUST NOT be set.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "myKey"
   */
  public static final String MESSAGING_KAFKA_MESSAGE_KEY = "messaging.kafka.message.key";

  // Path: model/attributes/messaging/messaging__kafka__message__tombstone.json
  /**
   * A boolean that is true if the message is a tombstone.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String MESSAGING_KAFKA_MESSAGE_TOMBSTONE = "messaging.kafka.message.tombstone";

  // Path: model/attributes/messaging/messaging__kafka__offset.json
  /**
   * The offset of a record in the corresponding Kafka partition.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 42
   */
  public static final String MESSAGING_KAFKA_OFFSET = "messaging.kafka.offset";

  // Path: model/attributes/messaging/messaging__message__body__size.json
  /**
   * The size of the message body in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 839
   */
  public static final String MESSAGING_MESSAGE_BODY_SIZE = "messaging.message.body.size";

  // Path: model/attributes/messaging/messaging__message__conversation_id.json
  /**
   * The conversation ID identifying the conversation to which the message belongs, represented as a string. Sometimes called "Correlation ID".
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: messaging.conversation_id<br>
   * Example: "MyConversationId"
   */
  public static final String MESSAGING_MESSAGE_CONVERSATION_ID = "messaging.message.conversation_id";

  // Path: model/attributes/messaging/messaging__message__envelope__size.json
  /**
   * The size of the message body and metadata in bytes.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 1045
   */
  public static final String MESSAGING_MESSAGE_ENVELOPE_SIZE = "messaging.message.envelope.size";

  // Path: model/attributes/messaging/messaging__message__id.json
  /**
   * A value used by the messaging system as an identifier for the message, represented as a string.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: messaging.message_id, sentry.messaging.message.id<br>
   * Example: "f47ac10b58cc4372a5670e02b2c3d479"
   */
  public static final String MESSAGING_MESSAGE_ID = "messaging.message.id";

  // Path: model/attributes/messaging/messaging__message__receive__latency.json
  /**
   * The latency between when the message was published and received.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1732847252
   */
  public static final String MESSAGING_MESSAGE_RECEIVE_LATENCY = "messaging.message.receive.latency";

  // Path: model/attributes/messaging/messaging__message__retry__count.json
  /**
   * The amount of attempts to send the message.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 2
   */
  public static final String MESSAGING_MESSAGE_RETRY_COUNT = "messaging.message.retry.count";

  // Path: model/attributes/messaging/messaging__message__system.json
  /**
   * The messaging system as identified by the client instrumentation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: messaging.system<br>
   * Example: "huey"
   *
   * @deprecated Use {@link #MESSAGING_SYSTEM} (messaging.system) instead - The correct name of this attribute is messaging.system
   */
  @Deprecated
  public static final String MESSAGING_MESSAGE_SYSTEM = "messaging.message.system";

  // Path: model/attributes/messaging/messaging__message_id.json
  /**
   * A value used by the messaging system as an identifier for the message, represented as a string.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: messaging.message.id, sentry.messaging.message.id<br>
   * Example: "452a7c7c7c7048c2f887f0e7"
   *
   * @deprecated Use {@link #MESSAGING_MESSAGE_ID} (messaging.message.id) instead - This attribute is being deprecated in favor of messaging.message.id.
   */
  @Deprecated
  public static final String _MESSAGING_MESSAGE_ID = "messaging.message_id";

  // Path: model/attributes/messaging/messaging__operation.json
  /**
   * The name of the messaging operation being performed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: messaging.operation.name<br>
   * Example: "publish"
   *
   * @deprecated Use {@link #MESSAGING_OPERATION_NAME} (messaging.operation.name) instead - This attribute is being deprecated in favor of messaging.operation.name.
   */
  @Deprecated
  public static final String MESSAGING_OPERATION = "messaging.operation";

  // Path: model/attributes/messaging/messaging__operation__name.json
  /**
   * The name of the messaging operation being performed
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: messaging.operation<br>
   * Example: "send"
   */
  public static final String MESSAGING_OPERATION_NAME = "messaging.operation.name";

  // Path: model/attributes/messaging/messaging__operation__type.json
  /**
   * A string identifying the type of the messaging operation
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "create"
   */
  public static final String MESSAGING_OPERATION_TYPE = "messaging.operation.type";

  // Path: model/attributes/messaging/messaging__protocol.json
  /**
   * OSI application layer or non-OSI equivalent.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: network.protocol.name, net.protocol.name<br>
   * Example: "AMQP"
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_NAME} (network.protocol.name) instead - This attribute is being deprecated in favor of network.protocol.name.
   */
  @Deprecated
  public static final String MESSAGING_PROTOCOL = "messaging.protocol";

  // Path: model/attributes/messaging/messaging__protocol_version.json
  /**
   * The actual version of the protocol used for network communication.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: network.protocol.version, http.flavor, net.protocol.version<br>
   * Example: "0.9.1"
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_VERSION} (network.protocol.version) instead - This attribute is being deprecated in favor of network.protocol.version.
   */
  @Deprecated
  public static final String MESSAGING_PROTOCOL_VERSION = "messaging.protocol_version";

  // Path: model/attributes/messaging/messaging__rabbitmq__destination__routing_key.json
  /**
   * RabbitMQ message routing key.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: messaging.rabbitmq.routing_key<br>
   * Example: "myKey"
   */
  public static final String MESSAGING_RABBITMQ_DESTINATION_ROUTING_KEY = "messaging.rabbitmq.destination.routing_key";

  // Path: model/attributes/messaging/messaging__rabbitmq__routing_key.json
  /**
   * RabbitMQ message routing key.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: messaging.rabbitmq.destination.routing_key<br>
   * Example: "myKey"
   *
   * @deprecated Use {@link #MESSAGING_RABBITMQ_DESTINATION_ROUTING_KEY} (messaging.rabbitmq.destination.routing_key) instead - This attribute is being deprecated in favor of messaging.rabbitmq.destination.routing_key.
   */
  @Deprecated
  public static final String MESSAGING_RABBITMQ_ROUTING_KEY = "messaging.rabbitmq.routing_key";

  // Path: model/attributes/messaging/messaging__system.json
  /**
   * The messaging system as identified by the client instrumentation.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: messaging.message.system<br>
   * Example: "activemq"
   */
  public static final String MESSAGING_SYSTEM = "messaging.system";

  // Path: model/attributes/messaging/messaging__url.json
  /**
   * The connection string of the messaging broker.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: url.full, http.url, url, aws.request.url, sentry.request.url<br>
   * Example: "amqp://guest:guest@localhost:5672"
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead - This attribute is being deprecated in favor of url.full.
   */
  @Deprecated
  public static final String MESSAGING_URL = "messaging.url";

  // Path: model/attributes/method.json
  /**
   * The HTTP method used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.request.method, http.request_method, http.method, sentry.request.method<br>
   * Example: "GET"
   *
   * @deprecated Use {@link #HTTP_REQUEST_METHOD} (http.request.method) instead
   */
  @Deprecated
  public static final String METHOD = "method";

  // Path: model/attributes/middleware/middleware__name.json
  /**
   * The name of the middleware.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: django.middleware_name, starlite.middleware_name, litestar.middleware_name, starlette.middleware_name<br>
   * Example: "AuthenticationMiddleware"
   */
  public static final String MIDDLEWARE_NAME = "middleware.name";

  // Path: model/attributes/navigation/navigation__origin.json
  /**
   * The origin of the navigation (usually client side router navigations). Should preferably be a parameterized template (like url.template) or a URL path otherwise.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: router.navigation.origin, sentry.sveltekit.navigation.from<br>
   * Example: "/users/:id"
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_ORIGIN} (router.navigation.origin) instead - Moved to the router.* namespace to separate client-side router navigations from browser navigations.
   */
  @Deprecated
  public static final String NAVIGATION_ORIGIN = "navigation.origin";

  // Path: model/attributes/navigation/navigation__route__id.json
  /**
   * The identifier of the matched client-side route, as assigned by the routing framework (e.g., vue-router name, react-router id).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: router.navigation.route.id<br>
   * Example: "AboutView"
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_ROUTE_ID} (router.navigation.route.id) instead - Moved to the router.* namespace to separate client-side router navigations from browser navigations.
   */
  @Deprecated
  public static final String NAVIGATION_ROUTE_ID = "navigation.route.id";

  // Path: model/attributes/navigation/navigation__type.json
  /**
   * The type of navigation done by a client-side router.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: router.navigation.type, sentry.sveltekit.navigation.type<br>
   * Example: "router.push"
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_TYPE} (router.navigation.type) instead - Moved to the router.* namespace to separate client-side router navigations from browser navigations.
   */
  @Deprecated
  public static final String NAVIGATION_TYPE = "navigation.type";

  // Path: model/attributes/nel/nel__elapsed_time.json
  /**
   * The elapsed number of milliseconds between the start of the resource fetch and when it was completed or aborted by the user agent.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 100
   */
  public static final String NEL_ELAPSED_TIME = "nel.elapsed_time";

  // Path: model/attributes/nel/nel__phase.json
  /**
   * If request failed, the phase of its network error. If request succeeded, "application".
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "application"
   */
  public static final String NEL_PHASE = "nel.phase";

  // Path: model/attributes/nel/nel__referrer.json
  /**
   * request's referrer, as determined by the referrer policy associated with its client.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "https://example.com/foo?bar=baz"
   */
  public static final String NEL_REFERRER = "nel.referrer";

  // Path: model/attributes/nel/nel__sampling_fraction.json
  /**
   * The sampling fraction used to determine if the request should be sampled.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: nel.sampling_function<br>
   * Example: 0.5
   */
  public static final String NEL_SAMPLING_FRACTION = "nel.sampling_fraction";

  // Path: model/attributes/nel/nel__sampling_function.json
  /**
   * The sampling function used to determine if the request should be sampled.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: nel.sampling_fraction<br>
   * Example: 0.5
   *
   * @deprecated Use {@link #NEL_SAMPLING_FRACTION} (nel.sampling_fraction) instead - The correct name of this attribute is nel.sampling_fraction
   */
  @Deprecated
  public static final String NEL_SAMPLING_FUNCTION = "nel.sampling_function";

  // Path: model/attributes/nel/nel__type.json
  /**
   * If request failed, the type of its network error. If request succeeded, "ok".
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "dns.unreachable"
   */
  public static final String NEL_TYPE = "nel.type";

  // Path: model/attributes/net/net__host__ip.json
  /**
   * Local address of the network connection - IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.local.address, net.sock.host.addr<br>
   * Example: "192.168.0.1"
   *
   * @deprecated Use {@link #NETWORK_LOCAL_ADDRESS} (network.local.address) instead
   */
  @Deprecated
  public static final String NET_HOST_IP = "net.host.ip";

  // Path: model/attributes/net/net__host__name.json
  /**
   * Server domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: address, server.address, http.server_name, http.host, server_name, net.peer.name<br>
   * Example: "example.com"
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead
   */
  @Deprecated
  public static final String NET_HOST_NAME = "net.host.name";

  // Path: model/attributes/net/net__host__port.json
  /**
   * Server port number.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: server.port, port<br>
   * Example: 1337
   *
   * @deprecated Use {@link #SERVER_PORT} (server.port) instead
   */
  @Deprecated
  public static final String NET_HOST_PORT = "net.host.port";

  // Path: model/attributes/net/net__peer__ip.json
  /**
   * Peer address of the network connection - IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.peer.address, net.sock.peer.addr, server.socket.address<br>
   * Example: "192.168.0.1"
   *
   * @deprecated Use {@link #NETWORK_PEER_ADDRESS} (network.peer.address) instead
   */
  @Deprecated
  public static final String NET_PEER_IP = "net.peer.ip";

  // Path: model/attributes/net/net__peer__name.json
  /**
   * Server domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: address, server.address, http.server_name, net.host.name, http.host, server_name<br>
   * Example: "example.com"
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead - Deprecated, use server.address on client spans and client.address on server spans.
   */
  @Deprecated
  public static final String NET_PEER_NAME = "net.peer.name";

  // Path: model/attributes/net/net__peer__port.json
  /**
   * Peer port number.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 1337
   *
   * @deprecated Use {@link #SERVER_PORT} (server.port) instead - Deprecated, use server.port on client spans and client.port on server spans.
   */
  @Deprecated
  public static final String NET_PEER_PORT = "net.peer.port";

  // Path: model/attributes/net/net__protocol__name.json
  /**
   * OSI application layer or non-OSI equivalent.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.protocol.name, messaging.protocol<br>
   * Example: "http"
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_NAME} (network.protocol.name) instead
   */
  @Deprecated
  public static final String NET_PROTOCOL_NAME = "net.protocol.name";

  // Path: model/attributes/net/net__protocol__version.json
  /**
   * The actual version of the protocol used for network communication.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.protocol.version, http.flavor, messaging.protocol_version<br>
   * Example: "1.1"
   *
   * @deprecated Use {@link #NETWORK_PROTOCOL_VERSION} (network.protocol.version) instead
   */
  @Deprecated
  public static final String NET_PROTOCOL_VERSION = "net.protocol.version";

  // Path: model/attributes/net/net__sock__family.json
  /**
   * OSI transport and network layer
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "inet"
   *
   * @deprecated Use {@link #NETWORK_TRANSPORT} (network.transport) instead - Deprecated, use network.transport and network.type.
   */
  @Deprecated
  public static final String NET_SOCK_FAMILY = "net.sock.family";

  // Path: model/attributes/net/net__sock__host__addr.json
  /**
   * Local address of the network connection mapping to Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.local.address, net.host.ip<br>
   * Example: "/var/my.sock"
   *
   * @deprecated Use {@link #NETWORK_LOCAL_ADDRESS} (network.local.address) instead
   */
  @Deprecated
  public static final String NET_SOCK_HOST_ADDR = "net.sock.host.addr";

  // Path: model/attributes/net/net__sock__host__port.json
  /**
   * Local port number of the network connection.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.local.port<br>
   * Example: 8080
   *
   * @deprecated Use {@link #NETWORK_LOCAL_PORT} (network.local.port) instead
   */
  @Deprecated
  public static final String NET_SOCK_HOST_PORT = "net.sock.host.port";

  // Path: model/attributes/net/net__sock__peer__addr.json
  /**
   * Peer address of the network connection - IP address
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.peer.address, net.peer.ip, server.socket.address<br>
   * Example: "192.168.0.1"
   *
   * @deprecated Use {@link #NETWORK_PEER_ADDRESS} (network.peer.address) instead
   */
  @Deprecated
  public static final String NET_SOCK_PEER_ADDR = "net.sock.peer.addr";

  // Path: model/attributes/net/net__sock__peer__name.json
  /**
   * Peer address of the network connection - Unix domain socket name
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "/var/my.sock"
   *
   * @deprecated No replacement at this time - Deprecated from OTEL, no replacement at this time
   */
  @Deprecated
  public static final String NET_SOCK_PEER_NAME = "net.sock.peer.name";

  // Path: model/attributes/net/net__sock__peer__port.json
  /**
   * Peer port number of the network connection.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.peer.port<br>
   * Example: 8080
   *
   * @deprecated Use {@link #NETWORK_PEER_PORT} (network.peer.port) instead
   */
  @Deprecated
  public static final String NET_SOCK_PEER_PORT = "net.sock.peer.port";

  // Path: model/attributes/net/net__transport.json
  /**
   * OSI transport layer or inter-process communication method.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: network.transport<br>
   * Example: "tcp"
   *
   * @deprecated Use {@link #NETWORK_TRANSPORT} (network.transport) instead - This attribute is being deprecated in favor of network.transport. The values change from ip_tcp and ip_udp to tcp and udp, so the old value cannot be copied over.
   */
  @Deprecated
  public static final String NET_TRANSPORT = "net.transport";

  // Path: model/attributes/network/network__connection__effective_type.json
  /**
   * Specifies the effective type of the current connection (e.g. slow-2g, 2g, 3g, 4g).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: effectiveConnectionType<br>
   * Example: "4g"
   */
  public static final String NETWORK_CONNECTION_EFFECTIVE_TYPE = "network.connection.effective_type";

  // Path: model/attributes/network/network__connection__rtt.json
  /**
   * Specifies the estimated effective round-trip time of the current connection, in milliseconds.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: connection.rtt<br>
   * Example: 100
   */
  public static final String NETWORK_CONNECTION_RTT = "network.connection.rtt";

  // Path: model/attributes/network/network__connection__type.json
  /**
   * Specifies the type of the current connection (e.g. wifi, ethernet, cellular , etc).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: device.connection_type, connectionType<br>
   * Example: "wifi"
   */
  public static final String NETWORK_CONNECTION_TYPE = "network.connection.type";

  // Path: model/attributes/network/network__local__address.json
  /**
   * Local address of the network connection - IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: net.host.ip, net.sock.host.addr<br>
   * Example: "10.1.2.80"<br>
   * Example: "/var/run/my.sock"
   */
  public static final String NETWORK_LOCAL_ADDRESS = "network.local.address";

  // Path: model/attributes/network/network__local__port.json
  /**
   * Local port number of the network connection.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: net.sock.host.port<br>
   * Example: 65400
   */
  public static final String NETWORK_LOCAL_PORT = "network.local.port";

  // Path: model/attributes/network/network__peer__address.json
  /**
   * Peer address of the network connection - IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: net.peer.ip, net.sock.peer.addr, server.socket.address<br>
   * Example: "10.1.2.80"
   */
  public static final String NETWORK_PEER_ADDRESS = "network.peer.address";

  // Path: model/attributes/network/network__peer__port.json
  /**
   * Peer port number of the network connection.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: net.sock.peer.port<br>
   * Example: 65400
   */
  public static final String NETWORK_PEER_PORT = "network.peer.port";

  // Path: model/attributes/network/network__protocol__name.json
  /**
   * OSI application layer or non-OSI equivalent.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: net.protocol.name, messaging.protocol<br>
   * Example: "http"
   */
  public static final String NETWORK_PROTOCOL_NAME = "network.protocol.name";

  // Path: model/attributes/network/network__protocol__version.json
  /**
   * The actual version of the protocol used for network communication.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.flavor, net.protocol.version, messaging.protocol_version<br>
   * Example: "1.1"
   */
  public static final String NETWORK_PROTOCOL_VERSION = "network.protocol.version";

  // Path: model/attributes/network/network__transport.json
  /**
   * OSI transport layer or inter-process communication method.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: net.transport<br>
   * Example: "tcp"
   */
  public static final String NETWORK_TRANSPORT = "network.transport";

  // Path: model/attributes/network/network__type.json
  /**
   * OSI network layer or non-OSI equivalent.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "ipv4"
   */
  public static final String NETWORK_TYPE = "network.type";

  // Path: model/attributes/os/os__build.json
  /**
   * The build ID of the operating system.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: os.build_id<br>
   * Example: "1234567890"
   *
   * @deprecated Use {@link #OS_BUILD_ID} (os.build_id) instead
   */
  @Deprecated
  public static final String OS_BUILD = "os.build";

  // Path: model/attributes/os/os__build_id.json
  /**
   * The build ID of the operating system.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: os.build<br>
   * Example: "1234567890"
   */
  public static final String OS_BUILD_ID = "os.build_id";

  // Path: model/attributes/os/os__description.json
  /**
   * Human readable (not intended to be parsed) OS version information, like e.g. reported by ver or lsb_release -a commands.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "Ubuntu 18.04.1 LTS"
   */
  public static final String OS_DESCRIPTION = "os.description";

  // Path: model/attributes/os/os__kernel_version.json
  /**
   * An independent kernel version string. Typically the entire output of the `uname` syscall.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "20.2.0"
   */
  public static final String OS_KERNEL_VERSION = "os.kernel_version";

  // Path: model/attributes/os/os__name.json
  /**
   * Human readable operating system name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: sentry.os.name<br>
   * Example: "Ubuntu"
   */
  public static final String OS_NAME = "os.name";

  // Path: model/attributes/os/os__raw_description.json
  /**
   * An unprocessed description string obtained by the operating system. For some well-known runtimes, Sentry will attempt to parse `name` and `version` from this string, if they are not explicitly given.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Ubuntu 22.04.4 LTS (Jammy Jellyfish)"
   */
  public static final String OS_RAW_DESCRIPTION = "os.raw_description";

  // Path: model/attributes/os/os__rooted.json
  /**
   * Whether the operating system has been jailbroken or rooted.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.os.rooted<br>
   * Example: true
   */
  public static final String OS_ROOTED = "os.rooted";

  // Path: model/attributes/os/os__theme.json
  /**
   * Whether the OS runs in dark mode or light mode.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "dark"
   */
  public static final String OS_THEME = "os.theme";

  // Path: model/attributes/os/os__type.json
  /**
   * The operating system type.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "linux"
   */
  public static final String OS_TYPE = "os.type";

  // Path: model/attributes/os/os__version.json
  /**
   * The version of the operating system.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "18.04.2"
   */
  public static final String OS_VERSION = "os.version";

  // Path: model/attributes/otel/otel__kind.json
  /**
   * The span kind (https://opentelemetry.io/docs/concepts/signals/traces/#span-kind). Deprecated, use `sentry.kind` instead.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.kind<br>
   * Example: "SERVER"
   *
   * @deprecated Use {@link #SENTRY_KIND} (sentry.kind) instead - Deprecated in favor of sentry.kind
   */
  @Deprecated
  public static final String OTEL_KIND = "otel.kind";

  // Path: model/attributes/otel/otel__scope__name.json
  /**
   * The name of the instrumentation scope - (InstrumentationScope.Name in OTLP).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "io.opentelemetry.contrib.mongodb"
   */
  public static final String OTEL_SCOPE_NAME = "otel.scope.name";

  // Path: model/attributes/otel/otel__scope__version.json
  /**
   * The version of the instrumentation scope - (InstrumentationScope.Version in OTLP).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "2.4.5"
   */
  public static final String OTEL_SCOPE_VERSION = "otel.scope.version";

  // Path: model/attributes/otel/otel__status_code.json
  /**
   * Name of the code, either “OK” or “ERROR”. MUST NOT be set if the status code is UNSET.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "OK"
   */
  public static final String OTEL_STATUS_CODE = "otel.status_code";

  // Path: model/attributes/otel/otel__status_description.json
  /**
   * Description of the Status if it has a value, otherwise not set.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "resource not found"
   */
  public static final String OTEL_STATUS_DESCRIPTION = "otel.status_description";

  // Path: model/attributes/page/page__server_rendering__age.json
  /**
   * Set on a pageload span. The time in seconds from the start of the server render of the reused part of the page to the start of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0<br>
   * Example: 2520<br>
   * Example: 259200
   */
  public static final String PAGE_SERVER_RENDERING_AGE = "page.server_rendering.age";

  // Path: model/attributes/page/page__server_rendering__type.json
  /**
   * Set on a pageload span. Describes how the server rendered the content of the page: to reuse it for other requests, only for this request, or a mix of both.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `static` - The server rendered the whole page to reuse it for other requests, for example a page from the build, a Next.js ISR page, or a Nuxt `swr` route.<br>
   * - `partially_static` - The server reuses a static part of the page, and renders the other parts for this request in the same response (Next.js Partial Prerendering).<br>
   * - `dynamic` - The server rendered the whole page only for this request. Set only when the SDK knows that the server reused no part of the page. If the SDK cannot tell `dynamic` from `partially_static`, it leaves the attribute unset.<br>
   * Example: "static"<br>
   * Example: "partially_static"<br>
   * Example: "dynamic"
   */
  public static final String PAGE_SERVER_RENDERING_TYPE = "page.server_rendering.type";

  // Path: model/attributes/params/params__[key].json
  /**
   * Decoded parameters extracted from a URL path. Usually added by client-side routing frameworks like vue-router.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Aliases: url.path.parameter.&lt;key&gt;, url.path.params.&lt;key&gt;<br>
   * Example: "params.id='123'"
   */
  public static final String PARAMS_KEY = "params.<key>";

  /**
   * Base key for {@link #PARAMS_KEY}. Use with a dynamic suffix, e.g. {@code PARAMS_KEY_BASE + "." + key}.
   */
  public static final String PARAMS_KEY_BASE = "params";

  // Path: model/attributes/performance/performance__activationStart.json
  /**
   * The time between initiating a navigation to a page and the browser activating the page
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.performance.navigation.activation_start<br>
   * Example: 1.983
   *
   * @deprecated Use {@link #BROWSER_PERFORMANCE_NAVIGATION_ACTIVATION_START} (browser.performance.navigation.activation_start) instead - The activationStart is now recorded as the browser.performance.navigation.activation_start attribute.
   */
  @Deprecated
  public static final String PERFORMANCE_ACTIVATIONSTART = "performance.activationStart";

  // Path: model/attributes/performance/performance__timeOrigin.json
  /**
   * The browser's performance.timeOrigin timestamp representing the time when the pageload was initiated
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.performance.time_origin<br>
   * Example: 1776185678.886
   *
   * @deprecated Use {@link #BROWSER_PERFORMANCE_TIME_ORIGIN} (browser.performance.time_origin) instead - The timeOrigin is now recorded as the browser.performance.time_origin attribute.
   */
  @Deprecated
  public static final String PERFORMANCE_TIMEORIGIN = "performance.timeOrigin";

  // Path: model/attributes/port.json
  /**
   * The destination port for a TCP connection.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: server.port, net.host.port<br>
   * Example: 1337
   *
   * @deprecated Use {@link #SERVER_PORT} (server.port) instead - Old namespace-less attribute, to be replaced with server.port for span-first future
   */
  @Deprecated
  public static final String PORT = "port";

  // Path: model/attributes/previous_route.json
  /**
   * Also used by mobile SDKs to indicate the previous route in the application.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "HomeScreen"
   */
  public static final String PREVIOUS_ROUTE = "previous_route";

  // Path: model/attributes/process/process__command_args.json
  /**
   * All the command arguments (including the command/executable itself) as received by the process.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["cmd/otecol","--config=config.yaml"]
   */
  public static final String PROCESS_COMMAND_ARGS = "process.command_args";

  // Path: model/attributes/process/process__executable__name.json
  /**
   * The name of the executable that started the process.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "getsentry"
   */
  public static final String PROCESS_EXECUTABLE_NAME = "process.executable.name";

  // Path: model/attributes/process/process__pid.json
  /**
   * The process ID of the running process.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: subprocess.pid<br>
   * Example: 12345
   */
  public static final String PROCESS_PID = "process.pid";

  // Path: model/attributes/process/process__runtime__description.json
  /**
   * An additional description about the runtime of the process, for example a specific vendor customization of the runtime environment. Equivalent to `raw_description` in the Sentry runtime context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: runtime.raw_description<br>
   * Example: "Eclipse OpenJ9 VM openj9-0.21.0"
   */
  public static final String PROCESS_RUNTIME_DESCRIPTION = "process.runtime.description";

  // Path: model/attributes/process/process__runtime__elixir__memory__type.json
  /**
   * The kind of BEAM memory a measurement covers: processes, atom, binary, code, ets, or other for the rest of the VM total.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "processes"<br>
   * Example: "binary"<br>
   * Example: "other"
   */
  public static final String PROCESS_RUNTIME_ELIXIR_MEMORY_TYPE = "process.runtime.elixir.memory.type";

  // Path: model/attributes/process/process__runtime__elixir__run_queue__type.json
  /**
   * The kind of BEAM run queue a measurement covers: cpu for the normal and dirty CPU scheduler run queues, io for the dirty IO run queue.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "cpu"<br>
   * Example: "io"
   */
  public static final String PROCESS_RUNTIME_ELIXIR_RUN_QUEUE_TYPE = "process.runtime.elixir.run_queue.type";

  // Path: model/attributes/process/process__runtime__engine__name.json
  /**
   * The name of the runtime engine.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "v8"
   */
  public static final String PROCESS_RUNTIME_ENGINE_NAME = "process.runtime.engine.name";

  // Path: model/attributes/process/process__runtime__engine__version.json
  /**
   * The version of the runtime engine.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "12.9.202.13-rusty"
   */
  public static final String PROCESS_RUNTIME_ENGINE_VERSION = "process.runtime.engine.version";

  // Path: model/attributes/process/process__runtime__name.json
  /**
   * The name of the runtime. Equivalent to `name` in the Sentry runtime context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: runtime.name, sentry.runtime.name<br>
   * Example: "node"
   */
  public static final String PROCESS_RUNTIME_NAME = "process.runtime.name";

  // Path: model/attributes/process/process__runtime__version.json
  /**
   * The version of the runtime of this process, as returned by the runtime without modification. Equivalent to `version` in the Sentry runtime context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: runtime.version<br>
   * Example: "18.04.2"
   */
  public static final String PROCESS_RUNTIME_VERSION = "process.runtime.version";

  // Path: model/attributes/profile_id.json
  /**
   * The ID of the Sentry profile the span is associated with. This is only meaningful for transaction-based profiling.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.profile_id<br>
   * Example: "123e4567e89b12d3a456426614174000"
   *
   * @deprecated Use {@link #SENTRY_PROFILE_ID} (sentry.profile_id) instead
   */
  @Deprecated
  public static final String PROFILE_ID = "profile_id";

  // Path: model/attributes/query/query__[key].json
  /**
   * An item in a query string. Usually added by client-side routing frameworks like vue-router.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "query.id='123'"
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

  // Path: model/attributes/query.json
  /**
   * The database query being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: db.query.text, db.statement<br>
   * Example: "SELECT * FROM users WHERE id = $1"
   *
   * @deprecated Use {@link #DB_QUERY_TEXT} (db.query.text) instead - While this attribute never specifically required parameterization, the replacement, db.query.text, does.
   */
  @Deprecated
  public static final String QUERY = "query";

  // Path: model/attributes/react/react__version.json
  /**
   * The version of the React framework
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "18.2.0"
   */
  public static final String REACT_VERSION = "react.version";

  // Path: model/attributes/react_native/react_native__architecture.json
  /**
   * The React Native architecture the app is running on. `new` for the New Architecture, where native modules are resolved as TurboModules through `TurboModuleRegistry`, `legacy` for the Old Architecture bridge.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: turbo_module.arch<br>
   * Example: "new"<br>
   * Example: "legacy"
   */
  public static final String REACT_NATIVE_ARCHITECTURE = "react_native.architecture";

  // Path: model/attributes/react_native/react_native__module__call__count.json
  /**
   * The number of native module calls observed during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: turbo_module.total_call_count, turbo_modules.total_call_count<br>
   * Example: 42
   */
  public static final String REACT_NATIVE_MODULE_CALL_COUNT = "react_native.module.call.count";

  // Path: model/attributes/react_native/react_native__module__call__distinct_count.json
  /**
   * The number of distinct native module and method pairs called during the lifetime of the span. Useful as a cardinality signal when the per-method breakdown has been truncated.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: turbo_module.unique_methods, turbo_modules.unique_methods<br>
   * Example: 7
   */
  public static final String REACT_NATIVE_MODULE_CALL_DISTINCT_COUNT = "react_native.module.call.distinct_count";

  // Path: model/attributes/react_native/react_native__module__duration__max.json
  /**
   * The duration of the slowest single native module call observed during the lifetime of the span, in milliseconds.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 512.5
   */
  public static final String REACT_NATIVE_MODULE_DURATION_MAX = "react_native.module.duration.max";

  // Path: model/attributes/react_native/react_native__module__duration__total.json
  /**
   * The combined wall-clock duration of all native module calls observed during the lifetime of the span, in milliseconds. Calls overlap, so this can exceed the span duration.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: turbo_module.total_duration_ms, turbo_modules.total_duration_ms<br>
   * Example: 128.45
   */
  public static final String REACT_NATIVE_MODULE_DURATION_TOTAL = "react_native.module.duration.total";

  // Path: model/attributes/react_native/react_native__module__error__count.json
  /**
   * The number of native module calls that failed during the lifetime of the span. A call counts as failed when it threw, rejected, or — on the Old Architecture bridge only — invoked its failure callback.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: turbo_module.total_error_count, turbo_modules.total_error_count<br>
   * Example: 2
   */
  public static final String REACT_NATIVE_MODULE_ERROR_COUNT = "react_native.module.error.count";

  // Path: model/attributes/react_native/react_native__module__kind.json
  /**
   * Whether the native module call completed synchronously or reported completion later through a Promise or a callback. One of `sync` or `async`.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "sync"<br>
   * Example: "async"
   */
  public static final String REACT_NATIVE_MODULE_KIND = "react_native.module.kind";

  // Path: model/attributes/react_native/react_native__module__method.json
  /**
   * The name of the native module method that was called.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Native module and method names are app-defined identifiers, but scrubbing them would make the call attribution unusable<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: turbo_module.method<br>
   * Example: "getUniqueId"
   */
  public static final String REACT_NATIVE_MODULE_METHOD = "react_native.module.method";

  // Path: model/attributes/react_native/react_native__module__name.json
  /**
   * The name of the native module the call was dispatched to. On the New Architecture this is the TurboModule name, on the Old Architecture the `NativeModules` key.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Native module and method names are app-defined identifiers, but scrubbing them would make the call attribution unusable<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: turbo_module.name<br>
   * Example: "RNDeviceInfo"
   */
  public static final String REACT_NATIVE_MODULE_NAME = "react_native.module.name";

  // Path: model/attributes/react_native/react_native__module__top__duration.json
  /**
   * The total duration attributed to `react_native.module.top.name`, in milliseconds.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: turbo_module.top_module_duration_ms<br>
   * Example: 87.25
   */
  public static final String REACT_NATIVE_MODULE_TOP_DURATION = "react_native.module.top.duration";

  // Path: model/attributes/react_native/react_native__module__top__name.json
  /**
   * The native module and method that accounted for the most total duration during the lifetime of the span, formatted as `&lt;module&gt;.&lt;method&gt;`.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Native module and method names are app-defined identifiers, but scrubbing them would make the call attribution unusable<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: turbo_module.top_module<br>
   * Example: "RNDeviceInfo.getUniqueId"
   */
  public static final String REACT_NATIVE_MODULE_TOP_NAME = "react_native.module.top.name";

  // Path: model/attributes/redis/redis__command.json
  /**
   * The name of the Redis operation being executed.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: cloudflare.d1.query_type, db.operation.name, db.operation<br>
   * Example: "SELECT"
   *
   * @deprecated Use {@link #DB_OPERATION_NAME} (db.operation.name) instead
   */
  @Deprecated
  public static final String REDIS_COMMAND = "redis.command";

  // Path: model/attributes/redis/redis__key.json
  /**
   * The key the Redis command is operating on.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: db.redis.key<br>
   * Example: "user:2047:city"
   *
   * @deprecated Use {@link #DB_REDIS_KEY} (db.redis.key) instead - This attribute is being deprecated in favor of db.redis.key, which is the preferred replacement.
   */
  @Deprecated
  public static final String REDIS_KEY = "redis.key";

  // Path: model/attributes/release.json
  /**
   * The sentry release.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.release<br>
   * Example: "production"
   *
   * @deprecated Use {@link #SENTRY_RELEASE} (sentry.release) instead
   */
  @Deprecated
  public static final String RELEASE = "release";

  // Path: model/attributes/remix/remix__action_form_data__[key].json
  /**
   * Remix form data, &lt;key&gt; being the form data key, the value being the form data value.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "http.response.header.text='test'"
   */
  public static final String REMIX_ACTION_FORM_DATA_KEY = "remix.action_form_data.<key>";

  /**
   * Base key for {@link #REMIX_ACTION_FORM_DATA_KEY}. Use with a dynamic suffix, e.g. {@code REMIX_ACTION_FORM_DATA_KEY_BASE + "." + key}.
   */
  public static final String REMIX_ACTION_FORM_DATA_KEY_BASE = "remix.action_form_data";

  // Path: model/attributes/replayId.json
  /**
   * The id of the sentry replay.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.replay_id<br>
   * Example: "123e4567e89b12d3a456426614174000"
   *
   * @deprecated Use {@link #SENTRY_REPLAY_ID} (sentry.replay_id) instead
   */
  @Deprecated
  public static final String REPLAYID = "replayId";

  // Path: model/attributes/replay_id.json
  /**
   * The id of the sentry replay.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.replay_id<br>
   * Example: "123e4567e89b12d3a456426614174000"
   *
   * @deprecated Use {@link #SENTRY_REPLAY_ID} (sentry.replay_id) instead
   */
  @Deprecated
  public static final String REPLAY_ID = "replay_id";

  // Path: model/attributes/resource/resource__deployment__environment.json
  /**
   * The software deployment environment name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "production"
   *
   * @deprecated Use {@link #SENTRY_ENVIRONMENT} (sentry.environment) instead
   */
  @Deprecated
  public static final String RESOURCE_DEPLOYMENT_ENVIRONMENT = "resource.deployment.environment";

  // Path: model/attributes/resource/resource__deployment__environment__name.json
  /**
   * The software deployment environment name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "production"
   *
   * @deprecated Use {@link #SENTRY_ENVIRONMENT} (sentry.environment) instead
   */
  @Deprecated
  public static final String RESOURCE_DEPLOYMENT_ENVIRONMENT_NAME = "resource.deployment.environment.name";

  // Path: model/attributes/resource/resource__render_blocking_status.json
  /**
   * The render blocking status of the resource.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "non-blocking"
   */
  public static final String RESOURCE_RENDER_BLOCKING_STATUS = "resource.render_blocking_status";

  // Path: model/attributes/route.json
  /**
   * The matched route, that is, the path template in the format used by the respective server framework. Also used by mobile SDKs to indicate the current route in the application.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.route<br>
   * Example: "App\\Controller::indexAction"
   *
   * @deprecated Use {@link #HTTP_ROUTE} (http.route) instead
   */
  @Deprecated
  public static final String ROUTE = "route";

  // Path: model/attributes/router/router__navigation__origin.json
  /**
   * The origin of the navigation (usually client side router navigations). Should preferably be a parameterized template (like url.template) or a URL path otherwise.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: navigation.origin, sentry.sveltekit.navigation.from<br>
   * Example: "/users/:id"
   */
  public static final String ROUTER_NAVIGATION_ORIGIN = "router.navigation.origin";

  // Path: model/attributes/router/router__navigation__route__id.json
  /**
   * The identifier of the matched client-side route, as assigned by the routing framework (e.g., vue-router name, react-router id).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: navigation.route.id<br>
   * Example: "AboutView"
   */
  public static final String ROUTER_NAVIGATION_ROUTE_ID = "router.navigation.route.id";

  // Path: model/attributes/router/router__navigation__type.json
  /**
   * The type of navigation done by a client-side router.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: navigation.type, sentry.sveltekit.navigation.type<br>
   * Example: "router.push"
   */
  public static final String ROUTER_NAVIGATION_TYPE = "router.navigation.type";

  // Path: model/attributes/rpc/rpc__grpc__status_code.json
  /**
   * The numeric status code of the gRPC request.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: code, rpc.response.status_code<br>
   * Example: 2
   *
   * @deprecated Use {@link #RPC_RESPONSE_STATUS_CODE} (rpc.response.status_code) instead - Cannot be automatically backfilled due to type mismatch (integer vs string); rpc.grpc.status_code is a numeric gRPC status code while rpc.response.status_code is the string status name.
   */
  @Deprecated
  public static final String RPC_GRPC_STATUS_CODE = "rpc.grpc.status_code";

  // Path: model/attributes/rpc/rpc__method.json
  /**
   * The fully-qualified logical name of the method from the RPC interface perspective.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: aws.operation_name<br>
   * Example: "com.example.ExampleService/exampleMethod"<br>
   * Example: "GetObject"
   */
  public static final String RPC_METHOD = "rpc.method";

  // Path: model/attributes/rpc/rpc__response__status_code.json
  /**
   * Status code of the RPC returned by the RPC server or generated by the client.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: code, rpc.grpc.status_code<br>
   * Example: "DEADLINE_EXCEEDED"
   */
  public static final String RPC_RESPONSE_STATUS_CODE = "rpc.response.status_code";

  // Path: model/attributes/rpc/rpc__service.json
  /**
   * The full (logical) name of the service being called, including its package name, if applicable.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "myService.BestService"<br>
   * Example: "S3"<br>
   * Example: "APIGateway"
   */
  public static final String RPC_SERVICE = "rpc.service";

  // Path: model/attributes/rpc/rpc__system.json
  /**
   * A string identifying the remoting system.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: rpc.system.name<br>
   * Example: "aws-api"
   *
   * @deprecated Use {@link #RPC_SYSTEM_NAME} (rpc.system.name) instead - This attribute is being deprecated in favor of rpc.system.name, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String RPC_SYSTEM = "rpc.system";

  // Path: model/attributes/rpc/rpc__system__name.json
  /**
   * A string identifying the remoting system.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: rpc.system<br>
   * Example: "aws-api"
   */
  public static final String RPC_SYSTEM_NAME = "rpc.system.name";

  // Path: model/attributes/runtime/runtime__build.json
  /**
   * The application build string, when it is separate from the version.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "stable"
   *
   * @deprecated No replacement at this time - The runtime.* namespace is deprecated in favor of process.runtime.*. No direct OTel equivalent exists for this attribute.
   */
  @Deprecated
  public static final String RUNTIME_BUILD = "runtime.build";

  // Path: model/attributes/runtime/runtime__name.json
  /**
   * The name of the runtime. For example node, CPython, or rustc.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: process.runtime.name, sentry.runtime.name<br>
   * Example: "node"
   *
   * @deprecated Use {@link #PROCESS_RUNTIME_NAME} (process.runtime.name) instead - Prefer OTel-aligned process.runtime.name
   */
  @Deprecated
  public static final String RUNTIME_NAME = "runtime.name";

  // Path: model/attributes/runtime/runtime__raw_description.json
  /**
   * Unprocessed description string as obtained from the runtime. Used to extract name and version for well-known runtimes.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: process.runtime.description<br>
   * Example: "Eclipse OpenJ9 VM openj9-0.21.0"
   *
   * @deprecated Use {@link #PROCESS_RUNTIME_DESCRIPTION} (process.runtime.description) instead - Prefer OTel-aligned process.runtime.description
   */
  @Deprecated
  public static final String RUNTIME_RAW_DESCRIPTION = "runtime.raw_description";

  // Path: model/attributes/runtime/runtime__version.json
  /**
   * The version of the runtime.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: process.runtime.version<br>
   * Example: "18.04.2"
   *
   * @deprecated Use {@link #PROCESS_RUNTIME_VERSION} (process.runtime.version) instead - Prefer OTel-aligned process.runtime.version
   */
  @Deprecated
  public static final String RUNTIME_VERSION = "runtime.version";

  // Path: model/attributes/score/score__[key].json
  /**
   * The weighted performance score for a web vital. This is defined as `score.weight.&lt;key&gt;` * `score.ratio.&lt;key&gt;`.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "score.cls=0.1723"
   */
  public static final String SCORE_KEY = "score.<key>";

  /**
   * Base key for {@link #SCORE_KEY}. Use with a dynamic suffix, e.g. {@code SCORE_KEY_BASE + "." + key}.
   */
  public static final String SCORE_KEY_BASE = "score";

  // Path: model/attributes/score/score__ratio__[key].json
  /**
   * The score for a web vital, normalized to a number between 0 and 1.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "score.ratio.inp=0.7748"
   */
  public static final String SCORE_RATIO_KEY = "score.ratio.<key>";

  /**
   * Base key for {@link #SCORE_RATIO_KEY}. Use with a dynamic suffix, e.g. {@code SCORE_RATIO_KEY_BASE + "." + key}.
   */
  public static final String SCORE_RATIO_KEY_BASE = "score.ratio";

  // Path: model/attributes/score/score__total.json
  /**
   * The total performance score of a span. This is the sum of individual weighted web vital scores (see `score.&lt;key&gt;`).
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public
   */
  public static final String SCORE_TOTAL = "score.total";

  // Path: model/attributes/score/score__weight__[key].json
  /**
   * The relative weight of a web vital in a span's performance score.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "score.weight.fcp=0.25"
   */
  public static final String SCORE_WEIGHT_KEY = "score.weight.<key>";

  /**
   * Base key for {@link #SCORE_WEIGHT_KEY}. Use with a dynamic suffix, e.g. {@code SCORE_WEIGHT_KEY_BASE + "." + key}.
   */
  public static final String SCORE_WEIGHT_KEY_BASE = "score.weight";

  // Path: model/attributes/sentry/sentry__action.json
  /**
   * Used as a generic attribute representing the action depending on the type of span. For instance, this is the database query operation for DB spans, and the request method for HTTP spans.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "SELECT"
   */
  public static final String SENTRY_ACTION = "sentry.action";

  // Path: model/attributes/sentry/sentry__browser__name.json
  /**
   * The name of the browser.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.name<br>
   * Example: "Chrome"
   *
   * @deprecated Use {@link #BROWSER_NAME} (browser.name) instead
   */
  @Deprecated
  public static final String SENTRY_BROWSER_NAME = "sentry.browser.name";

  // Path: model/attributes/sentry/sentry__browser__version.json
  /**
   * The version of the browser.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.version<br>
   * Example: "120.0.6099.130"
   *
   * @deprecated Use {@link #BROWSER_VERSION} (browser.version) instead
   */
  @Deprecated
  public static final String SENTRY_BROWSER_VERSION = "sentry.browser.version";

  // Path: model/attributes/sentry/sentry__cancellation_reason.json
  /**
   * The reason why a span ended early.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "document.hidden"
   */
  public static final String SENTRY_CANCELLATION_REASON = "sentry.cancellation_reason";

  // Path: model/attributes/sentry/sentry__category.json
  /**
   * The high-level category of a span, derived from the span operation or span attributes. This categorizes spans by their general purpose (e.g., database, HTTP, UI).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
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
   * - `websocket`<br>
   * Example: "db"
   */
  public static final String SENTRY_CATEGORY = "sentry.category";

  // Path: model/attributes/sentry/sentry__client_sample_rate.json
  /**
   * Rate at which a telemetry item (e.g. a span, or metric) was sampled in the SDK.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0.5
   */
  public static final String SENTRY_CLIENT_SAMPLE_RATE = "sentry.client_sample_rate";

  // Path: model/attributes/sentry/sentry__description.json
  /**
   * The human-readable description of a span.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "index view query"
   */
  public static final String SENTRY_DESCRIPTION = "sentry.description";

  // Path: model/attributes/sentry/sentry__device__battery_level.json
  /**
   * The battery level of the device as a percentage (0-100).
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.battery_level<br>
   * Example: 100
   *
   * @deprecated Use {@link #DEVICE_BATTERY_LEVEL} (device.battery_level) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_BATTERY_LEVEL = "sentry.device.battery_level";

  // Path: model/attributes/sentry/sentry__device__brand.json
  /**
   * The brand of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.brand<br>
   * Example: "Apple"
   *
   * @deprecated Use {@link #DEVICE_BRAND} (device.brand) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_BRAND = "sentry.device.brand";

  // Path: model/attributes/sentry/sentry__device__charging.json
  /**
   * Whether the device was charging or not.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.charging<br>
   * Example: false
   *
   * @deprecated Use {@link #DEVICE_CHARGING} (device.charging) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_CHARGING = "sentry.device.charging";

  // Path: model/attributes/sentry/sentry__device__class.json
  /**
   * The classification of the device. For example, `low`, `medium`, or `high`. Typically inferred by Relay - SDKs generally do not need to set this directly.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.class<br>
   * Example: "medium"
   *
   * @deprecated Use {@link #DEVICE_CLASS} (device.class) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_CLASS = "sentry.device.class";

  // Path: model/attributes/sentry/sentry__device__family.json
  /**
   * The family of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.family<br>
   * Example: "iPhone"
   *
   * @deprecated Use {@link #DEVICE_FAMILY} (device.family) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_FAMILY = "sentry.device.family";

  // Path: model/attributes/sentry/sentry__device__locale.json
  /**
   * The locale of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.locale<br>
   * Example: "en-US"
   *
   * @deprecated Use {@link #DEVICE_LOCALE} (device.locale) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_LOCALE = "sentry.device.locale";

  // Path: model/attributes/sentry/sentry__device__model.json
  /**
   * The model of the device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.model<br>
   * Example: "iPhone 15 Pro Max"
   *
   * @deprecated Use {@link #DEVICE_MODEL} (device.model) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_MODEL = "sentry.device.model";

  // Path: model/attributes/sentry/sentry__device__model_id.json
  /**
   * An internal hardware revision to identify the device exactly.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.model_id<br>
   * Example: "N861AP"
   *
   * @deprecated Use {@link #DEVICE_MODEL_ID} (device.model_id) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_MODEL_ID = "sentry.device.model_id";

  // Path: model/attributes/sentry/sentry__device__name.json
  /**
   * The user-assigned name of the mobile device.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.name<br>
   * Example: "localhost"
   *
   * @deprecated Use {@link #DEVICE_NAME} (device.name) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_NAME = "sentry.device.name";

  // Path: model/attributes/sentry/sentry__device__online.json
  /**
   * Whether the device was online or not.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.online<br>
   * Example: true
   *
   * @deprecated Use {@link #DEVICE_ONLINE} (device.online) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_ONLINE = "sentry.device.online";

  // Path: model/attributes/sentry/sentry__device__orientation.json
  /**
   * The orientation of the device, either "portrait" or "landscape".
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.orientation<br>
   * Example: "portrait"
   *
   * @deprecated Use {@link #DEVICE_ORIENTATION} (device.orientation) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_ORIENTATION = "sentry.device.orientation";

  // Path: model/attributes/sentry/sentry__device__screen_density.json
  /**
   * The screen density of the device.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.screen_density<br>
   * Example: 2.625
   *
   * @deprecated Use {@link #DEVICE_SCREEN_DENSITY} (device.screen_density) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SCREEN_DENSITY = "sentry.device.screen_density";

  // Path: model/attributes/sentry/sentry__device__screen_dpi.json
  /**
   * The screen density in dots-per-inch (DPI) of the device.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.screen_dpi<br>
   * Example: 420
   *
   * @deprecated Use {@link #DEVICE_SCREEN_DPI} (device.screen_dpi) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SCREEN_DPI = "sentry.device.screen_dpi";

  // Path: model/attributes/sentry/sentry__device__screen_height_pixels.json
  /**
   * The height of the device screen in pixels.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.screen_height_pixels<br>
   * Example: 2400
   *
   * @deprecated Use {@link #DEVICE_SCREEN_HEIGHT_PIXELS} (device.screen_height_pixels) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SCREEN_HEIGHT_PIXELS = "sentry.device.screen_height_pixels";

  // Path: model/attributes/sentry/sentry__device__screen_width_pixels.json
  /**
   * The width of the device screen in pixels.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.screen_width_pixels<br>
   * Example: 1080
   *
   * @deprecated Use {@link #DEVICE_SCREEN_WIDTH_PIXELS} (device.screen_width_pixels) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SCREEN_WIDTH_PIXELS = "sentry.device.screen_width_pixels";

  // Path: model/attributes/sentry/sentry__device__simulator.json
  /**
   * Whether the device is a simulator or an actual device.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: device.simulator<br>
   * Example: false
   *
   * @deprecated Use {@link #DEVICE_SIMULATOR} (device.simulator) instead
   */
  @Deprecated
  public static final String SENTRY_DEVICE_SIMULATOR = "sentry.device.simulator";

  // Path: model/attributes/sentry/sentry__dist.json
  /**
   * The sentry dist.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: dist<br>
   * Example: "1.0"
   */
  public static final String SENTRY_DIST = "sentry.dist";

  // Path: model/attributes/sentry/sentry__domain.json
  /**
   * Used as a generic attribute representing the domain depending on the type of span. For instance, this is the collection/table name for database spans, and the server address for HTTP spans.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "example.com"
   */
  public static final String SENTRY_DOMAIN = "sentry.domain";

  // Path: model/attributes/sentry/sentry__dsc__environment.json
  /**
   * The environment from the dynamic sampling context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: "prod"
   */
  public static final String SENTRY_DSC_ENVIRONMENT = "sentry.dsc.environment";

  // Path: model/attributes/sentry/sentry__dsc__project_id.json
  /**
   * The ID of the project where the trace originated (i.e. the project of the SDK that started the trace). Propagated through the dynamic sampling context and set by Relay during ingestion.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: "12345"
   */
  public static final String SENTRY_DSC_PROJECT_ID = "sentry.dsc.project_id";

  // Path: model/attributes/sentry/sentry__dsc__public_key.json
  /**
   * The public key from the dynamic sampling context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: "c51734c603c4430eb57cb0a5728a479d"
   */
  public static final String SENTRY_DSC_PUBLIC_KEY = "sentry.dsc.public_key";

  // Path: model/attributes/sentry/sentry__dsc__release.json
  /**
   * The release identifier from the dynamic sampling context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: "frontend@e8211be71b214afab5b85de4b4c54be3714952bb"
   */
  public static final String SENTRY_DSC_RELEASE = "sentry.dsc.release";

  // Path: model/attributes/sentry/sentry__dsc__sample_rate.json
  /**
   * The sample rate from the dynamic sampling context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: "1.0"
   */
  public static final String SENTRY_DSC_SAMPLE_RATE = "sentry.dsc.sample_rate";

  // Path: model/attributes/sentry/sentry__dsc__sampled.json
  /**
   * Whether the event was sampled according to the dynamic sampling context.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: true
   */
  public static final String SENTRY_DSC_SAMPLED = "sentry.dsc.sampled";

  // Path: model/attributes/sentry/sentry__dsc__trace_id.json
  /**
   * The trace ID from the dynamic sampling context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: "047372980460430cbc78d9779df33a46"
   */
  public static final String SENTRY_DSC_TRACE_ID = "sentry.dsc.trace_id";

  // Path: model/attributes/sentry/sentry__dsc__transaction.json
  /**
   * The transaction name from the dynamic sampling context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: "/issues/errors-outages/"
   */
  public static final String SENTRY_DSC_TRANSACTION = "sentry.dsc.transaction";

  // Path: model/attributes/sentry/sentry__environment.json
  /**
   * The sentry environment.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: environment<br>
   * Example: "production"
   */
  public static final String SENTRY_ENVIRONMENT = "sentry.environment";

  // Path: model/attributes/sentry/sentry__event__serialized_breadcrumbs.json
  /**
   * JSON-serialized `breadcrumbs` property from a Sentry event.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal
   */
  public static final String SENTRY_EVENT_SERIALIZED_BREADCRUMBS = "sentry.event.serialized_breadcrumbs";

  // Path: model/attributes/sentry/sentry__event__serialized_contexts.json
  /**
   * JSON-serialized `contexts` property from a Sentry event.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal
   */
  public static final String SENTRY_EVENT_SERIALIZED_CONTEXTS = "sentry.event.serialized_contexts";

  // Path: model/attributes/sentry/sentry__event__serialized_extra.json
  /**
   * JSON-serialized `extra` property from a Sentry event.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal
   */
  public static final String SENTRY_EVENT_SERIALIZED_EXTRA = "sentry.event.serialized_extra";

  // Path: model/attributes/sentry/sentry__event__serialized_meta.json
  /**
   * JSON-serialized `_meta` for the `sentry.event.serialized_*` properties from a Sentry event.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: internal
   */
  public static final String SENTRY_EVENT_SERIALIZED_META = "sentry.event.serialized_meta";

  // Path: model/attributes/sentry/sentry__exclusive_time.json
  /**
   * The exclusive time duration of the span in milliseconds.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1234
   */
  public static final String SENTRY_EXCLUSIVE_TIME = "sentry.exclusive_time";

  // Path: model/attributes/sentry/sentry__frames__frozen.json
  /**
   * The number of frozen frames rendered during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.frames.frozen.count, frames.frozen<br>
   * Example: 3
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_FROZEN_COUNT} (app.vitals.frames.frozen.count) instead - Replaced by app.vitals.frames.frozen.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String SENTRY_FRAMES_FROZEN = "sentry.frames.frozen";

  // Path: model/attributes/sentry/sentry__frames__slow.json
  /**
   * The number of slow frames rendered during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.frames.slow.count, frames.slow<br>
   * Example: 1
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_SLOW_COUNT} (app.vitals.frames.slow.count) instead - Replaced by app.vitals.frames.slow.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String SENTRY_FRAMES_SLOW = "sentry.frames.slow";

  // Path: model/attributes/sentry/sentry__frames__total.json
  /**
   * The number of total frames rendered during the lifetime of the span.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.frames.total.count, frames.total<br>
   * Example: 60
   *
   * @deprecated Use {@link #APP_VITALS_FRAMES_TOTAL_COUNT} (app.vitals.frames.total.count) instead - Replaced by app.vitals.frames.total.count to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String SENTRY_FRAMES_TOTAL = "sentry.frames.total";

  // Path: model/attributes/sentry/sentry__graphql__operation.json
  /**
   * Indicates the type of graphql operation, emitted by the Javascript SDK.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "getUserById"
   */
  public static final String SENTRY_GRAPHQL_OPERATION = "sentry.graphql.operation";

  // Path: model/attributes/sentry/sentry__group.json
  /**
   * Stores the hash of `sentry.normalized_description`. This is primarily used for grouping spans in the product end.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public
   */
  public static final String SENTRY_GROUP = "sentry.group";

  // Path: model/attributes/sentry/sentry__http__prefetch.json
  /**
   * If an http request was a prefetch request.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String SENTRY_HTTP_PREFETCH = "sentry.http.prefetch";

  // Path: model/attributes/sentry/sentry__idle_span_finish_reason.json
  /**
   * The reason why an idle span ended early.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "idleTimeout"
   */
  public static final String SENTRY_IDLE_SPAN_FINISH_REASON = "sentry.idle_span_finish_reason";

  // Path: model/attributes/sentry/sentry__is_localhost.json
  /**
   * Indicates whether a telemetry item was sent on a host, device or browser on a localhost URL or IP address.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: true<br>
   * Example: false
   */
  public static final String SENTRY_IS_LOCALHOST = "sentry.is_localhost";

  // Path: model/attributes/sentry/sentry__is_remote.json
  /**
   * Indicates whether a span's parent is remote, i.e. created in another process, typically another service. See OpenTelemetry's [`SpanContext.IsRemote`](https://opentelemetry.io/docs/specs/otel/trace/api/#isremote).
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String SENTRY_IS_REMOTE = "sentry.is_remote";

  // Path: model/attributes/sentry/sentry__kind.json
  /**
   * Used to clarify the relationship between parents and children, or to distinguish between spans, e.g. a `server` and `client` span with the same name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: otel.kind<br>
   * Example: "client"<br>
   * Example: "server"<br>
   * Example: "producer"<br>
   * Example: "consumer"<br>
   * Example: "internal"
   */
  public static final String SENTRY_KIND = "sentry.kind";

  // Path: model/attributes/sentry/sentry__link__type.json
  /**
   * Set on a span link. Describes the relationship between the span and the linked span.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `previous_trace` - The linked span is the root span of the trace before this trace, for example the pageload span before a navigation span.<br>
   * - `cache_origin` - The linked span produced the cached value that this span uses. For example, a `cache.get` span links the `cache.put` span that wrote the cache entry. A pageload span links the span that rendered the reused part of the page (see `page.server_rendering.type`).<br>
   * - `message_origin` - The linked span published the queue message that this span processes.<br>
   * - `server_request` - The linked span handled the request for the document of this pageload span. Set only when the trace context of that request arrived too late, so the pageload span could not continue the trace. For a part of the page that the server reused from an earlier request, use `cache_origin`.<br>
   * Example: "previous_trace"<br>
   * Example: "cache_origin"<br>
   * Example: "message_origin"<br>
   * Example: "server_request"
   */
  public static final String SENTRY_LINK_TYPE = "sentry.link.type";

  // Path: model/attributes/sentry/sentry__main_thread.json
  /**
   * Whether the span or event occurred on the main thread. Computed by Relay and should not be set by SDKs.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String SENTRY_MAIN_THREAD = "sentry.main_thread";

  // Path: model/attributes/sentry/sentry__message__parameter__[key].json
  /**
   * A parameter used in the message template. &lt;key&gt; can either be the number that represent the parameter's position in the template string (sentry.message.parameter.0, sentry.message.parameter.1, etc) or the parameter's name (sentry.message.parameter.item_id, sentry.message.parameter.user_id, etc)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "sentry.message.parameter.0='123'"
   */
  public static final String SENTRY_MESSAGE_PARAMETER_KEY = "sentry.message.parameter.<key>";

  // Path: model/attributes/sentry/sentry__message__template.json
  /**
   * The parameterized template string.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "Hello, {name}!"
   */
  public static final String SENTRY_MESSAGE_TEMPLATE = "sentry.message.template";

  // Path: model/attributes/sentry/sentry__messaging__destination__name.json
  /**
   * The message destination name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: messaging.destination.name, messaging.destination<br>
   * Example: "BestTopic"
   *
   * @deprecated Use {@link #MESSAGING_DESTINATION_NAME} (messaging.destination.name) instead
   */
  @Deprecated
  public static final String SENTRY_MESSAGING_DESTINATION_NAME = "sentry.messaging.destination.name";

  // Path: model/attributes/sentry/sentry__messaging__message__id.json
  /**
   * A value used by the messaging system as an identifier for the message, represented as a string.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: messaging.message.id, messaging.message_id<br>
   * Example: "f47ac10b58cc4372a5670e02b2c3d479"
   *
   * @deprecated Use {@link #MESSAGING_MESSAGE_ID} (messaging.message.id) instead
   */
  @Deprecated
  public static final String SENTRY_MESSAGING_MESSAGE_ID = "sentry.messaging.message.id";

  // Path: model/attributes/sentry/sentry__metric__source.json
  /**
   * The provenance of a metric.  For example, this can be set to indicate if a metric was generated by Relay from a span.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "span"
   */
  public static final String SENTRY_METRIC_SOURCE = "sentry.metric.source";

  // Path: model/attributes/sentry/sentry__mobile.json
  /**
   * Whether the application is using a mobile SDK. Computed by Relay and should not be set by SDKs.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String SENTRY_MOBILE = "sentry.mobile";

  // Path: model/attributes/sentry/sentry__module__[key].json
  /**
   * A module that was loaded in the process. The key is the name of the module.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "sentry.module.brianium/paratest='v7.7.0'"
   */
  public static final String SENTRY_MODULE_KEY = "sentry.module.<key>";

  /**
   * Base key for {@link #SENTRY_MODULE_KEY}. Use with a dynamic suffix, e.g. {@code SENTRY_MODULE_KEY_BASE + "." + key}.
   */
  public static final String SENTRY_MODULE_KEY_BASE = "sentry.module";

  // Path: model/attributes/sentry/sentry__nextjs__ssr__function__route.json
  /**
   * A parameterized route for a function in Next.js that contributes to Server-Side Rendering. Should be present on spans that track such functions when the file location of the function is known.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "/posts/[id]/layout"
   */
  public static final String SENTRY_NEXTJS_SSR_FUNCTION_ROUTE = "sentry.nextjs.ssr.function.route";

  // Path: model/attributes/sentry/sentry__nextjs__ssr__function__type.json
  /**
   * A descriptor for a for a function in Next.js that contributes to Server-Side Rendering. Should be present on spans that track such functions.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "generateMetadata"
   */
  public static final String SENTRY_NEXTJS_SSR_FUNCTION_TYPE = "sentry.nextjs.ssr.function.type";

  // Path: model/attributes/sentry/sentry__normalized_db_query.json
  /**
   * The normalized version of `db.query.text`.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "SELECT .. FROM sentry_project WHERE (project_id = %s)"
   */
  public static final String SENTRY_NORMALIZED_DB_QUERY = "sentry.normalized_db_query";

  // Path: model/attributes/sentry/sentry__normalized_db_query__hash.json
  /**
   * The hash of `sentry.normalized_db_query`.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public
   */
  public static final String SENTRY_NORMALIZED_DB_QUERY_HASH = "sentry.normalized_db_query.hash";

  // Path: model/attributes/sentry/sentry__normalized_description.json
  /**
   * Used as a generic attribute representing the normalized `sentry.description`. This refers to the legacy use case of `sentry.description` where it holds relevant data depending on the type of span (e.g. database query, resource url, http request description, etc).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "SELECT .. FROM sentry_project WHERE (project_id = %s)"
   */
  public static final String SENTRY_NORMALIZED_DESCRIPTION = "sentry.normalized_description";

  // Path: model/attributes/sentry/sentry__observed_timestamp_nanos.json
  /**
   * The timestamp at which an envelope was received by Relay, in nanoseconds.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "1544712660300000000"
   */
  public static final String SENTRY_OBSERVED_TIMESTAMP_NANOS = "sentry.observed_timestamp_nanos";

  // Path: model/attributes/sentry/sentry__op.json
  /**
   * The operation of a span.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "http.client"
   */
  public static final String SENTRY_OP = "sentry.op";

  // Path: model/attributes/sentry/sentry__origin.json
  /**
   * The origin of the instrumentation (e.g. span, log, etc.)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "auto.http.otel.fastify"
   */
  public static final String SENTRY_ORIGIN = "sentry.origin";

  // Path: model/attributes/sentry/sentry__os__name.json
  /**
   * Human readable operating system name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: os.name<br>
   * Example: "Ubuntu"
   *
   * @deprecated Use {@link #OS_NAME} (os.name) instead
   */
  @Deprecated
  public static final String SENTRY_OS_NAME = "sentry.os.name";

  // Path: model/attributes/sentry/sentry__os__rooted.json
  /**
   * Whether the operating system has been jailbroken or rooted.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: os.rooted<br>
   * Example: true
   *
   * @deprecated Use {@link #OS_ROOTED} (os.rooted) instead
   */
  @Deprecated
  public static final String SENTRY_OS_ROOTED = "sentry.os.rooted";

  // Path: model/attributes/sentry/sentry__pageload__span_id.json
  /**
   * The id of the pageload span, set by web vital spans and metrics
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "bf2c8d3df84524de"
   */
  public static final String SENTRY_PAGELOAD_SPAN_ID = "sentry.pageload.span_id";

  // Path: model/attributes/sentry/sentry__platform.json
  /**
   * The sdk platform that generated the event.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "php"
   */
  public static final String SENTRY_PLATFORM = "sentry.platform";

  // Path: model/attributes/sentry/sentry__profile_id.json
  /**
   * The ID of the Sentry profile the span is associated with. This is only meaningful for transaction-based profiling.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: profile_id<br>
   * Example: "123e4567e89b12d3a456426614174000"
   */
  public static final String SENTRY_PROFILE_ID = "sentry.profile_id";

  // Path: model/attributes/sentry/sentry__profiler_id.json
  /**
   * The id of the currently running profiler (continuous profiling)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "18779b64dd35d1a538e7ce2dd2d3fad3"
   */
  public static final String SENTRY_PROFILER_ID = "sentry.profiler_id";

  // Path: model/attributes/sentry/sentry__relay__ingress.json
  /**
   * How an item (span, log, &amp;c.) entered Relay.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: "OTEL"
   */
  public static final String SENTRY_RELAY_INGRESS = "sentry.relay.ingress";

  // Path: model/attributes/sentry/sentry__relay__pipeline.json
  /**
   * An internal descriptor of which processing pipeline an item went through in Relay.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Example: "span v2"
   */
  public static final String SENTRY_RELAY_PIPELINE = "sentry.relay.pipeline";

  // Path: model/attributes/sentry/sentry__release.json
  /**
   * The sentry release.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: service.version, release<br>
   * Example: "7.0.0"
   */
  public static final String SENTRY_RELEASE = "sentry.release";

  // Path: model/attributes/sentry/sentry__replay_id.json
  /**
   * The id of the sentry replay.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: replay_id, replayId<br>
   * Example: "123e4567e89b12d3a456426614174000"
   */
  public static final String SENTRY_REPLAY_ID = "sentry.replay_id";

  // Path: model/attributes/sentry/sentry__replay_is_buffering.json
  /**
   * A sentinel attribute on log events indicating whether the current Session Replay is being buffered (onErrorSampleRate).
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String SENTRY_REPLAY_IS_BUFFERING = "sentry.replay_is_buffering";

  // Path: model/attributes/sentry/sentry__report_event.json
  /**
   * (Deprecated) The event that caused the SDK to report CLS or LCP (pagehide or navigation)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "pagehide"
   *
   * @deprecated No replacement at this time - The report event moved to browser.web_vital.lcp.report_event and browser.web_vital.cls.report_event, which are themselves deprecated without a replacement. No backfill required.
   */
  @Deprecated
  public static final String SENTRY_REPORT_EVENT = "sentry.report_event";

  // Path: model/attributes/sentry/sentry__request__method.json
  /**
   * The HTTP method used.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.request.method, method, http.method, http.request_method<br>
   * Example: "GET"
   *
   * @deprecated Use {@link #HTTP_REQUEST_METHOD} (http.request.method) instead
   */
  @Deprecated
  public static final String SENTRY_REQUEST_METHOD = "sentry.request.method";

  // Path: model/attributes/sentry/sentry__request__url.json
  /**
   * The URL of the resource that was fetched.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: url.full, http.url, url, aws.request.url, messaging.url<br>
   * Example: "https://example.com/test?foo=bar#buzz"
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead
   */
  @Deprecated
  public static final String SENTRY_REQUEST_URL = "sentry.request.url";

  // Path: model/attributes/sentry/sentry__runtime__name.json
  /**
   * The name of the runtime. Equivalent to `name` in the Sentry runtime context.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: process.runtime.name, runtime.name<br>
   * Example: "node"
   *
   * @deprecated Use {@link #PROCESS_RUNTIME_NAME} (process.runtime.name) instead
   */
  @Deprecated
  public static final String SENTRY_RUNTIME_NAME = "sentry.runtime.name";

  // Path: model/attributes/sentry/sentry__sdk__integrations.json
  /**
   * A list of names identifying enabled integrations. The list shouldhave all enabled integrations, including default integrations. Defaultintegrations are included because different SDK releases may contain differentdefault integrations.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["InboundFilters","FunctionToString","BrowserApiErrors","Breadcrumbs"]
   */
  public static final String SENTRY_SDK_INTEGRATIONS = "sentry.sdk.integrations";

  // Path: model/attributes/sentry/sentry__sdk__name.json
  /**
   * The sentry sdk name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "@sentry/react"
   */
  public static final String SENTRY_SDK_NAME = "sentry.sdk.name";

  // Path: model/attributes/sentry/sentry__sdk__version.json
  /**
   * The sentry sdk version.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "7.0.0"
   */
  public static final String SENTRY_SDK_VERSION = "sentry.sdk.version";

  // Path: model/attributes/sentry/sentry__segment__id.json
  /**
   * The segment ID of a span
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.segment_id<br>
   * Example: "051581bf3cb55c13"
   */
  public static final String SENTRY_SEGMENT_ID = "sentry.segment.id";

  // Path: model/attributes/sentry/sentry__segment__name.json
  /**
   * The segment name of a span
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.transaction, transaction<br>
   * Example: "GET /user"
   */
  public static final String SENTRY_SEGMENT_NAME = "sentry.segment.name";

  // Path: model/attributes/sentry/sentry__segment__name__source.json
  /**
   * The source of the segment span name. Should only be set on segment spans.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: internal<br>
   * Well-defined Values:<br>
   * - `custom` - Describes a name set by the user, not derived from the URL or a route pattern<br>
   * - `url` - Describes the full URL, potentially containing identifiers<br>
   * - `route` - Describes a parametrized route<br>
   * - `component`<br>
   * - `view`<br>
   * - `task`<br>
   * Example: "route"<br>
   * Example: "component"<br>
   * Example: "view"<br>
   * Example: "task"<br>
   * Example: "custom"<br>
   * Example: "url"
   */
  public static final String SENTRY_SEGMENT_NAME_SOURCE = "sentry.segment.name.source";

  // Path: model/attributes/sentry/sentry__segment_id.json
  /**
   * The segment ID of a span
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.segment.id<br>
   * Example: "051581bf3cb55c13"
   *
   * @deprecated Use {@link #SENTRY_SEGMENT_ID} (sentry.segment.id) instead
   */
  @Deprecated
  public static final String _SENTRY_SEGMENT_ID = "sentry.segment_id";

  // Path: model/attributes/sentry/sentry__server_sample_rate.json
  /**
   * Rate at which a span was sampled in Relay.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0.5
   */
  public static final String SENTRY_SERVER_SAMPLE_RATE = "sentry.server_sample_rate";

  // Path: model/attributes/sentry/sentry__severity_number.json
  /**
   * The severity of a log, as an OpenTelemetry severity number from 1 to 24. Higher numbers are more severe.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 9<br>
   * Example: 13<br>
   * Example: 17
   */
  public static final String SENTRY_SEVERITY_NUMBER = "sentry.severity_number";

  // Path: model/attributes/sentry/sentry__severity_text.json
  /**
   * The severity level of a log, as text.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `trace`<br>
   * - `debug`<br>
   * - `info`<br>
   * - `warn`<br>
   * - `error`<br>
   * - `fatal`<br>
   * Example: "info"<br>
   * Example: "warn"<br>
   * Example: "error"
   */
  public static final String SENTRY_SEVERITY_TEXT = "sentry.severity_text";

  // Path: model/attributes/sentry/sentry__source.json
  /**
   * The source of a span, also referred to as transaction source.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `custom`<br>
   * - `url` - Describes the full URL, potentially containing identifiers<br>
   * - `route` - Describes a parametrized route<br>
   * - `component`<br>
   * - `view`<br>
   * - `task`<br>
   * Example: "route"
   *
   * @deprecated No replacement at this time - This attribute is superseded by sentry.segment.name.source, which only needs to be set on segment spans.
   */
  @Deprecated
  public static final String SENTRY_SOURCE = "sentry.source";

  // Path: model/attributes/sentry/sentry__span__source.json
  /**
   * The source of a span, also referred to as transaction source.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Well-defined Values:<br>
   * - `custom`<br>
   * - `url` - Describes the full URL, potentially containing identifiers<br>
   * - `route` - Describes a parametrized route<br>
   * - `component`<br>
   * - `view`<br>
   * - `task`<br>
   * Example: "route"
   *
   * @deprecated No replacement at this time - This attribute is superseded by sentry.segment.name.source, which only needs to be set on segment spans.
   */
  @Deprecated
  public static final String SENTRY_SPAN_SOURCE = "sentry.span.source";

  // Path: model/attributes/sentry/sentry__status.json
  /**
   * The span's status (either "ok" or "error"). Older SDKs may set this to a more specific error, but this behaviour is deprecated.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "ok"
   */
  public static final String SENTRY_STATUS = "sentry.status";

  // Path: model/attributes/sentry/sentry__status__message.json
  /**
   * The from OTLP extracted status message.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "foobar"
   */
  public static final String SENTRY_STATUS_MESSAGE = "sentry.status.message";

  // Path: model/attributes/sentry/sentry__status_code.json
  /**
   * The HTTP status code used in Sentry Insights. Typically set by Sentry during ingestion, rather than by clients.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 200
   */
  public static final String SENTRY_STATUS_CODE = "sentry.status_code";

  // Path: model/attributes/sentry/sentry__sveltekit__navigation__from.json
  /**
   * the navigation origin (sveltekit router)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: navigation.origin, router.navigation.origin<br>
   * Example: "/home"
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_ORIGIN} (router.navigation.origin) instead - Use the more generic attribute instead
   */
  @Deprecated
  public static final String SENTRY_SVELTEKIT_NAVIGATION_FROM = "sentry.sveltekit.navigation.from";

  // Path: model/attributes/sentry/sentry__sveltekit__navigation__to.json
  /**
   * the navigation destination
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "/users/:id"
   *
   * @deprecated No replacement at this time - the navigation destination is already covered by url.* attributes
   */
  @Deprecated
  public static final String SENTRY_SVELTEKIT_NAVIGATION_TO = "sentry.sveltekit.navigation.to";

  // Path: model/attributes/sentry/sentry__sveltekit__navigation__type.json
  /**
   * The type of navigation event emitted from the sveltekit client router
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: navigation.type, router.navigation.type<br>
   * Example: "link"
   *
   * @deprecated Use {@link #ROUTER_NAVIGATION_TYPE} (router.navigation.type) instead - Use the more generic attribute instead
   */
  @Deprecated
  public static final String SENTRY_SVELTEKIT_NAVIGATION_TYPE = "sentry.sveltekit.navigation.type";

  // Path: model/attributes/sentry/sentry__thread__id.json
  /**
   * Current "managed" thread ID.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 56
   *
   * @deprecated Use {@link #THREAD_ID} (thread.id) instead - This attribute is being deprecated in favor of the OTel-standard thread.id
   */
  @Deprecated
  public static final String SENTRY_THREAD_ID = "sentry.thread.id";

  // Path: model/attributes/sentry/sentry__thread__name.json
  /**
   * Current thread name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: thread.name<br>
   * Example: "main"
   *
   * @deprecated Use {@link #THREAD_NAME} (thread.name) instead
   */
  @Deprecated
  public static final String SENTRY_THREAD_NAME = "sentry.thread.name";

  // Path: model/attributes/sentry/sentry__timestamp__sequence.json
  /**
   * A sequencing counter for deterministic ordering of logs or metrics when timestamps share the same integer millisecond. Starts at 0 on SDK initialization, increments by 1 for each captured item, and resets to 0 when the integer millisecond of the current item differs from the previous one.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 0
   */
  public static final String SENTRY_TIMESTAMP_SEQUENCE = "sentry.timestamp.sequence";

  // Path: model/attributes/sentry/sentry__trace__parent_span_id.json
  /**
   * The span id of the span that was active when the log was collected. This should not be set if there was no active span.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "b0e6f15b45c36b12"
   *
   * @deprecated No replacement at this time
   */
  @Deprecated
  public static final String SENTRY_TRACE_PARENT_SPAN_ID = "sentry.trace.parent_span_id";

  // Path: model/attributes/sentry/sentry__trace__status.json
  /**
   * The segment's status (either "ok" or "error"). Older SDKs may set this to a more specific error, but this behaviour is deprecated.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: never<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "ok"
   */
  public static final String SENTRY_TRACE_STATUS = "sentry.trace.status";

  // Path: model/attributes/sentry/sentry__trace_lifecycle.json
  /**
   * Indicates the chosen trace lifecycle mode of the SDK (stream or static)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "stream"
   */
  public static final String SENTRY_TRACE_LIFECYCLE = "sentry.trace_lifecycle";

  // Path: model/attributes/sentry/sentry__transaction.json
  /**
   * The sentry transaction (segment name).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.segment.name, transaction<br>
   * Example: "GET /"
   *
   * @deprecated Use {@link #SENTRY_SEGMENT_NAME} (sentry.segment.name) instead - This attribute is being deprecated in favor of sentry.segment.name
   */
  @Deprecated
  public static final String SENTRY_TRANSACTION = "sentry.transaction";

  // Path: model/attributes/sentry/sentry__user.json
  /**
   * Combined identifier of the user, used for the `user` tag and for counting unique users. Set to the first available of the user's ID, username, email address, or IP address, prefixed with which one it is: `id:`, `username:`, `email:`, or `ip:`.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "id:123"<br>
   * Example: "username:j.smith"<br>
   * Example: "email:test@example.com"<br>
   * Example: "ip:192.168.1.1"
   */
  public static final String SENTRY_USER = "sentry.user";

  // Path: model/attributes/sentry/sentry__user__email.json
  /**
   * User email address.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: user.email
   *
   * @deprecated Use {@link #USER_EMAIL} (user.email) instead
   */
  @Deprecated
  public static final String SENTRY_USER_EMAIL = "sentry.user.email";

  // Path: model/attributes/sentry/sentry__user__geo__city.json
  /**
   * Human readable city name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: user.geo.city
   *
   * @deprecated Use {@link #USER_GEO_CITY} (user.geo.city) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_CITY = "sentry.user.geo.city";

  // Path: model/attributes/sentry/sentry__user__geo__country_code.json
  /**
   * Two-letter country code (ISO 3166-1 alpha-2).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: user.geo.country_code
   *
   * @deprecated Use {@link #USER_GEO_COUNTRY_CODE} (user.geo.country_code) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_COUNTRY_CODE = "sentry.user.geo.country_code";

  // Path: model/attributes/sentry/sentry__user__geo__region.json
  /**
   * Human readable region name or code.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: user.geo.region
   *
   * @deprecated Use {@link #USER_GEO_REGION} (user.geo.region) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_REGION = "sentry.user.geo.region";

  // Path: model/attributes/sentry/sentry__user__geo__subdivision.json
  /**
   * Human readable subdivision name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: user.geo.subdivision
   *
   * @deprecated Use {@link #USER_GEO_SUBDIVISION} (user.geo.subdivision) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_SUBDIVISION = "sentry.user.geo.subdivision";

  // Path: model/attributes/sentry/sentry__user__geo__subregion.json
  /**
   * UN M49 subregion code of the user's location, derived from user.geo.country_code. Sub-Saharan Africa and Latin America and the Caribbean are split into their M49 intermediate regions.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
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
   * - `155` - Western Europe<br>
   * Aliases: user.geo.subregion<br>
   * Example: "155"<br>
   * Example: "21"
   *
   * @deprecated Use {@link #USER_GEO_SUBREGION} (user.geo.subregion) instead
   */
  @Deprecated
  public static final String SENTRY_USER_GEO_SUBREGION = "sentry.user.geo.subregion";

  // Path: model/attributes/sentry/sentry__user__id.json
  /**
   * Unique identifier of the user.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: user.id
   *
   * @deprecated Use {@link #USER_ID} (user.id) instead
   */
  @Deprecated
  public static final String SENTRY_USER_ID = "sentry.user.id";

  // Path: model/attributes/sentry/sentry__user__ip.json
  /**
   * The IP address of the user.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: user.ip_address
   *
   * @deprecated Use {@link #USER_IP_ADDRESS} (user.ip_address) instead
   */
  @Deprecated
  public static final String SENTRY_USER_IP = "sentry.user.ip";

  // Path: model/attributes/sentry/sentry__user__username.json
  /**
   * Short name or login/username of the user.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: user.name
   *
   * @deprecated Use {@link #USER_NAME} (user.name) instead
   */
  @Deprecated
  public static final String SENTRY_USER_USERNAME = "sentry.user.username";

  // Path: model/attributes/server/server__address.json
  /**
   * Preferably the server domain name if available without reverse DNS lookup, or an IP address or Unix domain socket name. For compatibility, it may contain what the hostname command returns on UNIX systems, the fully qualified hostname, or another name specified by the user.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: address, http.server_name, net.host.name, http.host, server_name, net.peer.name<br>
   * Example: "example.com"
   */
  public static final String SERVER_ADDRESS = "server.address";

  // Path: model/attributes/server/server__ext__type.json
  /**
   * The request lifecycle extension point where the Hapi extension function runs.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: hapi.ext.type<br>
   * Example: "onRequest"<br>
   * Example: "onPreResponse"
   *
   * @deprecated Use {@link #HAPI_EXT_TYPE} (hapi.ext.type) instead - Name from the OpenTelemetry Hapi instrumentation. The `server` namespace describes the network endpoint of the server, so the attribute moves to the `hapi` namespace.
   */
  @Deprecated
  public static final String SERVER_EXT_TYPE = "server.ext.type";

  // Path: model/attributes/server/server__port.json
  /**
   * Server port number.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: net.host.port, port<br>
   * Example: 1337
   */
  public static final String SERVER_PORT = "server.port";

  // Path: model/attributes/server/server__socket__address.json
  /**
   * Server address of the socket connection - IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: network.peer.address, net.peer.ip, net.sock.peer.addr<br>
   * Example: "/var/run/mysqld/mysqld.sock"
   *
   * @deprecated Use {@link #NETWORK_PEER_ADDRESS} (network.peer.address) instead - Deprecated, use network.peer.address on client spans and network.local.address on server spans.
   */
  @Deprecated
  public static final String SERVER_SOCKET_ADDRESS = "server.socket.address";

  // Path: model/attributes/server_name.json
  /**
   * The name of the device. On servers and desktops, this is typically the hostname.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: address, server.address, http.server_name, net.host.name, http.host, net.peer.name<br>
   * Example: "example.com"
   *
   * @deprecated Use {@link #SERVER_ADDRESS} (server.address) instead - This attribute is being deprecated in favor of server.address.
   */
  @Deprecated
  public static final String SERVER_NAME = "server_name";

  // Path: model/attributes/service/service__name.json
  /**
   * Logical name of the service.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "omegastar"
   */
  public static final String SERVICE_NAME = "service.name";

  // Path: model/attributes/service/service__version.json
  /**
   * The version string of the service API or implementation. The format is not defined by these conventions.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: sentry.release<br>
   * Example: "5.0.0"
   */
  public static final String SERVICE_VERSION = "service.version";

  // Path: model/attributes/session/session__id.json
  /**
   * A unique id identifying the active session at the time of setting this attribute
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "00112233-4455-6677-8899-aabbccddeeff"
   */
  public static final String SESSION_ID = "session.id";

  // Path: model/attributes/stall_percentage.json
  /**
   * The fraction of time the app was stalled. Only applies to React Native. This is computed by Relay.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.stall.percentage
   *
   * @deprecated Use {@link #APP_VITALS_STALL_PERCENTAGE} (app.vitals.stall.percentage) instead - Replaced by app.vitals.stall.percentage to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String STALL_PERCENTAGE = "stall_percentage";

  // Path: model/attributes/stall_total_time.json
  /**
   * The combined duration of all stalls in milliseconds. Only applies to React Native. This is computed by Relay.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.stall.duration
   *
   * @deprecated Use {@link #APP_VITALS_STALL_DURATION} (app.vitals.stall.duration) instead - Replaced by app.vitals.stall.duration to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String STALL_TOTAL_TIME = "stall_total_time";

  // Path: model/attributes/starlette/starlette__middleware_name.json
  /**
   * The name of the Starlette middleware.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: middleware.name<br>
   * Example: "AuthenticationMiddleware"
   *
   * @deprecated Use {@link #MIDDLEWARE_NAME} (middleware.name) instead - This attribute is being deprecated in favor of middleware.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String STARLETTE_MIDDLEWARE_NAME = "starlette.middleware_name";

  // Path: model/attributes/starlite/starlite__middleware_name.json
  /**
   * The name of the Starlite middleware.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: middleware.name<br>
   * Example: "AuthenticationMiddleware"
   *
   * @deprecated Use {@link #MIDDLEWARE_NAME} (middleware.name) instead - This attribute is being deprecated in favor of middleware.name, which is the framework-agnostic replacement.
   */
  @Deprecated
  public static final String STARLITE_MIDDLEWARE_NAME = "starlite.middleware_name";

  // Path: model/attributes/state/state__type.json
  /**
   * The type of state management library
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "redux"
   */
  public static final String STATE_TYPE = "state.type";

  // Path: model/attributes/subprocess/subprocess__pid.json
  /**
   * The process ID of a subprocess.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: process.pid<br>
   * Example: 12345
   *
   * @deprecated Use {@link #PROCESS_PID} (process.pid) instead - This attribute is being deprecated in favor of process.pid, which is the OTel-aligned replacement.
   */
  @Deprecated
  public static final String SUBPROCESS_PID = "subprocess.pid";

  // Path: model/attributes/sveltekit/sveltekit__load__environment.json
  /**
   * The runtime environment in which the SvelteKit load function was executed. Known values are `'server'` and `'client'`.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "server"<br>
   * Example: "client"
   */
  public static final String SVELTEKIT_LOAD_ENVIRONMENT = "sveltekit.load.environment";

  // Path: model/attributes/sveltekit/sveltekit__load__node_id.json
  /**
   * The path to the SvelteKit load function.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: code.file.path, code.filepath<br>
   * Example: "src/routes/users/:id/+page.server.ts"
   */
  public static final String SVELTEKIT_LOAD_NODE_ID = "sveltekit.load.node_id";

  // Path: model/attributes/sveltekit/sveltekit__load__node_type.json
  /**
   * The kind of SvelteKit load function that was executed, distinguishing page from layout and universal from server load functions.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "+page.server"<br>
   * Example: "+layout"<br>
   * Example: "+layout.server"
   */
  public static final String SVELTEKIT_LOAD_NODE_TYPE = "sveltekit.load.node_type";

  // Path: model/attributes/sveltekit/sveltekit__tracing__original_name.json
  /**
   * The original span name as emitted by SvelteKit.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "sveltekit.handle.root"
   */
  public static final String SVELTEKIT_TRACING_ORIGINAL_NAME = "sveltekit.tracing.original_name";

  // Path: model/attributes/thread/thread__id.json
  /**
   * Current “managed” thread ID.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 56
   */
  public static final String THREAD_ID = "thread.id";

  // Path: model/attributes/thread/thread__name.json
  /**
   * Current thread name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: sentry.thread.name<br>
   * Example: "main"
   */
  public static final String THREAD_NAME = "thread.name";

  // Path: model/attributes/timber/timber__tag.json
  /**
   * The log tag provided by the timber logging framework.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "MyTag"
   */
  public static final String TIMBER_TAG = "timber.tag";

  // Path: model/attributes/time_to_full_display.json
  /**
   * The duration of time to full display in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.ttfd.value<br>
   * Example: 1234.56
   *
   * @deprecated Use {@link #APP_VITALS_TTFD_VALUE} (app.vitals.ttfd.value) instead - Replaced by app.vitals.ttfd.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String TIME_TO_FULL_DISPLAY = "time_to_full_display";

  // Path: model/attributes/time_to_initial_display.json
  /**
   * The duration of time to initial display in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: app.vitals.ttid.value<br>
   * Example: 1234.56
   *
   * @deprecated Use {@link #APP_VITALS_TTID_VALUE} (app.vitals.ttid.value) instead - Replaced by app.vitals.ttid.value to align with the app.vitals.* namespace for mobile performance attributes
   */
  @Deprecated
  public static final String TIME_TO_INITIAL_DISPLAY = "time_to_initial_display";

  // Path: model/attributes/tls/tls__protocol__name.json
  /**
   * Normalized lowercase protocol name parsed from the negotiated SSL/TLS protocol version
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "tls"<br>
   * Example: "ssl"
   */
  public static final String TLS_PROTOCOL_NAME = "tls.protocol.name";

  // Path: model/attributes/tls/tls__protocol__version.json
  /**
   * Numeric part of the version parsed from the negotiated SSL/TLS protocol version
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "1.2"<br>
   * Example: "1.3"<br>
   * Example: "3"
   */
  public static final String TLS_PROTOCOL_VERSION = "tls.protocol.version";

  // Path: model/attributes/transaction.json
  /**
   * The sentry transaction (segment name).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.segment.name, sentry.transaction<br>
   * Example: "GET /"
   *
   * @deprecated Use {@link #SENTRY_SEGMENT_NAME} (sentry.segment.name) instead
   */
  @Deprecated
  public static final String TRANSACTION = "transaction";

  // Path: model/attributes/trpc/trpc__procedure_path.json
  /**
   * The path of the tRPC procedure being called
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "user.getById"
   */
  public static final String TRPC_PROCEDURE_PATH = "trpc.procedure_path";

  // Path: model/attributes/trpc/trpc__procedure_type.json
  /**
   * The type of the tRPC procedure
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "query"
   */
  public static final String TRPC_PROCEDURE_TYPE = "trpc.procedure_type";

  // Path: model/attributes/ttfb/ttfb__requestTime.json
  /**
   * The time it takes for the server to process the initial request and send the first byte of a response to the user's browser
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.ttfb.request_time<br>
   * Example: 1554.5814
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_TTFB_REQUEST_TIME} (browser.web_vital.ttfb.request_time) instead - This attribute is being deprecated in favor of browser.web_vital.ttfb.request_time
   */
  @Deprecated
  public static final String TTFB_REQUESTTIME = "ttfb.requestTime";

  // Path: model/attributes/ttfb.json
  /**
   * The value of the recorded Time To First Byte (TTFB) web vital in milliseconds
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: browser.web_vital.ttfb.value<br>
   * Example: 194
   *
   * @deprecated Use {@link #BROWSER_WEB_VITAL_TTFB_VALUE} (browser.web_vital.ttfb.value) instead - This attribute is being deprecated in favor of browser.web_vital.ttfb.value
   */
  @Deprecated
  public static final String TTFB = "ttfb";

  // Path: model/attributes/turbo_module/turbo_module__arch.json
  /**
   * The React Native architecture the call was observed on. `new` for a TurboModule resolved through `TurboModuleRegistry`, `legacy` for a module reached over the Old Architecture bridge. Only applies to React Native.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.architecture<br>
   * Example: "new"<br>
   * Example: "legacy"
   *
   * @deprecated Use {@link #REACT_NATIVE_ARCHITECTURE} (react_native.architecture) instead - Replaced by the `react_native.*` namespace, which also covers native module calls made over the Old Architecture bridge, which are not TurboModules
   */
  @Deprecated
  public static final String TURBO_MODULE_ARCH = "turbo_module.arch";

  // Path: model/attributes/turbo_module/turbo_module__method.json
  /**
   * The name of the native module method that was called. Only applies to React Native.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Native module and method names are app-defined identifiers, but scrubbing them would make the call attribution unusable<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.method<br>
   * Example: "getUniqueId"
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_METHOD} (react_native.module.method) instead - Replaced by the `react_native.*` namespace, which also covers native module calls made over the Old Architecture bridge, which are not TurboModules
   */
  @Deprecated
  public static final String TURBO_MODULE_METHOD = "turbo_module.method";

  // Path: model/attributes/turbo_module/turbo_module__name.json
  /**
   * The name of the native module the call was dispatched to. On the New Architecture this is the TurboModule name, on the Old Architecture the `NativeModules` key. Only applies to React Native.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Native module and method names are app-defined identifiers, but scrubbing them would make the call attribution unusable<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.name<br>
   * Example: "RNDeviceInfo"
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_NAME} (react_native.module.name) instead - Replaced by the `react_native.*` namespace, which also covers native module calls made over the Old Architecture bridge, which are not TurboModules
   */
  @Deprecated
  public static final String TURBO_MODULE_NAME = "turbo_module.name";

  // Path: model/attributes/turbo_module/turbo_module__top_module.json
  /**
   * The native module and method that accounted for the most total duration during the lifetime of the span. Only applies to React Native.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual - Native module and method names are app-defined identifiers, but scrubbing them would make the call attribution unusable<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.top.name<br>
   * Example: "RNDeviceInfo.getUniqueId"
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_TOP_NAME} (react_native.module.top.name) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOP_MODULE = "turbo_module.top_module";

  // Path: model/attributes/turbo_module/turbo_module__top_module_duration_ms.json
  /**
   * The total duration attributed to the top native module method, in milliseconds. Only applies to React Native.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.top.duration<br>
   * Example: 87.25
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_TOP_DURATION} (react_native.module.top.duration) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOP_MODULE_DURATION_MS = "turbo_module.top_module_duration_ms";

  // Path: model/attributes/turbo_module/turbo_module__total_call_count.json
  /**
   * The number of native module calls observed during the lifetime of the span. Only applies to React Native.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.call.count, turbo_modules.total_call_count<br>
   * Example: 42
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_CALL_COUNT} (react_native.module.call.count) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOTAL_CALL_COUNT = "turbo_module.total_call_count";

  // Path: model/attributes/turbo_module/turbo_module__total_duration_ms.json
  /**
   * The combined duration of all native module calls observed during the lifetime of the span, in milliseconds. Only applies to React Native.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.duration.total, turbo_modules.total_duration_ms<br>
   * Example: 128.45
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_DURATION_TOTAL} (react_native.module.duration.total) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOTAL_DURATION_MS = "turbo_module.total_duration_ms";

  // Path: model/attributes/turbo_module/turbo_module__total_error_count.json
  /**
   * The number of native module calls that failed during the lifetime of the span. Only applies to React Native.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.error.count, turbo_modules.total_error_count<br>
   * Example: 2
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_ERROR_COUNT} (react_native.module.error.count) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_TOTAL_ERROR_COUNT = "turbo_module.total_error_count";

  // Path: model/attributes/turbo_module/turbo_module__unique_methods.json
  /**
   * The number of distinct native module and method pairs called during the lifetime of the span. Only applies to React Native.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.call.distinct_count, turbo_modules.unique_methods<br>
   * Example: 7
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_CALL_DISTINCT_COUNT} (react_native.module.call.distinct_count) instead - Replaced by the `react_native.module.*` namespace, which also covers native module calls made over the Old Architecture bridge, and which drops the `total_` prefix and `_ms` suffix in favor of dot-separated logical grouping
   */
  @Deprecated
  public static final String TURBO_MODULE_UNIQUE_METHODS = "turbo_module.unique_methods";

  // Path: model/attributes/turbo_modules/turbo_modules__total_call_count.json
  /**
   * The number of native module calls in the flushed call aggregate. Only applies to React Native.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.call.count, turbo_module.total_call_count<br>
   * Example: 42
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_CALL_COUNT} (react_native.module.call.count) instead - Replaced by the `react_native.module.*` namespace; the SDK emitted the same values under both a singular `turbo_module.*` and a plural `turbo_modules.*` prefix
   */
  @Deprecated
  public static final String TURBO_MODULES_TOTAL_CALL_COUNT = "turbo_modules.total_call_count";

  // Path: model/attributes/turbo_modules/turbo_modules__total_duration_ms.json
  /**
   * The combined duration of all native module calls in the flushed call aggregate, in milliseconds. Only applies to React Native.
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.duration.total, turbo_module.total_duration_ms<br>
   * Example: 128.45
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_DURATION_TOTAL} (react_native.module.duration.total) instead - Replaced by the `react_native.module.*` namespace; the SDK emitted the same values under both a singular `turbo_module.*` and a plural `turbo_modules.*` prefix
   */
  @Deprecated
  public static final String TURBO_MODULES_TOTAL_DURATION_MS = "turbo_modules.total_duration_ms";

  // Path: model/attributes/turbo_modules/turbo_modules__total_error_count.json
  /**
   * The number of failed native module calls in the flushed call aggregate. Only applies to React Native.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.error.count, turbo_module.total_error_count<br>
   * Example: 2
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_ERROR_COUNT} (react_native.module.error.count) instead - Replaced by the `react_native.module.*` namespace; the SDK emitted the same values under both a singular `turbo_module.*` and a plural `turbo_modules.*` prefix
   */
  @Deprecated
  public static final String TURBO_MODULES_TOTAL_ERROR_COUNT = "turbo_modules.total_error_count";

  // Path: model/attributes/turbo_modules/turbo_modules__unique_methods.json
  /**
   * The number of distinct native module and method pairs in the flushed call aggregate. Only applies to React Native.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: react_native.module.call.distinct_count, turbo_module.unique_methods<br>
   * Example: 7
   *
   * @deprecated Use {@link #REACT_NATIVE_MODULE_CALL_DISTINCT_COUNT} (react_native.module.call.distinct_count) instead - Replaced by the `react_native.module.*` namespace; the SDK emitted the same values under both a singular `turbo_module.*` and a plural `turbo_modules.*` prefix
   */
  @Deprecated
  public static final String TURBO_MODULES_UNIQUE_METHODS = "turbo_modules.unique_methods";

  // Path: model/attributes/type.json
  /**
   * More granular type of the operation happening.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "fetch"
   */
  public static final String TYPE = "type";

  // Path: model/attributes/ui/ui__component_name.json
  /**
   * The name of the associated component.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "HomeButton"
   */
  public static final String UI_COMPONENT_NAME = "ui.component_name";

  // Path: model/attributes/ui/ui__contributes_to_ttfd.json
  /**
   * Whether the span execution contributed to the TTFD (time to fully drawn) metric.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String UI_CONTRIBUTES_TO_TTFD = "ui.contributes_to_ttfd";

  // Path: model/attributes/ui/ui__contributes_to_ttid.json
  /**
   * Whether the span execution contributed to the TTID (time to initial display) metric.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: true
   */
  public static final String UI_CONTRIBUTES_TO_TTID = "ui.contributes_to_ttid";

  // Path: model/attributes/ui/ui__element__height.json
  /**
   * The height of the UI element (for Html in pixels)
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 256
   */
  public static final String UI_ELEMENT_HEIGHT = "ui.element.height";

  // Path: model/attributes/ui/ui__element__id.json
  /**
   * The id of the UI element
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "btn-login"
   */
  public static final String UI_ELEMENT_ID = "ui.element.id";

  // Path: model/attributes/ui/ui__element__identifier.json
  /**
   * The identifier used to measure the UI element timing
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "heroImage"
   */
  public static final String UI_ELEMENT_IDENTIFIER = "ui.element.identifier";

  // Path: model/attributes/ui/ui__element__load_time.json
  /**
   * The loading time of a UI element (from time origin to finished loading)
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 998.2234
   */
  public static final String UI_ELEMENT_LOAD_TIME = "ui.element.load_time";

  // Path: model/attributes/ui/ui__element__paint_type.json
  /**
   * The type of element paint. Can either be 'image-paint' or 'text-paint'
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "image-paint"
   */
  public static final String UI_ELEMENT_PAINT_TYPE = "ui.element.paint_type";

  // Path: model/attributes/ui/ui__element__render_time.json
  /**
   * The rendering time of the UI element (from time origin to finished rendering)
   *
   * <p>Type: double<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1023.1124
   */
  public static final String UI_ELEMENT_RENDER_TIME = "ui.element.render_time";

  // Path: model/attributes/ui/ui__element__type.json
  /**
   * type of the UI element
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "img"
   */
  public static final String UI_ELEMENT_TYPE = "ui.element.type";

  // Path: model/attributes/ui/ui__element__url.json
  /**
   * The URL of the UI element (e.g. an img src)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "https://assets.myapp.com/hero.png"
   */
  public static final String UI_ELEMENT_URL = "ui.element.url";

  // Path: model/attributes/ui/ui__element__width.json
  /**
   * The width of the UI element (for HTML in pixels)
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 512
   */
  public static final String UI_ELEMENT_WIDTH = "ui.element.width";

  // Path: model/attributes/url/url__domain.json
  /**
   * Server domain name if available without reverse DNS lookup; otherwise, IP address or Unix domain socket name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "example.com"
   */
  public static final String URL_DOMAIN = "url.domain";

  // Path: model/attributes/url/url__fragment.json
  /**
   * The fragments present in the URI. Note that this does not contain the leading # character, while the `http.fragment` attribute does.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "details"
   */
  public static final String URL_FRAGMENT = "url.fragment";

  // Path: model/attributes/url/url__full.json
  /**
   * The URL of the resource that was fetched.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.url, url, aws.request.url, messaging.url, sentry.request.url<br>
   * Example: "https://example.com/test?foo=bar#buzz"
   */
  public static final String URL_FULL = "url.full";

  // Path: model/attributes/url/url__path.json
  /**
   * The URI path component.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "/foo"
   */
  public static final String URL_PATH = "url.path";

  // Path: model/attributes/url/url__path__parameter__[key].json
  /**
   * Decoded parameters extracted from a URL path. Usually added by client-side routing frameworks like vue-router.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Aliases: params.&lt;key&gt;, url.path.params.&lt;key&gt;<br>
   * Example: "url.path.parameter.id='123'"
   */
  public static final String URL_PATH_PARAMETER_KEY = "url.path.parameter.<key>";

  /**
   * Base key for {@link #URL_PATH_PARAMETER_KEY}. Use with a dynamic suffix, e.g. {@code URL_PATH_PARAMETER_KEY_BASE + "." + key}.
   */
  public static final String URL_PATH_PARAMETER_KEY_BASE = "url.path.parameter";

  // Path: model/attributes/url/url__path__params__[key].json
  /**
   * Decoded parameters extracted from a URL path. Usually added by client-side routing frameworks like vue-router.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Aliases: url.path.parameter.&lt;key&gt;, params.&lt;key&gt;<br>
   * Example: "url.path.params.id='123'"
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

  // Path: model/attributes/url/url__port.json
  /**
   * Server port number.
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: 1337
   */
  public static final String URL_PORT = "url.port";

  // Path: model/attributes/url/url__query.json
  /**
   * The query string present in the URL. Note that this does not contain the leading ? character, while the `http.query` attribute does.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Query string values can contain sensitive information. Clients should attempt to scrub parameters that might contain sensitive information.<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "foo=bar&amp;bar=baz"
   */
  public static final String URL_QUERY = "url.query";

  // Path: model/attributes/url/url__same_origin.json
  /**
   * Indicates that a URL has the same origin as the current page's origin in the browser.
   *
   * <p>Type: boolean<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: http.request.same_origin<br>
   * Example: true
   *
   * @deprecated Use {@link #HTTP_REQUEST_SAME_ORIGIN} (http.request.same_origin) instead - This attribute is being deprecated in favor of http.request.same_origin.
   */
  @Deprecated
  public static final String URL_SAME_ORIGIN = "url.same_origin";

  // Path: model/attributes/url/url__scheme.json
  /**
   * The URI scheme component identifying the used protocol.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.scheme<br>
   * Example: "https"
   */
  public static final String URL_SCHEME = "url.scheme";

  // Path: model/attributes/url/url__template.json
  /**
   * The low-cardinality template of an absolute URL path reference.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "/users/{id}"<br>
   * Example: "/users/:id"<br>
   * Example: "/about"
   */
  public static final String URL_TEMPLATE = "url.template";

  // Path: model/attributes/url.json
  /**
   * The URL of the resource that was fetched.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: url.full, http.url, aws.request.url, messaging.url, sentry.request.url<br>
   * Example: "https://example.com/test?foo=bar#buzz"
   *
   * @deprecated Use {@link #URL_FULL} (url.full) instead
   */
  @Deprecated
  public static final String URL = "url";

  // Path: model/attributes/user/user__email.json
  /**
   * User email address.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: sentry.user.email<br>
   * Example: "test@example.com"
   */
  public static final String USER_EMAIL = "user.email";

  // Path: model/attributes/user/user__full_name.json
  /**
   * User's full name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "John Smith"
   */
  public static final String USER_FULL_NAME = "user.full_name";

  // Path: model/attributes/user/user__geo__city.json
  /**
   * Human readable city name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.user.geo.city<br>
   * Example: "Toronto"
   */
  public static final String USER_GEO_CITY = "user.geo.city";

  // Path: model/attributes/user/user__geo__country_code.json
  /**
   * Two-letter country code (ISO 3166-1 alpha-2).
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.user.geo.country_code<br>
   * Example: "CA"
   */
  public static final String USER_GEO_COUNTRY_CODE = "user.geo.country_code";

  // Path: model/attributes/user/user__geo__region.json
  /**
   * Human readable region name or code.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.user.geo.region<br>
   * Example: "Canada"
   */
  public static final String USER_GEO_REGION = "user.geo.region";

  // Path: model/attributes/user/user__geo__subdivision.json
  /**
   * Human readable subdivision name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.user.geo.subdivision<br>
   * Example: "Ontario"
   */
  public static final String USER_GEO_SUBDIVISION = "user.geo.subdivision";

  // Path: model/attributes/user/user__geo__subregion.json
  /**
   * UN M49 subregion code of the user's location, derived from user.geo.country_code. Sub-Saharan Africa and Latin America and the Caribbean are split into their M49 intermediate regions.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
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
   * - `155` - Western Europe<br>
   * Aliases: sentry.user.geo.subregion<br>
   * Example: "155"<br>
   * Example: "21"
   */
  public static final String USER_GEO_SUBREGION = "user.geo.subregion";

  // Path: model/attributes/user/user__hash.json
  /**
   * Unique user hash to correlate information for a user in anonymized form.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: "8ae4c2993e0f4f3b8b2d1b1f3b5e8f4d"
   */
  public static final String USER_HASH = "user.hash";

  // Path: model/attributes/user/user__id.json
  /**
   * Unique identifier of the user.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: sentry.user.id<br>
   * Example: "S-1-5-21-202424912787-2692429404-2351956786-1000"
   */
  public static final String USER_ID = "user.id";

  // Path: model/attributes/user/user__ip_address.json
  /**
   * The IP address of the user.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Aliases: sentry.user.ip<br>
   * Example: "192.168.1.1"
   */
  public static final String USER_IP_ADDRESS = "user.ip_address";

  // Path: model/attributes/user/user__name.json
  /**
   * Short name or login/username of the user.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: sentry.user.username<br>
   * Example: "j.smith"
   */
  public static final String USER_NAME = "user.name";

  // Path: model/attributes/user/user__roles.json
  /**
   * Array of user roles at the time of the event.
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Example: ["admin","editor"]
   */
  public static final String USER_ROLES = "user.roles";

  // Path: model/attributes/user_agent/user_agent__original.json
  /**
   * Value of the HTTP User-Agent header sent by the client.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: Yes<br>
   * Visibility: public<br>
   * Aliases: http.user_agent<br>
   * Example: "Mozilla/5.0 (iPhone; CPU iPhone OS 14_7_1 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/14.1.2 Mobile/15E148 Safari/604.1"
   */
  public static final String USER_AGENT_ORIGINAL = "user_agent.original";

  // Path: model/attributes/vercel/vercel__ai__settings__context__[key].json
  /**
   * A runtime context property of a Vercel AI SDK call that the app included in telemetry through `telemetry.includeRuntimeContext`, with &lt;key&gt; being the top-level context property name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Runtime context is user-defined and can contain user data<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "vercel.ai.settings.context.tenantId='acme'"
   */
  public static final String VERCEL_AI_SETTINGS_CONTEXT_KEY = "vercel.ai.settings.context.<key>";

  /**
   * Base key for {@link #VERCEL_AI_SETTINGS_CONTEXT_KEY}. Use with a dynamic suffix, e.g. {@code VERCEL_AI_SETTINGS_CONTEXT_KEY_BASE + "." + key}.
   */
  public static final String VERCEL_AI_SETTINGS_CONTEXT_KEY_BASE = "vercel.ai.settings.context";

  // Path: model/attributes/vercel/vercel__ai__telemetry__metadata__[key].json
  /**
   * Metadata passed to a Vercel AI SDK call through `experimental_telemetry.metadata`, with &lt;key&gt; being the metadata key name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Metadata is user-defined and can contain user data<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "vercel.ai.telemetry.metadata.tenantId='acme'"
   */
  public static final String VERCEL_AI_TELEMETRY_METADATA_KEY = "vercel.ai.telemetry.metadata.<key>";

  /**
   * Base key for {@link #VERCEL_AI_TELEMETRY_METADATA_KEY}. Use with a dynamic suffix, e.g. {@code VERCEL_AI_TELEMETRY_METADATA_KEY_BASE + "." + key}.
   */
  public static final String VERCEL_AI_TELEMETRY_METADATA_KEY_BASE = "vercel.ai.telemetry.metadata";

  // Path: model/attributes/vercel/vercel__ai__tool_call__context__[key].json
  /**
   * A tool context property of a Vercel AI SDK tool call that the app included in telemetry through `telemetry.includeToolsContext`, with &lt;key&gt; being the top-level context property name.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto - Tool context is user-defined and can contain user data<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Has Dynamic Suffix: true<br>
   * Example: "vercel.ai.tool_call.context.units='metric'"
   */
  public static final String VERCEL_AI_TOOL_CALL_CONTEXT_KEY = "vercel.ai.tool_call.context.<key>";

  /**
   * Base key for {@link #VERCEL_AI_TOOL_CALL_CONTEXT_KEY}. Use with a dynamic suffix, e.g. {@code VERCEL_AI_TOOL_CALL_CONTEXT_KEY_BASE + "." + key}.
   */
  public static final String VERCEL_AI_TOOL_CALL_CONTEXT_KEY_BASE = "vercel.ai.tool_call.context";

  // Path: model/attributes/vercel/vercel__branch.json
  /**
   * Git branch name for Vercel project
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "main"
   */
  public static final String VERCEL_BRANCH = "vercel.branch";

  // Path: model/attributes/vercel/vercel__build_id.json
  /**
   * Identifier for the Vercel build (only present on build logs)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "bld_cotnkcr76"
   */
  public static final String VERCEL_BUILD_ID = "vercel.build_id";

  // Path: model/attributes/vercel/vercel__deployment_id.json
  /**
   * Identifier for the Vercel deployment
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "dpl_233NRGRjVZX1caZrXWtz5g1TAksD"
   */
  public static final String VERCEL_DEPLOYMENT_ID = "vercel.deployment_id";

  // Path: model/attributes/vercel/vercel__destination.json
  /**
   * Origin of the external content in Vercel (only on external logs)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "https://vitals.vercel-insights.com/v1"
   */
  public static final String VERCEL_DESTINATION = "vercel.destination";

  // Path: model/attributes/vercel/vercel__edge_type.json
  /**
   * Type of edge runtime in Vercel
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "edge-function"
   */
  public static final String VERCEL_EDGE_TYPE = "vercel.edge_type";

  // Path: model/attributes/vercel/vercel__entrypoint.json
  /**
   * Entrypoint for the request in Vercel
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "api/index.js"
   */
  public static final String VERCEL_ENTRYPOINT = "vercel.entrypoint";

  // Path: model/attributes/vercel/vercel__execution_region.json
  /**
   * Region where the request is executed
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "sfo1"
   */
  public static final String VERCEL_EXECUTION_REGION = "vercel.execution_region";

  // Path: model/attributes/vercel/vercel__id.json
  /**
   * Unique identifier for the log entry in Vercel
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "1573817187330377061717300000"
   */
  public static final String VERCEL_ID = "vercel.id";

  // Path: model/attributes/vercel/vercel__ja3_digest.json
  /**
   * JA3 fingerprint digest of Vercel request
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "769,47-53-5-10-49161-49162-49171-49172-50-56-19-4,0-10-11,23-24-25,0"
   */
  public static final String VERCEL_JA3_DIGEST = "vercel.ja3_digest";

  // Path: model/attributes/vercel/vercel__ja4_digest.json
  /**
   * JA4 fingerprint digest
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "t13d1516h2_8daaf6152771_02713d6af862"
   */
  public static final String VERCEL_JA4_DIGEST = "vercel.ja4_digest";

  // Path: model/attributes/vercel/vercel__log_type.json
  /**
   * Vercel log output type
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "stdout"
   */
  public static final String VERCEL_LOG_TYPE = "vercel.log_type";

  // Path: model/attributes/vercel/vercel__path.json
  /**
   * Function or dynamic path of the request in Vercel.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "/dynamic/[route].json"
   */
  public static final String VERCEL_PATH = "vercel.path";

  // Path: model/attributes/vercel/vercel__project_id.json
  /**
   * Identifier for the Vercel project
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "gdufoJxB6b9b1fEqr1jUtFkyavUU"
   */
  public static final String VERCEL_PROJECT_ID = "vercel.project_id";

  // Path: model/attributes/vercel/vercel__project_name.json
  /**
   * Name of the Vercel project
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "my-app"
   */
  public static final String VERCEL_PROJECT_NAME = "vercel.project_name";

  // Path: model/attributes/vercel/vercel__proxy__cache_id.json
  /**
   * Original request ID when request is served from cache
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "pdx1::v8g4b-1744143786684-93dafbc0f70d"
   */
  public static final String VERCEL_PROXY_CACHE_ID = "vercel.proxy.cache_id";

  // Path: model/attributes/vercel/vercel__proxy__client_ip.json
  /**
   * Client IP address
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "120.75.16.101"
   */
  public static final String VERCEL_PROXY_CLIENT_IP = "vercel.proxy.client_ip";

  // Path: model/attributes/vercel/vercel__proxy__host.json
  /**
   * Hostname of the request
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "test.vercel.app"
   */
  public static final String VERCEL_PROXY_HOST = "vercel.proxy.host";

  // Path: model/attributes/vercel/vercel__proxy__lambda_region.json
  /**
   * Region where lambda function executed
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "sfo1"
   */
  public static final String VERCEL_PROXY_LAMBDA_REGION = "vercel.proxy.lambda_region";

  // Path: model/attributes/vercel/vercel__proxy__method.json
  /**
   * HTTP method of the request
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "GET"
   */
  public static final String VERCEL_PROXY_METHOD = "vercel.proxy.method";

  // Path: model/attributes/vercel/vercel__proxy__path.json
  /**
   * Request path with query parameters
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "/dynamic/some-value.json?route=some-value"
   */
  public static final String VERCEL_PROXY_PATH = "vercel.proxy.path";

  // Path: model/attributes/vercel/vercel__proxy__path_type.json
  /**
   * How the request was served based on its path and project configuration
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "func"
   */
  public static final String VERCEL_PROXY_PATH_TYPE = "vercel.proxy.path_type";

  // Path: model/attributes/vercel/vercel__proxy__path_type_variant.json
  /**
   * Variant of the path type
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "api"
   */
  public static final String VERCEL_PROXY_PATH_TYPE_VARIANT = "vercel.proxy.path_type_variant";

  // Path: model/attributes/vercel/vercel__proxy__referer.json
  /**
   * Referer of the request
   *
   * <p>Type: string<br>
   * Apply Scrubbing: auto<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "*.vercel.app"
   */
  public static final String VERCEL_PROXY_REFERER = "vercel.proxy.referer";

  // Path: model/attributes/vercel/vercel__proxy__region.json
  /**
   * Region where the request is processed
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "sfo1"
   */
  public static final String VERCEL_PROXY_REGION = "vercel.proxy.region";

  // Path: model/attributes/vercel/vercel__proxy__response_byte_size.json
  /**
   * Size of the response in bytes
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1024
   */
  public static final String VERCEL_PROXY_RESPONSE_BYTE_SIZE = "vercel.proxy.response_byte_size";

  // Path: model/attributes/vercel/vercel__proxy__scheme.json
  /**
   * Protocol of the request
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "https"
   */
  public static final String VERCEL_PROXY_SCHEME = "vercel.proxy.scheme";

  // Path: model/attributes/vercel/vercel__proxy__status_code.json
  /**
   * HTTP status code of the proxy request
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 200
   */
  public static final String VERCEL_PROXY_STATUS_CODE = "vercel.proxy.status_code";

  // Path: model/attributes/vercel/vercel__proxy__timestamp.json
  /**
   * Unix timestamp when the proxy request was made
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 1573817250172
   */
  public static final String VERCEL_PROXY_TIMESTAMP = "vercel.proxy.timestamp";

  // Path: model/attributes/vercel/vercel__proxy__user_agent.json
  /**
   * User agent strings of the request
   *
   * <p>Type: string[]<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: ["Mozilla/5.0..."]
   */
  public static final String VERCEL_PROXY_USER_AGENT = "vercel.proxy.user_agent";

  // Path: model/attributes/vercel/vercel__proxy__vercel_cache.json
  /**
   * Cache status sent to the browser
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "REVALIDATED"
   */
  public static final String VERCEL_PROXY_VERCEL_CACHE = "vercel.proxy.vercel_cache";

  // Path: model/attributes/vercel/vercel__proxy__vercel_id.json
  /**
   * Vercel-specific identifier
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "sfo1::abc123"
   */
  public static final String VERCEL_PROXY_VERCEL_ID = "vercel.proxy.vercel_id";

  // Path: model/attributes/vercel/vercel__proxy__waf_action.json
  /**
   * Action taken by firewall rules
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "deny"
   */
  public static final String VERCEL_PROXY_WAF_ACTION = "vercel.proxy.waf_action";

  // Path: model/attributes/vercel/vercel__proxy__waf_rule_id.json
  /**
   * ID of the firewall rule that matched
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "rule_gAHz8jtSB1Gy"
   */
  public static final String VERCEL_PROXY_WAF_RULE_ID = "vercel.proxy.waf_rule_id";

  // Path: model/attributes/vercel/vercel__request_id.json
  /**
   * Identifier of the Vercel request
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "643af4e3-975a-4cc7-9e7a-1eda11539d90"
   */
  public static final String VERCEL_REQUEST_ID = "vercel.request_id";

  // Path: model/attributes/vercel/vercel__source.json
  /**
   * Origin of the Vercel log (build, edge, lambda, static, external, or firewall)
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "build"
   */
  public static final String VERCEL_SOURCE = "vercel.source";

  // Path: model/attributes/vercel/vercel__status_code.json
  /**
   * HTTP status code of the request (-1 means no response returned and the lambda crashed)
   *
   * <p>Type: integer<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: 200
   */
  public static final String VERCEL_STATUS_CODE = "vercel.status_code";

  // Path: model/attributes/websocket/websocket__event__name.json
  /**
   * The name of the event a WebSocket message is dispatched on.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "message"<br>
   * Example: "joinRoom"<br>
   * Example: "chat:typing"
   */
  public static final String WEBSOCKET_EVENT_NAME = "websocket.event.name";

  // Path: model/attributes/websocket/websocket__namespace.json
  /**
   * The namespace a WebSocket message is received on, for protocols that support namespaces, such as Socket.IO.
   *
   * <p>Type: string<br>
   * Apply Scrubbing: manual<br>
   * Defined in OTEL: No<br>
   * Visibility: public<br>
   * Example: "/"<br>
   * Example: "/chat"
   */
  public static final String WEBSOCKET_NAMESPACE = "websocket.namespace";
}
