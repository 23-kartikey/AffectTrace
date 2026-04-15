package com.backend.affecttrace.controller;

import com.backend.affecttrace.model.Mood;
import com.backend.affecttrace.service.MoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/moods")
@CrossOrigin
public class MoodController {

    @Autowired
    private MoodService moodService;

    @PostMapping
    public Mood createMood(@RequestBody Mood mood) {
        return moodService.saveMood(mood);
    }

    @GetMapping("/user/{userId}")
    public List<Mood> getMoods(@PathVariable String userId) {
        return moodService.getUserMoods(userId);
    }
}
