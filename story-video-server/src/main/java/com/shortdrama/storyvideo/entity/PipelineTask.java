package com.shortdrama.storyvideo.entity;

import com.shortdrama.storyvideo.common.PipelineStepName;
import com.shortdrama.storyvideo.common.TaskStatus;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "pipeline_tasks")
public class PipelineTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long projectId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status = TaskStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PipelineStepName currentStep = PipelineStepName.ANALYZE_IDEA;

    @Column(nullable = false)
    private Integer progress = 0;

    private String errorMessage;
    private Integer retryCount = 0;
    private Instant startedAt;
    private Instant finishedAt;

    public Long getId() {
        return id;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public PipelineStepName getCurrentStep() {
        return currentStep;
    }

    public void setCurrentStep(PipelineStepName currentStep) {
        this.currentStep = currentStep;
    }

    public Integer getProgress() {
        return progress;
    }

    public void setProgress(Integer progress) {
        this.progress = progress;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(Instant startedAt) {
        this.startedAt = startedAt;
    }

    public Instant getFinishedAt() {
        return finishedAt;
    }

    public void setFinishedAt(Instant finishedAt) {
        this.finishedAt = finishedAt;
    }
}
