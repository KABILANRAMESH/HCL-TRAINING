
package com.hospital.opd.patientportal;

import com.hospital.opd.patient.Patient;

public record PatientProfileResponse(
        Long id,
        String fullName,
        String email,
        String medicalId,
        String phoneNumber
) {
    public static PatientProfileResponse from(Patient patient) {
        return new PatientProfileResponse(
                patient.getId(),
                patient.getFullName(),
                patient.getEmail(),
                patient.getMedicalId(),
                patient.getPhoneNumber()
        );
    }
}
