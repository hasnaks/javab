package com.ecosort.backend.controller;

import com.ecosort.backend.model.User;
import com.ecosort.backend.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        String displayName = body.getOrDefault("displayName", username);
        if (userRepository.findByUsername(username).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error","username_taken"));
        }
        User u = new User();
        u.setUsername(username);
        u.setPasswordHash(passwordEncoder.encode(password));
        u.setDisplayName(displayName);
        u.setRole("ROLE_USER");
        userRepository.save(u);
        return ResponseEntity.ok(Map.of("id", u.getId(), "username", u.getUsername(), "displayName", u.getDisplayName()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        var userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty()) return ResponseEntity.status(401).body(Map.of("error","invalid_credentials"));
        var user = userOpt.get();
        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            return ResponseEntity.status(401).body(Map.of("error","invalid_credentials"));
        }
        // NOTE: For the scaffold we return a dummy token. Replace with JWT in real implementation.
        String token = "dev-token-" + user.getId();
        return ResponseEntity.ok(Map.of("accessToken", token, "tokenType", "Bearer", "displayName", user.getDisplayName(), "role", user.getRole()));
    }
}
