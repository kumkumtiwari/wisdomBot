package com.geetachatbot.service;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MoodService {

    public String detectMoodFromText(String input) {
        input = input.toLowerCase();

        if (input.contains("stress") || input.contains("tension"))
            return "STRESS";
        else if (input.contains("sad") || input.contains("dukhi"))
            return "SADNESS";
        else if (input.contains("confused") || input.contains("samajh"))
            return "CONFUSION";
        else if (input.contains("angry") || input.contains("gussa"))
            return "ANGER";
        else
            return "GENERAL";
    }

    public String analyzeAnswers(String mood, List<Boolean> answers) {
        int score = 0;

        for (Boolean ans : answers) {
            if (ans) score++;
        }

        return score >= 3 ? mood : "GENERAL";
    }
}