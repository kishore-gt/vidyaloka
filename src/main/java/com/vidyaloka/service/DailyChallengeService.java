package com.vidyaloka.service;

import com.vidyaloka.model.DailyChallenge;
import com.vidyaloka.model.ChallengeCompletion;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.DailyChallengeRepository;
import com.vidyaloka.repository.ChallengeCompletionRepository;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DailyChallengeService {

    @Autowired
    private DailyChallengeRepository dailyChallengeRepository;

    @Autowired
    private ChallengeCompletionRepository challengeCompletionRepository;

    @Autowired
    private UserRepository userRepository;

    public List<DailyChallenge> getTodayChallenges() {
        return dailyChallengeRepository.findActiveChallengesForDate(LocalDate.now());
    }

    public List<DailyChallenge> getActiveChallenges() {
        return dailyChallengeRepository.findByIsActiveTrue();
    }

    public Optional<ChallengeCompletion> getUserChallengeProgress(Long userId, Long challengeId) {
        return challengeCompletionRepository.findByUserIdAndChallengeId(userId, challengeId);
    }

    @Transactional
    public ChallengeCompletion updateChallengeProgress(Long userId, Long challengeId, Integer progressValue) {
        DailyChallenge challenge = dailyChallengeRepository.findById(challengeId)
                .orElseThrow(() -> new RuntimeException("Challenge not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ChallengeCompletion completion = challengeCompletionRepository
                .findByUserIdAndChallengeId(userId, challengeId)
                .orElseGet(() -> {
                    ChallengeCompletion newCompletion = new ChallengeCompletion();
                    newCompletion.setUser(user);
                    newCompletion.setChallenge(challenge);
                    return newCompletion;
                });

        completion.setProgressValue(progressValue);

        // Check if challenge is completed based on target value
        // Simple implementation - can be enhanced
        if (progressValue >= parseTargetValue(challenge.getTargetValue())) {
            completion.setIsCompleted(true);
            completion.setPointsEarned(challenge.getRewardPoints());
            
            // Update progress tracker
            if (challenge.getRewardPoints() != null) {
                // Could update user points/score here
            }
        }

        return challengeCompletionRepository.save(completion);
    }

    private Integer parseTargetValue(String targetValue) {
        // Simple parsing - extract number from string like "10 quizzes"
        try {
            return Integer.parseInt(targetValue.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            return 1;
        }
    }
}
