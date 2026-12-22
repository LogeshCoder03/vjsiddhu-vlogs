package com.teachhub.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){
        httpSecurity.csrf(
                        AbstractHttpConfigurer::disable
        )
                .authorizeHttpRequests(
                        auth->
                                auth.requestMatchers("/api/admin/**").hasAnyAuthority("ADMIN","SUPERUSER")
                                        .requestMatchers("/api/user-events",("/api/posts/like/**")).authenticated()
                                        .requestMatchers(HttpMethod.POST,"/api/comments/**").authenticated()
                                .anyRequest().permitAll()
                ).formLogin(
                        AbstractHttpConfigurer::disable
                ).sessionManagement(
                        session->session.sessionCreationPolicy(
                                SessionCreationPolicy.IF_REQUIRED
                        )
                );
        return httpSecurity.build();
    }
}
