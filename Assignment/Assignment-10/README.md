# SOLID Principles and Design Patterns

## Objective

To understand and implement SOLID principles
and design patterns using Java.

## 1. Single Responsibility Principle

The original UserManager class performed
validation, database access and email sending.

This violated SRP because one class had
multiple responsibilities.

It was refactored into:

- UserValidator
- DatabaseUserRepository
- EmailNotification

Each class now has one responsibility.

## 2. Strategy Pattern

Implemented PaymentStrategy interface with:

- CreditCardPayment
- UpiPayment

Different payment algorithms can be interchanged.

## 3. Constructor Injection

UserService receives its dependencies
through its constructor.

It depends on interfaces rather than
concrete implementations.

## 4. Factory Pattern

NotificationFactory creates notification
objects based on the requested type.

## 5. Adapter Pattern

PaymentAdapter connects an external
payment gateway with PaymentStrategy.

## 6. Repository Pattern

UserRepository separates data storage
operations from business logic.

## 7. Builder Pattern

UserBuilder creates User objects
using a step-by-step approach.

## 8. Why Patterns Should Not Be Overused

Unnecessary design patterns increase
the number of classes and interfaces.

They make code complicated and difficult
to understand and maintain.

Design patterns should only be introduced
when they solve an actual design problem.

## Conclusion

This project demonstrates loose coupling,
separation of responsibilities, flexibility
and maintainable software design.