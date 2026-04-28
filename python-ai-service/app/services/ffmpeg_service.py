class FFmpegService:
    def compose(self, project_id: int) -> str:
        return f"s3://placeholder/projects/{project_id}/final.mp4"
