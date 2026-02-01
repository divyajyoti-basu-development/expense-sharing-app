package com.divyajyoti.security_app.configs;

import org.springframework.boot.autoconfigure.security.servlet.SecurityFilterAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http
                // Configure authorization rules
                .authorizeHttpRequests(authorizeRequests ->
                        authorizeRequests
                                // Permit all requests to specific public paths
                                .requestMatchers("/auth/register", "/api/public/**", "/login").permitAll()
                                // Require specific authority for admin paths
                                .requestMatchers("/admin/**").hasRole("ADMIN")
                                // Any other request must be authenticated (logged in)
                                .anyRequest().authenticated()
                )
                .csrf(csrf -> csrf.disable())
                // Configure HTTP basic authentication with defaults
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

}
