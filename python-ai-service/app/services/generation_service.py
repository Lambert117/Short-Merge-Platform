from app.providers.text_provider import TextProvider
from app.schemas.generation_schema import GenerationRequest, GenerationResponse


class GenerationService:
    def __init__(self) -> None:
        self.text_provider = TextProvider()

    def generate(self, step: str, request: GenerationRequest) -> GenerationResponse:
        content = self.text_provider.generate_json(step, request)
        return GenerationResponse(step=step, content=content)
