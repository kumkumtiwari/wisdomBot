package com.geetachatbot.repository;

import com.geetachatbot.entity.MoodHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MoodHistoryRepository extends JpaRepository<MoodHistory, Long> {

    // Kisi user ki poori history descending order me fetch karne ke liye (newest first)
    List<MoodHistory> findByUserIdOrderByCreatedAtDesc(Long userId);
}