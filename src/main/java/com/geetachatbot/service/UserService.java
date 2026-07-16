package com.geetachatbot.service;

import com.geetachatbot.entity.user;
import com.geetachatbot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Naya User Register karne ke logic
    public String registerUser(user user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return "Error: Username already taken!";
        }
        userRepository.save(user);
        return "User registered successfully!";
    }

    // User Login check karne ke logic
    public String loginUser(String username, String password) {
        Optional<user> userOptional = userRepository.findByUsername(username);

        if (userOptional.isPresent()) {
            user user = userOptional.get();
            if (user.getPassword().equals(password)) {
                return "Login successful! Welcome " + username;
            } else {
                return "Error: Incorrect password!";
            }
        }
        return "Error: User not found!";
    }
}
