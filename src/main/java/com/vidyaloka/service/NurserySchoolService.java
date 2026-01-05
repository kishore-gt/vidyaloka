package com.vidyaloka.service;

import com.vidyaloka.model.NurserySchool;
import com.vidyaloka.repository.NurserySchoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NurserySchoolService {

    @Autowired
    private NurserySchoolRepository nurserySchoolRepository;

    public List<NurserySchool> getAllNurserySchools() {
        return nurserySchoolRepository.findAll();
    }

    public Optional<NurserySchool> getNurserySchoolByInstitutionId(Long institutionId) {
        return nurserySchoolRepository.findByInstitutionId(institutionId);
    }

    public NurserySchool saveNurserySchool(NurserySchool nurserySchool) {
        return nurserySchoolRepository.save(nurserySchool);
    }
}

