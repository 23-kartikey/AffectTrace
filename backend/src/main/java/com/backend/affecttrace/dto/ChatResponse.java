package com.backend.affecttrace.dto;

public class ChatResponse {
    private String message;
    private String moodType;
    private int intensity;

    public ChatResponse(String message, String moodType, int intensity) {
        this.message = message;
        this.moodType = moodType;
        this.intensity = intensity;
    }

    public String getMessage() {
        return message;
    }

    public String getMoodType() {
        return moodType;
    }

    public int getIntensity() {
        return intensity;
    }
}