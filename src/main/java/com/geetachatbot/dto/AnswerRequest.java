package com.geetachatbot.dto;

import java.util.List;

public class AnswerRequest {

    private String mood;
    private List<Boolean> answers;

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public List<Boolean> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Boolean> answers) {
        this.answers = answers;
    }
}