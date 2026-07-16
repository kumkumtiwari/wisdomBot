package com.geetachatbot.repository;

import com.geetachatbot.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByMood(String mood);
}