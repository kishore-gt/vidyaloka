package com.vidyaloka.controller;

import com.vidyaloka.model.LiveUpdate;
import com.vidyaloka.service.LiveUpdateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/live-updates")
public class LiveUpdateController {

    @Autowired
    private LiveUpdateService liveUpdateService;

    @GetMapping
    public String listUpdates(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Long examId,
            Model model) {

        List<LiveUpdate> updates;
        if (examId != null) {
            updates = liveUpdateService.getUpdatesByExam(examId);
        } else if (category != null && !category.isEmpty()) {
            try {
                LiveUpdate.UpdateCategory updateCategory = LiveUpdate.UpdateCategory.valueOf(category.toUpperCase());
                updates = liveUpdateService.getUpdatesByCategory(updateCategory);
            } catch (IllegalArgumentException e) {
                updates = liveUpdateService.getLiveUpdates();
            }
        } else {
            updates = liveUpdateService.getLiveUpdates();
        }

        model.addAttribute("updates", updates);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedExamId", examId);
        model.addAttribute("categories", LiveUpdate.UpdateCategory.values());
        return "live-updates/index";
    }

    @GetMapping("/{id}")
    public String updateDetail(@PathVariable Long id, Model model) {
        return liveUpdateService.getUpdateById(id)
                .map(update -> {
                    model.addAttribute("update", update);
                    return "live-updates/detail";
                })
                .orElse("redirect:/live-updates");
    }
}
