
package com.hospital.opd.notification;

public interface NotificationSender {

    void sendNotification(String recipient, String message);
}
