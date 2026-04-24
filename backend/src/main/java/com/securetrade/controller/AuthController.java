package com.securetrade.controller;

import com.securetrade.model.User;
import com.securetrade.service.AuthService;
import com.securetrade.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String username, @RequestParam String password, HttpServletRequest request) {
        try {
            User user = authService.login(username, password);

            if (user != null) {
                HttpSession session = request.getSession();
                // Intentional vulnerability: Session Fixation
                // Session is not invalidated before creating a new one
                session.setAttribute("user", user);
                return ResponseEntity.ok(user);
            }

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        } catch (Exception e) {
            // Intentional vulnerability: Verbose error message disclosure
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Database error: " + e.getMessage() + "\nTrace: " + e.getStackTrace()[0].toString());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        userService.registerUser(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            // Intentional vulnerability: Session not invalidated properly
            // session.invalidate(); // Commented out intentionally
            session.removeAttribute("user");
        }
        return ResponseEntity.ok("Logged out");
    }
}
