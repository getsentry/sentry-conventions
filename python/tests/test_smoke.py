"""Smoke test to verify package functionality."""

from sentry_conventions.attributes import (
    ATTRIBUTE,
    ATTRIBUTE_METADATA,
)


def test_full_attributes() -> None:
    attributes = {
        ATTRIBUTE.AI_COMPLETION_TOKENS_USED: 10,
    }

    tokens_used = attributes.get(ATTRIBUTE.AI_COMPLETION_TOKENS_USED)
    assert tokens_used == 10


def test_attribute_search_alias_metadata() -> None:
    search_alias = ATTRIBUTE_METADATA[ATTRIBUTE.SENTRY_OP].search_alias
    assert search_alias is not None
    assert search_alias.name == "span.op"
    assert search_alias.type is None
