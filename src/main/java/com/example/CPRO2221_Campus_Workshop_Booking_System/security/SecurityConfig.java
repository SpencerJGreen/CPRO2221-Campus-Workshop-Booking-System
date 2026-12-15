package com.example.CPRO2221_Campus_Workshop_Booking_System.security;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authorize -> authorize
                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                .requestMatchers("/css/**").permitAll() // Will change page permissions after templates are finished
                .requestMatchers( "/","/login","/signup","/error/**").permitAll()
                .requestMatchers("/bookings/**", "/workshops/**").hasRole("STUDENT")
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
        ).formLogin(form -> form
                .defaultSuccessUrl("/")
                .permitAll()
        );

        return http.build();
    }
}
