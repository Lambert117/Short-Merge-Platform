package com.shortdrama.storyvideo.controller;

import com.shortdrama.storyvideo.common.ApiResponse;
import com.shortdrama.storyvideo.dto.CreateProjectRequest;
import com.shortdrama.storyvideo.dto.ProjectResponse;
import com.shortdrama.storyvideo.security.CurrentUserProvider;
import com.shortdrama.storyvideo.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final CurrentUserProvider currentUserProvider;

    public ProjectController(ProjectService projectService, CurrentUserProvider currentUserProvider) {
        this.projectService = projectService;
        this.currentUserProvider = currentUserProvider;
    }

    @PostMapping
    public ApiResponse<ProjectResponse> create(@Valid @RequestBody CreateProjectRequest request) {
        return ApiResponse.ok(projectService.createProject(request, currentUserProvider.currentUserId()));
    }

    @GetMapping("/{projectId}")
    public ApiResponse<ProjectResponse> get(@PathVariable Long projectId) {
        return ApiResponse.ok(projectService.getProject(projectId, currentUserProvider.currentUserId()));
    }

    @GetMapping
    public ApiResponse<List<ProjectResponse>> list() {
        return ApiResponse.ok(projectService.listProjects(currentUserProvider.currentUserId()));
    }

    @DeleteMapping("/{projectId}")
    public ApiResponse<Void> delete(@PathVariable Long projectId) {
        projectService.deleteProject(projectId, currentUserProvider.currentUserId());
        return ApiResponse.ok(null);
    }
}
