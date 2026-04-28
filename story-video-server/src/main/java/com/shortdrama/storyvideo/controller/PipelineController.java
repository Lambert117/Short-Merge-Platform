package com.shortdrama.storyvideo.controller;

import com.shortdrama.storyvideo.common.ApiResponse;
import com.shortdrama.storyvideo.dto.PipelineStatusResponse;
import com.shortdrama.storyvideo.security.CurrentUserProvider;
import com.shortdrama.storyvideo.service.PipelineService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects/{projectId}/pipeline")
public class PipelineController {

    private final PipelineService pipelineService;
    private final CurrentUserProvider currentUserProvider;

    public PipelineController(PipelineService pipelineService, CurrentUserProvider currentUserProvider) {
        this.pipelineService = pipelineService;
        this.currentUserProvider = currentUserProvider;
    }

    @PostMapping("/start")
    public ApiResponse<PipelineStatusResponse> start(@PathVariable Long projectId) {
        return ApiResponse.ok(pipelineService.start(projectId, currentUserProvider.currentUserId()));
    }

    @PostMapping("/pause")
    public ApiResponse<PipelineStatusResponse> pause(@PathVariable Long projectId) {
        return ApiResponse.ok(pipelineService.pause(projectId, currentUserProvider.currentUserId()));
    }

    @PostMapping("/resume")
    public ApiResponse<PipelineStatusResponse> resume(@PathVariable Long projectId) {
        return ApiResponse.ok(pipelineService.resume(projectId, currentUserProvider.currentUserId()));
    }

    @PostMapping("/retry")
    public ApiResponse<PipelineStatusResponse> retry(@PathVariable Long projectId) {
        return ApiResponse.ok(pipelineService.retry(projectId, currentUserProvider.currentUserId()));
    }

    @PostMapping("/run-next")
    public ApiResponse<PipelineStatusResponse> runNext(@PathVariable Long projectId) {
        return ApiResponse.ok(pipelineService.runNext(projectId, currentUserProvider.currentUserId()));
    }

    @GetMapping("/status")
    public ApiResponse<PipelineStatusResponse> status(@PathVariable Long projectId) {
        return ApiResponse.ok(pipelineService.status(projectId, currentUserProvider.currentUserId()));
    }
}
