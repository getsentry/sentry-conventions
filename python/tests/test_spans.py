from __future__ import annotations

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from sentry_conventions.client import ExecuteToolSpanAttributes


def test_span_types_import() -> None:
    from sentry_conventions import client  # noqa: F401
    from sentry_conventions._schemas.spans.gen_ai_execute_tool import (  # noqa: F401
        ExecuteToolSpanAttributes,
    )


def test_execute_tool_span_attributes_type_check() -> None:
    # mypy validates this literal against the generated TypedDict.
    attributes: ExecuteToolSpanAttributes = {
        "gen_ai.operation.name": "execute_tool",
        "gen_ai.tool.name": "get_weather",
        "gen_ai.tool.call.arguments": {"location": "Paris"},
        "gen_ai.tool.call.result": "rainy, 57°F",
    }
    assert attributes["gen_ai.tool.name"] == "get_weather"
