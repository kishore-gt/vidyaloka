package com.vidyaloka.repository;

import com.vidyaloka.model.LiveUpdate;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LiveUpdateRepository extends JpaRepository<LiveUpdate, Long> {
    List<LiveUpdate> findByIsLiveTrueOrderByPriorityDescPublishedAtDesc();

    List<LiveUpdate> findByCategory(LiveUpdate.UpdateCategory category);

    List<LiveUpdate> findByExamId(Long examId);
}
