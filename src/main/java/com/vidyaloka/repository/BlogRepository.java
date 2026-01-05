package com.vidyaloka.repository;

import com.vidyaloka.model.Blog;
import com.vidyaloka.model.Blog.BlogCategory;
import com.vidyaloka.model.Blog.BlogType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {

    List<Blog> findByCategory(BlogCategory category);

    List<Blog> findByType(BlogType type);

    @Query("SELECT b FROM Blog b WHERE b.isPublished = true ORDER BY b.publishedDate DESC")
    List<Blog> findPublishedBlogs();

    @Query("SELECT b FROM Blog b WHERE b.isFeatured = true AND b.isPublished = true ORDER BY b.publishedDate DESC")
    List<Blog> findFeaturedBlogs();

    List<Blog> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT b FROM Blog b WHERE b.isPublished = true ORDER BY b.viewCount DESC")
    List<Blog> findPopularBlogs();

    List<Blog> findByTagsContainingIgnoreCase(String tag);

    @Query("SELECT b FROM Blog b WHERE b.category = :category AND b.isPublished = true ORDER BY b.publishedDate DESC")
    List<Blog> findPublishedByCategory(BlogCategory category);
}
