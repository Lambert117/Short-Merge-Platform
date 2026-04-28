from app.schemas.generation_schema import GenerationRequest


class TextProvider:
    def generate_json(self, step: str, request: GenerationRequest) -> dict[str, object]:
        return {
            "project_id": request.project_id,
            "title": request.title,
            "step": step,
            "prompt": request.prompt,
            "genre": request.genre,
            "style": request.style,
            "placeholder": True,
        }
