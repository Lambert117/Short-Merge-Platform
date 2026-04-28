package com.shortdrama.storyvideo.pipeline;

import com.shortdrama.storyvideo.ai.client.PythonAiClient;
import com.shortdrama.storyvideo.common.PipelineStepName;
import com.shortdrama.storyvideo.common.TaskStatus;
import com.shortdrama.storyvideo.entity.DramaProject;
import com.shortdrama.storyvideo.entity.PipelineTask;
import com.shortdrama.storyvideo.repository.DramaProjectRepository;
import com.shortdrama.storyvideo.repository.PipelineTaskRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.EnumMap;
import java.util.Map;

@Component
public class PipelineExecutor {

    private static final Map<PipelineStepName, Integer> PROGRESS = new EnumMap<>(PipelineStepName.class);

    static {
        PROGRESS.put(PipelineStepName.ANALYZE_IDEA, 10);
        PROGRESS.put(PipelineStepName.GENERATE_WORLD, 20);
        PROGRESS.put(PipelineStepName.GENERATE_CHARACTERS, 30);
        PROGRESS.put(PipelineStepName.GENERATE_OUTLINE, 40);
        PROGRESS.put(PipelineStepName.GENERATE_SCRIPT, 55);
        PROGRESS.put(PipelineStepName.GENERATE_STORYBOARD, 65);
        PROGRESS.put(PipelineStepName.GENERATE_VISUAL_PROMPTS, 75);
        PROGRESS.put(PipelineStepName.CREATE_IMAGE_TASKS, 82);
        PROGRESS.put(PipelineStepName.CREATE_VIDEO_TASKS, 88);
        PROGRESS.put(PipelineStepName.GENERATE_VOICE_AND_SUBTITLE, 94);
        PROGRESS.put(PipelineStepName.COMPOSE_FINAL_VIDEO, 100);
    }

    private final PipelineTaskRepository taskRepository;
    private final DramaProjectRepository projectRepository;
    private final PythonAiClient pythonAiClient;

    public PipelineExecutor(PipelineTaskRepository taskRepository,
                            DramaProjectRepository projectRepository,
                            PythonAiClient pythonAiClient) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.pythonAiClient = pythonAiClient;
    }

    @Transactional
    public PipelineTask runNext(Long taskId) {
        PipelineTask task = taskRepository.findById(taskId)
                .orElseThrow(() -> new IllegalArgumentException("流水线任务不存在"));
        DramaProject project = projectRepository.findById(task.getProjectId())
                .orElseThrow(() -> new IllegalArgumentException("项目不存在"));

        try {
            task.setStatus(TaskStatus.RUNNING);
            task.setStartedAt(task.getStartedAt() == null ? Instant.now() : task.getStartedAt());
            pythonAiClient.runStep(task.getCurrentStep(), project);
            task.setProgress(PROGRESS.getOrDefault(task.getCurrentStep(), task.getProgress()));
            task.setCurrentStep(nextStep(task.getCurrentStep()));
            if (task.getCurrentStep() == PipelineStepName.COMPLETED) {
                task.setStatus(TaskStatus.COMPLETED);
                task.setFinishedAt(Instant.now());
            }
            return task;
        } catch (RuntimeException ex) {
            task.setStatus(TaskStatus.FAILED);
            task.setErrorMessage(ex.getMessage());
            throw ex;
        }
    }

    private PipelineStepName nextStep(PipelineStepName currentStep) {
        PipelineStepName[] steps = PipelineStepName.values();
        int nextOrdinal = currentStep.ordinal() + 1;
        return nextOrdinal >= steps.length ? PipelineStepName.COMPLETED : steps[nextOrdinal];
    }
}
