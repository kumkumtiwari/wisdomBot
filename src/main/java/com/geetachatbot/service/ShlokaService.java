package com.geetachatbot.service;

import com.geetachatbot.dto.ShlokaResponse;
import com.geetachatbot.entity.Shloka;
import com.geetachatbot.repository.ShlokaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class ShlokaService {
 @Autowired
 private ShlokaRepository shlokaRepository;
 public ShlokaResponse getShlokaByMood(String mood){
   List<Shloka> shlokas=shlokaRepository.findByMoodIgnoreCase(mood);
   if(shlokas.isEmpty()){
      return new ShlokaResponse(mood,"No shloka found","No meaning available","Please add shlokas in database.");
   }
   Shloka s=shlokas.get(new Random().nextInt(shlokas.size()));
   return new ShlokaResponse(s.getMood(),s.getShloka(),s.getMeaning(),s.getAdvice());
 }
}
