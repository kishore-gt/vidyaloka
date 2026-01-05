package com.vidyaloka.service;

import com.vidyaloka.model.StudyPlanner;
import com.vidyaloka.model.StudyPlanner.TaskStatus;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.StudyPlannerRepository;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudyPlannerService {

    @Autowired
    private StudyPlannerRepository studyPlannerRepository;

    @Autowired
    private UserRepository userRepository;

    public List<StudyPlanner> getUserTasks(Long userId) {
        return studyPlannerRepository.findByUserId(userId);
    }

    public List<StudyPlanner> getTasksForDate(Long userId, LocalDate date) {
        return studyPlannerRepository.findByUserIdAndStudyDate(userId, date);
    }

    public List<StudyPlanner> getUpcomingTasks(Long userId) {
        return studyPlannerRepository.findUpcomingTasks(userId, LocalDate.now());
    }

    public StudyPlanner createTask(Long userId, StudyPlanner task) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        task.setUser(user);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        return studyPlannerRepository.save(task);
    }

    public StudyPlanner updateTask(Long taskId, StudyPlanner updatedTask) {
        StudyPlanner task = studyPlannerRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStudyDate(updatedTask.getStudyDate());
        task.setStartTime(updatedTask.getStartTime());
        task.setEndTime(updatedTask.getEndTime());
        task.setSubject(updatedTask.getSubject());
        task.setStatus(updatedTask.getStatus());
        task.setPriority(updatedTask.getPriority());
        task.setUpdatedAt(LocalDateTime.now());
        
        if (updatedTask.getIsCompleted() != null && updatedTask.getIsCompleted()) {
            task.setIsCompleted(true);
            task.setCompletedAt(LocalDateTime.now());
        }
        
        return studyPlannerRepository.save(task);
    }

    public void deleteTask(Long taskId) {
        studyPlannerRepository.deleteById(taskId);
    }

    public void markTaskComplete(Long taskId) {
        StudyPlanner task = studyPlannerRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        task.setIsCompleted(true);
        task.setStatus(TaskStatus.COMPLETED);
        task.setCompletedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());
        studyPlannerRepository.save(task);
    }
}
