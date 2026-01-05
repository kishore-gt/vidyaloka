package com.vidyaloka.repository;

import com.vidyaloka.model.Scholarship;
import com.vidyaloka.model.Scholarship.ScholarshipType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ScholarshipRepository extends JpaRepository<Scholarship, Long> {

    List<Scholarship> findByType(ScholarshipType type);

    @Query("SELECT s FROM Scholarship s WHERE s.applicationDeadline >= :currentDate ORDER BY s.applicationDeadline ASC")
    List<Scholarship> findActiveScholarships(LocalDate currentDate);

    List<Scholarship> findByNameContainingIgnoreCase(String name);
}
