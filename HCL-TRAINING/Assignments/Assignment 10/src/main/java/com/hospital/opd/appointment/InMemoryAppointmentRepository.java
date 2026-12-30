package com.hospital.opd.appointment;

public class InMemoryAppointmentRepository implements AppointmentRepository {
    @Override
    public Appointment save(Appointment appointment) {
        System.out.println("Appointment saved for " + appointment.getPatientName());
        return appointment;
    }
}
