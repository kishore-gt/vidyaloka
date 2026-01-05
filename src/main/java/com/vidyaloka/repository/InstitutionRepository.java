package com.vidyaloka.repository;

import com.vidyaloka.model.Institution;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InstitutionRepository extends JpaRepository<Institution, Long> {
    List<Institution> findByNameContainingIgnoreCase(String name);

    List<Institution> findByLocationContainingIgnoreCase(String location);

    java.util.Optional<Institution> findByName(String name);

    List<Institution> findByCountry(String country);

    List<Institution> findByCountryIsNotNull();

    @Query("SELECT i FROM Institution i WHERE i.user.id = :userId")
    Optional<Institution> findByUserId(@Param("userId") Long userId);

    List<Institution> findByIsVerifiedFalse();

    @Query("SELECT DISTINCT i FROM Institution i LEFT JOIN FETCH i.courses WHERE i.paymentStatus = 'COMPLETED' AND i.isVerified = true")
    List<Institution> findAllActiveInstitutions();

    @Query("SELECT DISTINCT i FROM Institution i LEFT JOIN FETCH i.courses")
    List<Institution> findAllWithCoursesAndRankings();

    @Query("SELECT DISTINCT i FROM Institution i LEFT JOIN FETCH i.courses WHERE i.id = :id")
    Optional<Institution> findByIdWithCoursesAndRankings(@Param("id") Long id);
    
    // Separate query for rankings if needed
    @Query("SELECT DISTINCT i FROM Institution i LEFT JOIN FETCH i.rankings WHERE i.id = :id")
    Optional<Institution> findByIdWithRankings(@Param("id") Long id);

    Optional<Institution> findByWebsite(String website);
}
