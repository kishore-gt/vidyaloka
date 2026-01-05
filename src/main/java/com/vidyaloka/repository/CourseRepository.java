package com.vidyaloka.repository;

import com.vidyaloka.model.Course;
import com.vidyaloka.model.Institution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByNameContainingIgnoreCase(String name);

    List<Course> findByInstitutionId(Long institutionId);

    List<Course> findByCategory(Course.CourseCategory category);

    java.util.Optional<Course> findByNameAndInstitution(String name, Institution institution);

    List<Course> findTop6ByOrderByIdDesc();
}
// Trigger recompile
