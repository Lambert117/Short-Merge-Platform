class VideoProvider:
    def create_video_task(self, prompt: str) -> dict[str, str]:
        return {"status": "pending", "prompt": prompt}
