package com.hcl.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("emailSender")
@Primary
public class EmailNotificationSender implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}