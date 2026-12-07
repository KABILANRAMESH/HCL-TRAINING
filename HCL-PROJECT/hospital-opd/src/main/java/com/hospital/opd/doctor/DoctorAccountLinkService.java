
package com.hospital.opd.doctor;

import com.hospital.opd.doctor.Doctor;
import com.hospital.opd.doctor.DoctorRepository;
import com.hospital.opd.exception.ConflictException;
import com.hospital.opd.exception.ResourceNotFoundException;
import com.hospital.opd.security.AppUser;
import com.hospital.opd.security.AppUserRepository;
import com.hospital.opd.security.DoctorAccountLinkRequest;
import com.hospital.opd.security.Role;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DoctorAccountLinkService {

    private final AppUserRepository userRepository;
    private final DoctorRepository doctorRepository;

    public DoctorAccountLinkService(
            AppUserRepository userRepository,
            DoctorRepository doctorRepository) {

        this.userRepository = userRepository;
        this.doctorRepository = doctorRepository;
    }

    @Transactional
    public String linkDoctorAccount(DoctorAccountLinkRequest request) {

        AppUser user = userRepository.findByEmail(request.email())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Staff account not found"));

        if (user.getRole() != Role.DOCTOR) {
            throw new ConflictException(
                    "The selected account does not have the DOCTOR role");
        }

        Doctor doctor = doctorRepository.findById(request.doctorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Doctor profile not found"));

        if (doctor.getAppUser() != null) {
            throw new ConflictException(
                    "This Doctor profile is already linked to an account");
        }

        if (doctorRepository.existsByAppUserId(user.getId())) {
            throw new ConflictException(
                    "This staff account is already linked to another Doctor profile");
        }

        doctor.setAppUser(user);
        doctorRepository.save(doctor);

        return "Doctor account linked successfully: "
                + user.getEmail()
                + " -> "
                + doctor.getFullName();
    }
}
