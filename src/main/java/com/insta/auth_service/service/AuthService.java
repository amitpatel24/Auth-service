package com.insta.auth_service.service;

import com.insta.auth_service.dto.AuthResponse;
import com.insta.auth_service.dto.LoginRequest;
import com.insta.auth_service.dto.SignupRequest;
import com.insta.auth_service.entity.UserEntity;
import com.insta.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final KafkaTemplate<String, String> kafkaTemplate;


    @Value("${app.kafka.user-topic}")
    private String userTopic;

    public AuthResponse signup(SignupRequest req) {
        log.info("Signup attempt for username: {}", req.getUsername());
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }


        UserEntity u = UserEntity.builder()
                .username(req.getUsername())
                .email(req.getEmail())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .build();
        userRepository.save(u);


// Publish user_created event to Kafka
        String eventPayload = String.format("{\"id\":%d,\"username\":\"%s\",\"email\":\"%s\"}",
                u.getId(), u.getUsername(), u.getEmail());
        kafkaTemplate.send(userTopic, eventPayload);
        log.info("User created and event published: {}", u.getUsername());

        String token = jwtService.generateToken(u.getUsername());
        return new AuthResponse(token, "Bearer");
    }

    public AuthResponse login(LoginRequest req) {
        log.info("Login attempt for username: {}", req.getUsername());
        UserEntity u = userRepository.findByUsername(req.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!passwordEncoder.matches(req.getPassword(), u.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        log.info("Successful login for username: {}", req.getUsername());
        String token = jwtService.generateToken(u.getUsername());
        return new AuthResponse(token, "Bearer");
    }

}
