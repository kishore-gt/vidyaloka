package com.vidyaloka.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookmarks", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "bookmark_type", "entity_id"}))
public class Bookmark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    private BookmarkType bookmarkType;

    private Long entityId; // ID of the bookmarked entity (institution, course, article, blog, etc.)

    private String entityName; // Name/title for quick reference

    private String notes; // User's personal notes

    private LocalDateTime bookmarkedAt;

    @Enumerated(EnumType.STRING)
    private BookmarkCategory category;

    public enum BookmarkType {
        INSTITUTION, COURSE, EXAM, ARTICLE, BLOG, 
        QUESTION, SCHOLARSHIP, VIDEO, DOCUMENT
    }

    public enum BookmarkCategory {
        FAVORITES, TO_READ, TO_STUDY, RESEARCH, 
        APPLICATION, COMPARISON, REFERENCE
    }

    // Constructors
    public Bookmark() {
        this.bookmarkedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public BookmarkType getBookmarkType() {
        return bookmarkType;
    }

    public void setBookmarkType(BookmarkType bookmarkType) {
        this.bookmarkType = bookmarkType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getEntityName() {
        return entityName;
    }

    public void setEntityName(String entityName) {
        this.entityName = entityName;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getBookmarkedAt() {
        return bookmarkedAt;
    }

    public void setBookmarkedAt(LocalDateTime bookmarkedAt) {
        this.bookmarkedAt = bookmarkedAt;
    }

    public BookmarkCategory getCategory() {
        return category;
    }

    public void setCategory(BookmarkCategory category) {
        this.category = category;
    }
}
