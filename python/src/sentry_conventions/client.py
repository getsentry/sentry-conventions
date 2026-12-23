from typing import TYPE_CHECKING, List

if TYPE_CHECKING:
    from ._schemas.spans.gen_ai_ai_client import AIClientSpanAttributes
    from ._schemas.spans.gen_ai_execute_tool import ExecuteToolSpanAttributes

__all__: List[str] = []

if TYPE_CHECKING:
    __all__ += [
        "AIClientSpanAttributes",
        "ExecuteToolSpanAttributes",
    ]
