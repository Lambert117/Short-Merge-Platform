package com.shortdrama.storyvideo.repository;

import com.shortdrama.storyvideo.entity.PipelineTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PipelineTaskRepository extends JpaRepository<PipelineTask, Long> {

    Optional<PipelineTask> findTopByProjectIdOrderByIdDesc(Long projectId);
}
