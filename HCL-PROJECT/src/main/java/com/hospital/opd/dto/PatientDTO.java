
package com.hospital.opd.dto;

public record PatientDTO(
        Long id,
        String fullName,
        String email,
        String phoneNumber,
        String address
) {
}
