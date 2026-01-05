package com.vidyaloka.controller;

import com.vidyaloka.model.Blog;
import com.vidyaloka.model.Blog.BlogCategory;
import com.vidyaloka.model.Blog.BlogType;
import com.vidyaloka.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/blogs")
public class BlogController {

    @Autowired
    private BlogService blogService;

    /**
     * Display all published blogs
     */
    @GetMapping
    public String listBlogs(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String search,
            Model model) {
        
        try {
            List<Blog> blogs;
            
            if (search != null && !search.isEmpty()) {
                try {
                    blogs = blogService.searchBlogs(search);
                    if (blogs == null) {
                        blogs = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    blogs = new java.util.ArrayList<>();
                }
            } else if (category != null && !category.isEmpty()) {
                try {
                    BlogCategory blogCategory = BlogCategory.valueOf(category.toUpperCase());
                    blogs = blogService.getBlogsByCategory(blogCategory);
                    if (blogs == null) {
                        blogs = new java.util.ArrayList<>();
                    }
                } catch (IllegalArgumentException e) {
                    blogs = blogService.getPublishedBlogs();
                    if (blogs == null) {
                        blogs = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    blogs = new java.util.ArrayList<>();
                }
            } else if (type != null && !type.isEmpty()) {
                try {
                    BlogType blogType = BlogType.valueOf(type.toUpperCase());
                    blogs = blogService.getBlogsByType(blogType);
                    if (blogs == null) {
                        blogs = new java.util.ArrayList<>();
                    }
                } catch (IllegalArgumentException e) {
                    blogs = blogService.getPublishedBlogs();
                    if (blogs == null) {
                        blogs = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    blogs = new java.util.ArrayList<>();
                }
            } else {
                try {
                    blogs = blogService.getPublishedBlogs();
                    if (blogs == null) {
                        blogs = new java.util.ArrayList<>();
                    }
                } catch (Exception e) {
                    blogs = new java.util.ArrayList<>();
                }
            }

            model.addAttribute("blogs", blogs);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("selectedType", type);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories", BlogCategory.values());
            model.addAttribute("types", BlogType.values());
            
            // Get featured blogs
            try {
                List<Blog> featuredBlogs = blogService.getFeaturedBlogs();
                model.addAttribute("featuredBlogs", featuredBlogs != null ? featuredBlogs : new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("featuredBlogs", new java.util.ArrayList<>());
            }
            
            // Get popular blogs
            try {
                List<Blog> popularBlogs = blogService.getPopularBlogs();
                model.addAttribute("popularBlogs", popularBlogs != null ? popularBlogs : new java.util.ArrayList<>());
            } catch (Exception e) {
                model.addAttribute("popularBlogs", new java.util.ArrayList<>());
            }

            return "blogs";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(BlogController.class).error("Error loading blogs: {}", e.getMessage(), e);
            model.addAttribute("blogs", new java.util.ArrayList<>());
            model.addAttribute("selectedCategory", category);
            model.addAttribute("selectedType", type);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories", BlogCategory.values());
            model.addAttribute("types", BlogType.values());
            model.addAttribute("featuredBlogs", new java.util.ArrayList<>());
            model.addAttribute("popularBlogs", new java.util.ArrayList<>());
            return "blogs";
        }
    }

    /**
     * Display video blogs specifically
     */
    @GetMapping("/videos")
    public String videoBlogs(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search,
            Model model) {
        
        try {
            List<Blog> blogs;
            try {
                blogs = blogService.getVideoBlogs();
                if (blogs == null) {
                    blogs = new java.util.ArrayList<>();
                }
            } catch (Exception e) {
                blogs = new java.util.ArrayList<>();
            }
            
            if (category != null && !category.isEmpty()) {
                try {
                    BlogCategory blogCategory = BlogCategory.valueOf(category.toUpperCase());
                    blogs = blogs.stream()
                            .filter(b -> b != null && b.getCategory() == blogCategory)
                            .collect(Collectors.toList());
                } catch (IllegalArgumentException e) {
                    // Invalid category, show all
                }
            }
            
            if (search != null && !search.isEmpty()) {
                blogs = blogs.stream()
                        .filter(b -> {
                            if (b == null) return false;
                            return (b.getTitle() != null && b.getTitle().toLowerCase().contains(search.toLowerCase())) ||
                                   (b.getDescription() != null && b.getDescription().toLowerCase().contains(search.toLowerCase()));
                        })
                        .collect(Collectors.toList());
            }

            model.addAttribute("blogs", blogs);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories", BlogCategory.values());
            model.addAttribute("pageTitle", "Educational Video Blogs");

            return "blogs-videos";
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(BlogController.class).error("Error loading video blogs: {}", e.getMessage(), e);
            model.addAttribute("blogs", new java.util.ArrayList<>());
            model.addAttribute("selectedCategory", category);
            model.addAttribute("searchQuery", search);
            model.addAttribute("categories", BlogCategory.values());
            model.addAttribute("pageTitle", "Educational Video Blogs");
            return "blogs-videos";
        }
    }

    /**
     * Blog detail page
     */
    @GetMapping("/{id}")
    public String blogDetail(@PathVariable Long id, Model model) {
        try {
            try {
                blogService.incrementViewCount(id);
            } catch (Exception e) {
                // Ignore view count errors
            }
            return blogService.getBlogById(id)
                    .map(blog -> {
                        if (blog.getIsPublished() == null || !blog.getIsPublished()) {
                            return "redirect:/blogs";
                        }
                        
                        model.addAttribute("blog", blog);
                        
                        // Get related blogs
                        try {
                            List<Blog> relatedBlogs = blogService.getBlogsByCategory(blog.getCategory())
                                    .stream()
                                    .filter(b -> b != null && !b.getId().equals(id))
                                    .limit(5)
                                    .collect(Collectors.toList());
                            model.addAttribute("relatedBlogs", relatedBlogs);
                        } catch (Exception e) {
                            model.addAttribute("relatedBlogs", new java.util.ArrayList<>());
                        }
                        
                        return "blog-detail";
                    })
                    .orElse("redirect:/blogs");
        } catch (Exception e) {
            org.slf4j.LoggerFactory.getLogger(BlogController.class).error("Error loading blog detail: {}", e.getMessage(), e);
            return "redirect:/blogs";
        }
    }

    /**
     * Like a blog
     */
    @PostMapping("/{id}/like")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> likeBlog(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            blogService.incrementLikes(id);
            Optional<Blog> blogOpt = blogService.getBlogById(id);
            if (blogOpt.isPresent()) {
                response.put("success", true);
                response.put("likesCount", blogOpt.get().getLikesCount());
            } else {
                response.put("success", false);
                response.put("error", "Blog not found");
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * REST API endpoint for blogs
     */
    @GetMapping("/api")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getBlogsAPI(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String type) {
        
        Map<String, Object> response = new HashMap<>();
        List<Blog> blogs;
        
        try {
            if (category != null && !category.isEmpty()) {
                BlogCategory blogCategory = BlogCategory.valueOf(category.toUpperCase());
                blogs = blogService.getBlogsByCategory(blogCategory);
            } else if (type != null && !type.isEmpty()) {
                BlogType blogType = BlogType.valueOf(type.toUpperCase());
                blogs = blogService.getBlogsByType(blogType);
            } else {
                blogs = blogService.getPublishedBlogs();
            }
            
            response.put("success", true);
            response.put("blogs", blogs);
            response.put("count", blogs.size());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            response.put("success", false);
            response.put("error", "Invalid category or type");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * REST API endpoint for video blogs
     */
    @GetMapping("/api/videos")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getVideoBlogsAPI(
            @RequestParam(required = false) String category) {
        
        Map<String, Object> response = new HashMap<>();
        List<Blog> blogs = blogService.getVideoBlogs();
        
        if (category != null && !category.isEmpty()) {
            try {
                BlogCategory blogCategory = BlogCategory.valueOf(category.toUpperCase());
                blogs = blogs.stream()
                        .filter(b -> b != null && b.getCategory() == blogCategory)
                        .collect(Collectors.toList());
            } catch (IllegalArgumentException e) {
                response.put("success", false);
                response.put("error", "Invalid category");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
        }
        
        response.put("success", true);
        response.put("blogs", blogs);
        response.put("count", blogs.size());
        return ResponseEntity.ok(response);
    }
}
