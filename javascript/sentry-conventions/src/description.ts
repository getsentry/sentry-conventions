// This is an auto-generated file. Do not edit!

import { renderSpanTemplate } from './template';
import type { SpanTemplates, TemplateAttributes } from './template';

export type { SpanTemplates, TemplateAttributes } from './template';

/**
 * The span description templates of each group of span operations, as defined in `model/description`.
 */
export const SPAN_DESCRIPTION_TEMPLATES: readonly SpanTemplates[] = [
  // Path: model/description/browser.json
  {
    ops: ['pageload'],
    templates: ['{{router.navigation.route.id}}', '{{url.template}}', '{{url.path}}', '{{url.full}}'],
  },
  {
    ops: ['navigation', 'navigation.redirect'],
    templates: ['{{router.navigation.route.id}}', '{{url.template}}', '{{url.path}}', '{{url.full}}'],
  },
  {
    ops: [
      'browser.cache',
      'browser.dns',
      'browser.connect',
      'browser.tls_ssl',
      'browser.redirect',
      'browser.request',
      'browser.response',
      'browser.unload_event',
      'browser.dom_content_loaded_event',
      'browser.load_event',
    ],
    templates: ['{{url.full}}', '{{url.path}}'],
  },
  {
    ops: ['browser.paint'],
    templates: ['{{browser.paint.type}}'],
  },
  // Path: model/description/cache.json
  {
    ops: ['cache', 'cache.get', 'cache.put', 'cache.remove'],
    templates: ['{{cache.key}}'],
  },
  // Path: model/description/db.json
  {
    ops: [
      'db',
      'db.query',
      'db.sql.query',
      'db.sql.prisma',
      'db.sql.active_record',
      'db.sql.execute',
      'db.sql.room',
      'db.sql.transaction',
      'db.redis',
      'redis',
    ],
    templates: [
      '{{db.query.text}}',
      '{{rpc.service}}.{{rpc.method}} {{aws.dynamodb.table_names}}.{{aws.dynamodb.index_name}}',
      '{{rpc.service}}.{{rpc.method}} {{aws.dynamodb.table_names}}',
      '{{rpc.service}}.{{rpc.method}}',
    ],
  },
  // Path: model/description/faas.json
  {
    ops: ['function.gcp'],
    templates: [
      '{{gcp.function.context.type}}',
      '{{gcp.function.context.event_type}}',
      '{{http.request.method}} {{url.path}}',
      '{{faas.name}}',
    ],
  },
  {
    ops: ['function.aws', 'function.azure'],
    templates: ['{{faas.name}} {{http.request.method}} {{http.route}}', '{{faas.name}}'],
  },
  // Path: model/description/function.json
  {
    ops: ['function'],
    templates: ['{{code.function.name}}'],
  },
  // Path: model/description/gen_ai.json
  {
    ops: ['gen_ai.create_agent', 'gen_ai.handoff', 'gen_ai.invoke_agent'],
    templates: [
      '{{gen_ai.operation.name}} {{gen_ai.agent.name}}',
      '{{gen_ai.operation.name}} {{gen_ai.function_id}}',
      '{{gen_ai.operation.name}}',
    ],
  },
  {
    ops: [
      'gen_ai',
      'gen_ai.chat',
      'gen_ai.decide',
      'gen_ai.embeddings',
      'gen_ai.extract',
      'gen_ai.generate_content',
      'gen_ai.rerank',
      'gen_ai.responses',
      'gen_ai.text_completion',
    ],
    templates: ['{{gen_ai.operation.name}} {{gen_ai.request.model}}', '{{gen_ai.operation.name}}'],
  },
  {
    ops: ['gen_ai.execute_tool'],
    templates: ['{{gen_ai.operation.name}} {{gen_ai.tool.name}}', '{{gen_ai.operation.name}}'],
  },
  {
    ops: ['gen_ai.memory.client'],
    templates: ['{{gen_ai.operation.name}}'],
  },
  // Path: model/description/graphql.json
  {
    ops: [
      'http.graphql',
      'http.graphql.query',
      'http.graphql.mutation',
      'http.graphql.subscription',
      'graphql',
      'graphql.execute',
      'graphql.parse',
      'graphql.resolve',
      'graphql.request',
      'graphql.query',
      'graphql.mutation',
      'graphql.subscription',
      'graphql.validate',
    ],
    templates: [
      '{{graphql.document}}',
      '{{graphql.operation.type}} {{graphql.operation.name}}',
      '{{graphql.operation.type}}',
      '{{graphql.processing.type}}',
    ],
  },
  // Path: model/description/http.json
  {
    ops: ['http.client', 'http.client.stream'],
    templates: [
      '{{http.request.method}} {{url.full}} ({{graphql.operation.type}} {{graphql.operation.name}})',
      '{{http.request.method}} {{url.full}} ({{graphql.operation.type}})',
      '{{http.request.method}} {{url.full}}',
    ],
  },
  {
    ops: ['http.server'],
    templates: [
      '{{http.request.method}} {{http.route}}',
      '{{http.request.method}} {{url.template}}',
      '{{http.request.method}} {{url.path}}',
      '{{http.request.method}} {{url.full}}',
    ],
  },
  // Path: model/description/mcp.json
  {
    ops: ['mcp.server'],
    templates: [
      '{{mcp.method.name}} {{gen_ai.tool.name}}',
      '{{mcp.method.name}} {{gen_ai.prompt.name}}',
      '{{mcp.method.name}} {{mcp.resource.uri}}',
      '{{mcp.method.name}}',
    ],
  },
  {
    ops: ['mcp.notification.client_to_server', 'mcp.notification.server_to_client'],
    templates: ['{{mcp.method.name}}'],
  },
  // Path: model/description/messaging.json
  {
    ops: [
      'queue',
      'queue.publish',
      'queue.create',
      'queue.receive',
      'queue.process',
      'queue.settle',
      'queue.submit.arq',
      'queue.task.arq',
      'queue.submit.celery',
      'queue.task.celery',
      'queue.task.dramatiq',
      'queue.submit.huey',
      'queue.task.huey',
      'queue.task.rq',
    ],
    templates: [
      '{{rpc.service}}.{{rpc.method}} {{messaging.destination.name}}',
      '{{messaging.destination.name}}',
      '{{rpc.service}}.{{rpc.method}}',
    ],
  },
  // Path: model/description/object.json
  {
    ops: [
      'object.get',
      'object.head',
      'object.put',
      'object.copy',
      'object.delete',
      'object.list',
      'object.upload_part',
      'object.multipart_upload.abort',
      'object.multipart_upload.create',
      'object.multipart_upload.complete',
    ],
    templates: [
      '{{rpc.service}}.{{rpc.method}} {{aws.s3.bucket}}',
      'R2.{{cloudflare.r2.operation}} {{cloudflare.r2.bucket}}',
    ],
  },
  // Path: model/description/resource.json
  {
    ops: [
      'resource',
      'resource.script',
      'resource.css',
      'resource.link',
      'resource.img',
      'resource.audio',
      'resource.video',
      'resource.iframe',
      'resource.other',
    ],
    templates: ['{{url.full}}'],
  },
  // Path: model/description/routing.json
  {
    ops: ['router'],
    templates: ['{{router.navigation.route.id}}', '{{http.route}}', '{{url.template}}', '{{url.path}}'],
  },
  // Path: model/description/rpc.json
  {
    ops: ['rpc'],
    templates: [
      '{{rpc.service}}.{{rpc.method}} {{aws.s3.bucket}}',
      '{{rpc.service}}.{{rpc.method}} {{faas.invoked_name}}',
      '{{rpc.service}}.{{rpc.method}} {{aws.lambda.target_function.name}}',
      '{{rpc.service}}.{{rpc.method}} {{aws.kinesis.stream_name}}',
      '{{rpc.service}}.{{rpc.method}} {{aws.step_functions.state_machine.name}}',
      '{{rpc.service}}.{{rpc.method}} {{aws.step_functions.activity.name}}',
      '{{rpc.service}}.{{rpc.method}} {{aws.secretsmanager.secret.name}}',
      '{{rpc.service}}.{{rpc.method}} {{messaging.destination.name}}',
      '{{rpc.service}}.{{rpc.method}}',
    ],
  },
  // Path: model/description/ui.json
  {
    ops: ['ui.mount', 'ui.update', 'ui.render', 'ui.unmount', 'ui.resolve', 'ui'],
    templates: ['{{ui.component_name}}'],
  },
  {
    ops: ['ui.long_task', 'ui.long_animation_frame'],
    templates: ['{{code.function.name}}', '{{browser.script.invoker}}'],
  },
  {
    ops: ['ui.action', 'ui.action.click'],
    templates: ['{{router.navigation.route.id}}', '{{url.template}}', '{{http.route}}', '{{url.path}}', '{{url.full}}'],
  },
  {
    ops: ['ui.interaction.click', 'ui.interaction.hover', 'ui.interaction.drag', 'ui.interaction.press'],
    templates: ['{{browser.web_vital.inp.target}}', '{{ui.component_name}}'],
  },
  {
    ops: ['ui.webvital.lcp'],
    templates: ['{{browser.web_vital.lcp.element}}', '{{ui.component_name}}'],
  },
  {
    ops: ['ui.webvital.cls'],
    templates: ['{{browser.web_vital.cls.source.1}}', '{{ui.component_name}}'],
  },
  // Path: model/description/web_server.json
  {
    ops: ['handler'],
    templates: ['{{http.route}}', '{{url.path}}'],
  },
  {
    ops: ['middleware'],
    templates: [
      '{{middleware.name}}',
      'middleware {{http.request.method}} {{url.template}}',
      'middleware {{http.request.method}}',
    ],
  },
  // Path: model/description/websocket.json
  {
    ops: ['websocket'],
    templates: ['{{websocket.namespace}} {{websocket.event.name}}', '{{websocket.event.name}}'],
  },
];

/**
 * Builds the span description of a span with operation `op` from its attributes, the same way Relay does.
 *
 * Returns `undefined` if there are no templates for `op`, or none of them can be filled from `attributes`.
 */
export function getSpanDescription(op: string, attributes: TemplateAttributes): string | undefined {
  return renderSpanTemplate(SPAN_DESCRIPTION_TEMPLATES, op, attributes);
}
