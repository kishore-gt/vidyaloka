package com.vidyaloka.service;

import com.vidyaloka.model.Quiz;
import com.vidyaloka.model.Quiz.QuizCategory;
import com.vidyaloka.model.Quiz.QuizLevel;
import com.vidyaloka.model.QuizQuestion;
import com.vidyaloka.model.QuizAttempt;
import com.vidyaloka.model.QuizAnswer;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.QuizRepository;
import com.vidyaloka.repository.QuizQuestionRepository;
import com.vidyaloka.repository.QuizAttemptRepository;
import com.vidyaloka.repository.QuizAnswerRepository;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuizQuestionRepository quizQuestionRepository;

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    @Autowired
    private QuizAnswerRepository quizAnswerRepository;

    @Autowired
    private ProgressTrackerService progressTrackerService;

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public List<Quiz> getActiveQuizzes() {
        return quizRepository.findActiveQuizzes();
    }

    public Optional<Quiz> getQuizById(Long id) {
        return quizRepository.findById(id);
    }

    public List<Quiz> getQuizzesByCategory(QuizCategory category) {
        return quizRepository.findByCategory(category);
    }

    public List<Quiz> getQuizzesByLevel(QuizLevel level) {
        return quizRepository.findByLevel(level);
    }

    public List<Quiz> getQuizzesByExam(Long examId) {
        return quizRepository.findByExamId(examId);
    }

    public Quiz saveQuiz(Quiz quiz) {
        quiz.setUpdatedAt(LocalDateTime.now());
        return quizRepository.save(quiz);
    }

    @Transactional
    public QuizAttempt submitQuiz(Long quizId, Long userId, Map<Long, Integer> answers, Integer timeTakenSeconds) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get or create attempt
        Integer maxAttempt = quizAttemptRepository.findMaxAttemptNumber(userId, quizId).orElse(0);
        QuizAttempt attempt = new QuizAttempt();
        attempt.setUser(user);
        attempt.setQuiz(quiz);
        attempt.setStartedAt(LocalDateTime.now().minusSeconds(timeTakenSeconds));
        attempt.setCompletedAt(LocalDateTime.now());
        attempt.setTimeTakenSeconds(timeTakenSeconds);
        attempt.setAttemptNumber(maxAttempt + 1);
        attempt.setTotalQuestions(quiz.getTotalQuestions());

        int correct = 0;
        int wrong = 0;
        int totalScore = 0;

        List<QuizAnswer> userAnswers = new ArrayList<>();
        List<QuizQuestion> questions = quizQuestionRepository.findByQuizIdOrderByQuestionOrderAsc(quizId);

        for (QuizQuestion question : questions) {
            QuizAnswer answer = new QuizAnswer();
            answer.setAttempt(attempt);
            answer.setQuestion(question);

            Integer selected = answers.get(question.getId());
            answer.setSelectedAnswer(selected);

            boolean isCorrect = selected != null && selected.equals(question.getCorrectAnswer());
            answer.setIsCorrect(isCorrect);

            if (isCorrect) {
                correct++;
                totalScore += question.getPoints();
                answer.setPointsEarned(question.getPoints());
            } else {
                wrong++;
                answer.setPointsEarned(0);
            }

            userAnswers.add(answer);
        }

        attempt.setCorrectAnswers(correct);
        attempt.setWrongAnswers(wrong);
        attempt.setScore(totalScore);
        attempt.setPercentage((double) correct / questions.size() * 100);
        attempt.setIsPassed(quiz.getPassingScore() != null && 
                          attempt.getPercentage() >= quiz.getPassingScore());
        attempt.setAnswers(userAnswers);

        QuizAttempt savedAttempt = quizAttemptRepository.save(attempt);
        quizAnswerRepository.saveAll(userAnswers);

        // Update progress tracker
        progressTrackerService.updateQuizProgress(userId, true, correct, questions.size());

        return savedAttempt;
    }

    public List<QuizAttempt> getUserAttempts(Long userId) {
        return quizAttemptRepository.findByUserId(userId);
    }

    public List<QuizAttempt> getQuizAttempts(Long quizId) {
        return quizAttemptRepository.findByQuizId(quizId);
    }

    @Autowired
    private UserRepository userRepository;
}
