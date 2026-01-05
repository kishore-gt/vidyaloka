package com.vidyaloka.repository;

import com.vidyaloka.model.CollegeApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface CollegeApplicationRepository extends JpaRepository<CollegeApplication, Long> {
    List<CollegeApplication> findByUserIdOrderByApplicationDateDesc(Long userId);
    List<CollegeApplication> findByUserIdAndApplicationStatus(Long userId, CollegeApplication.ApplicationStatus status);
    List<CollegeApplication> findByUserIdAndInstitutionId(Long userId, Long institutionId);
    Optional<CollegeApplication> findByUserIdAndInstitutionIdAndCourseId(Long userId, Long institutionId, Long courseId);
    
    @Query("SELECT ca FROM CollegeApplication ca WHERE ca.user.id = :userId AND ca.applicationDeadline >= :today ORDER BY ca.applicationDeadline ASC")
    List<CollegeApplication> findUpcomingDeadlines(Long userId, LocalDate today);
    
    @Query("SELECT ca FROM CollegeApplication ca WHERE ca.user.id = :userId AND ca.applicationStatus = 'SUBMITTED' ORDER BY ca.applicationDate DESC")
    List<CollegeApplication> findActiveApplications(Long userId);
    
    List<CollegeApplication> findByUserIdAndApplicationStatusNot(Long userId, CollegeApplication.ApplicationStatus status);
    
    @Query("SELECT ca FROM CollegeApplication ca WHERE ca.user.id = :userId AND ca.applicationDeadline BETWEEN :start AND :end ORDER BY ca.applicationDeadline ASC")
    List<CollegeApplication> findByUserIdAndApplicationDeadlineBetween(Long userId, LocalDate start, LocalDate end);
}

