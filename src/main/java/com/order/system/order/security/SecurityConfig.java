package com.order.system.order.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // disabilita CSRF per test API
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/**").permitAll() // tutte le nostre API aperte
                        .anyRequest().permitAll())
                .httpBasic(Customizer.withDefaults()); // basic auth disabilitata di fatto
        return http.build();
    }
}
