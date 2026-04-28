export type ProjectStatus = 'DRAFT' | 'GENERATING' | 'PAUSED' | 'FAILED' | 'COMPLETED' | 'DELETED'

export type TaskStatus = 'PENDING' | 'RUNNING' | 'PAUSED' | 'FAILED' | 'COMPLETED'

export type PipelineStepName =
  | 'ANALYZE_IDEA'
  | 'GENERATE_WORLD'
  | 'GENERATE_CHARACTERS'
  | 'GENERATE_OUTLINE'
  | 'GENERATE_SCRIPT'
  | 'GENERATE_STORYBOARD'
  | 'GENERATE_VISUAL_PROMPTS'
  | 'CREATE_IMAGE_TASKS'
  | 'CREATE_VIDEO_TASKS'
  | 'GENERATE_VOICE_AND_SUBTITLE'
  | 'COMPOSE_FINAL_VIDEO'
  | 'COMPLETED'

export interface ApiResponse<T> {
  success: boolean
  data: T
  message: string | null
}

export interface CreateProjectRequest {
  title: string
  prompt: string
  genre: string
  style: string
  episodeCount: number
  episodeDurationSeconds: number
  aspectRatio: string
}

export interface ProjectResponse extends CreateProjectRequest {
  id: number
  status: ProjectStatus
  createdAt: string
  updatedAt: string
}

export interface PipelineStatusResponse {
  taskId: number
  projectId: number
  status: TaskStatus
  currentStep: PipelineStepName
  progress: number
  errorMessage: string | null
}
