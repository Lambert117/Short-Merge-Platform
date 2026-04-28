from app.schemas.media_schema import ComposeRequest, ComposeResponse
from app.services.ffmpeg_service import FFmpegService


class MediaService:
    def __init__(self) -> None:
        self.ffmpeg_service = FFmpegService()

    def compose_video(self, request: ComposeRequest) -> ComposeResponse:
        output_url = self.ffmpeg_service.compose(request.project_id)
        return ComposeResponse(
            project_id=request.project_id,
            status="completed",
            output_url=output_url,
            message="placeholder compose completed",
        )
