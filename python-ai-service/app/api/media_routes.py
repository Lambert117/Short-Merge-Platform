from fastapi import APIRouter, Depends

from app.core.security import verify_internal_token
from app.schemas.media_schema import ComposeRequest, ComposeResponse
from app.services.media_service import MediaService

router = APIRouter(dependencies=[Depends(verify_internal_token)])
service = MediaService()


@router.post("/compose-video", response_model=ComposeResponse)
def compose_video(request: ComposeRequest) -> ComposeResponse:
    return service.compose_video(request)
