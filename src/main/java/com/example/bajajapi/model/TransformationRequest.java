package com.example.bajajapi.model;

public class TransformationRequest {
    private String text;
    private String type; // uppercase, lowercase, reverse, base64, wordcount

    public TransformationRequest() {
    }

    public TransformationRequest(String text, String type) {
        this.text = text;
        this.type = type;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
