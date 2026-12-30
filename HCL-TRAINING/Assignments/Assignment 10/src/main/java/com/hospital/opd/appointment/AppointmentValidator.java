package com.hospital.opd.appointment;

public class AppointmentValidator {
    public void validate(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException("Appointment is required");
        }
        if (appointment.getPatientName() == null || appointment.getPatientName().isBlank()) {
            throw new IllegalArgumentException("Patient name is required");
        }
        if (appointment.getPatientEmail() == null || appointment.getPatientEmail().isBlank()) {
            throw new IllegalArgumentException("Patient email is required");
        }
    }
}
