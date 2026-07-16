package com.geetachatbot.service;

import com.geetachatbot.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository repo;

    public List<String> getQuestions(String mood) {
        return repo.findByMood(mood)
                .stream()
                .map(q -> q.getQuestion())
                .toList();
    }
}