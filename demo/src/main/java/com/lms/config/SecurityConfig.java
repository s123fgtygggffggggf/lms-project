package com.lms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration   // ✅ MUST be present
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())   // 🔥 IMPORTANT

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/**").permitAll()   // 🔥 TEMP (allow all)
                );

        return http.build();
    }
}