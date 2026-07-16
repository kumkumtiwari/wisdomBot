package com.geetachatbot.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mood_history")
public class MoodHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private user user;

    private String detectedMood;

    private String shlokaReference; // e.g., "Chapter 2, Verse 47"

    private LocalDateTime createdAt = LocalDateTime.now();

    // Default Constructor
    public MoodHistory() {
    }

    // Constructor with fields
    public MoodHistory(user user, String detectedMood, String shlokaReference) {
        this.user = user;
        this.detectedMood = detectedMood;
        this.shlokaReference = shlokaReference;
        this.createdAt = LocalDateTime.now();
    }

    // Standard Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public user getUser() {
        return user;
    }

    public void setUser(user user) {
        this.user = user;
    }

    public String getDetectedMood() {
        return detectedMood;
    }

    public void setDetectedMood(String detectedMood) {
        this.detectedMood = detectedMood;
    }

    public String getShlokaReference() {
        return shlokaReference;
    }

    public void setShlokaReference(String shlokaReference) {
        this.shlokaReference = shlokaReference;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}