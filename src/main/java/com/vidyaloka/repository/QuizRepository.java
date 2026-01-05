package com.vidyaloka.repository;

import com.vidyaloka.model.Quiz;
import com.vidyaloka.model.Quiz.QuizCategory;
import com.vidyaloka.model.Quiz.QuizLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByCategory(QuizCategory category);
    List<Quiz> findByLevel(QuizLevel level);
    List<Quiz> findByIsActiveTrue();
    List<Quiz> findByExamId(Long examId);
    List<Quiz> findByCourseId(Long courseId);
    @Query("SELECT q FROM Quiz q WHERE q.isActive = true ORDER BY q.createdAt DESC")
    List<Quiz> findActiveQuizzes();
}
