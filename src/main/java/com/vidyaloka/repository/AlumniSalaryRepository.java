package com.vidyaloka.repository;

import com.vidyaloka.model.AlumniSalary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlumniSalaryRepository extends JpaRepository<AlumniSalary, Long> {
    List<AlumniSalary> findByInstitutionId(Long institutionId);
    
    @Query("SELECT AVG(a.salary) FROM AlumniSalary a WHERE a.institution.id = :institutionId")
    Double findAverageSalaryByInstitutionId(Long institutionId);
    
    List<AlumniSalary> findByCompany(String company);
    
    List<AlumniSalary> findByRole(String role);
}

