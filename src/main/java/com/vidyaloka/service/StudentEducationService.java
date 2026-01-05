package com.vidyaloka.service;

import com.vidyaloka.model.*;
import com.vidyaloka.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Comprehensive service for student education planning and management
 */
@Service
public class StudentEducationService {

    @Autowired
    private EducationGoalRepository educationGoalRepository;

    @Autowired
    private EducationHistoryRepository educationHistoryRepository;

    @Autowired
    private CollegeApplicationRepository collegeApplicationRepository;

    @Autowired
    private BookmarkRepository bookmarkRepository;

    @Autowired
    private StudentProfileRepository studentProfileRepository;

    @Autowired
    private InstitutionRepository institutionRepository;

    @Autowired
    private CourseRepository courseRepository;

    // ==================== EDUCATION GOALS ====================

    public List<EducationGoal> getStudentGoals(Long userId) {
        return educationGoalRepository.findByUserIdOrderByPriorityAscTargetDateAsc(userId);
    }

    public List<EducationGoal> getActiveGoals(Long userId) {
        return educationGoalRepository.findByUserIdAndIsCompletedFalseOrderByPriorityAscTargetDateAsc(userId);
    }

    public List<EducationGoal> getCompletedGoals(Long userId) {
        return educationGoalRepository.findByUserIdAndIsCompletedTrueOrderByCompletionDateDesc(userId);
    }

    public EducationGoal createGoal(Long userId, EducationGoal goal) {
        User user = getUserById(userId);
        goal.setUser(user);
        goal.setCreatedAt(LocalDateTime.now());
        goal.setUpdatedAt(LocalDateTime.now());
        return educationGoalRepository.save(goal);
    }

    public EducationGoal updateGoal(Long goalId, EducationGoal updatedGoal) {
        EducationGoal goal = educationGoalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Goal not found"));
        
        goal.setTitle(updatedGoal.getTitle());
        goal.setDescription(updatedGoal.getDescription());
        goal.setGoalType(updatedGoal.getGoalType());
        goal.setTargetDate(updatedGoal.getTargetDate());
        goal.setPriority(updatedGoal.getPriority());
        goal.setProgressPercentage(updatedGoal.getProgressPercentage());
        goal.setMilestones(updatedGoal.getMilestones());
        goal.setUpdatedAt(LocalDateTime.now());
        
        return educationGoalRepository.save(goal);
    }

    @Transactional
    public void completeGoal(Long goalId) {
        EducationGoal goal = educationGoalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Goal not found"));
        goal.setIsCompleted(true);
        goal.setCompletionDate(LocalDate.now());
        goal.setProgressPercentage(100);
        goal.setUpdatedAt(LocalDateTime.now());
        educationGoalRepository.save(goal);
    }

    @Transactional
    public void deleteGoal(Long goalId) {
        educationGoalRepository.deleteById(goalId);
    }

    // ==================== EDUCATION HISTORY ====================

    public List<EducationHistory> getStudentEducationHistory(Long userId) {
        return educationHistoryRepository.findByUserIdOrderByStartDateDesc(userId);
    }

    public EducationHistory addEducationHistory(Long userId, EducationHistory history) {
        User user = getUserById(userId);
        history.setUser(user);
        
        // If this is marked as current, unmark others
        if (history.getIsCurrent() != null && history.getIsCurrent()) {
            List<EducationHistory> currentHistories = educationHistoryRepository.findByUserIdAndIsCurrentTrue(userId);
            currentHistories.forEach(h -> h.setIsCurrent(false));
            educationHistoryRepository.saveAll(currentHistories);
        }
        
        return educationHistoryRepository.save(history);
    }

    public EducationHistory updateEducationHistory(Long historyId, EducationHistory updatedHistory) {
        EducationHistory history = educationHistoryRepository.findById(historyId)
                .orElseThrow(() -> new RuntimeException("Education history not found"));
        
        history.setLevel(updatedHistory.getLevel());
        history.setQualification(updatedHistory.getQualification());
        history.setBoardOrUniversity(updatedHistory.getBoardOrUniversity());
        history.setInstitutionName(updatedHistory.getInstitutionName());
        history.setStartDate(updatedHistory.getStartDate());
        history.setEndDate(updatedHistory.getEndDate());
        history.setCompletionStatus(updatedHistory.getCompletionStatus());
        history.setPercentageOrCgpa(updatedHistory.getPercentageOrCgpa());
        history.setStreamOrSpecialization(updatedHistory.getStreamOrSpecialization());
        history.setYearOfPassing(updatedHistory.getYearOfPassing());
        history.setAchievements(updatedHistory.getAchievements());
        history.setIsCurrent(updatedHistory.getIsCurrent());
        
        // If this is marked as current, unmark others
        if (history.getIsCurrent() != null && history.getIsCurrent()) {
            List<EducationHistory> currentHistories = educationHistoryRepository
                    .findByUserIdAndIsCurrentTrue(history.getUser().getId());
            currentHistories.stream()
                    .filter(h -> !h.getId().equals(historyId))
                    .forEach(h -> h.setIsCurrent(false));
            educationHistoryRepository.saveAll(currentHistories);
        }
        
        return educationHistoryRepository.save(history);
    }

    @Transactional
    public void deleteEducationHistory(Long historyId) {
        educationHistoryRepository.deleteById(historyId);
    }

    // ==================== COLLEGE APPLICATIONS ====================

    public List<CollegeApplication> getStudentApplications(Long userId) {
        return collegeApplicationRepository.findByUserIdOrderByApplicationDateDesc(userId);
    }

