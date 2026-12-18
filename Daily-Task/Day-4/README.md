Bank Account Management System – Java
Project Description

This project is a simple Bank Account Management System developed using Java. It demonstrates Object-Oriented Programming (OOP) concepts through a banking application.

The project is organized into three packages: model, service, and app. It supports account creation, balance checking, deposits, withdrawals, and account validation.

Features
Encapsulation: Uses private fields to protect account information.
Constructor Overloading: Provides three constructors for different account creation options.
Constructor Chaining: Uses this() to reuse constructor logic.
Static Counter: Tracks the total number of accounts created.
Deposit: Adds money to an account with input validation.
Withdrawal: Withdraws money only when sufficient balance is available.
Exception Handling: Handles invalid transactions using IllegalArgumentException.
equals() and hashCode(): Compares bank accounts using account numbers.
toString(): Provides a string representation of the bank account.
Technologies Used
Java
Object-Oriented Programming (OOP)
Java Collections and Objects utility class
Exception Handling
Project Structure
text
BankAccountProject/
│
├── src/
│   ├── app/
│   │   └── Main.java
│   │
│   ├── model/
│   │   └── BankAccount.java
│   │
│   └── service/
│       └── BankAccountService.java
│
└── README.md

Package Description
1. model

Contains the BankAccount class.

Stores account number, holder name, and balance.
Implements constructors and constructor chaining.
Validates deposit and withdrawal operations.
Overrides equals(), hashCode(), and toString().
2. service

Contains the BankAccountService class.

Displays account information.
Performs deposit operations.
Performs withdrawal operations.
3. app

Contains the Main class.

Creates a bank account.
Calls service methods.
Demonstrates successful and rejected transactions.
Displays the total number of accounts created.
Initial Account Details
Property	Value
Account Number	ACC1001
Account Holder	Nivashini
Initial Balance	Rs. 1000.00
Operations Performed
Create a bank account.
Display the initial balance.
Deposit Rs. 500.
Display the updated balance.
Attempt to withdraw Rs. 2000.
Reject withdrawal due to insufficient balance.
Display the final balance.
Display the total number of accounts created.
How to Run
Install Java JDK.
Create the three packages: app, model, and service.
Add the respective Java source files.
Compile the project from the src directory:
bash
javac -d . app/Main.java model/BankAccount.java service/BankAccountService.java

Run the program:
bash
java app.Main

Expected Result

The application successfully creates a bank account, deposits money, validates withdrawal requests, rejects withdrawals exceeding the available balance, and displays the final balance.

Conclusion

This project demonstrates Java OOP principles such as encapsulation, constructor overloading, constructor chaining, static variables, method overriding, and exception handling through a practical banking application.