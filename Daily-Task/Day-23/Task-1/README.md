# Day 23 - Spring Core Concepts: Notification Lab

## Objective
To understand Spring Core dependency injection, bean selection,
bean lifecycle, and bean scopes.

## Concepts Demonstrated

1. NotificationSender interface.
2. EmailNotificationSender implementation.
3. SmsNotificationSender implementation.
4. Constructor-based dependency injection.
5. @Qualifier to select SMS implementation.
6. @Primary to select Email implementation by default.
7. Bean lifecycle using InitializingBean and DisposableBean.
8. Singleton and Prototype scopes.
9. Object identity comparison using System.identityHashCode().

## Technologies
- Java 17
- Maven
- Spring Context
- VS Code

## Execution

Run:

mvn clean compile

mvn exec:java -Dexec.mainClass="com.hcl.notification.MainApp"

## Expected Results

- @Qualifier selects SMS.
- @Primary selects Email by default.
- Lifecycle methods execute during bean creation and container shutdown.
- Singleton returns the same object reference.
- Prototype returns different object references.

## Conclusion

This lab demonstrates how the Spring IoC container manages
objects, injects dependencies, selects beans, and controls
their lifecycle and scope.