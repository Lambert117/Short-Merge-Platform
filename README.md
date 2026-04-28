# Short Drama Generation Platform

无 RAG 版 AI 短剧生成平台骨架。

## 模块

- `story-video-server`: Spring Boot 主后端，负责用户项目、流水线任务、数据库和进度状态。
- `python-ai-service`: FastAPI AI 服务，负责文本生成占位接口、提示词构造入口和视频合成占位接口。

## 本版本不包含

- RAG
- 向量数据库
- Embedding
- 用户资料语义检索
- LangGraph 编排

## 后续接入点

- 在 `story-video-server` 的 `PythonAiClient` 中接入真实 Python 服务。
- 在 `python-ai-service` 的 `providers` 中接入真实文本、图片、视频、TTS 模型。
- 在 `python-ai-service` 的 `FFmpegService` 中接入真实 FFmpeg 合成命令。
