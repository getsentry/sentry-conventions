## 0.39.0

### New Features ✨

#### Attributes

- Add a span name convention for middleware by @chargome and @claude in [#856](https://github.com/getsentry/sentry-conventions/pull/856)
- Add score `descriptions` to the `gen_ai.decide` input schema by @RulaKhaled and @claude in [#855](https://github.com/getsentry/sentry-conventions/pull/855)
- Add app.start_phase and the React Native long task metric by @alwx in [#842](https://github.com/getsentry/sentry-conventions/pull/842)

#### Other

- (javascript) Export span name and description templates by @BYK with @sentry-junior in [#862](https://github.com/getsentry/sentry-conventions/pull/862)

### Bug Fixes 🐛

- (deps) Force css-what to 8.1.0 to patch GHSA-4x64-245j-54h4 by @Lms24 and @claude in [#859](https://github.com/getsentry/sentry-conventions/pull/859)

### Internal Changes 🔧

- (codeowners) Split ownership by language by @andreiborza and @claude in [#865](https://github.com/getsentry/sentry-conventions/pull/865)
- (craft) Stop publishing to internal pypi by @joshuarli with @sentry-junior in [#861](https://github.com/getsentry/sentry-conventions/pull/861)

## 0.38.0

### New Features ✨

#### Attributes

- Add deprecated server.socket.address attribute by @srothh in [#840](https://github.com/getsentry/sentry-conventions/pull/840)
- Add deprecated messaging.message.system by @srothh in [#841](https://github.com/getsentry/sentry-conventions/pull/841)
- Add missing log severity attributes by @srothh in [#831](https://github.com/getsentry/sentry-conventions/pull/831)
- Add WebSocket span name convention by @chargome and @claude in [#836](https://github.com/getsentry/sentry-conventions/pull/836)

### Bug Fixes 🐛

- (deps) Add token to Dependabot npm registry by @cleptric in [#852](https://github.com/getsentry/sentry-conventions/pull/852)

### Internal Changes 🔧

#### Deps

- Install npm packages through Socket Firewall by @cleptric with @sentry-junior in [#851](https://github.com/getsentry/sentry-conventions/pull/851)
- Bump dompurify from 3.4.17 to 3.5.0 by @Lms24 with @dependabot in [#849](https://github.com/getsentry/sentry-conventions/pull/849)
- Bump minimatch from 11.0.9 to 11.0.10 by @dependabot in [#850](https://github.com/getsentry/sentry-conventions/pull/850)

#### Other

- (attributes) Add descriptions for attribute namespaces by @Lms24 in [#755](https://github.com/getsentry/sentry-conventions/pull/755)
- (deps-dev) Bump tar from 7.5.19 to 8.0.2 by @dependabot in [#845](https://github.com/getsentry/sentry-conventions/pull/845)
- (python) Remove runtime deprecation warnings by @srothh in [#838](https://github.com/getsentry/sentry-conventions/pull/838)

## 0.37.0

### New Features ✨

#### Attributes

- Add schema for `gen_ai.decide` output by @alexander-alderman-webb in [#834](https://github.com/getsentry/sentry-conventions/pull/834)
- Add schema for `gen_ai.decide` input by @alexander-alderman-webb in [#833](https://github.com/getsentry/sentry-conventions/pull/833)
- Add schema for `gen_ai.extract` output by @andreiborza and @claude in [#835](https://github.com/getsentry/sentry-conventions/pull/835)
- Add schema for `gen_ai.extract` input by @andreiborza and @claude in [#832](https://github.com/getsentry/sentry-conventions/pull/832)
- Add db.response.returned_rows by @BYK with @sentry-junior in [#826](https://github.com/getsentry/sentry-conventions/pull/826)
- Add http.response.delivery_type and deprecate http.response_delivery_type by @msonnb with @sentry-junior in [#825](https://github.com/getsentry/sentry-conventions/pull/825)
- Add schema for chat-based `gen_ai.input.messages` by @alexander-alderman-webb in [#820](https://github.com/getsentry/sentry-conventions/pull/820)

### Bug Fixes 🐛

- (docs) Stop long attribute names from overflowing on mobile by @JPeer264 and @Lms24 with @sentry-junior in [#821](https://github.com/getsentry/sentry-conventions/pull/821)

## 0.36.0

### New Features ✨

- (attributes) Define client autonomous system attributes by @vjeranc and @codex in [#830](https://github.com/getsentry/sentry-conventions/pull/830)
- (python) Add support for Python 3.7 by @srothh in [#828](https://github.com/getsentry/sentry-conventions/pull/828)

### Documentation 📚

- (attributes) Clarify sentry.is_remote description by @ericapisani with @sentry-junior in [#822](https://github.com/getsentry/sentry-conventions/pull/822)

### Internal Changes 🔧

- (python) Remove TypedDict from python codegen by @srothh in [#827](https://github.com/getsentry/sentry-conventions/pull/827)

## 0.35.0

### New Features ✨

#### Attributes

- Generalize `sentry.client_sample_rate` by @alexander-alderman-webb in [#814](https://github.com/getsentry/sentry-conventions/pull/814)
- Add search alias types for unit-typed attributes by @mjq with @sentry-junior in [#815](https://github.com/getsentry/sentry-conventions/pull/815)
- Add schema for chat-based `gen_ai.output.messages` values by @alexander-alderman-webb in [#810](https://github.com/getsentry/sentry-conventions/pull/810)

#### Other

- (heroku) Add heroku.source attribute by @k-fish with @sentry-junior in [#816](https://github.com/getsentry/sentry-conventions/pull/816)

### Bug Fixes 🐛

- (deps) Bump vitest and @sentry/astro to resolve Dependabot alerts by @Lms24 and @claude in [#818](https://github.com/getsentry/sentry-conventions/pull/818)

### Internal Changes 🔧

#### Attributes

- Add deprecated `sentry.request.*` attributes by @alexander-alderman-webb in [#807](https://github.com/getsentry/sentry-conventions/pull/807)
- Add deprecated `sentry.os.*` attributes by @alexander-alderman-webb in [#805](https://github.com/getsentry/sentry-conventions/pull/805)
- Add deprecated `sentry.device.*` attributes by @alexander-alderman-webb in [#804](https://github.com/getsentry/sentry-conventions/pull/804)
- Add deprecated `sentry.runtime.name` by @alexander-alderman-webb in [#806](https://github.com/getsentry/sentry-conventions/pull/806)
- Add deprecated `sentry.thread.name` by @alexander-alderman-webb in [#808](https://github.com/getsentry/sentry-conventions/pull/808)
- Add deprecated `sentry.messaging.message.id` by @alexander-alderman-webb in [#809](https://github.com/getsentry/sentry-conventions/pull/809)
- Add deprecated `sentry.messaging.destination.name` by @alexander-alderman-webb in [#796](https://github.com/getsentry/sentry-conventions/pull/796)

#### Other

- Add minimal AGENTS.md by @k-fish with @sentry-junior in [#824](https://github.com/getsentry/sentry-conventions/pull/824)
- Remove leftover .claude project memory folder by @k-fish and @cursoragent in [#823](https://github.com/getsentry/sentry-conventions/pull/823)

## 0.34.0

### New Features ✨

#### Attributes

- Add `sentry.user` attribute by @ArthurKnaus and @claude in [#817](https://github.com/getsentry/sentry-conventions/pull/817)
- Add schema for `gen_ai.tool.call.arguments` by @alexander-alderman-webb in [#793](https://github.com/getsentry/sentry-conventions/pull/793)
- Add page.server_rendering.age attribute by @s1gr1d in [#799](https://github.com/getsentry/sentry-conventions/pull/799)
- Add schema for `gen_ai.tool.call.result` by @alexander-alderman-webb in [#794](https://github.com/getsentry/sentry-conventions/pull/794)
- Add schema for `gen_ai.system_instructions` by @alexander-alderman-webb in [#791](https://github.com/getsentry/sentry-conventions/pull/791)
- Add TypeScript type generation from OpenAPI schemas by @alexander-alderman-webb in [#771](https://github.com/getsentry/sentry-conventions/pull/771)
- Add Python type generation from OpenAPI schemas by @alexander-alderman-webb in [#769](https://github.com/getsentry/sentry-conventions/pull/769)
- Add schema for `gen_ai.tool.definitions` by @alexander-alderman-webb in [#767](https://github.com/getsentry/sentry-conventions/pull/767)

#### Other

- (model) Add Elixir runtime metrics by @solnic in [#768](https://github.com/getsentry/sentry-conventions/pull/768)
- Put schema types in type checking block by @alexander-alderman-webb in [#813](https://github.com/getsentry/sentry-conventions/pull/813)

### Bug Fixes 🐛

- (attributes) Describe pageload links for `cache_origin` and `server_request` by @s1gr1d in [#789](https://github.com/getsentry/sentry-conventions/pull/789)
- (scripts) Remove `undefined` reference notes from generated schema types by @andreiborza and @claude in [#811](https://github.com/getsentry/sentry-conventions/pull/811)

### Internal Changes 🔧

#### Attributes

- Disambiguate `gen_ai.output.messages` by @alexander-alderman-webb in [#802](https://github.com/getsentry/sentry-conventions/pull/802)
- Prevent splicing system messages out of `gen_ai.input.messages` by @alexander-alderman-webb in [#790](https://github.com/getsentry/sentry-conventions/pull/790)

#### Deps

- Bump @astrojs/svelte from 9.0.1 to 9.1.2 by @dependabot in [#798](https://github.com/getsentry/sentry-conventions/pull/798)
- Bump astro from 7.3.3 to 7.4.7 in /docs by @andreiborza with @dependabot and @sentry-junior in [#800](https://github.com/getsentry/sentry-conventions/pull/800)

#### Other

- (attribute) Disambiguate `gen_ai.response.time_to_first_chunk` by @alexander-alderman-webb in [#795](https://github.com/getsentry/sentry-conventions/pull/795)
- (codeowners) Move gen_ai attribute ownership to agent-tracing by @shellmayr in [#792](https://github.com/getsentry/sentry-conventions/pull/792)
- (python) Add srothh as CODEOWNER for Python codegen by @alexander-alderman-webb in [#812](https://github.com/getsentry/sentry-conventions/pull/812)
- (release) Bump craft to 3.9.0 and update config by @BYK with @sentry-junior in [#764](https://github.com/getsentry/sentry-conventions/pull/764)

### Other

- revert: Remove incomplete attribute transformations by @alexander-alderman-webb in [#801](https://github.com/getsentry/sentry-conventions/pull/801)

## 0.33.0

### Bug Fixes 🐛

#### Attributes

- Make `gen_ai.usage.*` token examples consistent by @cleptric and @claude in [#788](https://github.com/getsentry/sentry-conventions/pull/788)
- Note provider-specific values for `gen_ai.request.reasoning.level` by @cleptric and @claude in [#786](https://github.com/getsentry/sentry-conventions/pull/786)
- Fix typo in `gen_ai.usage.total_tokens` brief by @cleptric and @claude in [#787](https://github.com/getsentry/sentry-conventions/pull/787)
- Say `gen_ai.tool.definitions` must be stringified by @cleptric and @claude in [#785](https://github.com/getsentry/sentry-conventions/pull/785)
- Document reasoning parts for `gen_ai.*.messages` by @cleptric and @claude in [#784](https://github.com/getsentry/sentry-conventions/pull/784)

### Documentation 📚

- Fix intro wording in README and docs landing page by @cleptric and @claude in [#777](https://github.com/getsentry/sentry-conventions/pull/777)

### Internal Changes 🔧

- Bump GitHub Actions to Node 24 versions by @cleptric and @claude in [#783](https://github.com/getsentry/sentry-conventions/pull/783)

## 0.32.0

### New Features ✨

- (docs) Serve docs from conventions.sentry.dev by @cleptric in [#775](https://github.com/getsentry/sentry-conventions/pull/775)

### Bug Fixes 🐛

#### Attributes

- Describe parts message shape for `gen_ai.input.messages` by @cleptric and @claude in [#782](https://github.com/getsentry/sentry-conventions/pull/782)
- Document JSON parts shape for `gen_ai.system_instructions` by @andreiborza and @claude in [#779](https://github.com/getsentry/sentry-conventions/pull/779)

#### Other

- (docs) Collapse header nav into a menu on narrow screens by @evanpurkhiser with @sentry-junior in [#780](https://github.com/getsentry/sentry-conventions/pull/780)
- Fix typos in attribute, op, and measurement descriptions by @cleptric in [#776](https://github.com/getsentry/sentry-conventions/pull/776)

### Documentation 📚

- (attributes) Reserve enrichment namespace by @vgrozdanic and @cleptric in [#773](https://github.com/getsentry/sentry-conventions/pull/773)

### Internal Changes 🔧

- Remove Claude settings by @cleptric and @claude in [#778](https://github.com/getsentry/sentry-conventions/pull/778)
- Deprecate `gen_ai.rerank` op by @alexander-alderman-webb in [#765](https://github.com/getsentry/sentry-conventions/pull/765)
- Add andreiborza as CODEOWNER by @alexander-alderman-webb in [#774](https://github.com/getsentry/sentry-conventions/pull/774)

## 0.31.0

### New Features ✨

#### Attributes

- Add Vercel AI runtime and tool context attributes by @isaacs and @claude in [#756](https://github.com/getsentry/sentry-conventions/pull/756)
- Register user.geo.subregion and deprecated sentry.user.geo.subregion by @edwardgou-sentry in [#753](https://github.com/getsentry/sentry-conventions/pull/753)
- Add `faas.instance` attribute by @pabloDeputter in [#748](https://github.com/getsentry/sentry-conventions/pull/748)
- Add `faas.document.*` attributes by @pabloDeputter in [#747](https://github.com/getsentry/sentry-conventions/pull/747)
- Add page.server_rendering.type attribute by @s1gr1d in [#740](https://github.com/getsentry/sentry-conventions/pull/740)

#### Other

- (heroku) Add Heroku log drain attributes by @Dav1dde in [#772](https://github.com/getsentry/sentry-conventions/pull/772)
- (metrics) Generate metric name constants under a `metrics` subpath by @logaretm in [#757](https://github.com/getsentry/sentry-conventions/pull/757)

### Bug Fixes 🐛

- (attributes) Use `response` for `tool_call_response` in `gen_ai.input.messages` example by @alexander-alderman-webb in [#758](https://github.com/getsentry/sentry-conventions/pull/758)

### Internal Changes 🔧

- Remove `finish_reason` from `gen_ai.output.message` example by @alexander-alderman-webb in [#759](https://github.com/getsentry/sentry-conventions/pull/759)
- Deprecate `gen_ai.handoff` op by @alexander-alderman-webb in [#754](https://github.com/getsentry/sentry-conventions/pull/754)

## 0.30.0

### New Features ✨

- (attributes) Add Lambda Web Function attributes by @msonnb and @codex in [#715](https://github.com/getsentry/sentry-conventions/pull/715)

### Internal Changes 🔧

#### Deps

- Bump fast-uri from 3.1.7 to 3.1.9 by @Lms24 with @dependabot in [#751](https://github.com/getsentry/sentry-conventions/pull/751)
- Bump undici from 8.10.2 to 8.12.3 by @dependabot in [#749](https://github.com/getsentry/sentry-conventions/pull/749)
- Bump astro from 7.2.8 to 7.3.3 by @Lms24 with @dependabot in [#745](https://github.com/getsentry/sentry-conventions/pull/745)
- Bump dompurify from 3.4.16 to 3.4.17 by @Lms24 with @dependabot in [#743](https://github.com/getsentry/sentry-conventions/pull/743)

#### Other

- (deps-dev) Bump black from 26.3.1 to 26.10.1 in /python by @dependabot in [#744](https://github.com/getsentry/sentry-conventions/pull/744)
- Add `view.authenticate`, deprecated in favor of `view` by @alexander-alderman-webb in [#702](https://github.com/getsentry/sentry-conventions/pull/702)
- Add deprecated middleware ops set by the Python SDK by @alexander-alderman-webb and @Lms24 in [#694](https://github.com/getsentry/sentry-conventions/pull/694)
- Add `db.redis`, deprecated in favor of `db.query` by @alexander-alderman-webb in [#704](https://github.com/getsentry/sentry-conventions/pull/704)
- Add deprecated `ai.chat_completions.create.cohere` and `ai.embeddings.create.cohere` by @alexander-alderman-webb in [#695](https://github.com/getsentry/sentry-conventions/pull/695)

## 0.29.0

### New Features ✨

- (attributes) Add AWS Lambda, Step Functions and Secrets Manager name attributes by @pabloDeputter in [#716](https://github.com/getsentry/sentry-conventions/pull/716)
- (descriptions) Add descriptions for AWS SDK spans by service, operation and resource by @pabloDeputter in [#717](https://github.com/getsentry/sentry-conventions/pull/717)
- (names) Add span name and description rules for `object.*` ops by @pabloDeputter in [#707](https://github.com/getsentry/sentry-conventions/pull/707)

### Internal Changes 🔧

- (attributes) Use JSON for `aws.s3.delete` & document multi-collection `db.collection.name` by @pabloDeputter in [#711](https://github.com/getsentry/sentry-conventions/pull/711)

## 0.28.0

### New Features ✨

#### Attributes

- Add Hapi attributes `hapi.type`, `hapi.plugin.name`, and `hapi.ext.type` by @s1gr1d in [#741](https://github.com/getsentry/sentry-conventions/pull/741)
- Add experimental `gen_ai.extract` operation by @andreiborza in [#728](https://github.com/getsentry/sentry-conventions/pull/728)
- Remove next_trace from the sentry.link.type values by @s1gr1d in [#739](https://github.com/getsentry/sentry-conventions/pull/739)
- Add server_request as a sentry.link.type value by @s1gr1d in [#738](https://github.com/getsentry/sentry-conventions/pull/738)
- Add LCP and INP subpart attributes by @logaretm in [#712](https://github.com/getsentry/sentry-conventions/pull/712)
- Add message_origin as a sentry.link.type value by @JPeer264 in [#724](https://github.com/getsentry/sentry-conventions/pull/724)
- Add `aws.lambda.resource_mapping.id` attribute by @pabloDeputter in [#710](https://github.com/getsentry/sentry-conventions/pull/710)
- Add object to the `sentry.category` values by @pabloDeputter in [#721](https://github.com/getsentry/sentry-conventions/pull/721)
- Add http.request.duration by @loewenheim in [#697](https://github.com/getsentry/sentry-conventions/pull/697)

#### Names

- Add span name rules for `rpc` spans by @pabloDeputter in [#714](https://github.com/getsentry/sentry-conventions/pull/714)
- Add `queue.publish`/`create`/`receive`/`process`/`settle` to messaging span names by @pabloDeputter in [#705](https://github.com/getsentry/sentry-conventions/pull/705)

#### Other

- (descriptions) AWS Lambda function descriptions by @pabloDeputter in [#720](https://github.com/getsentry/sentry-conventions/pull/720)
- (docs) Add metrics page by @logaretm in [#733](https://github.com/getsentry/sentry-conventions/pull/733)
- (gen_ai) Add tool call result size attribute by @obostjancic in [#679](https://github.com/getsentry/sentry-conventions/pull/679)
- (metrics) Add browser bfcache and element timing metrics by @logaretm in [#729](https://github.com/getsentry/sentry-conventions/pull/729)
- (ops) Add `object.copy` op by @pabloDeputter in [#706](https://github.com/getsentry/sentry-conventions/pull/706)
- Add BullMQ attributes and metrics by @JPeer264 in [#690](https://github.com/getsentry/sentry-conventions/pull/690)
- Add `view.render` op by @alexander-alderman-webb in [#699](https://github.com/getsentry/sentry-conventions/pull/699)

### Bug Fixes 🐛

- (attributes) Apply consistent scrubbing across deprecations by @mjq in [#692](https://github.com/getsentry/sentry-conventions/pull/692)

### Documentation 📚

- (cache) Define `cache.ttl` for fractional and per-read TTLs by @s1gr1d in [#726](https://github.com/getsentry/sentry-conventions/pull/726)
- Clarify `cache.ttl` for 0, no expiry, and reads by @s1gr1d in [#725](https://github.com/getsentry/sentry-conventions/pull/725)

### Internal Changes 🔧

#### Deps

- Bump nanoid to 3.3.20 by @Lms24 in [#737](https://github.com/getsentry/sentry-conventions/pull/737)
- Bump vite from 8.2.1 to 8.3.5 by @dependabot in [#735](https://github.com/getsentry/sentry-conventions/pull/735)
- Bump markdown-it from 15.0.2 to 15.0.3 by @dependabot in [#736](https://github.com/getsentry/sentry-conventions/pull/736)

#### Other

- (attributes) Scrub S3 object keys by default by @pabloDeputter in [#713](https://github.com/getsentry/sentry-conventions/pull/713)
- (node) Bump Node to 22.23.4 by @oioki in [#742](https://github.com/getsentry/sentry-conventions/pull/742)
- (repo) Update CODEOWNERS to include @giortzisg by @Lms24 in [#708](https://github.com/getsentry/sentry-conventions/pull/708)
- Deprecate `gen_ai.responses` in favor of `gen_ai.chat` by @alexander-alderman-webb in [#703](https://github.com/getsentry/sentry-conventions/pull/703)
- Add deprecated messaging ops set by the Python SDK by @alexander-alderman-webb in [#693](https://github.com/getsentry/sentry-conventions/pull/693)
- Add `view.response.render` op, deprecated in favor of `view.render` by @alexander-alderman-webb in [#700](https://github.com/getsentry/sentry-conventions/pull/700)
- Add `event.django` op, deprecated in favor of `function` by @alexander-alderman-webb in [#698](https://github.com/getsentry/sentry-conventions/pull/698)

## 0.27.0

### New Features ✨

#### Attributes

- Add integrity policy attributes by @loewenheim in [#691](https://github.com/getsentry/sentry-conventions/pull/691)
- Deprecate legacy MCP tool result fields by @betegon in [#689](https://github.com/getsentry/sentry-conventions/pull/689)
- Align MCP conventions and OAuth client identity by @betegon in [#671](https://github.com/getsentry/sentry-conventions/pull/671)
- Add AWS service instrumentation attributes by @pabloDeputter in [#672](https://github.com/getsentry/sentry-conventions/pull/672)
- Add gen_ai memory conventions by @ArthurKnaus in [#653](https://github.com/getsentry/sentry-conventions/pull/653)

#### Other

- (model) Add metric model by @giortzisg in [#649](https://github.com/getsentry/sentry-conventions/pull/649)
- Add `enum_values` entries to shorten attribute briefs by @alexander-alderman-webb in [#685](https://github.com/getsentry/sentry-conventions/pull/685)

### Bug Fixes 🐛

#### Attributes

- Add `search_alias` to `sentry.link.type` attribute by @Lms24 in [#687](https://github.com/getsentry/sentry-conventions/pull/687)
- Remove `any` as valid attribute type by @Lms24 in [#677](https://github.com/getsentry/sentry-conventions/pull/677)

#### Other

- Use `path.posix.join` instead of `path.join` for Windows compatibility by @alexander-alderman-webb in [#688](https://github.com/getsentry/sentry-conventions/pull/688)

### Documentation 📚

- (contributing) Document process for fixing a misnamed attribute by @sentry-junior in [#673](https://github.com/getsentry/sentry-conventions/pull/673)

### Internal Changes 🔧

#### Deps

- Bump sharp from 0.35.4 to 0.35.5 by @dependabot in [#683](https://github.com/getsentry/sentry-conventions/pull/683)
- Bump source-map-js from 1.2.1 to 1.2.2 by @dependabot in [#675](https://github.com/getsentry/sentry-conventions/pull/675)
- Bump smol-toml from 1.8.0 to 1.9.0 by @dependabot in [#674](https://github.com/getsentry/sentry-conventions/pull/674)
- Bump postcss-selector-parser from 7.1.4 to 7.1.6 by @dependabot in [#676](https://github.com/getsentry/sentry-conventions/pull/676)

#### Other

- (deps-dev) Bump oxfmt to 0.72.0 to pull in patched tinypool by @Lms24 in [#682](https://github.com/getsentry/sentry-conventions/pull/682)
- (docs) Add link preview meta tags by @Lms24 in [#667](https://github.com/getsentry/sentry-conventions/pull/667)
- (publish) Stop `npm version` from rewriting `yarn.lock` by @Lms24 in [#678](https://github.com/getsentry/sentry-conventions/pull/678)
- Deprecate `gen_ai.evaluate` in favor of new `gen_ai.decide` by @alexander-alderman-webb in [#696](https://github.com/getsentry/sentry-conventions/pull/696)
- Add "evaluate" as a well-known value for `gen_ai.operation.name` by @alexander-alderman-webb in [#680](https://github.com/getsentry/sentry-conventions/pull/680)
- Deprecate `mcp.tool.result.content_count` by @alexander-alderman-webb in [#669](https://github.com/getsentry/sentry-conventions/pull/669)

## 0.26.0

### New Features ✨

#### Attributes

- Add `vercel.ai.telemetry.metadata.<key>` attribute by @isaacs in [#662](https://github.com/getsentry/sentry-conventions/pull/662)
- Add `nel.sampling_fraction` by @loewenheim in [#668](https://github.com/getsentry/sentry-conventions/pull/668)

#### Op

- Add gen_ai.evaluate op by @andreiborza in [#650](https://github.com/getsentry/sentry-conventions/pull/650)
- Deprecate framework-specific span ops by @Lms24 in [#622](https://github.com/getsentry/sentry-conventions/pull/622)
- Add span op deprecation support by @Lms24 in [#621](https://github.com/getsentry/sentry-conventions/pull/621)

### Bug Fixes 🐛

- (descriptions) Define template substitution for array values by @s1gr1d in [#663](https://github.com/getsentry/sentry-conventions/pull/663)
- (gen_ai) Map Anthropic tool results to canonical attribute by @obostjancic in [#660](https://github.com/getsentry/sentry-conventions/pull/660)

### Internal Changes 🔧

#### Deps

- Bump brace-expansion from 5.0.9 to 5.0.12 by @dependabot in [#665](https://github.com/getsentry/sentry-conventions/pull/665)
- Bump devalue from 5.9.2 to 5.9.4 by @dependabot in [#666](https://github.com/getsentry/sentry-conventions/pull/666)
- Bump dompurify from 3.4.13 to 3.4.16 by @dependabot in [#664](https://github.com/getsentry/sentry-conventions/pull/664)

## 0.25.0

### New Features ✨

#### Docs

- Move LLM links to the footer by @cleptric in [#654](https://github.com/getsentry/sentry-conventions/pull/654)
- Add Vercel PR previews by @sentry-junior in [#651](https://github.com/getsentry/sentry-conventions/pull/651)

#### Other

- (attributes) Add `sentry.link.type` span link attribute by @Lms24 in [#656](https://github.com/getsentry/sentry-conventions/pull/656)

### Bug Fixes 🐛

- (docs) Render inline code in convention descriptions by @sentry-junior in [#652](https://github.com/getsentry/sentry-conventions/pull/652)

### Documentation 📚

- Specify TTL lifetime by @s1gr1d in [#648](https://github.com/getsentry/sentry-conventions/pull/648)

### Internal Changes 🔧

- (attributes) Add in deprecated search aliases for replay id by @nsdeschenes in [#657](https://github.com/getsentry/sentry-conventions/pull/657)
- (search-metadata) Add deprecated field to search metadata by @nsdeschenes in [#658](https://github.com/getsentry/sentry-conventions/pull/658)
- Add alexander-alderman-webb to CODEOWNERS by @cleptric in [#655](https://github.com/getsentry/sentry-conventions/pull/655)

## 0.24.0

### New Features ✨

#### Attributes

- Add internal `sentry.is_localhost` attribute by @Lms24 in [#646](https://github.com/getsentry/sentry-conventions/pull/646)
- Add the INP target and interaction type attributes by @logaretm in [#641](https://github.com/getsentry/sentry-conventions/pull/641)
- Deprecate the web vital report event attributes by @logaretm in [#642](https://github.com/getsentry/sentry-conventions/pull/642)
- Add React Native native module call attributes by @alwx in [#564](https://github.com/getsentry/sentry-conventions/pull/564)
- Use the web-vitals navigation types as-is for `browser.navigation.type` by @logaretm in [#640](https://github.com/getsentry/sentry-conventions/pull/640)
- Add legacy gen_ai cache token attributes (deprecated) by @JPeer264 in [#582](https://github.com/getsentry/sentry-conventions/pull/582)

#### Other

- (names) Add span name and description conventions for `ui.*` ops by @Lms24 in [#643](https://github.com/getsentry/sentry-conventions/pull/643)
- (op) Add `ui.resolve` span op by @Lms24 in [#633](https://github.com/getsentry/sentry-conventions/pull/633)
- (replays) Define `replayId` as a deprecated attribute by @mjq in [#401](https://github.com/getsentry/sentry-conventions/pull/401)

### Internal Changes 🔧

#### Deps

- Bump devalue from 5.8.1 to 5.9.2 by @dependabot in [#639](https://github.com/getsentry/sentry-conventions/pull/639)
- Bump smol-toml from 1.6.1 to 1.8.0 by @dependabot in [#635](https://github.com/getsentry/sentry-conventions/pull/635)

#### Other

- Limit `device.name` to mobile devices and alias `server_name` to `server.address` by @alexander-alderman-webb in [#647](https://github.com/getsentry/sentry-conventions/pull/647)
- Broaden `server.address` brief to also allow hostnames by @alexander-alderman-webb in [#645](https://github.com/getsentry/sentry-conventions/pull/645)

## 0.23.0

### New Features ✨

- (attributes) Add `cache.item_age` and `cache.tags` by @s1gr1d in [#637](https://github.com/getsentry/sentry-conventions/pull/637)

### Bug Fixes 🐛

- (attributes) Remove accidentally merged attribute transformation by @Lms24 in [#638](https://github.com/getsentry/sentry-conventions/pull/638)

## 0.22.0

### New Features ✨

#### Attributes

- Add `browser.navigation.id` by @logaretm in [#634](https://github.com/getsentry/sentry-conventions/pull/634)
- Replace `fs_error` in favor of `error.type` by @JPeer264 in [#589](https://github.com/getsentry/sentry-conventions/pull/589)
- Complete the `gen_ai.tool.definitions` alias group by @JPeer264 in [#595](https://github.com/getsentry/sentry-conventions/pull/595)
- Add `sveltekit.*` attributes emitted by SvelteKit's native spans by @Lms24 in [#611](https://github.com/getsentry/sentry-conventions/pull/611)
- Add browser.navigation.type, move navigation._ to router.navigation._ by @logaretm in [#600](https://github.com/getsentry/sentry-conventions/pull/600)
- Add `langchain.chain.name` (deprecated) in favor of `gen_ai.pipeline.name` by @RulaKhaled in [#599](https://github.com/getsentry/sentry-conventions/pull/599)
- Add `browser.paint.type` by @Lms24 in [#606](https://github.com/getsentry/sentry-conventions/pull/606)

#### Descriptions

- Add more fine grained `function.gcp` span description rules by @Lms24 in [#624](https://github.com/getsentry/sentry-conventions/pull/624)
- Add `graphql` span description rules by @Lms24 in [#616](https://github.com/getsentry/sentry-conventions/pull/616)

#### Names

- Add FAAS function span name and description rules by @Lms24 in [#617](https://github.com/getsentry/sentry-conventions/pull/617)
- Add `function` span name and description rules by @Lms24 in [#618](https://github.com/getsentry/sentry-conventions/pull/618)
- Add `browser.*` span name and description rules by @Lms24 in [#607](https://github.com/getsentry/sentry-conventions/pull/607)
- Add `cache` span name rules by @Lms24 in [#605](https://github.com/getsentry/sentry-conventions/pull/605)

#### Other

- (op) Add mobile OTA update span operations by @antonis in [#540](https://github.com/getsentry/sentry-conventions/pull/540)
- (search-attributes) Add search attribute names by @nsdeschenes in [#610](https://github.com/getsentry/sentry-conventions/pull/610)

### Bug Fixes 🐛

- (attributes) Set `db.query.text` scrubbing to `auto` by @loewenheim in [#625](https://github.com/getsentry/sentry-conventions/pull/625)
- (descriptions) Add graphql-enhanced http.client span description template by @Lms24 in [#613](https://github.com/getsentry/sentry-conventions/pull/613)

### Internal Changes 🔧

#### Deps

- Bump astro from 7.1.0 to 7.2.8 by @dependabot in [#628](https://github.com/getsentry/sentry-conventions/pull/628)
- Bump sharp from 0.35.3 to 0.35.4 by @dependabot in [#630](https://github.com/getsentry/sentry-conventions/pull/630)
- Bump js-yaml from 4.3.1 to 4.3.2 by @dependabot in [#631](https://github.com/getsentry/sentry-conventions/pull/631)
- Bump svgo from 4.0.2 to 4.1.0 by @dependabot in [#627](https://github.com/getsentry/sentry-conventions/pull/627)
- Bump browserslist from 4.28.2 to 4.28.8 by @dependabot in [#614](https://github.com/getsentry/sentry-conventions/pull/614)
- Bump fast-uri from 3.1.5 to 3.1.7 by @dependabot in [#612](https://github.com/getsentry/sentry-conventions/pull/612)

#### Names

- Clarify GraphQL OTel divergence note by @andreiborza in [#626](https://github.com/getsentry/sentry-conventions/pull/626)
- Add OTel divergence note for graphql span names by @Lms24 in [#615](https://github.com/getsentry/sentry-conventions/pull/615)

#### Other

- (attributes) Clarify parameter name casing by @Lms24 in [#632](https://github.com/getsentry/sentry-conventions/pull/632)
- (deps-dev) Bump vitest from 4.1.9 to 4.1.11 by @dependabot in [#629](https://github.com/getsentry/sentry-conventions/pull/629)
- (descriptions) Fix `http.client` span description example by @Lms24 in [#603](https://github.com/getsentry/sentry-conventions/pull/603)

## 0.21.0

### New Features ✨

#### Attributes

- Complete `net.*` aliases and transform `net.transport` by @JPeer264 in [#588](https://github.com/getsentry/sentry-conventions/pull/588)
- Name the replacements for the deprecated `http.target` by @JPeer264 in [#587](https://github.com/getsentry/sentry-conventions/pull/587)
- Add `url.path.params.<key>` (deprecated) in favor of `url.path.parameter.<key>` by @JPeer264 in [#586](https://github.com/getsentry/sentry-conventions/pull/586)
- Add `graphql.source` (deprecated) in favor of `graphql.document` by @JPeer264 in [#584](https://github.com/getsentry/sentry-conventions/pull/584)
- Add legacy Vercel AI span attributes (deprecated) by @JPeer264 in [#583](https://github.com/getsentry/sentry-conventions/pull/583)
- Add legacy AMQP and Redis span attributes (deprecated) by @JPeer264 in [#581](https://github.com/getsentry/sentry-conventions/pull/581)
- Add HTTP body size and status text attributes by @msonnb in [#574](https://github.com/getsentry/sentry-conventions/pull/574)
- Add graphql.processing.type by @andreiborza in [#572](https://github.com/getsentry/sentry-conventions/pull/572)

#### Other

- (descriptions) Add `gen_ai` span description inference rules by @Lms24 in [#578](https://github.com/getsentry/sentry-conventions/pull/578)
- (span-names) Add `url.domain`rule for `http.client` spans by @Lms24 in [#575](https://github.com/getsentry/sentry-conventions/pull/575)

### Bug Fixes 🐛

#### Names

- Add `gen_ai.function_id` and `gen_ai.pipeline.name` to agent span name templates by @RulaKhaled in [#593](https://github.com/getsentry/sentry-conventions/pull/593)
- Add missing `gen_ai` ops to span name rules by @Lms24 in [#579](https://github.com/getsentry/sentry-conventions/pull/579)
- Include tool name in `gen_ai.execute_tool` span names by @Lms24 in [#580](https://github.com/getsentry/sentry-conventions/pull/580)
- Correct graphql span name examples by @andreiborza in [#573](https://github.com/getsentry/sentry-conventions/pull/573)

#### Other

- Alias `server_name` to `device.name` instead of `server.address` by @alexander-alderman-webb in [#602](https://github.com/getsentry/sentry-conventions/pull/602)
- Force use of Socket PyPI by @sentrivana in [#598](https://github.com/getsentry/sentry-conventions/pull/598)

### Internal Changes 🔧

- (attributes) Add search alias for segment name by @nsdeschenes in [#577](https://github.com/getsentry/sentry-conventions/pull/577)
- (search-metadata) Add visibility field by @nsdeschenes in [#597](https://github.com/getsentry/sentry-conventions/pull/597)

## 0.20.0

### Breaking Changes 🛠

- (ops) Drop category prefix and `SPAN_OP` suffix from `op` constants by @Lms24 in [#565](https://github.com/getsentry/sentry-conventions/pull/565)

### New Features ✨

#### Attributes

- Add compact search metadata export by @nsdeschenes in [#569](https://github.com/getsentry/sentry-conventions/pull/569)
- Add search alias metadata by @cleptric in [#492](https://github.com/getsentry/sentry-conventions/pull/492)
- Add `sentry.event.serialized_meta` by @mjq in [#566](https://github.com/getsentry/sentry-conventions/pull/566)
- Change `sentry.description` scrubbing policy to `manual` by @Lms24 in [#555](https://github.com/getsentry/sentry-conventions/pull/555)

#### Op

- Add `handler` op by @msonnb in [#554](https://github.com/getsentry/sentry-conventions/pull/554)
- Add `router` span operation by @msonnb in [#551](https://github.com/getsentry/sentry-conventions/pull/551)

#### Other

- (ops) Add MCP ops by @msonnb in [#558](https://github.com/getsentry/sentry-conventions/pull/558)
- (packages) Expose attribute key chains on `ATTRIBUTE_METADATA` by @Lms24 in [#508](https://github.com/getsentry/sentry-conventions/pull/508)

### Bug Fixes 🐛

- (attributes) Add status `backfill` to deprecated attributes with renamed replacements by @Lms24 in [#571](https://github.com/getsentry/sentry-conventions/pull/571)
- (docs) Add missing file and test docs building in CI by @Lms24 in [#568](https://github.com/getsentry/sentry-conventions/pull/568)
- (ops) Add `http.client.stream` to `http.client` name and description rules by @msonnb in [#553](https://github.com/getsentry/sentry-conventions/pull/553)

### Internal Changes 🔧

#### Deps

- Bump dompurify from 3.4.12 to 3.4.13 by @dependabot in [#559](https://github.com/getsentry/sentry-conventions/pull/559)
- Bump js-yaml from 4.3.0 to 4.3.1 by @dependabot in [#560](https://github.com/getsentry/sentry-conventions/pull/560)

#### Other

- (docs) Add Sentry Astro SDK by @Lms24 in [#563](https://github.com/getsentry/sentry-conventions/pull/563)
- Type-check TypeScript sources by @Lms24 in [#567](https://github.com/getsentry/sentry-conventions/pull/567)
- Unstale yarn.lock by @Lms24 in [#561](https://github.com/getsentry/sentry-conventions/pull/561)

## 0.19.0

### Breaking Changes 🛠

- (op) Add `gen_ai` prefix to existing ops and add `embeddings`, `generate_content`, and `rerank` ops by @msonnb in [#543](https://github.com/getsentry/sentry-conventions/pull/543)

### New Features ✨

#### Attributes

- Add `sentry.event.serialized_*` attributes by @mjq in [#556](https://github.com/getsentry/sentry-conventions/pull/556)
- Add browser.bfcache.\* attributes by @logaretm in [#513](https://github.com/getsentry/sentry-conventions/pull/513)
- Add `query`, deprecated in favor of `db.query.text` by @alexander-alderman-webb in [#530](https://github.com/getsentry/sentry-conventions/pull/530)
- Add `aws.operation_name`, deprecated in favor of `rpc.method` by @alexander-alderman-webb in [#536](https://github.com/getsentry/sentry-conventions/pull/536)
- Add `db.params`, deprecated in favor of `db.query.parameter.<key>` by @alexander-alderman-webb in [#529](https://github.com/getsentry/sentry-conventions/pull/529)
- Add `code`, deprecated in favor of `rpc.response.status_code` by @alexander-alderman-webb in [#533](https://github.com/getsentry/sentry-conventions/pull/533)
- Add `django.function_name`, deprecated in favor of `code.function.name` by @alexander-alderman-webb in [#538](https://github.com/getsentry/sentry-conventions/pull/538)
- Add `port`, deprecated in favor of `server.port` by @alexander-alderman-webb in [#532](https://github.com/getsentry/sentry-conventions/pull/532)
- Add `redis.command`, deprecated in favor of `db.operation.name` by @alexander-alderman-webb in [#531](https://github.com/getsentry/sentry-conventions/pull/531)
- Add `address`, deprecated in favor of `server.address` by @alexander-alderman-webb in [#534](https://github.com/getsentry/sentry-conventions/pull/534)
- Add `aws_region`, deprecated in favor of `cloud.region` by @alexander-alderman-webb in [#537](https://github.com/getsentry/sentry-conventions/pull/537)
- Add `gcp_region`, deprecated in favor of `cloud.region` by @alexander-alderman-webb in [#535](https://github.com/getsentry/sentry-conventions/pull/535)
- Add `django.middleware_name` (deprecated) in favor of `middleware.name` by @alexander-alderman-webb in [#520](https://github.com/getsentry/sentry-conventions/pull/520)
- Add `starlite.middleware_name` (deprecated) in favor of `middleware.name` by @alexander-alderman-webb in [#519](https://github.com/getsentry/sentry-conventions/pull/519)
- Add `aws.request.url` (deprecated) in favor of `url.full` by @sentrivana in [#488](https://github.com/getsentry/sentry-conventions/pull/488)
- Add `subprocess.pid` (deprecated) in favor of `process.pid` by @sentrivana in [#487](https://github.com/getsentry/sentry-conventions/pull/487)
- Add `litestar.middleware_name` (deprecated) in favor of `middleware.name` by @sentrivana in [#486](https://github.com/getsentry/sentry-conventions/pull/486)
- Add `starlette.middleware_name` (deprecated) in favor of `middleware.name` by @sentrivana in [#485](https://github.com/getsentry/sentry-conventions/pull/485)
- Add `redis.key` (deprecated) in favor of `db.redis.key` by @sentrivana in [#484](https://github.com/getsentry/sentry-conventions/pull/484)
- Add `db.mongodb.collection` (deprecated) in favor of `db.collection.name` by @sentrivana in [#483](https://github.com/getsentry/sentry-conventions/pull/483)
- Add Kafka messaging attributes by @chargome in [#474](https://github.com/getsentry/sentry-conventions/pull/474)
- Deprecate rpc.grpc.status_code in favor of rpc.response.status_code by @lucas-zimerman in [#494](https://github.com/getsentry/sentry-conventions/pull/494)
- Add deprecated messaging.destination_kind by @andreiborza in [#509](https://github.com/getsentry/sentry-conventions/pull/509)
- Add `sentry.segment.name.source` attribute by @Lms24 in [#466](https://github.com/getsentry/sentry-conventions/pull/466)
- Add attribute transformations by @constantinius in [#465](https://github.com/getsentry/sentry-conventions/pull/465)
- Add stable app vitals attributes by @buenaflor in [#493](https://github.com/getsentry/sentry-conventions/pull/493)
- Deprecate `sentry.frames.*` attributes by @buenaflor in [#500](https://github.com/getsentry/sentry-conventions/pull/500)
- Add missing AI legacy aliases from Relay SpanData by @vgrozdanic in [#498](https://github.com/getsentry/sentry-conventions/pull/498)

#### Op

- Add general `measure` span operation by @msonnb in [#550](https://github.com/getsentry/sentry-conventions/pull/550)
- Add browser resource, timing phase, and UI span operations by @msonnb in [#547](https://github.com/getsentry/sentry-conventions/pull/547)
- Add object storage span operations by @msonnb in [#545](https://github.com/getsentry/sentry-conventions/pull/545)
- Add `http.client.stream` op by @msonnb in [#544](https://github.com/getsentry/sentry-conventions/pull/544)

#### Other

- (conventions) Support multiple examples by @Lms24 in [#505](https://github.com/getsentry/sentry-conventions/pull/505)
- (descriptions) Add `http.route` description template for `http.server` span description inference by @Lms24 in [#518](https://github.com/getsentry/sentry-conventions/pull/518)
- (ops) Add `navigation.redirect` op and update name and description rules by @Lms24 in [#522](https://github.com/getsentry/sentry-conventions/pull/522)

### Internal Changes 🔧

#### Attribute

- Add more examples for valid `sentry.kind` values by @Lms24 in [#517](https://github.com/getsentry/sentry-conventions/pull/517)
- Improve `db.statement` example and add deprecation reason by @Lms24 in [#501](https://github.com/getsentry/sentry-conventions/pull/501)

#### Attributes

- Disambiguate `http.route` and `url.template` attributes by @Lms24 in [#521](https://github.com/getsentry/sentry-conventions/pull/521)
- Improve description of `sentry.segment.name.source` by @Lms24 in [#511](https://github.com/getsentry/sentry-conventions/pull/511)
- Deprecate `sentry.span.source` and change backfill status of `sentry.source` by @Lms24 in [#510](https://github.com/getsentry/sentry-conventions/pull/510)

#### Deps

- Bump fast-uri from 3.1.4 to 3.1.5 by @dependabot in [#557](https://github.com/getsentry/sentry-conventions/pull/557)
- Bump postcss from 8.5.15 to 8.5.25 by @dependabot in [#549](https://github.com/getsentry/sentry-conventions/pull/549)
- Bump dompurify from 3.4.11 to 3.4.12 by @dependabot in [#525](https://github.com/getsentry/sentry-conventions/pull/525)
- Bump fast-uri from 3.1.2 to 3.1.4 by @dependabot in [#526](https://github.com/getsentry/sentry-conventions/pull/526)
- Bump svgo from 4.0.1 to 4.0.2 by @dependabot in [#524](https://github.com/getsentry/sentry-conventions/pull/524)
- Bump js-yaml from 4.2.0 to 4.3.0 by @dependabot in [#516](https://github.com/getsentry/sentry-conventions/pull/516)
- Bump astro from 6.4.7 to 7.1.0 in /docs by @dependabot in [#514](https://github.com/getsentry/sentry-conventions/pull/514)

#### Other

- (attrs) Backport attributes and normalizations from Relay by @Dav1dde in [#497](https://github.com/getsentry/sentry-conventions/pull/497)
- (codeowners) Assign telemetry-experience to gen_ai/ai attributes by @vgrozdanic in [#506](https://github.com/getsentry/sentry-conventions/pull/506)
- (deps-dev) Bump tar from 7.5.16 to 7.5.19 by @dependabot in [#515](https://github.com/getsentry/sentry-conventions/pull/515)
- (release) Show version in workflow run title by @constantinius in [#504](https://github.com/getsentry/sentry-conventions/pull/504)

## 0.17.0

### New Features ✨

#### Attributes

- Remove gen AI reasoning effort by @constantinius in [#503](https://github.com/getsentry/sentry-conventions/pull/503)
- Deprecate gen AI reasoning effort by @constantinius in [#502](https://github.com/getsentry/sentry-conventions/pull/502)
- Add `sentry.pageload.span_id` attribute by @Lms24 in [#495](https://github.com/getsentry/sentry-conventions/pull/495)
- Add `sentry.relay.ingress` and `sentry.relay.pipeline` by @loewenheim in [#491](https://github.com/getsentry/sentry-conventions/pull/491)
- Expand grpc attributes by @lucas-zimerman in [#460](https://github.com/getsentry/sentry-conventions/pull/460)
- Add `file.path` and `file.size` by @buenaflor in [#458](https://github.com/getsentry/sentry-conventions/pull/458)

## 0.16.0

### New Features ✨

#### Attributes

- Add dist (deprecated) by @alexander-alderman-webb in [#489](https://github.com/getsentry/sentry-conventions/pull/489)
- Add `server_name` (deprecated) by @cleptric in [#477](https://github.com/getsentry/sentry-conventions/pull/477)
- Add `navigation.origin` attribute and deprecate SvelteKit routing attributes by @Lms24 in [#467](https://github.com/getsentry/sentry-conventions/pull/467)
- Add AWS service instrumentation attributes by @andreiborza in [#480](https://github.com/getsentry/sentry-conventions/pull/480)
- Add messaging, rpc and gen_ai attributes by @andreiborza in [#482](https://github.com/getsentry/sentry-conventions/pull/482)
- Add faas.invoked\_\* attributes by @andreiborza in [#481](https://github.com/getsentry/sentry-conventions/pull/481)
- Add AWS DynamoDB instrumentation attributes by @andreiborza in [#479](https://github.com/getsentry/sentry-conventions/pull/479)
- Add `sentry.metric.source` by @klochek in [#476](https://github.com/getsentry/sentry-conventions/pull/476)
- Add `faas.id` (deprecated) in favor of `cloud.resource_id` by @andreiborza in [#475](https://github.com/getsentry/sentry-conventions/pull/475)
- Add `faas.execution` (deprecated) in favor of `faas.invocation_id` by @andreiborza in [#473](https://github.com/getsentry/sentry-conventions/pull/473)
- Add messaging attributes by @s1gr1d in [#469](https://github.com/getsentry/sentry-conventions/pull/469)
- Add `url.same_origin` (deprecated) and `http.request.same_origin` (replacement) attributes by @Lms24 in [#456](https://github.com/getsentry/sentry-conventions/pull/456)
- Add `db.response.status_code` by @s1gr1d in [#462](https://github.com/getsentry/sentry-conventions/pull/462)

#### Other

- (ai) Add granular cost attributes for cache and reasoning by @vgrozdanic in [#461](https://github.com/getsentry/sentry-conventions/pull/461)
- (attribute) Add `koa.type` and (deprecated) `koa.name` by @s1gr1d in [#472](https://github.com/getsentry/sentry-conventions/pull/472)
- (js) Add `_BASE` attribute key exports for dynamic attribute keys by @Lms24 in [#471](https://github.com/getsentry/sentry-conventions/pull/471)
- (queues) Add Python `sentry.op` values for queues by @alexander-alderman-webb in [#470](https://github.com/getsentry/sentry-conventions/pull/470)
- Add `navigation.route.id` and adjust pageload and navigation description rules by @Lms24 in [#468](https://github.com/getsentry/sentry-conventions/pull/468)

### Internal Changes 🔧

- (ci) Stop inheriting secrets for `changelog-preview` by @tobias-wilfert in [#463](https://github.com/getsentry/sentry-conventions/pull/463)
- (repo) Remove socket registry from yarn lock by @Lms24 in [#490](https://github.com/getsentry/sentry-conventions/pull/490)

## 0.15.1

### Bug Fixes 🐛

- (build/js) Add subpath export shims for legacy bundlers by @Lms24 in [#459](https://github.com/getsentry/sentry-conventions/pull/459)

## 0.15.0

### New Features ✨

- (description) Add cache and resource description models by @cleptric in [#444](https://github.com/getsentry/sentry-conventions/pull/444)
- (name) Add resource span name model by @cleptric in [#445](https://github.com/getsentry/sentry-conventions/pull/445)
- Add queue name, description, and op models by @cleptric in [#446](https://github.com/getsentry/sentry-conventions/pull/446)
- Add name and description models for browser and url.template for HTTP server by @cleptric in [#448](https://github.com/getsentry/sentry-conventions/pull/448)

## 0.14.0

### New Features ✨

- (attributes) Add sentry.status and sentry.trace.status by @mjq in [#453](https://github.com/getsentry/sentry-conventions/pull/453)

### Bug Fixes 🐛

- (build) Do not reference const in object by @JPeer264 in [#457](https://github.com/getsentry/sentry-conventions/pull/457)

## 0.13.0

### New Features ✨

#### Attributes

- Add `sentry.trace_lifecycle` attribute by @Lms24 in [#442](https://github.com/getsentry/sentry-conventions/pull/442)
- Add Cloudflare DO sql attributes by @JPeer264 in [#435](https://github.com/getsentry/sentry-conventions/pull/435)
- Add `gen_ai.request.reasoning_effort` attribute by @cleptric in [#334](https://github.com/getsentry/sentry-conventions/pull/334)
- Add deprecated `otel.kind` attribute by @Lms24 in [#440](https://github.com/getsentry/sentry-conventions/pull/440)

#### Docs

- Add span operations reference page by @Lms24 in [#452](https://github.com/getsentry/sentry-conventions/pull/452)
- Make span name and description cards linkable by @Lms24 in [#433](https://github.com/getsentry/sentry-conventions/pull/433)

### Bug Fixes 🐛

- (attributes) Add deprecated `sentry.thread.id` by @mjq in [#451](https://github.com/getsentry/sentry-conventions/pull/451)

### Documentation 📚

- (contributing) Improve releasing and downstream update instructions by @constantinius in [#434](https://github.com/getsentry/sentry-conventions/pull/434)
- Remove semicolon in db.query.summary example by @JPeer264 in [#439](https://github.com/getsentry/sentry-conventions/pull/439)

### Internal Changes 🔧

#### Deps

- Bump dompurify from 3.4.10 to 3.4.11 by @dependabot in [#438](https://github.com/getsentry/sentry-conventions/pull/438)
- Bump astro from 6.1.10 to 6.4.6 in /docs by @dependabot in [#432](https://github.com/getsentry/sentry-conventions/pull/432)

#### Other

- (attributes) Rename pii field to apply_scrubbing by @cleptric in [#426](https://github.com/getsentry/sentry-conventions/pull/426)
- (test) Exit vitest when running `yarn test` by @Lms24 in [#441](https://github.com/getsentry/sentry-conventions/pull/441)
- Exclude formatting changes from git blame by @Lms24 in [#450](https://github.com/getsentry/sentry-conventions/pull/450)
- Use oxfmt and oxlint for formatting and linting by @Lms24 in [#449](https://github.com/getsentry/sentry-conventions/pull/449)
- Update yarn.lock file by @JPeer264 in [#436](https://github.com/getsentry/sentry-conventions/pull/436)
- Bump all dependencies to fix esbuild security issues by @cleptric in [#431](https://github.com/getsentry/sentry-conventions/pull/431)

### Other

- Update blame ignore revs for pii field renaming by @cleptric in [#437](https://github.com/getsentry/sentry-conventions/pull/437)

## 0.12.0

### New Features ✨

- (mcp) Align MCP attributes with OTel semantic conventions by @constantinius in [#420](https://github.com/getsentry/sentry-conventions/pull/420)

## 0.11.1

### New Features ✨

#### Attributes

- Deprecate cloudflare.d1.query_type by @JPeer264 in [#411](https://github.com/getsentry/sentry-conventions/pull/411)
- Add Cloudflare R2 attributes by @JPeer264 in [#413](https://github.com/getsentry/sentry-conventions/pull/413)
- Add FaaS/AWS conventions and deprecate Lambda-specific attributes by @ericapisani in [#414](https://github.com/getsentry/sentry-conventions/pull/414)

#### Other

- (description) Add span description conventions by @mjq in [#422](https://github.com/getsentry/sentry-conventions/pull/422)
- Add span name conventions for MCP server spans by @gggritso in [#377](https://github.com/getsentry/sentry-conventions/pull/377)

### Internal Changes 🔧

#### Pii

- Review pii settings for attributes part 2 by @Dav1dde in [#425](https://github.com/getsentry/sentry-conventions/pull/425)
- Review pii settings for attributes by @Dav1dde in [#424](https://github.com/getsentry/sentry-conventions/pull/424)

#### Other

- (name) Disallow replaced attributes by @mjq in [#423](https://github.com/getsentry/sentry-conventions/pull/423)

## 0.11.0

### New Features ✨

#### Attributes

- Add `session.id` attribute by @Lms24 in [#412](https://github.com/getsentry/sentry-conventions/pull/412)
- Update several attributes to their lates OTel representation by @constantinius in [#418](https://github.com/getsentry/sentry-conventions/pull/418)
- Add db.operation.batch.size by @isaacs in [#407](https://github.com/getsentry/sentry-conventions/pull/407)
- Add `app.vitals.start.prewarmed` attribute by @itaybre in [#379](https://github.com/getsentry/sentry-conventions/pull/379)
- Add and deprecate runtime context attributes by @markushi in [#383](https://github.com/getsentry/sentry-conventions/pull/383)
- Add Android Runtime (ART) GC and memory attributes by @markushi in [#382](https://github.com/getsentry/sentry-conventions/pull/382)
- Add `db.stored_procedure.name` and ensure span name attribute consistency by @Lms24 in [#398](https://github.com/getsentry/sentry-conventions/pull/398)
- Add Cloudflare SDK attributes by @JPeer264 in [#392](https://github.com/getsentry/sentry-conventions/pull/392)

#### Other

- Add missing GCP and FaaS attributes by @ericapisani in [#403](https://github.com/getsentry/sentry-conventions/pull/403)

### Bug Fixes 🐛

- (attributes) Set `pii: 'maybe'` on `faas` string attributes by @Lms24 in [#415](https://github.com/getsentry/sentry-conventions/pull/415)
- (cloudfare) Add missing visibility attributes by @markushi in [#408](https://github.com/getsentry/sentry-conventions/pull/408)

### Internal Changes 🔧

- (conventions) Remove `sdks` field from attribute schema and definitions by @Lms24 in [#410](https://github.com/getsentry/sentry-conventions/pull/410)
- (deps-dev) Bump vitest from 3.2.4 to 4.1.0 by @dependabot in [#409](https://github.com/getsentry/sentry-conventions/pull/409)
- Add note about updating conventions in Relay by @loewenheim in [#419](https://github.com/getsentry/sentry-conventions/pull/419)

## 0.10.0

### New Features ✨

#### Docs

- Add links to deprecated and aliased attributes by @Lms24 in [#396](https://github.com/getsentry/sentry-conventions/pull/396)
- Add filtering capability by @nsdeschenes in [#395](https://github.com/getsentry/sentry-conventions/pull/395)

#### Other

- (user) Add deprecated `sentry.user.*` attributes by @mjq in [#406](https://github.com/getsentry/sentry-conventions/pull/406)

### Bug Fixes 🐛

- Change type of sentry.dsc.project_id to string by @elramen in [#400](https://github.com/getsentry/sentry-conventions/pull/400)

### Internal Changes 🔧

- (generate) Remove deprecated attributes JSON generation by @mjq in [#404](https://github.com/getsentry/sentry-conventions/pull/404)
- (publish) Automatically add PR numbers to attribute changelogs by @Lms24 in [#402](https://github.com/getsentry/sentry-conventions/pull/402)

## 0.9.0

### New Features ✨

- (attributes) Add additional_context to gen_ai cost and usage attributes by @matejminar in [#397](https://github.com/getsentry/sentry-conventions/pull/397)
- (docs) Render additional_context in attribute cards and LLM export by @matejminar in [#399](https://github.com/getsentry/sentry-conventions/pull/399)
- (schema) Add `additional_context` field to attribute definitions by @matejminar in [#393](https://github.com/getsentry/sentry-conventions/pull/393)

## 0.8.0

### New Features ✨

- (attributes) Add visibility field to attributes by @nsdeschenes in [#394](https://github.com/getsentry/sentry-conventions/pull/394)

## 0.7.0

### New Features ✨

#### Attributes

- Ensure replacements aren't deprecated by @mjq in [#391](https://github.com/getsentry/sentry-conventions/pull/391)
- Add graphql.document attribute by @ericapisani in [#390](https://github.com/getsentry/sentry-conventions/pull/390)
- Add several measurement attributes by @loewenheim in [#362](https://github.com/getsentry/sentry-conventions/pull/362)
- Add `gcp.function.context.*` span attributes by @chargome in [#371](https://github.com/getsentry/sentry-conventions/pull/371)
- Add sentry.dsc.project_id as an attribute by @constantinius in [#358](https://github.com/getsentry/sentry-conventions/pull/358)
- Add `trpc.*` attributes by @chargome in [#370](https://github.com/getsentry/sentry-conventions/pull/370)
- Add `angular.version` attribute by @chargome in [#367](https://github.com/getsentry/sentry-conventions/pull/367)
- Add `aws.lambda.*` and `aws.cloudwatch.logs.*` attributes by @chargome in [#369](https://github.com/getsentry/sentry-conventions/pull/369)
- Add `react.version` attribute by @chargome in [#368](https://github.com/getsentry/sentry-conventions/pull/368)
- Add `state.type` attribute by @chargome in [#365](https://github.com/getsentry/sentry-conventions/pull/365)
- Add `cloud.*` span attributes by @chargome in [#364](https://github.com/getsentry/sentry-conventions/pull/364)
- Add calculated performance scores by @loewenheim in [#355](https://github.com/getsentry/sentry-conventions/pull/355)
- Add `rpc.response.status_code` attribute by @alexander-alderman-webb in [#352](https://github.com/getsentry/sentry-conventions/pull/352)
- Add `rpc.method` attribute by @alexander-alderman-webb in [#351](https://github.com/getsentry/sentry-conventions/pull/351)
- Add app vitals start attributes by @buenaflor in [#353](https://github.com/getsentry/sentry-conventions/pull/353)
- Add `process.runtime.engine.*` attributes by @chargome in [#347](https://github.com/getsentry/sentry-conventions/pull/347)

#### Other

- (docs) Add measurements page by @Lms24 in [#389](https://github.com/getsentry/sentry-conventions/pull/389)
- (measurements) Add attribute field by @loewenheim in [#388](https://github.com/getsentry/sentry-conventions/pull/388)

### Bug Fixes 🐛

#### Attributes

- Correct PR references in attribute changelogs by @chargome in [#384](https://github.com/getsentry/sentry-conventions/pull/384)
- Increase some PII values by @loewenheim in [#373](https://github.com/getsentry/sentry-conventions/pull/373)
- Change several deprecation statuses to `normalize` to align with ingestion paths by @constantinius in [#350](https://github.com/getsentry/sentry-conventions/pull/350)

#### Other

- (create) Replace angle brackets in file names by @loewenheim in [#356](https://github.com/getsentry/sentry-conventions/pull/356)

### Internal Changes 🔧

#### Deps

- Bump astro from 6.1.6 to 6.1.10 by @dependabot in [#374](https://github.com/getsentry/sentry-conventions/pull/374)
- Bump svelte from 5.53.5 to 5.55.7 by @dependabot in [#381](https://github.com/getsentry/sentry-conventions/pull/381)

#### Other

- (gh) Remove myself from CODEOWNERS by @lcian in [#354](https://github.com/getsentry/sentry-conventions/pull/354)
- Bump vulnerable pytest by @alexander-alderman-webb in [#360](https://github.com/getsentry/sentry-conventions/pull/360)
- Bump vulnerable js packages by @chargome in [#359](https://github.com/getsentry/sentry-conventions/pull/359)

## 0.6.0

### New Features ✨

#### Attributes

- Deprecate sentry.transaction by @buenaflor in [#345](https://github.com/getsentry/sentry-conventions/pull/345)
- Add `vercel.path` by @loewenheim in [#349](https://github.com/getsentry/sentry-conventions/pull/349)
- Add sentry.profile_id by @loewenheim in [#344](https://github.com/getsentry/sentry-conventions/pull/344)
- Add http.request_method by @loewenheim in [#343](https://github.com/getsentry/sentry-conventions/pull/343)
- Add middleware.name attribute by @ericapisani in [#337](https://github.com/getsentry/sentry-conventions/pull/337)
- Add http.request.body.data attribute by @ericapisani in [#336](https://github.com/getsentry/sentry-conventions/pull/336)
- Add device.low_power_mode attribute for iOS by @itaybre in [#314](https://github.com/getsentry/sentry-conventions/pull/314)

#### Other

- Add messaging.batch.message_count by @JPeer264 in [#341](https://github.com/getsentry/sentry-conventions/pull/341)
- Add `db.redis.key` by @sentrivana in [#326](https://github.com/getsentry/sentry-conventions/pull/326)
- Add `process.command_args` by @sentrivana in [#327](https://github.com/getsentry/sentry-conventions/pull/327)

### Bug Fixes 🐛

- Align `code.function.name` description with OTel by @alexander-alderman-webb in [#335](https://github.com/getsentry/sentry-conventions/pull/335)
- Don't backfill `sentry.browser.*` attributes by @loewenheim in [#339](https://github.com/getsentry/sentry-conventions/pull/339)
- Backfill several deprecated attributes by @loewenheim in [#332](https://github.com/getsentry/sentry-conventions/pull/332)

### Internal Changes 🔧

#### Deps

- Bump black from 24.8.0 to 26.3.1 by @tobias-wilfert in [#342](https://github.com/getsentry/sentry-conventions/pull/342)
- Bump astro from 6.0.2 to 6.1.6 in /docs by @dependabot in [#330](https://github.com/getsentry/sentry-conventions/pull/330)

#### Other

- (attributes) Mark deprecated gen_ai and ai attributes as backfill by @vgrozdanic in [#333](https://github.com/getsentry/sentry-conventions/pull/333)
- (code) Undeprecate the `code.namespace` and `code.function` attributes by @alexander-alderman-webb in [#340](https://github.com/getsentry/sentry-conventions/pull/340)

## 0.5.0

### New Features ✨

#### Attributes

- Add LCP and CLS web vital report event attribute by @Lms24 in [#319](https://github.com/getsentry/sentry-conventions/pull/319)
- Deprecate app_start_cold and app_start_warm by @buenaflor in [#323](https://github.com/getsentry/sentry-conventions/pull/323)
- Add app.vitals.\* attributes for mobile performance by @buenaflor in [#313](https://github.com/getsentry/sentry-conventions/pull/313)
- Add remaining app context attributes by @buenaflor in [#304](https://github.com/getsentry/sentry-conventions/pull/304)
- Add `sentry.mobile` and `sentry.main_thread` attributes by @buenaflor in [#317](https://github.com/getsentry/sentry-conventions/pull/317)
- Add more device context attributes by @buenaflor in [#303](https://github.com/getsentry/sentry-conventions/pull/303)
- Add OS context attributes by @buenaflor in [#301](https://github.com/getsentry/sentry-conventions/pull/301)
- Add `gen_ai.function_id` attribute by @constantinius in [#308](https://github.com/getsentry/sentry-conventions/pull/308)
- Add `gen_ai.context.window_size` and `gen_ai.context.utilization` for generation spans by @constantinius in [#315](https://github.com/getsentry/sentry-conventions/pull/315)
- Add `db.driver.name` attribute by @alexander-alderman-webb in [#295](https://github.com/getsentry/sentry-conventions/pull/295)
- Add network connection-related attributes by @Lms24 in [#279](https://github.com/getsentry/sentry-conventions/pull/279)
- Add cache.write attribute by @adinauer in [#292](https://github.com/getsentry/sentry-conventions/pull/292)
- Add device context attributes by @buenaflor in [#300](https://github.com/getsentry/sentry-conventions/pull/300)
- Add app context attributes for mobile by @buenaflor in [#296](https://github.com/getsentry/sentry-conventions/pull/296)
- Add device memory and core count attributes by @Lms24 in [#281](https://github.com/getsentry/sentry-conventions/pull/281)
- Add `ui.element.*` attributes by @Lms24 in [#284](https://github.com/getsentry/sentry-conventions/pull/284)
- Add remaining TTFB, FCP and FP web vital attributes by @Lms24 in [#235](https://github.com/getsentry/sentry-conventions/pull/235)
- Add LCP web vital meta attributes by @Lms24 in [#233](https://github.com/getsentry/sentry-conventions/pull/233)
- Add CLS web vital source attribute by @Lms24 in [#234](https://github.com/getsentry/sentry-conventions/pull/234)
- Add core web web vital value attributes by @Lms24 in [#229](https://github.com/getsentry/sentry-conventions/pull/229)
- Add allow_any_value field to attribute schema by @vgrozdanic in [#272](https://github.com/getsentry/sentry-conventions/pull/272)

#### Other

- (attribute) Add browser performance attributes by @Lms24 in [#321](https://github.com/getsentry/sentry-conventions/pull/321)
- (http) Add http.server.request.time_in_queue attribute by @dingsdax in [#267](https://github.com/getsentry/sentry-conventions/pull/267)
- (resource) Add resource.deployment.environment by @mjq in [#266](https://github.com/getsentry/sentry-conventions/pull/266)
- Add `sentry.timestamp.sequence` attribute to the spec by @logaretm in [#262](https://github.com/getsentry/sentry-conventions/pull/262)
- Add changelog tracking to attribute definitions by @ericapisani in [#270](https://github.com/getsentry/sentry-conventions/pull/270)

### Bug Fixes 🐛

- (attributes) Remove allow_any_value boolean attribute and allow `any` as type by @vgrozdanic in [#273](https://github.com/getsentry/sentry-conventions/pull/273)
- (gen_ai) Input and output token description by @obostjancic in [#261](https://github.com/getsentry/sentry-conventions/pull/261)
- (release) Run yarn install before yarn generate in pre-release script by @vgrozdanic in [#316](https://github.com/getsentry/sentry-conventions/pull/316)
- (sentry) Deprecate `sentry.trace.parent_span_id` by @mjq in [#287](https://github.com/getsentry/sentry-conventions/pull/287)
- Correct replacement for `"ai.finish_reason"` by @loewenheim in [#325](https://github.com/getsentry/sentry-conventions/pull/325)
- Don't run changelog generation on `yarn generate` by @Lms24 in [#277](https://github.com/getsentry/sentry-conventions/pull/277)
- Avoid changelog generation recursion by @Lms24 in [#274](https://github.com/getsentry/sentry-conventions/pull/274)

### Documentation 📚

- (sentry) Add deprecated `sentry.source` by @s1gr1d in [#288](https://github.com/getsentry/sentry-conventions/pull/288)
- Redirect from old `/generated` pages to new routes by @Lms24 in [#291](https://github.com/getsentry/sentry-conventions/pull/291)
- Remove extra `yarn run format` instruction by @mjq in [#289](https://github.com/getsentry/sentry-conventions/pull/289)
- Update README with up-to-date links by @ericapisani in [#258](https://github.com/getsentry/sentry-conventions/pull/258)

### Internal Changes 🔧

#### Deps

- Bump dompurify from 3.3.2 to 3.4.0 by @dependabot in [#324](https://github.com/getsentry/sentry-conventions/pull/324)
- Bump defu from 6.1.4 to 6.1.6 by @dependabot in [#309](https://github.com/getsentry/sentry-conventions/pull/309)
- Bump vite from 6.4.1 to 6.4.2 by @dependabot in [#310](https://github.com/getsentry/sentry-conventions/pull/310)
- Bump pygments from 2.19.2 to 2.20.0 in /python by @dependabot in [#307](https://github.com/getsentry/sentry-conventions/pull/307)
- Bump smol-toml from 1.6.0 to 1.6.1 by @dependabot in [#305](https://github.com/getsentry/sentry-conventions/pull/305)
- Bump h3 from 1.15.5 to 1.15.9 by @dependabot in [#299](https://github.com/getsentry/sentry-conventions/pull/299)
- Bump devalue from 5.6.3 to 5.6.4 by @dependabot in [#286](https://github.com/getsentry/sentry-conventions/pull/286)
- Bump dompurify from 3.3.1 to 3.3.2 by @dependabot in [#278](https://github.com/getsentry/sentry-conventions/pull/278)
- Bump svgo from 3.3.2 to 3.3.3 by @dependabot in [#275](https://github.com/getsentry/sentry-conventions/pull/275)
- Bump svelte from 5.51.5 to 5.53.5 by @dependabot in [#271](https://github.com/getsentry/sentry-conventions/pull/271)
- Bump rollup from 4.40.1 to 4.59.0 by @dependabot in [#269](https://github.com/getsentry/sentry-conventions/pull/269)
- Bump svelte from 5.48.1 to 5.51.5 by @dependabot in [#260](https://github.com/getsentry/sentry-conventions/pull/260)

#### Deps Dev

- Bump tar from 7.5.10 to 7.5.11 by @dependabot in [#285](https://github.com/getsentry/sentry-conventions/pull/285)
- Bump tar from 7.5.8 to 7.5.10 by @dependabot in [#276](https://github.com/getsentry/sentry-conventions/pull/276)
- Bump tar from 7.5.7 to 7.5.8 by @dependabot in [#259](https://github.com/getsentry/sentry-conventions/pull/259)

#### Other

- (ai) Deprecate rest of `ai.*` attributes by @constantinius in [#264](https://github.com/getsentry/sentry-conventions/pull/264)
- (attributes) Ensure each attribute json has a changelog entry by @Lms24 in [#282](https://github.com/getsentry/sentry-conventions/pull/282)
- (docs) Upgrade to Astro 6 by @Lms24 in [#283](https://github.com/getsentry/sentry-conventions/pull/283)
- (gen_ai) Deprecate gen_ai.tool.input, gen_ai.tool.message, gen_ai.tool.output by @constantinius in [#265](https://github.com/getsentry/sentry-conventions/pull/265)
- (publish) Bump `next` entries in changelog when releasing by @Lms24 in [#290](https://github.com/getsentry/sentry-conventions/pull/290)
- (repo) Populate `changelog` property when running `yarn create:attribute` by @Lms24 in [#280](https://github.com/getsentry/sentry-conventions/pull/280)
- Update CONTRIBUTING with process and minor changes by @Lms24 in [#255](https://github.com/getsentry/sentry-conventions/pull/255)
- Pin GitHub Actions to full-length commit SHAs by @joshuarli in [#302](https://github.com/getsentry/sentry-conventions/pull/302)
- Wrong link to CONTRIBUTING.md in PR template by @sentrivana in [#298](https://github.com/getsentry/sentry-conventions/pull/298)

### Other

- deprecate(attributes): Mark gen_ai.tool.type as deprecated by @ericapisani in [#312](https://github.com/getsentry/sentry-conventions/pull/312)

## 0.4.0

### Features

- Add page listing all attributes ([#207](https://github.com/getsentry/sentry-conventions/pull/207))
- add attribute `gen_ai.response.time_to_first_token` ([#227](https://github.com/getsentry/sentry-conventions/pull/227))

### Fixes

- migrating several numeric fields to `pii=maybe` ([#228](https://github.com/getsentry/sentry-conventions/pull/228))

#### Changes to attributes

- fix(attributes): improve gen_ai.operation.name description ([#225](https://github.com/getsentry/sentry-conventions/pull/225))
- feat(ai): Add gen_ai.usage.input_tokens.cache_write ([#217](https://github.com/getsentry/sentry-conventions/pull/217))
- feat(attributes): Add sentry.normalized_db_query.hash ([#200](https://github.com/getsentry/sentry-conventions/pull/200))
- feat(attributes): Add sentry.category attribute ([#218](https://github.com/getsentry/sentry-conventions/pull/218))
- Add new Gen AI attributes ([#221](https://github.com/getsentry/sentry-conventions/pull/221))
- Add sentry.status_code attribute ([#223](https://github.com/getsentry/sentry-conventions/pull/223))
- Backfill `db.system` attribute ([#224](https://github.com/getsentry/sentry-conventions/pull/224))
- Set PII to `maybe` for numeric attributes

## 0.3.1

### Features

#### Changes to attributes

- feat(attributes): Add sentry.normalized_db_query ([#194](https://github.com/getsentry/sentry-conventions/pull/194))
- double-write OpenTelemetry's `resource.deployment.environment.name` to `sentry.environment` ([#196](https://github.com/getsentry/sentry-conventions/pull/196))

## 0.3.0

### Features

#### Changes to attributes

- Timber logging attributes ([#183](https://github.com/getsentry/sentry-conventions/pull/183))
- MCP attributes ([#171](https://github.com/getsentry/sentry-conventions/pull/171))
- Make `sentry.exclusive_time` floating point milliseconds ([#160](https://github.com/getsentry/sentry-conventions/pull/160))
- Add `gen_ai.embeddings.input` ([#195](https://github.com/getsentry/sentry-conventions/pull/195))

#### Changes to generated packages

- (Python) Make ATTRIBUTE_METADATA public ([#189](https://github.com/getsentry/sentry-conventions/pull/189))

## 0.2.1

### Fixes

- fix(js): Export constants correctly ([#172](https://github.com/getsentry/sentry-conventions/pull/172))

## 0.2.0

### Features

#### Changes to generated packages

- feat: export metadata in JS package ([#161](https://github.com/getsentry/sentry-conventions/pull/161))
  - An `ATTRIBUTE_METADATA` map is now exported from the JS package to power in-product usecases such as search.

#### Changes to attributes

- feat(ai): Document `sentry._internal.segment.contains_gen_ai_spans` attribute ([#150](https://github.com/getsentry/sentry-conventions/pull/150))
- feat(sentry): Add sentry.observed_timestamp_nanos ([#137](https://github.com/getsentry/sentry-conventions/pull/137))
- dynamic-sampling: add field conventions for dynamic sampling context ([#128](https://github.com/getsentry/sentry-conventions/pull/128))
- chore(ai): Clean up of `sentry._internal.segment.contains_gen_ai_spans` ([#155](https://github.com/getsentry/sentry-conventions/pull/155))
- feat(attributes): Add sentry.\_internal.replay_is_buffering ([#159](https://github.com/getsentry/sentry-conventions/pull/159))
- feat: Add vercel log drain attributes ([#163](https://github.com/getsentry/sentry-conventions/pull/163))
- feat(attributes) add MCP related attributes ([#164](https://github.com/getsentry/sentry-conventions/pull/164))
- feat(attributes): Add MDC log attributes ([#167](https://github.com/getsentry/sentry-conventions/pull/167))

### Fixes

- fix(name): Remove duplicate GraphQL op ([#152](https://github.com/getsentry/sentry-conventions/pull/152))

### Internal

- test(name): verify attribute usage in template lists ([#153](https://github.com/getsentry/sentry-conventions/pull/153))
- build: Restructure scripts in package.json ([#166](https://github.com/getsentry/sentry-conventions/pull/166))
- docs: add PR template and more info to README and CONTRIBUTING ([#165](https://github.com/getsentry/sentry-conventions/pull/165))

## 0.1.1

This is a patch release with the sole purpose of releasing the Python package to our internal PyPI registry.

## 0.1.0

This is the first release of the Sentry Conventions packages.
