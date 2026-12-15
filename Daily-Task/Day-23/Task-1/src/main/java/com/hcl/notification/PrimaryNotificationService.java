package com.hcl.notification;

import org.springframework.stereotype.Component;

@Component
public class PrimaryNotificationService {

    private final NotificationSender notificationSender;

    public PrimaryNotificationService(
            NotificationSender notificationSender) {

        this.notificationSender = notificationSender;
    }

    public void notifyUser(String message) {
        notificationSender.sendNotification(message);
    }
}