from typing import TYPE_CHECKING, List

if TYPE_CHECKING:
    from ._schemas.spans.gen_ai_execute_tool import ExecuteToolSpanAttributes
    from ._schemas.spans.gen_ai_invoke_agent import InvokeAgentSpanAttributes

__all__: List[str] = []

if TYPE_CHECKING:
    __all__ += [
        "ExecuteToolSpanAttributes",
        "InvokeAgentSpanAttributes",
    ]
