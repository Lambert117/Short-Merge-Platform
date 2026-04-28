from fastapi import FastAPI

from app.api.ai_routes import router as ai_router
from app.api.media_routes import router as media_router

app = FastAPI(title="Short Drama Python AI Service", version="0.1.0")
app.include_router(ai_router, prefix="/internal/ai", tags=["ai"])
app.include_router(media_router, prefix="/internal/media", tags=["media"])


@app.get("/health")
def health() -> dict[str, str]:
    return {"status": "ok"}
