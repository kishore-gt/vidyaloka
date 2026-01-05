package com.vidyaloka.service;

import com.vidyaloka.model.User;
import com.vidyaloka.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private StudentProfileRepository studentProfileRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private BookmarkRepository bookmarkRepository;

    @Autowired
    private StudyNoteRepository studyNoteRepository;

    @Autowired
    private FlashcardRepository flashcardRepository;

    @Autowired
    private StudyPlannerRepository studyPlannerRepository;

    @Autowired
    private QuizAttemptRepository quizAttemptRepository;

    @Autowired
    private ProgressTrackerRepository progressTrackerRepository;

    @Autowired
    private UserAchievementRepository userAchievementRepository;

    @Autowired
    private ChallengeCompletionRepository challengeCompletionRepository;

    @Autowired
    private EducationHistoryRepository educationHistoryRepository;

    @Autowired
    private EducationGoalRepository educationGoalRepository;

    @Autowired
    private CollegeApplicationRepository collegeApplicationRepository;

    @Autowired
    private DeadlineReminderRepository deadlineReminderRepository;

    @Autowired
    private InstitutionRepository institutionRepository;

    public User registerUser(User user) {
        // Validate user data
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }

        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // If role is not set, default to STUDENT
        if (user.getRole() == null) {
            user.setRole(User.Role.STUDENT);
        }

        return userRepository.save(user);
    }

    public void enableUser(User user) {
        user.setEnabled(true);
        userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Login is handled by Spring Security, but this method might be useful for
    // other things or can be removed if unused.
    // For now, I'll keep it but it won't be used for the main login flow.
    public User login(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent() && passwordEncoder.matches(password, user.get().getPassword())) {
            return user.get();
        }
        return null;
    }

    public java.util.List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public void deleteUser(Long id) {
        Optional<User> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("User not found with ID: " + id);
        }

        User user = userOpt.get();

        // Delete all related records first to avoid foreign key constraint violations
        
        // 1. Delete Student Profile
        studentProfileRepository.findByUserId(id).ifPresent(studentProfileRepository::delete);

        // 2. Delete Enrollments
        enrollmentRepository.findByUser(user).forEach(enrollmentRepository::delete);

        // 3. Delete Questions (and their answers will be deleted by cascade if configured)
        questionRepository.findByAskedById(id).forEach(questionRepository::delete);

        // 4. Delete Answers
        answerRepository.findByAnsweredById(id).forEach(answerRepository::delete);

        // 5. Delete Reviews
        reviewRepository.findByUser(user).forEach(reviewRepository::delete);

        // 6. Delete Bookmarks
        bookmarkRepository.findByUserId(id).forEach(bookmarkRepository::delete);

        // 7. Delete Study Notes
        studyNoteRepository.findByUserId(id).forEach(studyNoteRepository::delete);

        // 8. Delete Flashcards
        flashcardRepository.findByUserId(id).forEach(flashcardRepository::delete);

        // 9. Delete Study Planners
        studyPlannerRepository.findByUserId(id).forEach(studyPlannerRepository::delete);

        // 10. Delete Quiz Attempts
        quizAttemptRepository.findByUserId(id).forEach(quizAttemptRepository::delete);

        // 11. Delete Progress Trackers
        progressTrackerRepository.findByUserId(id).forEach(progressTrackerRepository::delete);

        // 12. Delete User Achievements
        userAchievementRepository.findByUserId(id).forEach(userAchievementRepository::delete);

        // 13. Delete Challenge Completions
        challengeCompletionRepository.findByUserId(id).forEach(challengeCompletionRepository::delete);

        // 14. Delete Education History
        educationHistoryRepository.findByUserIdOrderByStartDateDesc(id).forEach(educationHistoryRepository::delete);

        // 15. Delete Education Goals
        educationGoalRepository.findByUserIdOrderByTargetDateAsc(id).forEach(educationGoalRepository::delete);

        // 16. Delete College Applications
        collegeApplicationRepository.findByUserIdOrderByApplicationDateDesc(id).forEach(collegeApplicationRepository::delete);

        // 17. Delete Deadline Reminders
        deadlineReminderRepository.findByUserIdOrderByDeadlineAsc(id).forEach(deadlineReminderRepository::delete);

        // 18. Handle Institution - if user is linked to an institution, we need to handle it carefully
        // Option 1: Delete the institution (if you want to remove everything)
        // Option 2: Set institution user to null (if you want to keep the institution)
        institutionRepository.findByUserId(id).ifPresent(institution -> {
            // Set user to null instead of deleting institution
            institution.setUser(null);
            institutionRepository.save(institution);
        });

        // Finally, delete the user
        userRepository.deleteById(id);
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User updateUser(User user) {
        if (user.getId() == null) {
            throw new IllegalArgumentException("User ID cannot be null for update");
        }
        
        Optional<User> existingUserOpt = userRepository.findById(user.getId());
        if (existingUserOpt.isEmpty()) {
            throw new IllegalArgumentException("User not found with ID: " + user.getId());
        }
        
        User existingUser = existingUserOpt.get();
        
        // Update fields
        if (user.getUsername() != null && !user.getUsername().trim().isEmpty()) {
            existingUser.setUsername(user.getUsername());
        }
        if (user.getEmail() != null && !user.getEmail().trim().isEmpty()) {
            existingUser.setEmail(user.getEmail());
        }
        if (user.getRole() != null) {
            existingUser.setRole(user.getRole());
        }
        // Update enabled status - the form will send the enabled value
        // We need to check if the user object has the enabled field set
        // Since enabled is a Boolean, we check if it's explicitly set in the incoming user object
        if (user.getEnabled() != null) {
            existingUser.setEnabled(user.getEnabled());
        }
        
        // Only update password if a new one is provided
        if (user.getPassword() != null && !user.getPassword().trim().isEmpty() && user.getPassword().length() >= 6) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        
        return userRepository.save(existingUser);
    }
}
