package com.vidyaloka.service;

import com.vidyaloka.model.AlumniSalary;
import com.vidyaloka.repository.AlumniSalaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlumniSalaryService {

    @Autowired
    private AlumniSalaryRepository alumniSalaryRepository;

    public List<AlumniSalary> getSalariesByInstitution(Long institutionId) {
        return alumniSalaryRepository.findByInstitutionId(institutionId);
    }

    public Double getAverageSalaryByInstitution(Long institutionId) {
        return alumniSalaryRepository.findAverageSalaryByInstitutionId(institutionId);
    }

    public List<AlumniSalary> getSalariesByCompany(String company) {
        return alumniSalaryRepository.findByCompany(company);
    }

    public List<AlumniSalary> getSalariesByRole(String role) {
        return alumniSalaryRepository.findByRole(role);
    }

    public AlumniSalary saveSalary(AlumniSalary salary) {
        return alumniSalaryRepository.save(salary);
    }
}

