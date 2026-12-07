
package com.hospital.opd.dto;

import com.hospital.opd.appointment.AppointmentStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentDTO(
        Long id,
        Long patientId,
        String patientName,
        Long doctorId,
        String doctorName,
        String departmentName,
        LocalDate appointmentDate,
        LocalTime appointmentTime,
        AppointmentStatus status,
        Integer tokenNumber
) {
}
