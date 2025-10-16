package com.nibishaka.portifolio.controller;

import com.nibishaka.portifolio.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String email = body.get("email");
        String password = body.get("password");
        
        // Determine the login identifier (username or email)
        String loginId = (username != null) ? username : email;
        
        if (loginId == null || password == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "username or email and password required"));
        }

        try {
            String token = authService.login(loginId, password);
            return ResponseEntity.ok(Map.of("token", token));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, @RequestBody(required = false) Map<String, String> body) {
        String authHeader = request.getHeader("Authorization");
        String token = authHeader != null ? authHeader : (body != null ? body.get("token") : null);
        if (token == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "token required either as Authorization header or in body"));
        }

        authService.logout(token);
        return ResponseEntity.ok(Map.of("message", "logged out"));
    }
}
