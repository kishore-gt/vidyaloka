package com.vidyaloka.repository;

import com.vidyaloka.model.Flashcard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FlashcardRepository extends JpaRepository<Flashcard, Long> {
    List<Flashcard> findByUserId(Long userId);
    List<Flashcard> findByUserIdAndSubject(Long userId, String subject);
    List<Flashcard> findByUserIdAndDeckName(Long userId, String deckName);
    @Query("SELECT f FROM Flashcard f WHERE f.user.id = :userId AND (f.nextReviewAt IS NULL OR f.nextReviewAt <= :now) ORDER BY f.nextReviewAt ASC")
    List<Flashcard> findDueForReview(Long userId, LocalDateTime now);
    List<Flashcard> findByUserIdAndIsMarkedTrue(Long userId);
}
