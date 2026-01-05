package com.vidyaloka.repository;

import com.vidyaloka.model.Bookmark;
import com.vidyaloka.model.Bookmark.BookmarkType;
import com.vidyaloka.model.Bookmark.BookmarkCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
    List<Bookmark> findByUserId(Long userId);
    List<Bookmark> findByUserIdAndBookmarkType(Long userId, BookmarkType type);
    List<Bookmark> findByUserIdAndCategory(Long userId, BookmarkCategory category);
    Optional<Bookmark> findByUserIdAndBookmarkTypeAndEntityId(Long userId, BookmarkType type, Long entityId);
    void deleteByUserIdAndBookmarkTypeAndEntityId(Long userId, BookmarkType type, Long entityId);
}
