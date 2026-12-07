
package com.hospital.opd.notification;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    @PostMapping
    public String sendNotification(
            @RequestParam String type,
            @RequestParam String recipient,
            @RequestParam String message) {

        return notificationService.sendNotification(
                type, recipient, message);
    }
}
