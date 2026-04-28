package com.shortdrama.storyvideo.repository;

import com.shortdrama.storyvideo.common.ProjectStatus;
import com.shortdrama.storyvideo.entity.DramaProject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DramaProjectRepository extends JpaRepository<DramaProject, Long> {

    List<DramaProject> findByUserIdAndStatusNotOrderByCreatedAtDesc(Long userId, ProjectStatus status);

    Optional<DramaProject> findByIdAndUserIdAndStatusNot(Long id, Long userId, ProjectStatus status);
}
