package com.geetachatbot.dto;

public class ShlokaResponse {

    private String mood;
    private String shloka;
    private String meaning;
    private String advice;

    public ShlokaResponse(String mood, String shloka, String meaning, String advice) {
        this.mood = mood;
        this.shloka = shloka;
        this.meaning = meaning;
        this.advice = advice;
    }

    public String getMood() {
        return mood;
    }

    public String getShloka() {
        return shloka;
    }

    public String getMeaning() {
        return meaning;
    }

    public String getAdvice() {
        return advice;
    }
}