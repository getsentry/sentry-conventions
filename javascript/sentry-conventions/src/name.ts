// This is an auto-generated file. Do not edit!

import { renderSpanTemplate } from './template';
import type { SpanTemplates, TemplateAttributes } from './template';

export type { SpanTemplates, TemplateAttributes } from './template';

/**
 * The span name templates of each group of span operations, as defined in `model/name`.
 */
export const SPAN_NAME_TEMPLATES: readonly SpanTemplates[] = [
  // Path: model/name/browser.json
  {
    ops: ['pageload'],
    templates: ['{{url.template}}', 'Pageload'],
  },
  {
    ops: ['navigation', 'navigation.redirect'],
    templates: ['{{url.template}}', 'Navigation'],
  },
  {
    ops: ['browser.cache'],
    templates: ['Cache lookup'],
  },
  {
    ops: ['browser.dns'],
    templates: ['DNS lookup'],
  },
  {
    ops: ['browser.connect'],
    templates: ['Connect'],
  },
  {
    ops: ['browser.tls_ssl'],
    templates: ['TLS handshake'],
  },
  {
    ops: ['browser.redirect'],
    templates: ['Redirect'],
  },
  {
    ops: ['browser.request'],
    templates: ['Request'],
  },
  {
    ops: ['browser.response'],
    templates: ['Response'],
  },
  {
    ops: ['browser.unload_event'],
    templates: ['Unload event'],
  },
  {
    ops: ['browser.dom_content_loaded_event'],
    templates: ['DOMContentLoaded event'],
  },
  {
    ops: ['browser.load_event'],
    templates: ['Load event'],
  },
  {
    ops: ['browser.paint'],
    templates: ['{{browser.paint.type}}', 'Paint'],
  },
  // Path: model/name/cache.json
  {
    ops: ['cache', 'cache.get', 'cache.put', 'cache.remove'],
    templates: ['cache.{{cache.operation}}', 'Cache operation'],
  },
  // Path: model/name/db.json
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
      '{{db.query.summary}}',
      '{{db.operation.name}} {{db.collection.name}}',
      '{{db.operation.name}} {{db.stored_procedure.name}}',
      '{{db.operation.name}} {{db.namespace}}',
      '{{db.operation.name}} {{server.address}}:{{server.port}}',
      '{{db.collection.name}}',
      '{{db.stored_procedure.name}}',
      '{{db.namespace}}',
      '{{server.address}}:{{server.port}}',
      '{{db.system.name}}',
      'Database operation',
    ],
  },
  // Path: model/name/faas.json
  {
    ops: ['function.aws', 'function.gcp', 'function.azure'],
    templates: ['{{faas.name}}', 'Serverless function execution'],
  },
  // Path: model/name/function.json
  {
    ops: ['function'],
    templates: ['{{code.function.name}}', 'Function execution'],
  },
  // Path: model/name/gen_ai.json
  {
    ops: ['gen_ai.create_agent', 'gen_ai.handoff', 'gen_ai.invoke_agent'],
    templates: [
      '{{gen_ai.operation.name}} {{gen_ai.agent.name}}',
      '{{gen_ai.operation.name}} {{gen_ai.pipeline.name}}',
      '{{gen_ai.operation.name}} {{gen_ai.function_id}}',
      '{{gen_ai.operation.name}}',
      'Generative AI agent operation',
    ],
  },
  {
    ops: [
      'gen_ai',
      'gen_ai.chat',
      'gen_ai.decide',
      'gen_ai.embeddings',
      'gen_ai.extract',
      'gen_ai.execute_tool',
      'gen_ai.generate_content',
      'gen_ai.rerank',
      'gen_ai.responses',
      'gen_ai.text_completion',
    ],
    templates: [
      '{{gen_ai.operation.name}} {{gen_ai.request.model}}',
      '{{gen_ai.operation.name}} {{gen_ai.tool.name}}',
      '{{gen_ai.operation.name}}',
      'Generative AI model operation',
    ],
  },
  {
    ops: ['gen_ai.memory.client'],
    templates: ['{{gen_ai.operation.name}}', 'Generative AI memory operation'],
  },
  // Path: model/name/graphql.json
  {
    ops: [
      'http.graphql',
      'http.graphql.query',
      'http.graphql.mutation',
      'http.graphql.subscription',
      'graphql.execute',
      'graphql.parse',
      'graphql.resolve',
      'graphql.request',
      'graphql.query',
      'graphql.mutation',
      'graphql.subscription',
      'graphql.validate',
    ],
    templates: ['GraphQL {{graphql.operation.type}}', 'GraphQL {{graphql.processing.type}}', 'GraphQL Operation'],
  },
  // Path: model/name/http.json
  {
    ops: ['http.client', 'http.client.stream'],
    templates: [
      '{{http.request.method}} {{http.route}}',
      '{{http.request.method}} {{url.template}}',
      '{{http.request.method}} {{url.domain}}',
      '{{http.request.method}}',
      'HTTP',
    ],
  },
  {
    ops: ['http.server'],
    templates: [
      '{{http.request.method}} {{http.route}}',
      '{{http.request.method}} {{url.template}}',
      '{{http.request.method}}',
      'HTTP',
    ],
  },
  // Path: model/name/mcp.json
  {
    ops: ['mcp.server'],
    templates: [
      '{{mcp.method.name}} {{gen_ai.tool.name}}',
      '{{mcp.method.name}} {{gen_ai.prompt.name}}',
      '{{mcp.method.name}}',
      'MCP server operation',
    ],
  },
  {
    ops: ['mcp.notification.client_to_server', 'mcp.notification.server_to_client'],
    templates: ['{{mcp.method.name}}', 'MCP notification'],
  },
  // Path: model/name/messaging.json
  {
    ops: [
      'topic',
      'topic.send',
      'topic.receive',
      'topic.process',
      'queue',
      'queue.publish',
      'queue.create',
      'queue.receive',
      'queue.process',
      'queue.settle',
      'queue.task',
      'queue.task.celery',
      'queue.task.rq',
      'queue.task.delayed_job',
      'queue.task.active_job',
      'queue.submit',
      'queue.submit.celery',
      'queue.resque',
      'queue.sidekiq',
    ],
    templates: [
      '{{messaging.operation.type}} {{messaging.destination.name}}',
      '{{messaging.operation.type}} {{server.address}}:{{server.port}}',
      '{{messaging.operation.type}}',
      'Messaging',
    ],
  },
  // Path: model/name/object.json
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
    templates: ['{{rpc.service}}.{{rpc.method}}', 'R2.{{cloudflare.r2.operation}}', 'Object storage operation'],
  },
  // Path: model/name/resource.json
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
    templates: ['{{url.domain}}', 'Resource'],
  },
  // Path: model/name/routing.json
  {
    ops: ['router'],
    templates: ['{{router.navigation.route.id}}', '{{http.route}}', '{{url.template}}', 'Router'],
  },
  // Path: model/name/rpc.json
  {
    ops: ['rpc'],
    templates: ['{{rpc.service}}.{{rpc.method}}', '{{rpc.method}}', '{{rpc.system.name}}', 'RPC call'],
  },
  // Path: model/name/ui.json
  {
    ops: ['ui.mount'],
    templates: ['{{ui.component_name}}', 'Component mount'],
  },
  {
    ops: ['ui.update'],
    templates: ['{{ui.component_name}}', 'Component update'],
  },
  {
    ops: ['ui.render'],
    templates: ['{{ui.component_name}}', 'Component render'],
  },
  {
    ops: ['ui.unmount'],
    templates: ['{{ui.component_name}}', 'Component unmount'],
  },
  {
    ops: ['ui.resolve'],
    templates: ['{{ui.component_name}}', 'Component resolve'],
  },
  {
    ops: ['ui.task'],
    templates: ['UI task'],
  },
  {
    ops: ['ui.long_task', 'ui.long_animation_frame'],
    templates: ['Main UI thread blocked'],
  },
  {
    ops: ['ui.action'],
    templates: ['{{router.navigation.route.id}}', '{{url.template}}', '{{http.route}}', 'UI action'],
  },
  {
    ops: ['ui.action.click'],
    templates: ['{{router.navigation.route.id}}', '{{url.template}}', '{{http.route}}', 'Click'],
  },
  {
    ops: ['ui.interaction.click'],
    templates: ['{{ui.component_name}}', 'Click'],
  },
  {
    ops: ['ui.interaction.hover'],
    templates: ['{{ui.component_name}}', 'Hover'],
  },
  {
    ops: ['ui.interaction.drag'],
    templates: ['{{ui.component_name}}', 'Drag'],
  },
  {
    ops: ['ui.interaction.press'],
    templates: ['{{ui.component_name}}', 'Key press'],
  },
  {
    ops: ['ui.webvital.lcp'],
    templates: ['{{ui.component_name}}', 'Largest contentful paint'],
  },
  {
    ops: ['ui.webvital.cls'],
    templates: ['{{ui.component_name}}', 'Layout shift'],
  },
  {
    ops: ['ui'],
    templates: ['{{ui.component_name}}', 'UI'],
  },
  // Path: model/name/web_server.json
  {
    ops: ['handler'],
    templates: ['{{http.route}}', 'Request handler'],
  },
  {
    ops: ['middleware'],
    templates: [
      '{{middleware.name}}',
      'middleware {{http.request.method}} {{url.template}}',
      'middleware {{http.request.method}}',
      'Middleware',
    ],
  },
  // Path: model/name/websocket.json
  {
    ops: ['websocket'],
    templates: [
      'WS {{websocket.namespace}} {{websocket.event.name}}',
      'WS {{websocket.event.name}}',
      'WebSocket message',
    ],
  },
];

/**
 * Builds the span name of a span with operation `op` from its attributes, the same way Relay does.
 *
 * Returns `undefined` if there are no templates for `op`, or none of them can be filled from `attributes`.
 */
export function getSpanName(op: string, attributes: TemplateAttributes): string | undefined {
  return renderSpanTemplate(SPAN_NAME_TEMPLATES, op, attributes);
}
