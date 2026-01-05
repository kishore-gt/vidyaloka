package com.vidyaloka.repository;

import com.vidyaloka.model.DailyChallenge;
import com.vidyaloka.model.DailyChallenge.ChallengeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface DailyChallengeRepository extends JpaRepository<DailyChallenge, Long> {
    List<DailyChallenge> findByChallengeDate(LocalDate date);
    List<DailyChallenge> findByIsActiveTrue();
    @Query("SELECT dc FROM DailyChallenge dc WHERE dc.isActive = true AND dc.challengeDate = :date")
    List<DailyChallenge> findActiveChallengesForDate(LocalDate date);
    List<DailyChallenge> findByType(ChallengeType type);
}
