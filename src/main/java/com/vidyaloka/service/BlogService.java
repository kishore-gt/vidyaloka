package com.vidyaloka.service;

import com.vidyaloka.model.Blog;
import com.vidyaloka.model.Blog.BlogCategory;
import com.vidyaloka.model.Blog.BlogType;
import com.vidyaloka.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;

    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    public List<Blog> getPublishedBlogs() {
        return blogRepository.findPublishedBlogs();
    }

    public List<Blog> getFeaturedBlogs() {
        return blogRepository.findFeaturedBlogs();
    }

    public Optional<Blog> getBlogById(Long id) {
        return blogRepository.findById(id);
    }

    public Blog saveBlog(Blog blog) {
        return blogRepository.save(blog);
    }

    public void deleteBlog(Long id) {
        blogRepository.deleteById(id);
    }

    public List<Blog> getBlogsByCategory(BlogCategory category) {
        return blogRepository.findPublishedByCategory(category);
    }

    public List<Blog> getBlogsByType(BlogType type) {
        return blogRepository.findByType(type).stream()
                .filter(Blog::getIsPublished)
                .collect(java.util.stream.Collectors.toList());
    }

    public List<Blog> getVideoBlogs() {
        return blogRepository.findByType(BlogType.VIDEO).stream()
                .filter(Blog::getIsPublished)
                .collect(java.util.stream.Collectors.toList());
    }

    public List<Blog> searchBlogs(String query) {
        return blogRepository.findByTitleContainingIgnoreCase(query).stream()
                .filter(Blog::getIsPublished)
                .collect(java.util.stream.Collectors.toList());
    }

    public List<Blog> getPopularBlogs() {
        return blogRepository.findPopularBlogs().stream()
                .limit(10)
                .collect(java.util.stream.Collectors.toList());
    }

    public List<Blog> getLatestBlogs(int limit) {
        return blogRepository.findPublishedBlogs().stream()
                .limit(limit)
                .collect(java.util.stream.Collectors.toList());
    }

    public void incrementViewCount(Long id) {
        Optional<Blog> blogOpt = blogRepository.findById(id);
        if (blogOpt.isPresent()) {
            Blog blog = blogOpt.get();
            blog.setViewCount(blog.getViewCount() + 1);
            blogRepository.save(blog);
        }
    }

    public void incrementLikes(Long id) {
        Optional<Blog> blogOpt = blogRepository.findById(id);
        if (blogOpt.isPresent()) {
            Blog blog = blogOpt.get();
            blog.setLikesCount(blog.getLikesCount() + 1);
            blogRepository.save(blog);
        }
    }

    public List<Blog> getBlogsByTag(String tag) {
        return blogRepository.findByTagsContainingIgnoreCase(tag).stream()
                .filter(Blog::getIsPublished)
                .collect(java.util.stream.Collectors.toList());
    }
}
