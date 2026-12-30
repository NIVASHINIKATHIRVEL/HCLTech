package service;

import validation.Validator;
import repository.UserRepository;
import notification.NotificationService;

public class UserService {

    private Validator validator;
    private UserRepository repository;
    private NotificationService notification;

    // Constructor Injection
    public UserService(
        Validator validator,
        UserRepository repository,
        NotificationService notification
    ) {
        this.validator = validator;
        this.repository = repository;
        this.notification = notification;
    }

    public void registerUser(String name) {

        if (validator.validate(name)) {

            repository.save(name);

            notification.sendEmail(name);

        } else {

            System.out.println("Invalid user name");
        }
    }
}