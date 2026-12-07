
package com.hospital.opd.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminBootstrapConfig {

    @Bean
    public CommandLineRunner createInitialAdmin(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.email:}") String adminEmail,
            @Value("${app.admin.password:}") String adminPassword) {

        return args -> {

            if (adminEmail.isBlank() && adminPassword.isBlank()) {
                System.out.println(
                        "Initial Admin not configured. Set APP_ADMIN_EMAIL and APP_ADMIN_PASSWORD."
                );
                return;
            }

            if (adminEmail.isBlank() || adminPassword.isBlank()) {
                throw new IllegalStateException(
                        "Both APP_ADMIN_EMAIL and APP_ADMIN_PASSWORD must be configured."
                );
            }

            if (adminPassword.length() < 12) {
                throw new IllegalStateException(
                        "Initial Admin password must contain at least 12 characters."
                );
            }

            AppUser existingUser =
                    userRepository.findByEmail(adminEmail).orElse(null);

            if (existingUser != null) {
                if (existingUser.getRole() != Role.ADMIN) {
                    throw new IllegalStateException(
                            "Configured Admin email already belongs to a non-Admin account."
                    );
                }

                System.out.println("Initial Admin account already exists.");
                return;
            }

            AppUser admin = new AppUser(
                    adminEmail,
                    passwordEncoder.encode(adminPassword),
                    Role.ADMIN
            );

            userRepository.save(admin);

            System.out.println("Initial Admin account created successfully.");
        };
    }
}
