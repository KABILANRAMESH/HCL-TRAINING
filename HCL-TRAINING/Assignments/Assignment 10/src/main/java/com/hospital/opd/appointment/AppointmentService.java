package com.hospital.opd.appointment;

import com.hospital.opd.notification.NotificationService;

public class AppointmentService {
    private final AppointmentValidator validator;
    private final AppointmentRepository repository;
    private final NotificationService notificationService;

    // Constructor injection: dependencies are supplied from outside.
    public AppointmentService(AppointmentValidator validator,
                              AppointmentRepository repository,
                              NotificationService notificationService) {
        this.validator = validator;
        this.repository = repository;
        this.notificationService = notificationService;
    }

    public Appointment bookAppointment(Appointment appointment) {
        validator.validate(appointment);
        Appointment saved = repository.save(appointment);
        notificationService.sendConfirmation(saved.getPatientEmail());
        return saved;
    }
}
