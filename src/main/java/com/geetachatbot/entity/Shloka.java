package com.geetachatbot.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "shloka")
public class Shloka {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mood;

    private int chapter;

    private int verse;

    @Column(length = 5000)
    private String shloka;

    @Column(length = 5000)
    private String meaning;

    @Column(length = 5000)
    private String advice;

    public Shloka() {}

    public Long getId() {
        return id;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public int getChapter() {
        return chapter;
    }

    public void setChapter(int chapter) {
        this.chapter = chapter;
    }

    public int getVerse() {
        return verse;
    }

    public void setVerse(int verse) {
        this.verse = verse;
    }

    public String getShloka() {
        return shloka;
    }

    public void setShloka(String shloka) {
        this.shloka = shloka;
    }

    public String getMeaning() {
        return meaning;
    }

    public void setMeaning(String meaning) {
        this.meaning = meaning;
    }

    public String getAdvice() {
        return advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
    }
}