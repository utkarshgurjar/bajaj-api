package com.example.bajajapi.model;

import java.time.LocalDateTime;

public class TransformationResponse {
    private String originalText;
    private String transformedText;
    private String type;
    private String timestamp;
    private boolean success;
    private String errorMessage;

    public TransformationResponse() {
    }

    public TransformationResponse(String originalText, String transformedText, String type, boolean success, String errorMessage) {
        this.originalText = originalText;
        this.transformedText = transformedText;
        this.type = type;
        this.timestamp = LocalDateTime.now().toString();
        this.success = success;
        this.errorMessage = errorMessage;
    }

    public String getOriginalText() {
        return originalText;
    }

    public void setOriginalText(String originalText) {
        this.originalText = originalText;
    }

    public String getTransformedText() {
        return transformedText;
    }

    public void setTransformedText(String transformedText) {
        this.transformedText = transformedText;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
