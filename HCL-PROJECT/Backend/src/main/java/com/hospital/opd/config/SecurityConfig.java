
package com.hospital.opd.config;

import com.hospital.opd.security.JwtAuthenticationFilter;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .cors(cors -> {})
                .csrf(csrf -> csrf.disable())
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                .authorizeHttpRequests(auth -> auth

                        // Registration and login
                        .requestMatchers("/api/v1/auth/**")
                        .permitAll()

                        // Department management
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/departments",
                                "/api/v1/departments/**"
                        ).hasAnyRole(
                                "ADMIN", "DOCTOR", "RECEPTIONIST", "PATIENT"
                        )

                        .requestMatchers("/api/v1/departments/**")
                        .hasRole("ADMIN")

                        // Doctor's personal appointments
                        .requestMatchers(
                                "/api/v1/doctors/me/appointments"
                        ).hasRole("DOCTOR")

                        // Doctor's personal profile
                        .requestMatchers("/api/v1/doctors/me")
                        .hasRole("DOCTOR")

                        // Doctor management
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/doctors",
                                "/api/v1/doctors/**"
                        ).hasAnyRole(
                                "ADMIN", "DOCTOR", "RECEPTIONIST", "PATIENT"
                        )

                        .requestMatchers("/api/v1/doctors/**")
                        .hasRole("ADMIN")

                        // Doctor schedules
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/schedules",
                                "/api/v1/schedules/**"
                        ).hasAnyRole(
                                "ADMIN", "DOCTOR", "RECEPTIONIST", "PATIENT"
                        )

                        .requestMatchers("/api/v1/schedules/**")
                        .hasRole("ADMIN")

                        // Doctor availability
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/availability/**"
                        ).hasAnyRole(
                                "ADMIN", "DOCTOR", "RECEPTIONIST", "PATIENT"
                        )
                        // Patient portal
                        .requestMatchers("/api/v1/patient-portal/**")
                        .hasRole("PATIENT")
                        // Patient management
                        .requestMatchers("/api/v1/patients/**")
                        .hasAnyRole("ADMIN", "RECEPTIONIST")

                        // Appointment management
                        .requestMatchers("/api/v1/appointments/**")
                        .hasAnyRole("ADMIN", "RECEPTIONIST")

                        // OPD queue and check-in
                        .requestMatchers("/api/v1/opd/**")
                        .hasAnyRole("ADMIN", "RECEPTIONIST")

                        // Consultation management
                        .requestMatchers("/api/v1/consultations/**")
                        .hasAnyRole("ADMIN", "DOCTOR")

                        // Prescription management
                        .requestMatchers("/api/v1/prescriptions/**")
                        .hasAnyRole("ADMIN", "DOCTOR")

                        // Billing
                        .requestMatchers("/api/v1/bills/**")
                        .hasAnyRole("ADMIN", "RECEPTIONIST")

                        // Invoice PDF
                        .requestMatchers("/api/v1/invoices/**")
                        .hasAnyRole("ADMIN", "RECEPTIONIST")

                        // Reports
                        .requestMatchers("/api/v1/reports/**")
                        .hasRole("ADMIN")

                        // Notifications
                        .requestMatchers("/api/v1/notifications/**")
                        .hasAnyRole("ADMIN", "RECEPTIONIST")

                        // Staff account management
                        .requestMatchers("/api/v1/staff/**")
                        .hasRole("ADMIN")

                        // All remaining endpoints require authentication
                        .anyRequest().authenticated()
                )

                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    @Bean
    public FilterRegistrationBean<JwtAuthenticationFilter>
    jwtFilterRegistration(JwtAuthenticationFilter filter) {

        FilterRegistrationBean<JwtAuthenticationFilter> registration =
                new FilterRegistrationBean<>(filter);

        registration.setEnabled(false);

        return registration;
    }
}
