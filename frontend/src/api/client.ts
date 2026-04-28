import type { ApiResponse } from '../types/project'

const API_BASE_URL = 'http://localhost:8080'
const USER_ID = '1'

export async function request<T>(path: string, options: RequestInit = {}): Promise<T> {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    ...options,
    headers: {
      'Content-Type': 'application/json',
      'X-User-Id': USER_ID,
      ...options.headers
    }
  })

  const body = (await response.json()) as ApiResponse<T>
  if (!response.ok || !body.success) {
    throw new Error(body.message ?? `请求失败：${response.status}`)
  }
  return body.data
}

export { API_BASE_URL, USER_ID }
