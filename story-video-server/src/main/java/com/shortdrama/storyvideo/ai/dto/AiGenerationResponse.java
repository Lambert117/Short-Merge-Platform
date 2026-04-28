package com.shortdrama.storyvideo.ai.dto;

import java.util.Map;

public record AiGenerationResponse(String step, Map<String, Object> content) {
}
