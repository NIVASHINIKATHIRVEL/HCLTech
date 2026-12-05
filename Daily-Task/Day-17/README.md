
# Day-17: Maven and IDE Debugging

## 1. Maven Dependency
Added JUnit 5 dependency in pom.xml.

Purpose:
- Write unit tests.
- Verify application methods.
- Identify errors automatically.

## 2. Unit Testing and Debugging
Created Calculator class and CalculatorTest class.

Initially, the test failed because the expected
result was incorrect.

Used a breakpoint to inspect the result variable
and debugged the test.

Corrected the expected value from 3 to 5.

## 3. Stack Trace Analysis
Identified the first application-level line
in the stack trace.

Example:
Calculator.divide(Calculator.java:4)

This identifies the class, file and line number
where the application error occurred.

## Result
Successfully added a Maven dependency,
created and debugged a failing unit test,
and identified the application-level line
in a stack trace.
