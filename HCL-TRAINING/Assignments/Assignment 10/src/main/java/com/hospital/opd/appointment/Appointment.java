package com.hospital.opd.appointment;

public class Appointment {
    private final String patientName;
    private final String patientEmail;

    public Appointment(String patientName, String patientEmail) {
        this.patientName = patientName;
        this.patientEmail = patientEmail;
    }

    public String getPatientName() { return patientName; }
    public String getPatientEmail() { return patientEmail; }
}
