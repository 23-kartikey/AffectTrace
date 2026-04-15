package com.backend.affecttrace.service;

import com.backend.affecttrace.dto.AIResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class AIService {

    private final String API_KEY = "AIzaSyBq2ziAsHtp9lfNzUwAcEUQ0h2bNdnW1bY";

    private final WebClient webClient = WebClient.create(
    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent"
);
    public AIResponse analyze(String text) {

        String prompt = """
        Analyze the user's mood.
        Return ONLY JSON in this format:
        {
          "moodType": "happy/sad/angry/neutral",
          "intensity": number (1-10),
          "suggestion": "short helpful suggestion"
        }

        Text: """ + text;

        Map<String, Object> body = Map.of(
                "contents", new Object[]{
                        Map.of("parts", new Object[]{
                                Map.of("text", prompt)
                        })
                }
        );

        String response = webClient.post()
                .uri(uriBuilder -> uriBuilder.queryParam("key", API_KEY).build())
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        // TEMP: return dummy until parsing step
        AIResponse ai = new AIResponse();
        ai.setMoodType("neutral");
        ai.setIntensity(5);
        ai.setSuggestion("Take care of yourself");

        return ai;
    }
}