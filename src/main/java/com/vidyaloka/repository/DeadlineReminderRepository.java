package com.vidyaloka.repository;

import com.vidyaloka.model.DeadlineReminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DeadlineReminderRepository extends JpaRepository<DeadlineReminder, Long> {
    List<DeadlineReminder> findByUserIdOrderByDeadlineAsc(Long userId);
    List<DeadlineReminder> findByUserIdAndIsCompletedFalse(Long userId);
    
    @Query("SELECT dr FROM DeadlineReminder dr WHERE dr.user.id = :userId AND dr.deadline >= :today AND dr.isCompleted = false ORDER BY dr.deadline ASC")
    List<DeadlineReminder> findUpcomingDeadlines(Long userId, LocalDate today);
    
    @Query("SELECT dr FROM DeadlineReminder dr WHERE dr.user.id = :userId AND dr.deadline BETWEEN :startDate AND :endDate AND dr.isCompleted = false")
    List<DeadlineReminder> findDeadlinesBetween(Long userId, LocalDate startDate, LocalDate endDate);
    
    List<DeadlineReminder> findByUserIdAndPriority(Long userId, DeadlineReminder.Priority priority);
}

