package com.vidyaloka.service;

import com.vidyaloka.model.School;
import com.vidyaloka.repository.SchoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SchoolService {

    @Autowired
    private SchoolRepository schoolRepository;

    public Optional<School> getSchoolByInstitutionId(Long institutionId) {
        return schoolRepository.findByInstitutionId(institutionId);
    }
}
