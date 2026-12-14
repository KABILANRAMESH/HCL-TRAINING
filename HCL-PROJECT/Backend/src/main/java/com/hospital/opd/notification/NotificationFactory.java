
package com.hospital.opd.notification;

import org.springframework.stereotype.Component;

@Component
public class NotificationFactory {

    private final EmailNotificationSender emailSender;
    private final SmsNotificationSender smsSender;

    public NotificationFactory(
            EmailNotificationSender emailSender,
            SmsNotificationSender smsSender) {

        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    public NotificationSender getNotificationSender(String type) {

        if (type == null) {
            throw new IllegalArgumentException(
                    "Notification type is required");
        }

        switch (type.toUpperCase()) {

            case "EMAIL":
                return emailSender;

            case "SMS":
                return smsSender;

            default:
                throw new IllegalArgumentException(
                        "Invalid notification type. Use EMAIL or SMS");
        }
    }
}
