class ImageProvider:
    def create_image_task(self, prompt: str) -> dict[str, str]:
        return {"status": "pending", "prompt": prompt}
