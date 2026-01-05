package com.vidyaloka.service;

import com.vidyaloka.model.Course;
import com.vidyaloka.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public List<Course> getCoursesByInstitution(Long institutionId) {
        return courseRepository.findByInstitutionId(institutionId);
    }

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    public List<Course> searchCourses(String query) {
        return courseRepository.findByNameContainingIgnoreCase(query);
    }

    public List<Course> getCoursesByCategory(String category) {
        try {
            return courseRepository.findByCategory(Course.CourseCategory.valueOf(category.toUpperCase()));
        } catch (IllegalArgumentException e) {
            return List.of(); // Return empty list if category is invalid
        }
    }

    public List<Course> getFeaturedCourses() {
        return courseRepository.findTop6ByOrderByIdDesc();
    }
}
