package com.vidyaloka.dto;

import java.util.ArrayList;
import java.util.List;

public class BulkUploadResult {
    private int successCount = 0;
    private int failedCount = 0;
    private int skippedCount = 0;
    private List<String> messages = new ArrayList<>();

    public void incrementSuccess() {
        successCount++;
    }

    public void incrementFailed() {
        failedCount++;
    }

    public void incrementSkipped() {
        skippedCount++;
    }

    public void addMessage(String message) {
        messages.add(message);
    }

    public int getSuccessCount() {
        return successCount;
    }

    public int getFailedCount() {
        return failedCount;
    }

    public int getSkippedCount() {
        return skippedCount;
    }

    public List<String> getMessages() {
        return messages;
    }
}
