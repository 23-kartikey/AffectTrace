package com.backend.affecttrace.controller;

import com.backend.affecttrace.dto.ChatRequest;
import com.backend.affecttrace.dto.ChatResponse;
import com.backend.affecttrace.model.Mood;
import com.backend.affecttrace.service.MoodService;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "http://localhost:5173")
public class ChatController {

    @Autowired
    private MoodService moodService;

    @PostMapping("/analyze")
public ChatResponse analyze(@RequestBody ChatRequest request) {

    Mood mood = moodService.analyzeAndSave(
            request.getUserId(),
            request.getMessage()
    );

    return new ChatResponse(
            request.getMessage(),
            mood.getMoodType(),
            mood.getIntensity()
    );
}
}
