package com.vidyaloka.service;

import com.vidyaloka.model.DeadlineReminder;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.DeadlineReminderRepository;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Service for managing deadline reminders for students
 */
@Service
public class DeadlineReminderService {

    @Autowired
    private DeadlineReminderRepository deadlineReminderRepository;

    @Autowired
    private UserRepository userRepository;

    public List<DeadlineReminder> getUserDeadlines(Long userId) {
        return deadlineReminderRepository.findByUserIdOrderByDeadlineAsc(userId);
    }

    public List<DeadlineReminder> getUpcomingDeadlines(Long userId) {
        return deadlineReminderRepository.findUpcomingDeadlines(userId, LocalDate.now());
    }

    public List<DeadlineReminder> getActiveDeadlines(Long userId) {
        return deadlineReminderRepository.findByUserIdAndIsCompletedFalse(userId);
    }

    public List<DeadlineReminder> getHighPriorityDeadlines(Long userId) {
        return deadlineReminderRepository.findByUserIdAndPriority(userId, DeadlineReminder.Priority.HIGH);
    }

    public DeadlineReminder createDeadline(Long userId, DeadlineReminder reminder) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        reminder.setUser(user);
        reminder.setCreatedAt(LocalDateTime.now());
        
        return deadlineReminderRepository.save(reminder);
    }

    public DeadlineReminder updateDeadline(Long reminderId, DeadlineReminder updatedReminder) {
        DeadlineReminder reminder = deadlineReminderRepository.findById(reminderId)
                .orElseThrow(() -> new RuntimeException("Deadline reminder not found"));
        
        reminder.setTitle(updatedReminder.getTitle());
        reminder.setDescription(updatedReminder.getDescription());
        reminder.setDeadline(updatedReminder.getDeadline());
        reminder.setReminderType(updatedReminder.getReminderType());
        reminder.setPriority(updatedReminder.getPriority());
        reminder.setReminderDaysBefore(updatedReminder.getReminderDaysBefore());
        
        return deadlineReminderRepository.save(reminder);
    }

    @Transactional
    public void markAsCompleted(Long reminderId) {
        DeadlineReminder reminder = deadlineReminderRepository.findById(reminderId)
                .orElseThrow(() -> new RuntimeException("Deadline reminder not found"));
        reminder.setIsCompleted(true);
        deadlineReminderRepository.save(reminder);
    }

    @Transactional
    public void deleteDeadline(Long reminderId) {
        deadlineReminderRepository.deleteById(reminderId);
    }

    /**
     * Auto-create deadline reminders from exams
     */
    public DeadlineReminder createExamDeadline(Long userId, Long examId, String examName, LocalDate registrationDeadline, LocalDate examDate) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Create registration deadline reminder
        DeadlineReminder registrationReminder = new DeadlineReminder();
        registrationReminder.setUser(user);
        registrationReminder.setTitle(examName + " - Registration Deadline");
        registrationReminder.setDescription("Last date to register for " + examName);
        registrationReminder.setDeadline(registrationDeadline);
        registrationReminder.setReminderType(DeadlineReminder.ReminderType.EXAM_REGISTRATION);
        registrationReminder.setRelatedEntityType("EXAM");
        registrationReminder.setRelatedEntityId(examId);
        registrationReminder.setPriority(DeadlineReminder.Priority.HIGH);
        registrationReminder.setReminderDaysBefore(7);
        registrationReminder.setCreatedAt(LocalDateTime.now());
        
        return deadlineReminderRepository.save(registrationReminder);
    }
}

