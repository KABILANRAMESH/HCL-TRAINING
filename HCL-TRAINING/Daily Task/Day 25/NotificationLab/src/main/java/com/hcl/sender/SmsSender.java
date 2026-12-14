package com.hcl.sender;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SmsSender implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}