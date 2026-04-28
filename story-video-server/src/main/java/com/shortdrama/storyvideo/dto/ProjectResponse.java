package com.shortdrama.storyvideo.dto;

import com.shortdrama.storyvideo.common.ProjectStatus;

import java.time.Instant;

public record ProjectResponse(
        Long id,
        String title,
        String prompt,
        String genre,
        String style,
        Integer episodeCount,
        Integer episodeDurationSeconds,
        String aspectRatio,
        ProjectStatus status,
        Instant createdAt,
        Instant updatedAt
) {
}
