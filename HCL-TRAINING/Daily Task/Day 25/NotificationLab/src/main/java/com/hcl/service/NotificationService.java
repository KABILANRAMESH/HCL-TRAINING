package com.hcl.service;

import com.hcl.sender.NotificationSender;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationSender sender;

    public NotificationService(
            @Qualifier("emailSender") NotificationSender sender) {
        this.sender = sender;
    }

    public void notifyUser(String message) {
        sender.sendNotification(message);
    }
}