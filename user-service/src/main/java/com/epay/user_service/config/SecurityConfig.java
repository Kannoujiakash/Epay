package com.epay.user_service.config;


import jakarta.validation.groups.ConvertGroup;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Disable CSRF for public APIs if needed
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/epay/user/**").permitAll() // No login needed for these
                        .anyRequest().authenticated()             // Login required for everything else
                )
                .formLogin(Customizer.withDefaults())          // Enable default login form
                .httpBasic(Customizer.withDefaults());         // Enable basic auth (headers)

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
