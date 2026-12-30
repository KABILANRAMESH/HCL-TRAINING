// INTENTIONALLY VULNERABLE SAMPLE 3 – do not use in production.
package example.vulnerable;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig3 {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            // CSRF disabled without documenting/assessing browser cookie authentication.
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v1/auth/**").permitAll()
                .requestMatchers("/api/v1/patient-portal/**").hasRole("PATIENT")
                .anyRequest().authenticated()
            )
            .build();
    }

    // Flaw outside the filter chain: endpoint loads appointment by supplied ID
    // without checking that the authenticated patient owns that appointment.
    // Appointment appointment = repository.findById(id).orElseThrow();
    // return appointment;
}
