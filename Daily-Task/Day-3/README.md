ATM Simulator – Java
Project Description

The ATM Simulator is a console-based Java application that simulates basic ATM operations. It allows users to authenticate using a PIN and perform banking operations such as checking balance, depositing money, withdrawing money, and viewing a mini statement.

The project demonstrates important Java concepts, including loops, conditional statements, methods, exception handling, collections, and file handling.

Features
PIN Authentication: Allows a maximum of 3 login attempts.
Check Balance: Displays the current account balance.
Deposit: Allows users to deposit money into their account.
Withdraw: Allows users to withdraw money if sufficient balance is available.
Mini Statement: Displays all deposit and withdrawal transactions.
Input Validation: Handles invalid numeric inputs and menu choices.
Environment Configuration: Reads application environment details from config.properties.
Technologies Used
Java
Java Collections Framework
Scanner Class
Exception Handling
Properties File
Initial Configuration
Initial Balance: Rs. 5000.00
Default PIN: 1234
Maximum Login Attempts: 3
Menu Options
Check Balance
Deposit
Withdraw
Mini Statement
Exit
Java Concepts Demonstrated
Concept	Implementation
do-while loop	Repeats the ATM menu
switch statement	Handles menu operations
for loop	Controls PIN authentication attempts
break	Exits switch cases
continue	Skips invalid menu processing
Enhanced-for loop	Displays mini statement
ArrayList	Stores transaction history
Methods	Separates ATM operations
Exception handling	Handles invalid inputs
Properties	Reads environment configuration
How to Run
Install Java JDK.
Save the source code as AtmSimulator.java.
Compile the program:
bash
javac -d . AtmSimulator.java

Run the program:
bash
java com.example.AtmSimulator

Sample PIN
text
1234

Expected Result

The ATM Simulator allows users to perform banking operations through a menu-driven console interface and displays updated account balances and transaction history.

Conclusion

This project demonstrates the practical implementation of Java control statements, loops, methods, collections, input validation, and exception handling through a simple ATM simulation.