package com.budiluhur.spring.catalog.api.controller;

import com.budiluhur.spring.catalog.api.config.JwtUtils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final JwtUtils jwtUtils;

    public AuthController(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody Map<String, String> data
    ) {

        String username = data.get("username");
        String password = data.get("password");

        if ("admin".equals(username) &&
                "password123".equals(password)) {

            String token =
                    jwtUtils.generateToken(username);

            return ResponseEntity.ok(
                Map.of(
                    "token", token,
                    "tokenType", "Bearer"
                )
            );
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of(
                    "message", "Username atau password salah"
                ));
    }
}