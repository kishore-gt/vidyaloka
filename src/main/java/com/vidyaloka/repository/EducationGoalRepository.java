package com.vidyaloka.repository;

import com.vidyaloka.model.EducationGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EducationGoalRepository extends JpaRepository<EducationGoal, Long> {
    List<EducationGoal> findByUserIdOrderByTargetDateAsc(Long userId);
    List<EducationGoal> findByUserIdAndIsCompletedFalse(Long userId);
    List<EducationGoal> findByUserIdAndIsCompletedTrue(Long userId);
    List<EducationGoal> findByUserIdAndPriority(Long userId, EducationGoal.Priority priority);
    List<EducationGoal> findByUserIdAndTargetDateBetween(Long userId, LocalDate start, LocalDate end);
    List<EducationGoal> findByUserIdOrderByPriorityAscTargetDateAsc(Long userId);
    List<EducationGoal> findByUserIdAndIsCompletedFalseOrderByPriorityAscTargetDateAsc(Long userId);
    List<EducationGoal> findByUserIdAndIsCompletedTrueOrderByCompletionDateDesc(Long userId);
}

