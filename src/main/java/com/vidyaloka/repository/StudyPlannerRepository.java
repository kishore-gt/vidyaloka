package com.vidyaloka.repository;

import com.vidyaloka.model.StudyPlanner;
import com.vidyaloka.model.StudyPlanner.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface StudyPlannerRepository extends JpaRepository<StudyPlanner, Long> {
    List<StudyPlanner> findByUserId(Long userId);
    List<StudyPlanner> findByUserIdAndStudyDate(Long userId, LocalDate studyDate);
    List<StudyPlanner> findByUserIdAndStatus(Long userId, TaskStatus status);
    @Query("SELECT sp FROM StudyPlanner sp WHERE sp.user.id = :userId AND sp.studyDate >= :startDate ORDER BY sp.studyDate ASC, sp.startTime ASC")
    List<StudyPlanner> findUpcomingTasks(Long userId, LocalDate startDate);
    @Query("SELECT sp FROM StudyPlanner sp WHERE sp.user.id = :userId AND sp.studyDate BETWEEN :startDate AND :endDate")
    List<StudyPlanner> findTasksByDateRange(Long userId, LocalDate startDate, LocalDate endDate);
}
