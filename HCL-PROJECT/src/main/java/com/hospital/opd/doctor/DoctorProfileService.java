
package com.hospital.opd.doctor;

import com.hospital.opd.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DoctorProfileService {

    private final DoctorRepository doctorRepository;

    public DoctorProfileService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Transactional(readOnly = true)
    public Doctor getMyProfile(String email) {

        return doctorRepository.findByAppUserEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "No Doctor profile is linked to this account"));
    }
}
