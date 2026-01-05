package com.vidyaloka.service;

import com.vidyaloka.model.Bookmark;
import com.vidyaloka.model.Bookmark.BookmarkType;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.BookmarkRepository;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookmarkService {

    @Autowired
    private BookmarkRepository bookmarkRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Bookmark> getUserBookmarks(Long userId) {
        return bookmarkRepository.findByUserId(userId);
    }

    public List<Bookmark> getBookmarksByType(Long userId, BookmarkType type) {
        return bookmarkRepository.findByUserIdAndBookmarkType(userId, type);
    }

    public Bookmark addBookmark(Long userId, BookmarkType type, Long entityId, String entityName, String notes) {
        Optional<Bookmark> existing = bookmarkRepository.findByUserIdAndBookmarkTypeAndEntityId(userId, type, entityId);
        if (existing.isPresent()) {
            return existing.get(); // Already bookmarked
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Bookmark bookmark = new Bookmark();
        bookmark.setUser(user);
        bookmark.setBookmarkType(type);
        bookmark.setEntityId(entityId);
        bookmark.setEntityName(entityName);
        bookmark.setNotes(notes);
        bookmark.setBookmarkedAt(LocalDateTime.now());

        return bookmarkRepository.save(bookmark);
    }

    @Transactional
    public void removeBookmark(Long userId, BookmarkType type, Long entityId) {
        bookmarkRepository.deleteByUserIdAndBookmarkTypeAndEntityId(userId, type, entityId);
    }

    public boolean isBookmarked(Long userId, BookmarkType type, Long entityId) {
        return bookmarkRepository.findByUserIdAndBookmarkTypeAndEntityId(userId, type, entityId).isPresent();
    }

    public Bookmark updateBookmark(Long bookmarkId, String notes) {
        Bookmark bookmark = bookmarkRepository.findById(bookmarkId)
                .orElseThrow(() -> new RuntimeException("Bookmark not found"));
        bookmark.setNotes(notes);
        return bookmarkRepository.save(bookmark);
    }
}
