package com.nibishaka.portifolio.config;

import com.nibishaka.portifolio.service.AuthService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BootstrapConfig {

    @Value("${app.default.username}")
    private String defaultUsername;

    @Value("${app.default.email}")
    private String defaultEmail;

    @Value("${app.default.password}")
    private String defaultPassword;

    @Bean
    public CommandLineRunner initializeDefaultUser(AuthService authService) {
        return args -> {

            authService.createUserIfNotExists(defaultUsername, defaultEmail, defaultPassword);
        };
    }
}
