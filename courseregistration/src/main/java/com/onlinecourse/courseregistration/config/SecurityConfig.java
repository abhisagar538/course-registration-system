package com.onlinecourse.courseregistration.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> {})

            .authorizeHttpRequests(auth -> auth
                // 🔒 Protect DELETE first
                .requestMatchers(HttpMethod.DELETE, "/**").authenticated()

                // ✅ Allow everything else
                .anyRequest().permitAll()
            )

            .httpBasic(httpBasic -> {});

        return http.build();
    }
}
