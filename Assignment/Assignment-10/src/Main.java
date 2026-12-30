import service.UserService;
import service.PaymentService;

import validation.UserValidator;

import repository.DatabaseUserRepository;

import notification.EmailNotification;

import strategy.PaymentStrategy;
import strategy.CreditCardPayment;
import strategy.UpiPayment;

import factory.NotificationFactory;

import adapter.ExternalPaymentGateway;
import adapter.PaymentAdapter;

import builder.UserBuilder;
import model.User;

public class Main {

    public static void main(String[] args) {

        // 1. SRP and Constructor Injection

        System.out.println("===== SRP AND CONSTRUCTOR INJECTION =====");

        UserService userService = new UserService(
            new UserValidator(),
            new DatabaseUserRepository(),
            new EmailNotification()
        );

        userService.registerUser("Arun");

        userService.registerUser("");


        // 2. Strategy Pattern

        System.out.println("\n===== STRATEGY PATTERN =====");

        PaymentService payment1 = new PaymentService(
            new CreditCardPayment()
        );

        payment1.makePayment(1000);

        PaymentService payment2 = new PaymentService(
            new UpiPayment()
        );

        payment2.makePayment(500);


        // 3. Factory Pattern

        System.out.println("\n===== FACTORY PATTERN =====");

        var notification =
            NotificationFactory.createNotification("email");

        notification.sendEmail("Arun");


        // 4. Adapter Pattern

        System.out.println("\n===== ADAPTER PATTERN =====");

        PaymentStrategy adapter = new PaymentAdapter(
            new ExternalPaymentGateway()
        );

        adapter.pay(2000);


        // 5. Builder Pattern

        System.out.println("\n===== BUILDER PATTERN =====");

        User user = new UserBuilder()
            .setName("Arun")
            .setEmail("arun@gmail.com")
            .setAge(22)
            .build();

        user.display();
    }
}