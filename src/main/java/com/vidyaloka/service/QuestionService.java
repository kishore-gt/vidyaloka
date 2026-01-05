package com.vidyaloka.service;

import com.vidyaloka.model.Question;
import com.vidyaloka.model.Question.QuestionCategory;
import com.vidyaloka.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    public List<Question> getAllQuestions() {
        return questionRepository.findAllOrderByAskedDateDesc();
    }

    public Optional<Question> getQuestionById(Long id) {
        return questionRepository.findById(id);
    }

    public Question saveQuestion(Question question) {
        return questionRepository.save(question);
    }

    public void deleteQuestion(Long id) {
        questionRepository.deleteById(id);
    }

    public List<Question> getQuestionsByCategory(QuestionCategory category) {
        return questionRepository.findByCategory(category);
    }

    public List<Question> getPopularQuestions() {
        return questionRepository.findPopularQuestions();
    }

    public List<Question> searchQuestions(String title) {
        return questionRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Question> getQuestionsByUser(Long userId) {
        return questionRepository.findByAskedById(userId);
    }

    public void incrementViewCount(Long id) {
        Optional<Question> questionOpt = questionRepository.findById(id);
        if (questionOpt.isPresent()) {
            Question question = questionOpt.get();
            question.setViewCount(question.getViewCount() + 1);
            questionRepository.save(question);
        }
    }

    public void upvoteQuestion(Long id) {
        Optional<Question> questionOpt = questionRepository.findById(id);
        if (questionOpt.isPresent()) {
            Question question = questionOpt.get();
            question.setUpvotes(question.getUpvotes() + 1);
            questionRepository.save(question);
        }
    }
}
