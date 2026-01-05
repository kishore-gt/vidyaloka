package com.vidyaloka.repository;

import com.vidyaloka.model.ChallengeCompletion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChallengeCompletionRepository extends JpaRepository<ChallengeCompletion, Long> {
    List<ChallengeCompletion> findByUserId(Long userId);
    Optional<ChallengeCompletion> findByUserIdAndChallengeId(Long userId, Long challengeId);
    List<ChallengeCompletion> findByUserIdAndIsCompletedTrue(Long userId);
}
