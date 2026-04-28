package com.shortdrama.storyvideo.service;

import com.shortdrama.storyvideo.common.ProjectStatus;
import com.shortdrama.storyvideo.dto.CreateProjectRequest;
import com.shortdrama.storyvideo.dto.ProjectResponse;
import com.shortdrama.storyvideo.entity.DramaProject;
import com.shortdrama.storyvideo.repository.DramaProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProjectService {

    private final DramaProjectRepository projectRepository;

    public ProjectService(DramaProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Transactional
    public ProjectResponse createProject(CreateProjectRequest request, Long userId) {
        DramaProject project = new DramaProject();
        project.setUserId(userId);
        project.setTitle(request.title());
        project.setPrompt(request.prompt());
        project.setGenre(request.genre());
        project.setStyle(request.style());
        project.setEpisodeCount(request.episodeCount());
        project.setEpisodeDurationSeconds(request.episodeDurationSeconds());
        project.setAspectRatio(request.aspectRatio());
        return toResponse(projectRepository.save(project));
    }

    @Transactional(readOnly = true)
    public ProjectResponse getProject(Long projectId, Long userId) {
        return toResponse(loadOwnedProject(projectId, userId));
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> listProjects(Long userId) {
        return projectRepository.findByUserIdAndStatusNotOrderByCreatedAtDesc(userId, ProjectStatus.DELETED)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public void deleteProject(Long projectId, Long userId) {
        DramaProject project = loadOwnedProject(projectId, userId);
        project.setStatus(ProjectStatus.DELETED);
    }

    public DramaProject loadOwnedProject(Long projectId, Long userId) {
        return projectRepository.findByIdAndUserIdAndStatusNot(projectId, userId, ProjectStatus.DELETED)
                .orElseThrow(() -> new IllegalArgumentException("项目不存在或无权访问"));
    }

    private ProjectResponse toResponse(DramaProject project) {
        return new ProjectResponse(
                project.getId(),
                project.getTitle(),
                project.getPrompt(),
                project.getGenre(),
                project.getStyle(),
                project.getEpisodeCount(),
                project.getEpisodeDurationSeconds(),
                project.getAspectRatio(),
                project.getStatus(),
                project.getCreatedAt(),
                project.getUpdatedAt()
        );
    }
}
