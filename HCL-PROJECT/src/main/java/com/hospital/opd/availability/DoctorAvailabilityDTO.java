
package com.hospital.opd.availability;

public record DoctorAvailabilityDTO(
        Long doctorId,
        String doctorName,
        boolean available,
        String message
) {
}
