// Illustrative correction. Ownership must also be enforced in the service layer.
package example.fixed;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig3Fixed {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            // Appropriate for stateless bearer-token APIs; do not disable blindly
            // if browser cookies are used for authentication.
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v1/auth/**").permitAll()
                .requestMatchers("/api/v1/patient-portal/**").hasRole("PATIENT")
                .anyRequest().authenticated()
            )
            .build();
    }
}

// Service-layer ownership example:
// Appointment appointment = repository.findById(id).orElseThrow();
// if (!appointment.getPatient().getUser().getId().equals(currentUserId)) {
//     throw new AccessDeniedException("Not allowed to access this appointment");
// }
