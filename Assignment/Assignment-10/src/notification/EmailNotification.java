package notification;

public class EmailNotification implements NotificationService {

    @Override
    public void sendEmail(String name) {

        System.out.println(
            "Email notification sent to: " + name
        );
    }
}