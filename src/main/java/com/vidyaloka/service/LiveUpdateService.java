package com.vidyaloka.service;

import com.vidyaloka.model.LiveUpdate;
import com.vidyaloka.repository.LiveUpdateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LiveUpdateService {

    @Autowired
    private LiveUpdateRepository liveUpdateRepository;

    public List<LiveUpdate> getLiveUpdates() {
        return liveUpdateRepository.findByIsLiveTrueOrderByPriorityDescPublishedAtDesc();
    }

    public List<LiveUpdate> getUpdatesByCategory(LiveUpdate.UpdateCategory category) {
        return liveUpdateRepository.findByCategory(category);
    }

    public List<LiveUpdate> getUpdatesByExam(Long examId) {
        return liveUpdateRepository.findByExamId(examId);
    }

    public LiveUpdate saveUpdate(LiveUpdate update) {
        return liveUpdateRepository.save(update);
    }

    public java.util.Optional<LiveUpdate> getUpdateById(Long id) {
        return liveUpdateRepository.findById(id);
    }
}
