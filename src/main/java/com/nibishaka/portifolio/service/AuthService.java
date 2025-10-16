package com.nibishaka.portifolio.service;

import com.nibishaka.portifolio.config.JwtUtil;
import com.nibishaka.portifolio.config.TokenBlacklist;
import com.nibishaka.portifolio.model.User;
import com.nibishaka.portifolio.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final TokenBlacklist tokenBlacklist;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthenticationManager authenticationManager, JwtUtil jwtUtil, TokenBlacklist tokenBlacklist, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.tokenBlacklist = tokenBlacklist;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String login(String username, String password) {
        try {
            Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
            // if no exception, authenticated
            return jwtUtil.generateToken(username);
        } catch (BadCredentialsException e) {
            throw new RuntimeException("Invalid credentials");
        }
    }

    public void logout(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        tokenBlacklist.blacklist(token);
    }

    public User createUserIfNotExists(String username, String email, String rawPassword) {
        Optional<User> existingByUsername = userRepository.findByUsername(username);
        Optional<User> existingByEmail = userRepository.findByEmail(email);

        if (existingByUsername.isPresent()) {
            return existingByUsername.get();
        }
        if (existingByEmail.isPresent()) {
            return existingByEmail.get();
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));
        return userRepository.save(user);
    }
}
