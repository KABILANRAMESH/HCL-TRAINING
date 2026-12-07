
package com.hospital.opd.appointment;

import java.time.LocalDate;
import java.time.LocalTime;

public record DoctorAppointmentDTO(

        Long appointmentId,
        Long patientId,
        String patientName,
        String patientPhone,
        Long doctorId,
        String doctorName,
        String departmentName,
        LocalDate appointmentDate,
        LocalTime appointmentTime,
        AppointmentStatus status,
        Integer tokenNumber

) {
}
