package com.hcl.notification;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class NotificationService {

    private final NotificationSender notificationSender;

    public NotificationService(
            @Qualifier("smsSender") NotificationSender notificationSender) {

        this.notificationSender = notificationSender;
        System.out.println("NotificationService constructor called");
    }

    public void notifyUser(String message) {
        notificationSender.sendNotification(message);
    }
}