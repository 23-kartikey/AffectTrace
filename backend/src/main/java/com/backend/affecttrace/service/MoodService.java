package com.backend.affecttrace.service;

import com.backend.affecttrace.dto.AIResponse;
import com.backend.affecttrace.model.Mood;
import com.backend.affecttrace.repository.MoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MoodService {

    @Autowired
    private MoodRepository moodRepository;

    @Autowired
    private AIService aiService;

    public Mood saveMood(Mood mood) {
        mood.setTimestamp(LocalDateTime.now());
        return moodRepository.save(mood);
    }

    public List<Mood> getUserMoods(String userId) {
        return moodRepository.findByUserId(userId);
    }

    public Mood analyzeAndSave(String userId, String text) {

    AIResponse ai = aiService.analyze(text);

    Mood mood = new Mood();
    mood.setUserId(userId);
    mood.setText(text);
    mood.setMoodType(ai.getMoodType());
    mood.setIntensity(ai.getIntensity());
    mood.setTimestamp(LocalDateTime.now());

    return moodRepository.save(mood);
    }

}
