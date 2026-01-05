package com.vidyaloka.controller;

import com.vidyaloka.model.EducationGoal;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.UserRepository;
import com.vidyaloka.service.StudentEducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * Controller for managing student education goals
 */
@Controller
@RequestMapping("/student/goals")
public class StudentGoalController {

    @Autowired
    private StudentEducationService educationService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String listGoals(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        Long userId = userOpt.get().getId();
        try {
            var activeGoals = educationService.getActiveGoals(userId);
            var completedGoals = educationService.getCompletedGoals(userId);
            var allGoals = educationService.getStudentGoals(userId);

            model.addAttribute("activeGoals", activeGoals != null ? activeGoals : new java.util.ArrayList<>());
            model.addAttribute("completedGoals", completedGoals != null ? completedGoals : new java.util.ArrayList<>());
            model.addAttribute("allGoals", allGoals != null ? allGoals : new java.util.ArrayList<>());
            model.addAttribute("totalGoals", allGoals != null ? allGoals.size() : 0);
            model.addAttribute("completedCount", completedGoals != null ? completedGoals.size() : 0);
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(StudentGoalController.class).error("Error loading goals: {}", e.getMessage(), e);
            model.addAttribute("activeGoals", new java.util.ArrayList<>());
            model.addAttribute("completedGoals", new java.util.ArrayList<>());
            model.addAttribute("allGoals", new java.util.ArrayList<>());
            model.addAttribute("totalGoals", 0);
            model.addAttribute("completedCount", 0);
        }

        return "student/goals";
    }

    @GetMapping("/new")
    public String showGoalForm(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        model.addAttribute("goal", new EducationGoal());
        return "student/goal-form";
    }

    @PostMapping
    public String createGoal(@ModelAttribute EducationGoal goal, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            educationService.createGoal(userOpt.get().getId(), goal);
            return "redirect:/student/goals?success";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to create goal: " + e.getMessage());
            model.addAttribute("goal", goal);
            return "student/goal-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        var goals = educationService.getStudentGoals(userOpt.get().getId());
        var goalOpt = goals.stream().filter(g -> g.getId().equals(id)).findFirst();
        
        if (goalOpt.isEmpty()) {
            return "redirect:/student/goals?error=notfound";
        }

        model.addAttribute("goal", goalOpt.get());
        return "student/goal-form";
    }

    @PostMapping("/{id}")
    public String updateGoal(@PathVariable Long id, @ModelAttribute EducationGoal goal, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            educationService.updateGoal(id, goal);
            return "redirect:/student/goals?success";
        } catch (Exception e) {
            model.addAttribute("error", "Failed to update goal: " + e.getMessage());
            model.addAttribute("goal", goal);
            return "student/goal-form";
        }
    }

    @PostMapping("/{id}/complete")
    public String completeGoal(@PathVariable Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            educationService.completeGoal(id);
            return "redirect:/student/goals?completed";
        } catch (Exception e) {
            return "redirect:/student/goals?error";
        }
    }

    @PostMapping("/{id}/delete")
    public String deleteGoal(@PathVariable Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            educationService.deleteGoal(id);
            return "redirect:/student/goals?deleted";
        } catch (Exception e) {
            return "redirect:/student/goals?error";
        }
    }
}

