
package com.hospital.opd.dto;

public record DoctorDTO(
        Long id,
        String fullName,
        String email,
        String phoneNumber,
        String specialization,
        String qualification,
        int experienceYears,
        double consultationFee,
        String departmentName
) {
}
