package com.hospital.opd.adapter;

import com.hospital.opd.notification.NotificationStrategy;

public class SmsAdapter implements NotificationStrategy {
    private final ExternalSmsGateway gateway;

    public SmsAdapter(ExternalSmsGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public void send(String recipient, String message) {
        gateway.sendSmsMessage(recipient, message);
    }
}
