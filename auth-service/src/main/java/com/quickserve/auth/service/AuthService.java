package com.quickserve.auth.service;

import com.quickserve.auth.dto.AuthResponse;
import com.quickserve.auth.dto.LoginRequest;
import com.quickserve.auth.dto.RegisterRequest;
import com.quickserve.auth.entity.Role;
import com.quickserve.auth.entity.User;
import com.quickserve.auth.repository.UserRepository;
import com.quickserve.auth.security.JwtService;
import com.quickserve.auth.email.EmailService;
import java.time.LocalDateTime;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final EmailService emailService;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService, EmailService emailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.emailService = emailService;
    }

    // ✅ REGISTER
    public String register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email is already in use");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.CUSTOMER);

        userRepository.save(user);
        return "User registered successfully";
    }

    // ✅ LOGIN
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole().name()
        );
        return new AuthResponse(token);
    }
  
    //forgot password
    public String forgotPassword(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // Generate 6-digit OTP
        String otp = String.valueOf(
                (int)(Math.random() * 900000) + 100000
        );

        user.setOtp(otp);

        userRepository.save(user);

        // Send OTP email
        emailService.sendOtpEmail(email, otp);

        return "OTP sent to email";
    }

 // ✅ RESET PASSWORD USING OTP
    public String resetPasswordWithOtp(
            String email,
            String otp,
            String newPassword) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // check OTP
        if (!otp.equals(user.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }

        // update password
        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        // clear OTP after use
        user.setOtp(null);

        userRepository.save(user);

        return "Password updated successfully";
    }
    public String verifyOtp(String email, String otp) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!otp.equals(user.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }


        return "OTP verified successfully";
    }
}