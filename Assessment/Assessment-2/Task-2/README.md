# Online Course Enrollment and Analytics Management System

## 1. Project Description

The Online Course Enrollment and Analytics Management System is a MySQL-based database application developed to manage student details, course information, enrollment records, and payment transactions.

The system uses SQL queries to retrieve, filter, analyze, and manage academic enrollment data. It also generates course-wise enrollment reports and calculates total revenue from successful payments.

## 2. Technologies Used

- MySQL 8.0+
- SQL
- Visual Studio Code
- Git and GitHub

## 3. Database Details

**Database Name:** `CourseEnrollmentDB`

The database consists of four tables:

| Table Name | Description |
|---|---|
| Student | Stores student information |
| Course | Stores course details and fees |
| Enrollment | Maintains student course registrations |
| Payment | Stores payment transaction details |

## 4. Database Relationships

- One student can enroll in multiple courses.
- One course can have multiple students.
- Each enrollment belongs to one student and one course.
- Each enrollment can have multiple payment records.

## 5. SQL Concepts Implemented

The following SQL concepts are implemented:

1. CREATE DATABASE and CREATE TABLE
2. PRIMARY KEY and FOREIGN KEY constraints
3. UNIQUE and CHECK constraints
4. INSERT INTO
5. SELECT and WHERE
6. BETWEEN
7. INNER JOIN
8. LEFT JOIN
9. GROUP BY and COUNT()
10. HAVING
11. SUM()
12. CREATE VIEW
13. CREATE INDEX
14. COMMIT and ROLLBACK
15. Subqueries and multi-table queries

## 6. Sample Data

| Table | Number of Records |
|---|---:|
| Student | 10 |
| Course | 5 |
| Enrollment | 15 |
| Payment | 15 |

## 7. Sample SQL Queries and Outputs

### A. Retrieve Students from IT Department

**Query:**
```sql
SELECT *
FROM Student
WHERE department = 'IT';
```

**Expected Output:**

| student_id | student_name | department |
|---:|---|---|
| 1 | Arun | IT |
| 4 | Divya | IT |
| 7 | Vijay | IT |
| 10 | Meena | IT |

### B. Display Courses with Fees Between ₹5,000 and ₹20,000

**Query:**
```sql
SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;
```

**Expected Output:**

| course_id | course_name | course_fee |
|---:|---|---:|
| 101 | Java Programming | 15000.00 |
| 102 | SQL and Database | 8000.00 |
| 103 | Python Programming | 12000.00 |
| 104 | Web Development | 18000.00 |

### C. Students Enrolled in Multiple Courses

**Query:**
```sql
SELECT s.student_id, s.student_name,
       COUNT(e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1;
```

**Expected Output:**

| student_id | student_name | total_courses |
|---:|---|---:|
| 1 | Arun | 2 |
| 2 | Priya | 2 |
| 3 | Kumar | 2 |
| 4 | Divya | 2 |
| 5 | Rahul | 2 |
| 6 | Sneha | 2 |

### D. Display All Students Including Those Without Enrollment

**Query:**
```sql
SELECT s.student_id, s.student_name,
       e.course_id, e.enrollment_date
FROM Student s
LEFT JOIN Enrollment e
ON s.student_id = e.student_id;
```

**Expected Result:**

All 10 students are included. Meena (student ID 10) appears with NULL enrollment details because she has not enrolled in any course.

### E. Course-Wise Enrollment Report

**Query:**
```sql
SELECT c.course_name,
       COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;
```

**Expected Output:**

| Course Name | Total Enrollments |
|---|---:|
| Java Programming | 4 |
| SQL and Database | 4 |
| Python Programming | 3 |
| Web Development | 2 |
| Excel Basics | 2 |

### F. Courses Having More Than Three Enrollments

**Query:**
```sql
SELECT c.course_name,
       COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;
```

**Expected Output:**

| Course Name | Total Enrollments |
|---|---:|
| Java Programming | 4 |
| SQL and Database | 4 |

### G. Calculate Total Revenue from Successful Payments

**Query:**
```sql
SELECT SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'Paid';
```

**Expected Output:**

| total_revenue |
|---:|
| 107500.00 |

### H. Create and Display a VIEW

**Query:**
```sql
CREATE VIEW StudentCoursePaymentView AS
SELECT s.student_name,
       c.course_name,
       e.enrollment_date,
       p.payment_status
FROM Student s
JOIN Enrollment e
ON s.student_id = e.student_id
JOIN Course c
ON e.course_id = c.course_id
LEFT JOIN Payment p
ON e.enrollment_id = p.enrollment_id;
```

Display the view:

```sql
SELECT * FROM StudentCoursePaymentView;
```

**Expected Result:**

The view displays student names, enrolled course names, enrollment dates, and payment statuses.

### I. Create an INDEX

**Query:**
```sql
CREATE INDEX idx_student_id
ON Enrollment(student_id);
```

**Expected Result:**

An index named `idx_student_id` is created on the Enrollment table to support student-based enrollment searches.

### J. Transaction Management

**COMMIT:**
```sql
START TRANSACTION;

INSERT INTO Student VALUES
(11, 'Naveen', 'IT',
 'naveen@gmail.com', '2025-01-20');

COMMIT;
```

**Expected Result:** The inserted record is permanently saved.

**ROLLBACK:**
```sql
START TRANSACTION;

INSERT INTO Student VALUES
(12, 'Test Student', 'CSE',
 'test@gmail.com', '2025-01-21');

ROLLBACK;
```

**Expected Result:** The inserted record is cancelled and is not saved.

### K. Identify Students with Incomplete Payments

**Query:**
```sql
SELECT s.student_id, s.student_name,
       c.course_name, e.enrollment_id,
       p.payment_status
FROM Student s
JOIN Enrollment e
ON s.student_id = e.student_id
JOIN Course c
ON e.course_id = c.course_id
LEFT JOIN Payment p
ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IS NULL
   OR p.payment_status <> 'Paid';
```

**Expected Output:**

| Student | Course | Payment Status |
|---|---|---|
| Kumar | Java Programming | Pending |
| Arun | SQL and Database | Pending |
| Vijay | SQL and Database | Pending |
| Kumar | Python Programming | Pending |
| Divya | Web Development | Pending |
| Sneha | Excel Basics | Pending |

## 8. Project Folder Structure

```text
Student-Performance-Analytics/
│
├── StudentPerformanceSystem.java
├── CourseEnrollmentManagement.sql
├── README.md
└── .gitignore
```

## 9. How to Execute the Project

1. Install MySQL Server and start the MySQL service.
2. Open MySQL Workbench or configure a MySQL connection in VS Code.
3. Open `CourseEnrollmentManagement.sql`.
4. Execute the SQL script from top to bottom.
5. Select the `CourseEnrollmentDB` database.
6. Execute the SELECT queries to verify the outputs.

## 10. Conclusion

The Online Course Enrollment and Analytics Management System successfully demonstrates relational database design and SQL implementation using MySQL.

It provides an organized way to manage student information, courses, enrollments, and payments. Using SQL joins, aggregate functions, views, indexes, and transaction management, the system generates useful enrollment and financial reports.