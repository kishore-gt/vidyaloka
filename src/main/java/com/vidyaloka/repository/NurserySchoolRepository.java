package com.vidyaloka.repository;

import com.vidyaloka.model.NurserySchool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NurserySchoolRepository extends JpaRepository<NurserySchool, Long> {
    Optional<NurserySchool> findByInstitutionId(Long institutionId);
}

