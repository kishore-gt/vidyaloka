package com.vidyaloka.service;

import com.vidyaloka.model.CollegeApplication;
import com.vidyaloka.model.User;
import com.vidyaloka.model.Institution;
import com.vidyaloka.model.Course;
import com.vidyaloka.repository.CollegeApplicationRepository;
import com.vidyaloka.repository.UserRepository;
import com.vidyaloka.repository.InstitutionRepository;
import com.vidyaloka.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service for managing college applications
 */
@Service
public class CollegeApplicationService {

    @Autowired
    private CollegeApplicationRepository applicationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private InstitutionRepository institutionRepository;

    @Autowired
    private CourseRepository courseRepository;

    public List<CollegeApplication> getUserApplications(Long userId) {
        return applicationRepository.findByUserIdOrderByApplicationDateDesc(userId);
    }

    public List<CollegeApplication> getActiveApplications(Long userId) {
        return applicationRepository.findActiveApplications(userId);
    }

    public List<CollegeApplication> getUpcomingDeadlines(Long userId) {
        return applicationRepository.findUpcomingDeadlines(userId, LocalDate.now());
    }

    public List<CollegeApplication> getApplicationsByStatus(Long userId, CollegeApplication.ApplicationStatus status) {
        return applicationRepository.findByUserIdAndApplicationStatus(userId, status);
    }

    public CollegeApplication createApplication(Long userId, Long institutionId, Long courseId, 
                                                CollegeApplication application) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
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
        
        if (application.getApplicationStatus() == null) {
            application.setApplicationStatus(CollegeApplication.ApplicationStatus.DRAFT);
        }
        
        application.setCreatedAt(LocalDateTime.now());
        application.setUpdatedAt(LocalDateTime.now());
        
        return applicationRepository.save(application);
    }

    public CollegeApplication updateApplication(Long applicationId, CollegeApplication updatedApplication) {
        CollegeApplication application = applicationRepository.findById(applicationId)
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
        
        return applicationRepository.save(application);
    }

    @Transactional
    public void deleteApplication(Long applicationId) {
        applicationRepository.deleteById(applicationId);
    }

    public Optional<CollegeApplication> getApplication(Long applicationId) {
        return applicationRepository.findById(applicationId);
    }

    public boolean hasApplication(Long userId, Long institutionId, Long courseId) {
        if (courseId != null) {
            return applicationRepository.findByUserIdAndInstitutionIdAndCourseId(userId, institutionId, courseId).isPresent();
        }
        return !applicationRepository.findByUserIdAndInstitutionId(userId, institutionId).isEmpty();
    }
}

