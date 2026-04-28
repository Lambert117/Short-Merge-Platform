class TTSProvider:
    def create_voice_task(self, text: str, voice_style: str) -> dict[str, str]:
        return {"status": "pending", "text": text, "voice_style": voice_style}
