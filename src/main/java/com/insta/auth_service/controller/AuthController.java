package com.insta.auth_service.controller;

import com.insta.auth_service.dto.AuthResponse;
import com.insta.auth_service.dto.LoginRequest;
import com.insta.auth_service.dto.SignupRequest;
import com.insta.auth_service.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "User authentication endpoints")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    @Operation(summary = "User signup", description = "Register a new user and return JWT token")
    public ResponseEntity<AuthResponse> signup(@RequestBody SignupRequest req) {
        log.info("POST /auth/signup - username: {}", req.getUsername());
        try {
            return ResponseEntity.ok(authService.signup(req));
        } catch (IllegalArgumentException e) {
            log.warn("Signup failed: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/login")
    @Operation(summary = "User login", description = "Authenticate user and return JWT token")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest req) {
        log.info("POST /auth/login - username: {}", req.getUsername());
        try {
            return ResponseEntity.ok(authService.login(req));
        } catch (IllegalArgumentException e) {
            log.warn("Login failed: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

}
