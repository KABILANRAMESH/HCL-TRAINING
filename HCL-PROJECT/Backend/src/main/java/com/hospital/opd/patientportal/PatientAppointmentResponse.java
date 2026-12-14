
package com.hospital.opd.patientportal;

import com.hospital.opd.appointment.Appointment;

import java.time.LocalDate;
import java.time.LocalTime;

public record PatientAppointmentResponse(
        Long appointmentId,
        Long doctorId,
        String doctorName,
        String departmentName,
        LocalDate appointmentDate,
        LocalTime appointmentTime,
        String status,
        Integer tokenNumber
) {
    public static PatientAppointmentResponse from(Appointment appointment) {
        return new PatientAppointmentResponse(
                appointment.getId(),
                appointment.getDoctor().getId(),
                appointment.getDoctor().getFullName(),
                appointment.getDoctor().getDepartment().getDepartmentName(),
                appointment.getAppointmentDate(),
                appointment.getAppointmentTime(),
                appointment.getStatus().name(),
                appointment.getTokenNumber()
        );
    }
}
