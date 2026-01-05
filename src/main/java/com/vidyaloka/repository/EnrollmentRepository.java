package com.vidyaloka.repository;

import com.vidyaloka.model.Enrollment;
import com.vidyaloka.model.User;
import com.vidyaloka.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByUser(User user);

    Optional<Enrollment> findByUserAndCourse(User user, Course course);
}
