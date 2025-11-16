package com.example.ehr.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                .requestMatchers("/actuator/**").permitAll()
                .requestMatchers("/api/v1/patients/**").authenticated()
                .anyRequest().authenticated()
                ).httpBasic();
        return http.build();
    }

    @Bean
    public UserDetailsService users() {
        UserDetails doctor = User.withUsername("doctor1").password("{noop}password").roles("DOCTOR").build();
        UserDetails nurse = User.withUsername("nurse1").password("{noop}password").roles("NURSE").build();
        UserDetails admin = User.withUsername("admin1").password("{noop}password").roles("ADMIN").build();
        return new InMemoryUserDetailsManager(doctor, nurse, admin);
    }
}