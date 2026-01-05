package com.vidyaloka.repository;

import com.vidyaloka.model.ProgressTracker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProgressTrackerRepository extends JpaRepository<ProgressTracker, Long> {
    Optional<ProgressTracker> findByUserIdAndTrackingDate(Long userId, LocalDate date);
    List<ProgressTracker> findByUserId(Long userId);
    @Query("SELECT pt FROM ProgressTracker pt WHERE pt.user.id = :userId AND pt.trackingDate >= :startDate ORDER BY pt.trackingDate DESC")
    List<ProgressTracker> findRecentProgress(Long userId, LocalDate startDate);
    @Query("SELECT pt FROM ProgressTracker pt WHERE pt.user.id = :userId ORDER BY pt.trackingDate DESC LIMIT 1")
    Optional<ProgressTracker> findLatestProgress(Long userId);
}
