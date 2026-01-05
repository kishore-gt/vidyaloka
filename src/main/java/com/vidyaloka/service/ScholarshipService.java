package com.vidyaloka.service;

import com.vidyaloka.model.Scholarship;
import com.vidyaloka.model.Scholarship.ScholarshipType;
import com.vidyaloka.repository.ScholarshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ScholarshipService {

    @Autowired
    private ScholarshipRepository scholarshipRepository;

    public List<Scholarship> getAllScholarships() {
        return scholarshipRepository.findAll();
    }

    public Optional<Scholarship> getScholarshipById(Long id) {
        return scholarshipRepository.findById(id);
    }

    public Scholarship saveScholarship(Scholarship scholarship) {
        return scholarshipRepository.save(scholarship);
    }

    public void deleteScholarship(Long id) {
        scholarshipRepository.deleteById(id);
    }

    public List<Scholarship> getScholarshipsByType(ScholarshipType type) {
        return scholarshipRepository.findByType(type);
    }

    public List<Scholarship> getActiveScholarships() {
        return scholarshipRepository.findActiveScholarships(LocalDate.now());
    }

    public List<Scholarship> searchScholarships(String name) {
        return scholarshipRepository.findByNameContainingIgnoreCase(name);
    }
}
