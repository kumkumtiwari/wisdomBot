package com.geetachatbot.controller;

import com.geetachatbot.service.MoodService;
import com.geetachatbot.service.QuestionService;
import com.geetachatbot.service.ShlokaService;
import com.geetachatbot.dto.AnswerRequest;
import com.geetachatbot.dto.ShlokaResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class ChatController {

    @Autowired
    private MoodService moodService;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private ShlokaService shlokaService;

    @PostMapping("/start")
    public Map<String, Object> start(@RequestBody String input) {
        String mood = moodService.detectMoodFromText(input);
        List<String> questions = questionService.getQuestions(mood);

        Map<String, Object> response = new HashMap<>();
        response.put("mood", mood);
        response.put("questions", questions);

        return response;
    }

    @PostMapping("/analyze")
    public ShlokaResponse analyze(@RequestBody AnswerRequest request) {
        String finalMood = moodService.analyzeAnswers(
                request.getMood(),
                request.getAnswers()
        );

        // Yahan 'getShloka' ki jagah 'getShlokaByMood' kar diya hai
        return shlokaService.getShlokaByMood(finalMood);
    }
}