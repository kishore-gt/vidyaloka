package com.vidyaloka.service;

import com.vidyaloka.model.ProgressTracker;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.ProgressTrackerRepository;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ProgressTrackerService {

    @Autowired
    private ProgressTrackerRepository progressTrackerRepository;

    @Autowired
    private UserRepository userRepository;

    public ProgressTracker getTodayProgress(Long userId) {
        LocalDate today = LocalDate.now();
        return progressTrackerRepository.findByUserIdAndTrackingDate(userId, today)
                .orElseGet(() -> createNewProgressTracker(userId, today));
    }

    public ProgressTracker createNewProgressTracker(Long userId, LocalDate date) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        ProgressTracker tracker = new ProgressTracker();
        tracker.setUser(user);
        tracker.setTrackingDate(date);
        tracker.setCreatedAt(LocalDateTime.now());
        tracker.setUpdatedAt(LocalDateTime.now());
        return progressTrackerRepository.save(tracker);
    }

    @Transactional
    public void updateQuizProgress(Long userId, boolean completed, Integer correctAnswers, Integer totalQuestions) {
        ProgressTracker tracker = getTodayProgress(userId);
        
        if (completed) {
            tracker.setQuizzesCompleted(tracker.getQuizzesCompleted() + 1);
            tracker.setTotalQuizzesCompleted(tracker.getTotalQuizzesCompleted() + 1);
        }
        
        tracker.setQuestionsAnswered(tracker.getQuestionsAnswered() + totalQuestions);
        tracker.setCorrectAnswers(tracker.getCorrectAnswers() + correctAnswers);
        tracker.setTotalQuestionsAnswered(tracker.getTotalQuestionsAnswered() + totalQuestions);
        tracker.setUpdatedAt(LocalDateTime.now());
        
        progressTrackerRepository.save(tracker);
        updateStreak(userId);
    }

    @Transactional
    public void updateStudyHours(Long userId, Integer hours) {
        ProgressTracker tracker = getTodayProgress(userId);
        tracker.setStudyHours(tracker.getStudyHours() + hours);
        tracker.setTotalStudyHours(tracker.getTotalStudyHours() + hours);
        tracker.setUpdatedAt(LocalDateTime.now());
        progressTrackerRepository.save(tracker);
        updateStreak(userId);
    }

    @Transactional
    public void updateNotesCreated(Long userId) {
        ProgressTracker tracker = getTodayProgress(userId);
        tracker.setNotesCreated(tracker.getNotesCreated() + 1);
        tracker.setUpdatedAt(LocalDateTime.now());
        progressTrackerRepository.save(tracker);
        updateStreak(userId);
    }

    @Transactional
    public void updateVideosWatched(Long userId) {
        ProgressTracker tracker = getTodayProgress(userId);
        tracker.setVideosWatched(tracker.getVideosWatched() + 1);
        tracker.setUpdatedAt(LocalDateTime.now());
        progressTrackerRepository.save(tracker);
        updateStreak(userId);
    }

    @Transactional
    public void updateArticlesRead(Long userId) {
        ProgressTracker tracker = getTodayProgress(userId);
        tracker.setArticlesRead(tracker.getArticlesRead() + 1);
        tracker.setUpdatedAt(LocalDateTime.now());
        progressTrackerRepository.save(tracker);
        updateStreak(userId);
    }

    @Transactional
    private void updateStreak(Long userId) {
        ProgressTracker todayTracker = getTodayProgress(userId);
        LocalDate today = LocalDate.now();
        
        Optional<ProgressTracker> yesterdayOpt = progressTrackerRepository
                .findByUserIdAndTrackingDate(userId, today.minusDays(1));
        
        if (yesterdayOpt.isPresent()) {
            ProgressTracker yesterday = yesterdayOpt.get();
            if (yesterday.getStreakDays() > 0 || 
                yesterday.getStudyHours() > 0 || 
                yesterday.getQuizzesCompleted() > 0) {
                todayTracker.setStreakDays(yesterday.getStreakDays() + 1);
            } else {
                todayTracker.setStreakDays(1);
            }
        } else {
            todayTracker.setStreakDays(1);
        }
        
        todayTracker.setLastActiveDate(today);
        progressTrackerRepository.save(todayTracker);
    }
}
