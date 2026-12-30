package com.hospital.opd.notification;

public class NotificationService {
    private final NotificationStrategy strategy;

    public NotificationService(NotificationStrategy strategy) {
        this.strategy = strategy;
    }

    public void sendConfirmation(String recipient) {
        strategy.send(recipient, "Your hospital appointment has been booked.");
    }
}
