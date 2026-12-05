
# Assignment 4: Maven Project and Debugging

## 1. Problem Statement
Create a Maven Java project, add an external
dependency, execute Maven lifecycle phases,
debug a logical defect and analyze a stack trace.

## 2. Approach
Created a Student Marks Management project
using the standard Maven directory structure.

Added JUnit 5 dependency for unit testing.

## 3. Implementation
Created MarksCalculator.java to check student
pass/fail results and calculate average marks.

Created MarksCalculatorTest.java to verify
the program using JUnit test cases.

## 4. Maven Commands

- mvn compile
- mvn test
- mvn package

## 5. Debugging Report

Initially, the program used the condition:

marks > 35

This caused a student scoring exactly 35
to receive a Fail result.

Used a breakpoint and variable inspection
to identify the logical defect.

Corrected the condition to:

marks >= 35

After correction, all test cases passed.

## 6. Stack Trace Analysis

Exception: ArithmeticException

Cause: Division by zero.

Source: MarksCalculator.calculateAverage()

Correction: Added a check to prevent
division by zero.

## 7. Learning Reflection

Learned how to create a Maven project,
configure external dependencies, execute
Maven lifecycle phases and write unit tests.

Also learned how to use breakpoints,
inspect variables, identify logical defects
and analyze Java stack traces.
