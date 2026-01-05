package com.vidyaloka.service;

import com.vidyaloka.model.Answer;
import com.vidyaloka.repository.AnswerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnswerService {

    @Autowired
    private AnswerRepository answerRepository;

    public List<Answer> getAllAnswers() {
        return answerRepository.findAll();
    }

    public Optional<Answer> getAnswerById(Long id) {
        return answerRepository.findById(id);
    }

    public Answer saveAnswer(Answer answer) {
        return answerRepository.save(answer);
    }

    public void deleteAnswer(Long id) {
        answerRepository.deleteById(id);
    }

    public List<Answer> getAnswersByQuestion(Long questionId) {
        return answerRepository.findByQuestionIdOrderByAcceptedAndUpvotes(questionId);
    }

    public List<Answer> getAnswersByUser(Long userId) {
        return answerRepository.findByAnsweredById(userId);
    }

    public void upvoteAnswer(Long id) {
        Optional<Answer> answerOpt = answerRepository.findById(id);
        if (answerOpt.isPresent()) {
            Answer answer = answerOpt.get();
            answer.setUpvotes(answer.getUpvotes() + 1);
            answerRepository.save(answer);
        }
    }

    public void acceptAnswer(Long id) {
        Optional<Answer> answerOpt = answerRepository.findById(id);
        if (answerOpt.isPresent()) {
            Answer answer = answerOpt.get();
            answer.setIsAccepted(true);
            answerRepository.save(answer);
        }
    }
}
