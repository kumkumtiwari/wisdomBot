package com.geetachatbot.repository;

import com.geetachatbot.entity.Shloka;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShlokaRepository extends JpaRepository<Shloka, Long> {

    List<Shloka> findByMoodIgnoreCase(String mood);

}