package com.shortdrama.storyvideo.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateProjectRequest(
        @NotBlank String title,
        @NotBlank String prompt,
        @NotBlank String genre,
        @NotBlank String style,
        @NotNull @Min(1) @Max(100) Integer episodeCount,
        @NotNull @Min(15) @Max(600) Integer episodeDurationSeconds,
        @NotBlank String aspectRatio
) {
}
