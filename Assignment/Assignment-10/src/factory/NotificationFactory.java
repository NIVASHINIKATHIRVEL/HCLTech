package factory;

import notification.NotificationService;
import notification.EmailNotification;

public class NotificationFactory {

    public static NotificationService createNotification(
        String type
    ) {

        if (type.equalsIgnoreCase("email")) {

            return new EmailNotification();

        }

        throw new IllegalArgumentException(
            "Invalid notification type"
        );
    }
}