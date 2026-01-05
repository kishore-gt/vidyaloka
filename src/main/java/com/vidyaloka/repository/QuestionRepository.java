package com.vidyaloka.repository;

import com.vidyaloka.model.Question;
import com.vidyaloka.model.Question.QuestionCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByCategory(QuestionCategory category);

    @Query("SELECT q FROM Question q ORDER BY q.askedDate DESC")
    List<Question> findAllOrderByAskedDateDesc();

    @Query("SELECT q FROM Question q ORDER BY q.upvotes DESC")
    List<Question> findPopularQuestions();

    List<Question> findByTitleContainingIgnoreCase(String title);

    List<Question> findByAskedById(Long userId);
}
