package com.vidyaloka.repository;

import com.vidyaloka.model.EducationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EducationHistoryRepository extends JpaRepository<EducationHistory, Long> {
    List<EducationHistory> findByUserIdOrderByStartDateDesc(Long userId);
    List<EducationHistory> findByUserIdAndIsCurrentTrue(Long userId);
    List<EducationHistory> findByUserIdAndCompletionStatus(Long userId, EducationHistory.CompletionStatus status);
}

