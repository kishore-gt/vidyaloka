package com.vidyaloka.service;

import com.vidyaloka.model.StudentProfile;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.StudentProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentProfileService {

    @Autowired
    private StudentProfileRepository studentProfileRepository;

    public StudentProfile saveStudentProfile(StudentProfile profile) {
        return studentProfileRepository.save(profile);
    }

    public Optional<StudentProfile> getStudentProfileByUser(User user) {
        return studentProfileRepository.findByUser(user);
    }

    public Optional<StudentProfile> getStudentProfileByUserId(Long userId) {
        return studentProfileRepository.findByUserId(userId);
    }

    public StudentProfile createStudentProfile(User user, StudentProfile profile) {
        profile.setUser(user);
        return studentProfileRepository.save(profile);
    }
}
