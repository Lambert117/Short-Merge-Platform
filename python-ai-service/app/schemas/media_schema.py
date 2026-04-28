from pydantic import BaseModel, Field


class ComposeRequest(BaseModel):
    project_id: int = Field(gt=0)
    video_asset_urls: list[str] = Field(default_factory=list)
    voice_asset_urls: list[str] = Field(default_factory=list)
    subtitle_url: str | None = None


class ComposeResponse(BaseModel):
    project_id: int
    status: str
    output_url: str | None = None
    message: str
