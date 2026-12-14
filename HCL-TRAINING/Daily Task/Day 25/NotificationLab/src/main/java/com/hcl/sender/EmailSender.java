package com.hcl.sender;

import org.springframework.stereotype.Component;

@Component
public class EmailSender implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}