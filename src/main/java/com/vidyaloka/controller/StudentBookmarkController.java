package com.vidyaloka.controller;

import com.vidyaloka.model.Bookmark;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.UserRepository;
import com.vidyaloka.service.BookmarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * Controller for managing student bookmarks
 */
@Controller
@RequestMapping("/student/bookmarks")
public class StudentBookmarkController {

    @Autowired
    private BookmarkService bookmarkService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String listBookmarks(@RequestParam(required = false) String type, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        Long userId = userOpt.get().getId();
        var allBookmarks = bookmarkService.getUserBookmarks(userId);
        
        if (type != null && !type.isEmpty()) {
            try {
                Bookmark.BookmarkType bookmarkType = Bookmark.BookmarkType.valueOf(type.toUpperCase());
                var filteredBookmarks = bookmarkService.getBookmarksByType(userId, bookmarkType);
                model.addAttribute("bookmarks", filteredBookmarks);
                model.addAttribute("selectedType", type);
            } catch (IllegalArgumentException e) {
                model.addAttribute("bookmarks", allBookmarks);
            }
        } else {
            model.addAttribute("bookmarks", allBookmarks);
        }

        model.addAttribute("totalBookmarks", allBookmarks.size());
        model.addAttribute("institutionBookmarks", bookmarkService.getBookmarksByType(userId, Bookmark.BookmarkType.INSTITUTION));
        model.addAttribute("courseBookmarks", bookmarkService.getBookmarksByType(userId, Bookmark.BookmarkType.COURSE));
        model.addAttribute("examBookmarks", bookmarkService.getBookmarksByType(userId, Bookmark.BookmarkType.EXAM));
        model.addAttribute("articleBookmarks", bookmarkService.getBookmarksByType(userId, Bookmark.BookmarkType.ARTICLE));

        return "student/bookmarks";
    }

    @PostMapping("/add")
    public String addBookmark(@RequestParam String type,
                              @RequestParam Long entityId,
                              @RequestParam String entityName,
                              @RequestParam(required = false) String notes) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            Bookmark.BookmarkType bookmarkType = Bookmark.BookmarkType.valueOf(type.toUpperCase());
            bookmarkService.addBookmark(userOpt.get().getId(), bookmarkType, entityId, entityName, notes);
            return "redirect:/student/bookmarks?success";
        } catch (Exception e) {
            return "redirect:/student/bookmarks?error";
        }
    }

    @PostMapping("/{id}/delete")
    public String removeBookmark(@PathVariable Long id,
                                 @RequestParam(required = false) String type,
                                 @RequestParam(required = false) Long entityId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return "redirect:/login";
        }

        Optional<User> userOpt = userRepository.findByUsername(auth.getName());
        if (userOpt.isEmpty()) {
            return "redirect:/login";
        }

        try {
            if (type != null && entityId != null) {
                Bookmark.BookmarkType bookmarkType = Bookmark.BookmarkType.valueOf(type.toUpperCase());
                bookmarkService.removeBookmark(userOpt.get().getId(), bookmarkType, entityId);
            }
            return "redirect:/student/bookmarks?deleted";
        } catch (Exception e) {
            return "redirect:/student/bookmarks?error";
        }
    }
}

