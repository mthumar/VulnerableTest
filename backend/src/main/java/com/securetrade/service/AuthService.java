package com.securetrade.service;

import com.securetrade.model.User;
import com.securetrade.repository.UserRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    // Intentional vulnerability: Triggers Log4Shell when malicious input is logged
    private static final Logger logger = LogManager.getLogger(AuthService.class);

    @Autowired
    private UserRepository userRepository;

    public User login(String username, String password) {
        // Intentional vulnerability: Log4j vulnerable logging
        logger.info("Attempting login for user: {}", username);

        User user = userRepository.findByUsername(username);

        // Intentional vulnerability: Plain text password comparison
        if (user != null && user.getPassword().equals(password)) {
            logger.info("Login successful for user: {}", username);
            return user;
        }

        logger.warn("Login failed for user: {}", username);
        return null;
    }
}
