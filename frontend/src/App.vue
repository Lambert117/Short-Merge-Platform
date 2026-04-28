<script setup lang="ts">
import { computed, onMounted, reactive, ref } from 'vue'
import {
  createProject,
  deleteProject,
  getPipelineStatus,
  listProjects,
  pausePipeline,
  resumePipeline,
  retryPipeline,
  runNextPipelineStep,
  startPipeline
} from './api/projects'
import type {
  CreateProjectRequest,
  PipelineStatusResponse,
  PipelineStepName,
  ProjectResponse,
  ProjectStatus,
  TaskStatus
} from './types/project'

const projects = ref<ProjectResponse[]>([])
const selectedProject = ref<ProjectResponse | null>(null)
const pipelineStatus = ref<PipelineStatusResponse | null>(null)
const loading = ref(false)
const message = ref('')
const error = ref('')

const form = reactive<CreateProjectRequest>({
  title: '外卖员逆袭',
  prompt: '一个送外卖的年轻人意外继承千亿集团，却在订婚宴上被未婚妻当众退婚。他决定隐瞒身份，从底层开始逆袭。',
  genre: '都市',
  style: '爽文',
  episodeCount: 12,
  episodeDurationSeconds: 60,
  aspectRatio: '9:16'
})

const projectStatusText: Record<ProjectStatus, string> = {
  DRAFT: '草稿',
  GENERATING: '生成中',
  PAUSED: '已暂停',
  FAILED: '生成失败',
  COMPLETED: '已完成',
  DELETED: '已删除'
}

const taskStatusText: Record<TaskStatus, string> = {
  PENDING: '等待开始',
  RUNNING: '生成中',
  PAUSED: '已暂停',
  FAILED: '生成失败',
  COMPLETED: '已完成'
}

const stepText: Record<PipelineStepName, string> = {
  ANALYZE_IDEA: '理解创意',
  GENERATE_WORLD: '生成世界观',
  GENERATE_CHARACTERS: '设计角色',
  GENERATE_OUTLINE: '拆分大纲',
  GENERATE_SCRIPT: '编写剧本',
  GENERATE_STORYBOARD: '生成分镜',
  GENERATE_VISUAL_PROMPTS: '生成画面提示词',
  CREATE_IMAGE_TASKS: '准备图片任务',
  CREATE_VIDEO_TASKS: '准备视频任务',
  GENERATE_VOICE_AND_SUBTITLE: '生成配音字幕',
  COMPOSE_FINAL_VIDEO: '合成成片',
  COMPLETED: '已完成'
}

const workflowSteps = ['理解创意', '设计故事', '编写剧本', '拆分镜头', '生成素材', '合成成片']

const selectedProjectHint = computed(() => {
  if (!selectedProject.value) {
    return '还没有选择作品'
  }
  return `《${selectedProject.value.title}》`
})

const currentStageText = computed(() => {
  if (pipelineStatus.value) {
    return stepText[pipelineStatus.value.currentStep]
  }
  if (selectedProject.value) {
    return '等待开始生成'
  }
  return '先创建或选择一个短剧项目'
})

const currentTaskText = computed(() => {
  if (!pipelineStatus.value) {
    return selectedProject.value ? '未启动' : '未选择项目'
  }
  return taskStatusText[pipelineStatus.value.status]
})

const currentProgress = computed(() => pipelineStatus.value?.progress ?? 0)

const nextSuggestion = computed(() => {
  if (!selectedProject.value) {
    return '先在左侧输入一句创意，创建你的第一部短剧。'
  }
  if (!pipelineStatus.value) {
    return '点击“开始生成短剧”，系统会依次生成故事设定、人物、大纲、剧本和分镜。'
  }
  if (pipelineStatus.value.status === 'COMPLETED') {
    return '演示流水线已完成。后续可以继续接入真实 AI 模型、视频生成和成片预览。'
  }
  if (pipelineStatus.value.status === 'FAILED') {
    return '生成失败了，可以点击“重试当前阶段”重新执行。'
  }
  return '当前是无 RAG 框架演示版，可点击“手动推进一步”模拟 AI 流水线继续执行。'
})

