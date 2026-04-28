package com.shortdrama.storyvideo.service;

import com.shortdrama.storyvideo.common.PipelineStepName;
import com.shortdrama.storyvideo.common.ProjectStatus;
import com.shortdrama.storyvideo.common.TaskStatus;
import com.shortdrama.storyvideo.dto.PipelineStatusResponse;
import com.shortdrama.storyvideo.entity.DramaProject;
import com.shortdrama.storyvideo.entity.PipelineTask;
import com.shortdrama.storyvideo.pipeline.PipelineExecutor;
import com.shortdrama.storyvideo.repository.PipelineTaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PipelineService {

    private final ProjectService projectService;
    private final PipelineTaskRepository taskRepository;
    private final PipelineExecutor pipelineExecutor;

    public PipelineService(ProjectService projectService,
                           PipelineTaskRepository taskRepository,
                           PipelineExecutor pipelineExecutor) {
        this.projectService = projectService;
        this.taskRepository = taskRepository;
        this.pipelineExecutor = pipelineExecutor;
    }

    @Transactional
    public PipelineStatusResponse start(Long projectId, Long userId) {
        DramaProject project = projectService.loadOwnedProject(projectId, userId);
        project.setStatus(ProjectStatus.GENERATING);

        PipelineTask task = new PipelineTask();
        task.setProjectId(project.getId());
        task.setStatus(TaskStatus.PENDING);
        task.setCurrentStep(PipelineStepName.ANALYZE_IDEA);
        return toResponse(taskRepository.save(task));
    }

    @Transactional
    public PipelineStatusResponse pause(Long projectId, Long userId) {
        projectService.loadOwnedProject(projectId, userId).setStatus(ProjectStatus.PAUSED);
        PipelineTask task = loadLatestTask(projectId);
        task.setStatus(TaskStatus.PAUSED);
        return toResponse(task);
    }

    @Transactional
    public PipelineStatusResponse resume(Long projectId, Long userId) {
        projectService.loadOwnedProject(projectId, userId).setStatus(ProjectStatus.GENERATING);
        PipelineTask task = loadLatestTask(projectId);
        task.setStatus(TaskStatus.PENDING);
        return toResponse(task);
    }

    @Transactional
    public PipelineStatusResponse retry(Long projectId, Long userId) {
        projectService.loadOwnedProject(projectId, userId);
        PipelineTask task = loadLatestTask(projectId);
        task.setRetryCount(task.getRetryCount() + 1);
        task.setStatus(TaskStatus.PENDING);
        task.setErrorMessage(null);
        return toResponse(task);
    }

    @Transactional
    public PipelineStatusResponse runNext(Long projectId, Long userId) {
        projectService.loadOwnedProject(projectId, userId);
        return toResponse(pipelineExecutor.runNext(loadLatestTask(projectId).getId()));
    }

    @Transactional(readOnly = true)
    public PipelineStatusResponse status(Long projectId, Long userId) {
        projectService.loadOwnedProject(projectId, userId);
        return toResponse(loadLatestTask(projectId));
    }

    private PipelineTask loadLatestTask(Long projectId) {
        return taskRepository.findTopByProjectIdOrderByIdDesc(projectId)
                .orElseThrow(() -> new IllegalArgumentException("项目还没有流水线任务"));
    }

    private PipelineStatusResponse toResponse(PipelineTask task) {
        return new PipelineStatusResponse(
                task.getId(),
                task.getProjectId(),
                task.getStatus(),
                task.getCurrentStep(),
                task.getProgress(),
                task.getErrorMessage()
        );
    }
}
