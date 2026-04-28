package com.shortdrama.storyvideo.ai.client;

import com.shortdrama.storyvideo.ai.dto.AiGenerationResponse;
import com.shortdrama.storyvideo.common.PipelineStepName;
import com.shortdrama.storyvideo.entity.DramaProject;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PythonAiClient {

    public AiGenerationResponse runStep(PipelineStepName step, DramaProject project) {
        return new AiGenerationResponse(step.name(), Map.of(
                "projectId", project.getId(),
                "title", project.getTitle(),
                "prompt", project.getPrompt(),
                "placeholder", true
        ));
    }
}
