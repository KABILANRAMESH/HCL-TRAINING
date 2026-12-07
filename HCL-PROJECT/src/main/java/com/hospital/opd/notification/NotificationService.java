
package com.hospital.opd.notification;

import com.hospital.opd.exception.ConflictException;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationFactory notificationFactory;

    public NotificationService(NotificationFactory notificationFactory) {
        this.notificationFactory = notificationFactory;
    }

    public String sendNotification(
            String type,
            String recipient,
            String message) {

        if (type == null || type.isBlank()) {
            throw new ConflictException(
                    "Notification type is required");
        }

        if (recipient == null || recipient.isBlank()) {
            throw new ConflictException(
                    "Recipient is required");
        }

        if (message == null || message.isBlank()) {
            throw new ConflictException(
                    "Message is required");
        }

        NotificationSender sender =
                notificationFactory.getNotificationSender(type);

        sender.sendNotification(recipient, message);

        return type.toUpperCase()
                + " notification processed successfully";
    }
}
