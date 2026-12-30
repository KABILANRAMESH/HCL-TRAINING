package com.hospital.opd.notification;

public interface NotificationStrategy {
    void send(String recipient, String message);
}
