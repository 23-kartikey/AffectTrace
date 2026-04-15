package com.backend.affecttrace.dto;

import lombok.Data;

@Data
public class AIResponse {
    private String moodType;
    private int intensity;
    private String suggestion;
}