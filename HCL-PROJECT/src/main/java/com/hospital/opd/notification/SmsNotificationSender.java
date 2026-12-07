
package com.hospital.opd.notification;

import org.springframework.stereotype.Component;

@Component
public class SmsNotificationSender implements NotificationSender {

    @Override
    public void sendNotification(String recipient, String message) {

        System.out.println("========== SMS NOTIFICATION ==========");
        System.out.println("Mobile Number: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("SMS notification sent successfully.");
        System.out.println("======================================");
    }
}
