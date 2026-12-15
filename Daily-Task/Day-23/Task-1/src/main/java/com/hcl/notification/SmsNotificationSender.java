package com.hcl.notification;

import org.springframework.stereotype.Component;

@Component("smsSender")
public class SmsNotificationSender implements NotificationSender {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}