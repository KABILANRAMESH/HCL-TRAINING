
package com.hospital.opd.notification;

import org.springframework.stereotype.Component;

@Component
public class EmailNotificationSender implements NotificationSender {

    @Override
    public void sendNotification(String recipient, String message) {

        System.out.println("========== EMAIL NOTIFICATION ==========");
        System.out.println("To: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("Email notification sent successfully.");
        System.out.println("========================================");
    }
}
