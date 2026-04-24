package com.securetrade.service;

import com.securetrade.model.User;
import com.securetrade.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User getUserById(Long id) {
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void registerUser(User user) {
        // Intentional vulnerability: Plain-text password storage
        // No password hashing implemented
        user.setRole("USER");
        userRepository.save(user);
    }
}
