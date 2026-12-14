
package com.hospital.opd.patientportal;

import java.time.LocalDate;
import java.time.LocalTime;

public record PatientAppointmentRequest(
        Long doctorId,
        LocalDate appointmentDate,
        LocalTime appointmentTime
) {
}
