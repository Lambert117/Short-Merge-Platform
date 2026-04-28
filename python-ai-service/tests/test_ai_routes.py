from fastapi.testclient import TestClient

from app.main import app


def test_analyze_idea_requires_internal_token() -> None:
    client = TestClient(app)

    response = client.post("/internal/ai/analyze-idea", json={})

    assert response.status_code == 401


def test_analyze_idea_returns_placeholder_content() -> None:
    client = TestClient(app)

    response = client.post(
        "/internal/ai/analyze-idea",
        headers={"x-internal-token": "change-me"},
        json={
            "project_id": 1,
            "title": "外卖员逆袭",
            "prompt": "一个外卖员意外继承千亿集团",
            "genre": "都市",
            "style": "爽文",
        },
    )

    assert response.status_code == 200
    assert response.json()["step"] == "ANALYZE_IDEA"
