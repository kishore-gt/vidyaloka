package com.vidyaloka.service;

import com.vidyaloka.model.Flashcard;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.FlashcardRepository;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FlashcardService {

    @Autowired
    private FlashcardRepository flashcardRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Flashcard> getUserFlashcards(Long userId) {
        return flashcardRepository.findByUserId(userId);
    }

    public List<Flashcard> getFlashcardsByDeck(Long userId, String deckName) {
        return flashcardRepository.findByUserIdAndDeckName(userId, deckName);
    }

    public List<Flashcard> getDueFlashcards(Long userId) {
        return flashcardRepository.findDueForReview(userId, LocalDateTime.now());
    }

    public Flashcard createFlashcard(Long userId, Flashcard flashcard) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        flashcard.setUser(user);
        flashcard.setCreatedAt(LocalDateTime.now());
        flashcard.setUpdatedAt(LocalDateTime.now());
        
        // Set next review date (24 hours from now for new cards)
        if (flashcard.getNextReviewAt() == null) {
            flashcard.setNextReviewAt(LocalDateTime.now().plusDays(1));
        }
        
        return flashcardRepository.save(flashcard);
    }

    public Flashcard updateMastery(Long flashcardId, Integer masteryLevel) {
        Flashcard flashcard = flashcardRepository.findById(flashcardId)
                .orElseThrow(() -> new RuntimeException("Flashcard not found"));
        
        flashcard.setMasteryLevel(masteryLevel);
        flashcard.setReviewCount(flashcard.getReviewCount() + 1);
        flashcard.setLastReviewedAt(LocalDateTime.now());
        
        // Spaced repetition: increase review interval based on mastery
        int daysToAdd = masteryLevel >= 4 ? 7 : (masteryLevel >= 2 ? 3 : 1);
        flashcard.setNextReviewAt(LocalDateTime.now().plusDays(daysToAdd));
        
        return flashcardRepository.save(flashcard);
    }
}
