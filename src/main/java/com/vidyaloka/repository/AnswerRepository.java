package com.vidyaloka.repository;

import com.vidyaloka.model.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {

    List<Answer> findByQuestionId(Long questionId);

    @Query("SELECT a FROM Answer a WHERE a.question.id = :questionId ORDER BY a.isAccepted DESC, a.upvotes DESC")
    List<Answer> findByQuestionIdOrderByAcceptedAndUpvotes(Long questionId);

    List<Answer> findByAnsweredById(Long userId);
}
// Trigger recompile