    public List<CollegeApplication> getActiveApplications(Long userId) {
        return collegeApplicationRepository.findByUserIdAndApplicationStatusNot(
                userId, CollegeApplication.ApplicationStatus.REJECTED);
    }

    public List<CollegeApplication> getUpcomingDeadlines(Long userId) {
        LocalDate today = LocalDate.now();
        LocalDate next30Days = today.plusDays(30);
        return collegeApplicationRepository.findByUserIdAndApplicationDeadlineBetween(
                userId, today, next30Days);
    }

    public CollegeApplication createApplication(Long userId, Long institutionId, Long courseId, 
                                                CollegeApplication application) {
        User user = getUserById(userId);
        Institution institution = institutionRepository.findById(institutionId)
                .orElseThrow(() -> new RuntimeException("Institution not found"));
        
        application.setUser(user);
        application.setInstitution(institution);
        
        if (courseId != null) {
            Course course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new RuntimeException("Course not found"));
            application.setCourse(course);
        }
        
        if (application.getApplicationDate() == null) {
            application.setApplicationDate(LocalDate.now());
        }
        
        application.setCreatedAt(LocalDateTime.now());
        application.setUpdatedAt(LocalDateTime.now());
        
        return collegeApplicationRepository.save(application);
    }

    public CollegeApplication updateApplication(Long applicationId, CollegeApplication updatedApplication) {
        CollegeApplication application = collegeApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        
        application.setApplicationStatus(updatedApplication.getApplicationStatus());
        application.setApplicationDeadline(updatedApplication.getApplicationDeadline());
        application.setApplicationNumber(updatedApplication.getApplicationNumber());
        application.setEntranceExamScore(updatedApplication.getEntranceExamScore());
        application.setEntranceExamName(updatedApplication.getEntranceExamName());
        application.setEntranceExamRank(updatedApplication.getEntranceExamRank());
        application.setApplicationFeePaid(updatedApplication.getApplicationFeePaid());
        application.setApplicationFeeAmount(updatedApplication.getApplicationFeeAmount());
        application.setAdmissionStatus(updatedApplication.getAdmissionStatus());
        application.setAdmissionDate(updatedApplication.getAdmissionDate());
        application.setCounselingRound(updatedApplication.getCounselingRound());
        application.setAllottedSeat(updatedApplication.getAllottedSeat());
        application.setSeatAccepted(updatedApplication.getSeatAccepted());
        application.setNotes(updatedApplication.getNotes());
        application.setPriority(updatedApplication.getPriority());
        application.setUpdatedAt(LocalDateTime.now());
        
        return collegeApplicationRepository.save(application);
    }

    @Transactional
    public void deleteApplication(Long applicationId) {
        collegeApplicationRepository.deleteById(applicationId);
    }

    // ==================== COMPREHENSIVE STUDENT DASHBOARD DATA ====================

    public Map<String, Object> getStudentEducationOverview(Long userId) {
        Map<String, Object> overview = new HashMap<>();
        
        // Education History
        List<EducationHistory> history = getStudentEducationHistory(userId);
        EducationHistory currentEducation = history.stream()
                .filter(EducationHistory::getIsCurrent)
                .findFirst()
                .orElse(null);
        
        overview.put("educationHistory", history);
        overview.put("currentEducation", currentEducation);
        
        // Goals
        List<EducationGoal> activeGoals = getActiveGoals(userId);
        List<EducationGoal> completedGoals = getCompletedGoals(userId);
        overview.put("activeGoals", activeGoals);
        overview.put("completedGoals", completedGoals);
        overview.put("totalGoals", activeGoals.size() + completedGoals.size());
        overview.put("completedGoalsCount", completedGoals.size());
        
        // Applications
        List<CollegeApplication> applications = getStudentApplications(userId);
        List<CollegeApplication> activeApplications = getActiveApplications(userId);
        List<CollegeApplication> upcomingDeadlines = getUpcomingDeadlines(userId);
        
        overview.put("applications", applications);
        overview.put("activeApplications", activeApplications);
        overview.put("upcomingDeadlines", upcomingDeadlines);
        overview.put("totalApplications", applications.size());
        
        // Bookmarked items
        List<Bookmark> bookmarks = bookmarkRepository.findByUserId(userId);
        Map<Bookmark.BookmarkType, List<Bookmark>> bookmarksByType = bookmarks.stream()
                .collect(Collectors.groupingBy(Bookmark::getBookmarkType));
        overview.put("bookmarks", bookmarks);
        overview.put("bookmarksByType", bookmarksByType);
        overview.put("totalBookmarks", bookmarks.size());
        
        // Student Profile
        Optional<StudentProfile> profileOpt = studentProfileRepository.findByUserId(userId);
        overview.put("profile", profileOpt.orElse(null));
        
        // Statistics
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalGoals", activeGoals.size() + completedGoals.size());
        stats.put("activeGoals", activeGoals.size());
        stats.put("completedGoals", completedGoals.size());
        stats.put("totalApplications", applications.size());
        stats.put("pendingApplications", applications.stream()
                .filter(a -> a.getApplicationStatus() == CollegeApplication.ApplicationStatus.SUBMITTED ||
                           a.getApplicationStatus() == CollegeApplication.ApplicationStatus.UNDER_REVIEW)
                .count());
        stats.put("acceptedApplications", applications.stream()
                .filter(a -> a.getAdmissionStatus() == CollegeApplication.AdmissionStatus.ACCEPTED)
                .count());
        stats.put("totalBookmarks", bookmarks.size());
        
        overview.put("statistics", stats);
        
        return overview;
    }

    // ==================== HELPER METHODS ====================

    private User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Autowired
    private UserRepository userRepository;
}