async function runAction<T>(action: () => Promise<T>, successMessage: string): Promise<T | null> {
  loading.value = true
  error.value = ''
  message.value = ''
  try {
    const result = await action()
    message.value = successMessage || ''
    return result
  } catch (err) {
    error.value = err instanceof Error ? `操作没有完成：${err.message}` : '操作没有完成，请稍后再试'
    return null
  } finally {
    loading.value = false
  }
}

async function refreshProjects(): Promise<void> {
  const result = await runAction(() => listProjects(), '')
  if (result) {
    projects.value = result
    if (selectedProject.value) {
      selectedProject.value = result.find((project) => project.id === selectedProject.value?.id) ?? null
    }
  }
}

async function handleCreateProject(): Promise<void> {
  const created = await runAction(() => createProject({ ...form }), '短剧项目创建成功，可以开始生成了')
  if (created) {
    selectedProject.value = created
    pipelineStatus.value = null
    await refreshProjects()
  }
}

async function handleDeleteProject(project: ProjectResponse): Promise<void> {
  const result = await runAction(() => deleteProject(project.id), '作品已删除')
  if (result !== null) {
    if (selectedProject.value?.id === project.id) {
      selectedProject.value = null
      pipelineStatus.value = null
    }
    await refreshProjects()
  }
}

async function selectProject(project: ProjectResponse): Promise<void> {
  selectedProject.value = project
  pipelineStatus.value = null
  await handlePipelineStatus(false)
}

async function withSelectedProject(
  action: (projectId: number) => Promise<PipelineStatusResponse>,
  successMessage: string
): Promise<void> {
  if (!selectedProject.value) {
    error.value = '请先选择项目'
    return
  }
  const result = await runAction(() => action(selectedProject.value!.id), successMessage)
  if (result) {
    pipelineStatus.value = result
    await refreshProjects()
  }
}

async function handlePipelineStatus(showSuccess = true): Promise<void> {
  if (!selectedProject.value) {
    error.value = '请先选择项目'
    return
  }
  const result = await runAction(
    () => getPipelineStatus(selectedProject.value!.id),
    showSuccess ? '创作进度已更新' : ''
  )
  if (result) {
    pipelineStatus.value = result
  }
}

onMounted(() => {
  void refreshProjects()
})
</script>

