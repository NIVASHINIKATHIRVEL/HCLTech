
# Assignment 1 – Student Management System

## Objective
Create a Student class to store student details and manage a collection of students.

## Task 1: Create Student Class

Created a Student class with the following attributes:

- Student ID
- Student Name
- Student Marks

Implemented:
- Parameterized constructor to initialize student details.
- Getter methods to access private variables.
- toString() method to display student information.

## Task 2: Predicate, Function and Consumer

Used Java Functional Interfaces to process student records.

### 1. Predicate
- Used Predicate<Student> to filter students.
- Selected students who scored 50 or above.
- Condition: student.getMarks() >= 50.

### 2. Function
- Used Function<Student, String> to convert each Student object into a display string.
- Included student ID, name and marks.

### 3. Consumer
- Used Consumer<String> to print the converted student details.
- Used System.out::println as a method reference.

## Concepts Used

- Java Classes and Objects
- Encapsulation
- Constructors
- ArrayList
- List Collection
- Predicate
- Function
- Consumer
- Stream API
- Lambda Expressions
- Method References

## Expected Result

- Stores at least 10 student records.
- Displays all student details.
- Filters students who scored 50 or above.
- Converts student objects into display strings.
- Prints the filtered student details.

## Compile and Run

```bash
javac Student.java StudentManagement.java
java StudentManagement
```
