package com.shortdrama.storyvideo.dto;

import com.shortdrama.storyvideo.common.PipelineStepName;
import com.shortdrama.storyvideo.common.TaskStatus;

public record PipelineStatusResponse(
        Long taskId,
        Long projectId,
        TaskStatus status,
        PipelineStepName currentStep,
        Integer progress,
        String errorMessage
) {
}
