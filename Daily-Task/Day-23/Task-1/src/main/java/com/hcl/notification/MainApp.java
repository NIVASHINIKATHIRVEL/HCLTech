package com.hcl.notification;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("\n--- QUALIFIER DEMO ---");

        NotificationService smsService =
                context.getBean(NotificationService.class);

        smsService.notifyUser("Your order has been shipped!");

        System.out.println("\n--- PRIMARY DEMO ---");

        PrimaryNotificationService primaryService =
                context.getBean(PrimaryNotificationService.class);

        primaryService.notifyUser("Welcome to our application!");

        System.out.println("\n--- SCOPE DEMO ---");

        ScopeDemo scopeDemo = context.getBean(ScopeDemo.class);
        scopeDemo.demonstrateScopes();

        System.out.println("\n--- CLOSING SPRING CONTAINER ---");

        context.close();
    }
}