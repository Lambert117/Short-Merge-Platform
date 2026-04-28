import { request } from './client'
import type { CreateProjectRequest, PipelineStatusResponse, ProjectResponse } from '../types/project'

export function listProjects(): Promise<ProjectResponse[]> {
  return request<ProjectResponse[]>('/api/projects')
}

export function createProject(payload: CreateProjectRequest): Promise<ProjectResponse> {
  return request<ProjectResponse>('/api/projects', {
    method: 'POST',
    body: JSON.stringify(payload)
  })
}

export function deleteProject(projectId: number): Promise<void> {
  return request<void>(`/api/projects/${projectId}`, {
    method: 'DELETE'
  })
}

export function startPipeline(projectId: number): Promise<PipelineStatusResponse> {
  return request<PipelineStatusResponse>(`/api/projects/${projectId}/pipeline/start`, { method: 'POST' })
}

export function pausePipeline(projectId: number): Promise<PipelineStatusResponse> {
  return request<PipelineStatusResponse>(`/api/projects/${projectId}/pipeline/pause`, { method: 'POST' })
}

export function resumePipeline(projectId: number): Promise<PipelineStatusResponse> {
  return request<PipelineStatusResponse>(`/api/projects/${projectId}/pipeline/resume`, { method: 'POST' })
}

export function retryPipeline(projectId: number): Promise<PipelineStatusResponse> {
  return request<PipelineStatusResponse>(`/api/projects/${projectId}/pipeline/retry`, { method: 'POST' })
}

export function runNextPipelineStep(projectId: number): Promise<PipelineStatusResponse> {
  return request<PipelineStatusResponse>(`/api/projects/${projectId}/pipeline/run-next`, { method: 'POST' })
}

export function getPipelineStatus(projectId: number): Promise<PipelineStatusResponse> {
  return request<PipelineStatusResponse>(`/api/projects/${projectId}/pipeline/status`)
}
