package com.vidyaloka.repository;

import com.vidyaloka.model.StudyNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudyNoteRepository extends JpaRepository<StudyNote, Long> {
    List<StudyNote> findByUserId(Long userId);
    List<StudyNote> findByUserIdAndSubject(Long userId, String subject);
    List<StudyNote> findByUserIdAndIsPinnedTrue(Long userId);
    List<StudyNote> findByIsPublicTrue();
    @Query("SELECT sn FROM StudyNote sn WHERE sn.user.id = :userId AND (sn.title LIKE %:keyword% OR sn.content LIKE %:keyword%)")
    List<StudyNote> searchByKeyword(Long userId, String keyword);
    List<StudyNote> findByUserIdOrderByUpdatedAtDesc(Long userId);
}
