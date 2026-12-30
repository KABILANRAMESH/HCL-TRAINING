// INTENTIONALLY VULNERABLE SAMPLE 2 – do not use in production.
package example.vulnerable;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig2 {
    // Flaws: hard-coded weak key; no expiration claim; token is logged.
    private static final String JWT_SECRET = "secret123";

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        System.out.println("JWT secret: " + JWT_SECRET);
        return http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v1/auth/**", "/api/**").permitAll()
                .anyRequest().authenticated()
            )
            .build();
    }

    // Pseudocode illustrating another flaw:
    // String token = createToken(user); // no expiration configured
    // logger.info("Generated token: {}", token);
}
