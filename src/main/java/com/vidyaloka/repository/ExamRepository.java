package com.vidyaloka.repository;

import com.vidyaloka.model.Exam;
import com.vidyaloka.model.Exam.ExamCategory;
import com.vidyaloka.model.Exam.ExamLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Long> {

    List<Exam> findByCategory(ExamCategory category);

    List<Exam> findByExamLevel(ExamLevel examLevel);

    @Query("SELECT e FROM Exam e WHERE e.examDate >= :currentDate ORDER BY e.examDate ASC")
    List<Exam> findUpcomingExams(LocalDate currentDate);

    @Query("SELECT e FROM Exam e WHERE e.registrationEndDate >= :currentDate ORDER BY e.registrationEndDate ASC")
    List<Exam> findExamsWithOpenRegistration(LocalDate currentDate);

    List<Exam> findByNameContainingIgnoreCase(String name);

    List<Exam> findByNameIn(List<String> names);

    java.util.Optional<Exam> findByName(String name);
}
