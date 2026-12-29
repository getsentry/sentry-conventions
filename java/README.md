# Sentry Conventions for Java

Java string constants for the attribute names in the [Sentry Semantic Conventions](../README.md), generated from the shared convention definitions.

The class is internal. It exists for the Sentry Java SDK, is marked `@ApiStatus.Internal`, and is published to Maven Central as `io.sentry:sentry-conventions-java-internal`.

## Usage

```java
import io.sentry.conventions.SentryAttributes;

span.setData(SentryAttributes.HTTP_REQUEST_METHOD, "GET");
```

The constant names are the same as in the JavaScript package. Deprecated attributes carry `@Deprecated`, and their Javadoc names the replacement.

### Dynamic attribute keys

A constant ending in `_KEY` keeps the `<key>` placeholder. For attributes with a dynamic suffix, the `_KEY_BASE` constant leaves out `.<key>`, so callers can append the suffix:

```java
String key = SentryAttributes.MCP_REQUEST_ARGUMENT_KEY_BASE + ".name";
// "mcp.request.argument.name"
```

See the [contribution guide](../CONTRIBUTING.md#dynamic-attribute-keys) for the rules on dynamic keys.

## Development

Follow the repository's [contribution and setup instructions](../CONTRIBUTING.md). Edit the convention definitions in `model/`, not `SentryAttributes.java`. From the repository root, regenerate and check changes with:

```sh
yarn generate
yarn test
yarn lint
```

None of these needs a JDK. CI fails if the committed class differs from what `yarn generate` writes.

### Changing the generated class

`writeToJava` in [`scripts/generate_attributes.ts`](../scripts/generate_attributes.ts) writes the class. Its checks are in [`test/generate_attributes.test.ts`](../test/generate_attributes.test.ts), next to those for JavaScript and Python. To run only them:

```sh
yarn test:js test/generate_attributes.test.ts
```

### Building

```sh
yarn build:java
```

This compiles the class for Java 11 with warnings as errors, and builds the Javadoc and the zip that a release publishes. Use JDK 25, as CI does. It also runs as part of `yarn build` and in CI.
