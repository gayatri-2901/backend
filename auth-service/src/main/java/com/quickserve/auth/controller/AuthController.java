package com.quickserve.auth.controller;

import com.quickserve.auth.dto.AuthResponse;
import com.quickserve.auth.dto.LoginRequest;
import com.quickserve.auth.dto.RegisterRequest;
import com.quickserve.auth.service.AuthService;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody @Valid RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody @Valid LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(
            @RequestBody Map<String, String> request) {

        String response =
                authService.forgotPassword(
                        request.get("email")
                );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/reset-password")
    public String resetPasswordWithOtp(@RequestParam String email,
                                @RequestParam String otp,
                                @RequestParam String newPassword) {

        return authService.resetPasswordWithOtp(
                email,
                otp,
                newPassword
        );
    }
    @PostMapping("/verify-otp")
    public String verifyOtp(
            @RequestBody Map<String, String> request) {

        return authService.verifyOtp(
                request.get("email"),
                request.get("otp")
        );
    }
}