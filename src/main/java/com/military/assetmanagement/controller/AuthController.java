package com.military.assetmanagement.controller;

import com.military.assetmanagement.dto.LoginRequest;
import com.military.assetmanagement.entity.*;
import com.military.assetmanagement.repository.*;
import com.military.assetmanagement.security.JwtTokenProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;
    private final BaseRepository baseRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authManager, JwtTokenProvider jwtTokenProvider,
                          UserRepository userRepository, BaseRepository baseRepository, PasswordEncoder passwordEncoder) {
        this.authManager = authManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userRepository = userRepository;
        this.baseRepository = baseRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
        String token = jwtTokenProvider.generateToken(user.getUsername(), user.getRole().name());
        return ResponseEntity.ok(Map.of(
                "username", user.getUsername(),
                "role", user.getRole().name(),
                "token", token
        ));
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Map<String, String> request) {
        Base base = baseRepository.findById(Long.parseLong(request.get("baseId")))
                .orElseThrow(() -> new RuntimeException("Base not found"));

        User user = new User(
                request.get("username"),
                passwordEncoder.encode(request.get("password")),
                RoleType.LOGISTICS,
                base
        );
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "Signup successful!"));
    }
}
