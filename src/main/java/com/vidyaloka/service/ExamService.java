package com.vidyaloka.service;

import com.vidyaloka.model.Exam;
import com.vidyaloka.model.Exam.ExamCategory;
import com.vidyaloka.model.Exam.ExamLevel;
import com.vidyaloka.repository.ExamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ExamService {

    @Autowired
    private ExamRepository examRepository;

    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }

    public Optional<Exam> getExamById(Long id) {
        return examRepository.findById(id);
    }

    public Exam saveExam(Exam exam) {
        return examRepository.save(exam);
    }

    public void deleteExam(Long id) {
        examRepository.deleteById(id);
    }

    public List<Exam> getExamsByCategory(ExamCategory category) {
        return examRepository.findByCategory(category);
    }

    public List<Exam> getExamsByLevel(ExamLevel level) {
        return examRepository.findByExamLevel(level);
    }

    public List<Exam> getUpcomingExams() {
        return examRepository.findUpcomingExams(LocalDate.now());
    }

    public List<Exam> getExamsWithOpenRegistration() {
        return examRepository.findExamsWithOpenRegistration(LocalDate.now());
    }

    public List<Exam> searchExams(String name) {
        return examRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Exam> getFeaturedExams(List<String> names) {
        return examRepository.findByNameIn(names);
    }
}
