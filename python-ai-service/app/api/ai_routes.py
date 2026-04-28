from fastapi import APIRouter, Depends

from app.core.security import verify_internal_token
from app.schemas.generation_schema import GenerationRequest, GenerationResponse
from app.services.generation_service import GenerationService

router = APIRouter(dependencies=[Depends(verify_internal_token)])
service = GenerationService()


@router.post("/analyze-idea", response_model=GenerationResponse)
def analyze_idea(request: GenerationRequest) -> GenerationResponse:
    return service.generate("ANALYZE_IDEA", request)


@router.post("/generate-world", response_model=GenerationResponse)
def generate_world(request: GenerationRequest) -> GenerationResponse:
    return service.generate("GENERATE_WORLD", request)


@router.post("/generate-characters", response_model=GenerationResponse)
def generate_characters(request: GenerationRequest) -> GenerationResponse:
    return service.generate("GENERATE_CHARACTERS", request)


@router.post("/generate-outline", response_model=GenerationResponse)
def generate_outline(request: GenerationRequest) -> GenerationResponse:
    return service.generate("GENERATE_OUTLINE", request)


@router.post("/generate-script", response_model=GenerationResponse)
def generate_script(request: GenerationRequest) -> GenerationResponse:
    return service.generate("GENERATE_SCRIPT", request)


@router.post("/generate-storyboard", response_model=GenerationResponse)
def generate_storyboard(request: GenerationRequest) -> GenerationResponse:
    return service.generate("GENERATE_STORYBOARD", request)


@router.post("/generate-visual-prompts", response_model=GenerationResponse)
def generate_visual_prompts(request: GenerationRequest) -> GenerationResponse:
    return service.generate("GENERATE_VISUAL_PROMPTS", request)
