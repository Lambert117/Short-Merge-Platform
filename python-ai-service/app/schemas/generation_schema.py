from typing import Any

from pydantic import BaseModel, Field


class GenerationRequest(BaseModel):
    project_id: int = Field(gt=0)
    title: str
    prompt: str
    genre: str | None = None
    style: str | None = None
    context: dict[str, Any] = Field(default_factory=dict)


class GenerationResponse(BaseModel):
    step: str
    content: dict[str, Any]
    warnings: list[str] = Field(default_factory=list)
