package com.vidyaloka.service;

import com.vidyaloka.model.StudyNote;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.StudyNoteRepository;
import com.vidyaloka.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudyNoteService {

    @Autowired
    private StudyNoteRepository studyNoteRepository;

    @Autowired
    private UserRepository userRepository;

    public List<StudyNote> getUserNotes(Long userId) {
        return studyNoteRepository.findByUserIdOrderByUpdatedAtDesc(userId);
    }

    public List<StudyNote> getPinnedNotes(Long userId) {
        return studyNoteRepository.findByUserIdAndIsPinnedTrue(userId);
    }

    public List<StudyNote> searchNotes(Long userId, String keyword) {
        return studyNoteRepository.searchByKeyword(userId, keyword);
    }

    public StudyNote createNote(Long userId, StudyNote note) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        note.setUser(user);
        note.setCreatedAt(LocalDateTime.now());
        note.setUpdatedAt(LocalDateTime.now());
        note.setLastAccessedAt(LocalDateTime.now());
        return studyNoteRepository.save(note);
    }

    public StudyNote updateNote(Long noteId, StudyNote updatedNote) {
        StudyNote note = studyNoteRepository.findById(noteId)
                .orElseThrow(() -> new RuntimeException("Note not found"));
        
        note.setTitle(updatedNote.getTitle());
        note.setContent(updatedNote.getContent());
        note.setSubject(updatedNote.getSubject());
        note.setTags(updatedNote.getTags());
        note.setUpdatedAt(LocalDateTime.now());
        
        return studyNoteRepository.save(note);
    }

    public void deleteNote(Long noteId) {
        studyNoteRepository.deleteById(noteId);
    }

    public void incrementViewCount(Long noteId) {
        Optional<StudyNote> noteOpt = studyNoteRepository.findById(noteId);
        if (noteOpt.isPresent()) {
            StudyNote note = noteOpt.get();
            note.setViewCount(note.getViewCount() + 1);
            note.setLastAccessedAt(LocalDateTime.now());
            studyNoteRepository.save(note);
        }
    }
}
