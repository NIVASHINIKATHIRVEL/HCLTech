
# Assignment 2 – Student Analytics and Report Generation

## Objective

Process student records using the Java Stream API, Optional,
switch expressions and text blocks.

## Task 1: Stream Pipeline

Used Stream API operations to calculate student statistics.

### Operations Used

- filter(): Filters students who scored 50 or above.
- count(): Calculates the number of passed students.
- mapToDouble(): Extracts student marks.
- max(): Finds the highest mark.
- average(): Calculates the average marks.

## Task 2: Optional

Used Optional<Student> to safely search for a student using student ID.

Implemented:
- findFirst() to find the matching student.
- Optional to handle a student who may not exist.
- ifPresentOrElse() to display the result.

This avoids direct null handling.

## Task 3: Text Block and Switch Expression

### Switch Expression

Used a switch expression to assign grades based on student marks.

| Marks | Grade |
|---|---|
| 90–100 | A |
| 80–89 | B |
| 70–79 | C |
| 60–69 | D |
| 50–59 | E |
| Below 50 | F |

### Text Block

- Used Java text blocks (""") to create a multiline student report.
- Used formatted() to insert calculated statistics and student details.
- Displayed student ID, name, marks and grade.

## Concepts Used

- Stream API
- filter()
- count()
- mapToDouble()
- max()
- average()
- Optional
- findFirst()
- ifPresentOrElse()
- Switch Expressions
- Text Blocks
- String Formatting
- Collectors.joining()

## Expected Result

- Displays the total number of students.
- Calculates passed student count.
- Displays the highest mark.
- Calculates average marks.
- Searches for a student safely.
- Handles student-not-found scenarios.
- Generates a formatted student report with grades.

## Compile and Run

```bash
javac Student.java StudentManagement.java
java StudentManagement
```

## Conclusion

Successfully implemented student analytics and report generation
using modern Java features and functional programming concepts.


output:
=== STUDENT STATISTICS ===
Total Students: 10
Passed Students: 10
Highest Mark: 95.0
Average Mark: 82.65

=== STUDENT SEARCH ===
Student Found: Student ID: 105, Name: Rahul, Marks: 67.5

==================================
       STUDENT REPORT
==================================
Total Students : 10
Passed Students: 10
Highest Mark   : 95.00
Average Mark   : 82.65

STUDENT DETAILS
----------------------------------
ID: 101 | Name: Arun | Marks: 85.50 | Grade: B
ID: 102 | Name: Priya | Marks: 92.00 | Grade: A
ID: 103 | Name: Kumar | Marks: 76.50 | Grade: C
ID: 104 | Name: Divya | Marks: 88.00 | Grade: B
ID: 105 | Name: Rahul | Marks: 67.50 | Grade: D
ID: 106 | Name: Meena | Marks: 95.00 | Grade: A
ID: 107 | Name: Karthik | Marks: 72.00 | Grade: C
ID: 108 | Name: Sneha | Marks: 81.50 | Grade: B
ID: 109 | Name: Vijay | Marks: 90.00 | Grade: A
ID: 110 | Name: Anu | Marks: 78.50 | Grade: C