<template>
  <main class="page">
    <header class="hero">
      <div>
        <p class="eyebrow">AI 短剧创作工作台</p>
        <h1>输入一句创意，生成一部短剧</h1>
        <p class="subtitle">当前是无 RAG 框架演示版，先跑通从创意到剧本、分镜、素材任务和成片合成的主流程。</p>
      </div>
      <div class="runtime-card">
        <strong>创作流程</strong>
        <span v-for="step in workflowSteps" :key="step">{{ step }}</span>
      </div>
    </header>

    <section v-if="message" class="notice success">{{ message }}</section>
    <section v-if="error" class="notice error">{{ error }}</section>

    <section class="workspace">
      <article class="panel create-panel">
        <div class="panel-title">
          <span>01</span>
          <div>
            <h2>先写一个短剧创意</h2>
            <p>用一句话说清楚人物、冲突和爽点，系统会基于它继续生成后续内容。</p>
          </div>
        </div>

        <label>
          <span>作品名</span>
          <input v-model="form.title" placeholder="例如：外卖员逆袭" />
        </label>

        <label>
          <span>一句话创意</span>
          <textarea v-model="form.prompt" rows="5" placeholder="输入一句短剧创意"></textarea>
          <small>建议包含主角身份、核心冲突和反转，例如“外卖员被退婚后继承千亿集团”。</small>
        </label>

        <div class="form-row">
          <label>
            <span>题材</span>
            <input v-model="form.genre" placeholder="都市、古装、悬疑" />
          </label>
          <label>
            <span>风格</span>
            <input v-model="form.style" placeholder="爽文、甜宠、反转" />
          </label>
        </div>

        <div class="form-row">
          <label>
            <span>计划集数</span>
            <input v-model.number="form.episodeCount" type="number" min="1" max="100" />
          </label>
          <label>
            <span>单集时长</span>
            <input v-model.number="form.episodeDurationSeconds" type="number" min="15" max="600" />
          </label>
        </div>

        <label>
          <span>视频画幅</span>
          <select v-model="form.aspectRatio">
            <option>9:16</option>
            <option>16:9</option>
            <option>1:1</option>
          </select>
        </label>

        <button class="primary wide" :disabled="loading" @click="handleCreateProject">创建短剧项目</button>
      </article>

      <article class="panel progress-panel">
        <div class="panel-title">
          <span>02</span>
          <div>
            <h2>查看创作进度</h2>
            <p>{{ selectedProjectHint }}</p>
          </div>
        </div>

        <div class="stage-card">
          <span>当前正在做</span>
          <strong>{{ currentStageText }}</strong>
          <p>系统状态：{{ currentTaskText }}</p>
        </div>

        <div class="progress-bar large">
          <div :style="{ width: `${currentProgress}%` }"></div>
        </div>
        <p class="progress-text">已完成 {{ currentProgress }}%</p>

        <div class="pipeline-actions">
          <button class="primary" :disabled="loading || !selectedProject" @click="withSelectedProject(startPipeline, '开始生成短剧')">
            开始生成短剧
          </button>
          <button :disabled="loading || !selectedProject" @click="handlePipelineStatus(true)">查看最新进度</button>
          <button :disabled="loading || !selectedProject" @click="withSelectedProject(runNextPipelineStep, '已推进到下一阶段')">
            手动推进一步
          </button>
          <button :disabled="loading || !selectedProject" @click="withSelectedProject(pausePipeline, '生成已暂停')">
            暂停生成
          </button>
          <button :disabled="loading || !selectedProject" @click="withSelectedProject(resumePipeline, '生成已继续')">
            继续生成
          </button>
          <button :disabled="loading || !selectedProject" @click="withSelectedProject(retryPipeline, '已重试当前阶段')">
            重试当前阶段
          </button>
        </div>

        <div class="guide-card">
          <strong>下一步建议</strong>
          <p>{{ nextSuggestion }}</p>
        </div>
        <p v-if="pipelineStatus?.errorMessage" class="error-text">{{ pipelineStatus.errorMessage }}</p>
      </article>
    </section>

    <section class="panel project-panel">
      <div class="panel-title">
        <span>03</span>
        <div>
          <h2>我的短剧项目</h2>
          <p>选择一个作品后，可以在上方查看它的生成进度。</p>
        </div>
        <button class="ghost" :disabled="loading" @click="refreshProjects">刷新列表</button>
      </div>

      <div v-if="projects.length === 0" class="empty">
        <strong>还没有短剧项目</strong>
        <p>先在上方输入一句创意，创建第一部短剧。</p>
      </div>
      <div v-else class="project-list">
        <div
          v-for="project in projects"
          :key="project.id"
          class="project-item"
          :class="{ active: selectedProject?.id === project.id }"
        >
          <div class="project-copy">
            <strong>《{{ project.title }}》</strong>
            <p>{{ project.genre }}{{ project.style ? ` · ${project.style}` : '' }} · {{ project.episodeCount }} 集 · {{ project.aspectRatio }}</p>
            <small>每集约 {{ project.episodeDurationSeconds }} 秒</small>
          </div>
          <div class="project-actions">
            <span class="badge">{{ projectStatusText[project.status] }}</span>
            <button @click="selectProject(project)">查看进度</button>
            <button class="danger" @click="handleDeleteProject(project)">删除</button>
          </div>
        </div>
      </div>
    </section>

    <section class="footnote">
      当前版本用于验证无 RAG 架构主流程，真实大模型调用、视频预览和成片下载将在后续模块接入。
    </section>
  </main>
</template>
