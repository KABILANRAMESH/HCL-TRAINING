
package com.hospital.opd.security;

import com.hospital.opd.exception.ConflictException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StaffAccountService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public StaffAccountService(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser createStaffAccount(StaffCreateRequest request) {

        if (request.role() != Role.DOCTOR &&
                request.role() != Role.RECEPTIONIST) {

            throw new ConflictException(
                    "Only DOCTOR and RECEPTIONIST accounts can be created here"
            );
        }

        if (userRepository.existsByEmail(request.email())) {
            throw new ConflictException(
                    "Email is already registered"
            );
        }

        AppUser user = new AppUser(
                request.email(),
                passwordEncoder.encode(request.password()),
                request.role()
        );

        return userRepository.save(user);
    }
}
