
-- ASSIGNMENT 5: SQL AND DATABASE

CREATE DATABASE IF NOT EXISTS student_course_db;
USE student_course_db;

-- Drop tables if they already exist
DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Courses;
DROP TABLE IF EXISTS Students;

-- 1. STUDENTS TABLE
CREATE TABLE Students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    age INT CHECK (age >= 16),
    city VARCHAR(50)
);

-- 2. COURSES TABLE
CREATE TABLE Courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    duration_months INT,
    course_fee DECIMAL(10,2)
);

-- 3. ENROLLMENT TABLE
CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    enrollment_date DATE,
    marks DECIMAL(5,2),

    FOREIGN KEY (student_id)
        REFERENCES Students(student_id),

    FOREIGN KEY (course_id)
        REFERENCES Courses(course_id),

    UNIQUE (student_id, course_id)
);



INSERT INTO Students VALUES
(1, 'Arun', 'arun@gmail.com', 21, 'Chennai'),
(2, 'Priya', 'priya@gmail.com', 20, 'Coimbatore'),
(3, 'Kavin', 'kavin@gmail.com', 22, 'Erode'),
(4, 'Divya', 'divya@gmail.com', 21, 'Salem'),
(5, 'Anitha', 'anitha@gmail.com', 20, 'Trichy'),
(6, 'Ravi', 'ravi@gmail.com', 23, 'Madurai'),
(7, 'Meena', 'meena@gmail.com', 22, 'Chennai'),
(8, 'Ajay', 'ajay@gmail.com', 21, 'Erode'),
(9, 'Nithya', 'nithya@gmail.com', 20, 'Coimbatore'),
(10, 'Suresh', 'suresh@gmail.com', 24, 'Salem');



INSERT INTO Courses VALUES
(101, 'Java Programming', 3, 5000),
(102, 'Python Programming', 2, 4000),
(103, 'SQL and Database', 2, 3500),
(104, 'Web Development', 4, 6000),
(105, 'Data Structures', 3, 4500);



INSERT INTO Enrollment VALUES
(1, 1, 101, '2026-01-05', 85),
(2, 2, 101, '2026-01-06', 90),
(3, 3, 101, '2026-01-07', 75),
(4, 4, 102, '2026-01-08', 88),
(5, 5, 102, '2026-01-09', 92),
(6, 6, 102, '2026-01-10', 70),
(7, 1, 103, '2026-01-11', 95),
(8, 7, 103, '2026-01-12', 80),
(9, 8, 103, '2026-01-13', 85),
(10, 2, 104, '2026-01-14', 78),
(11, 3, 104, '2026-01-15', 82),
(12, 4, 104, '2026-01-16', 91),
(13, 5, 105, '2026-01-17', 89),
(14, 6, 105, '2026-01-18', 76),
(15, 7, 105, '2026-01-19', 93);


-- Q1. Find students from Chennai
SELECT *
FROM Students
WHERE city = 'Chennai';


-- Q2. Find students from Chennai, Erode, or Salem
SELECT *
FROM Students
WHERE city IN ('Chennai', 'Erode', 'Salem');


-- Q3. Find students whose age is between 20 and 22
SELECT *
FROM Students
WHERE age BETWEEN 20 AND 22;


-- Q4. Find students whose names start with 'A'
SELECT *
FROM Students
WHERE student_name LIKE 'A%';


-- Q5. Find courses whose fee is between 4000 and 6000
SELECT *
FROM Courses
WHERE course_fee BETWEEN 4000 AND 6000;


SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_date,
    e.marks
FROM Students s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Courses c
    ON e.course_id = c.course_id
ORDER BY s.student_id;



SELECT
    s.student_id,
    s.student_name,
    c.course_name
FROM Students s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id
LEFT JOIN Courses c
    ON e.course_id = c.course_id
ORDER BY s.student_id;


SELECT
    c.course_id,
    c.course_name,
    COUNT(e.student_id) AS total_students,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM Courses c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY average_marks DESC;


SELECT
    c.course_name,
    COUNT(e.student_id) AS total_students,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM Courses c
INNER JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING AVG(e.marks) > 85;



CREATE TABLE Transaction_Test (
    test_id INT PRIMARY KEY,
    student_name VARCHAR(50),
    amount DECIMAL(10,2)
);

INSERT INTO Transaction_Test VALUES
(1, 'Arun', 1000),
(2, 'Priya', 2000);

SELECT * FROM Transaction_Test;


START TRANSACTION;

UPDATE Transaction_Test
SET amount = 1500
WHERE test_id = 1;

-- Check the change
SELECT * FROM Transaction_Test;

-- Permanently save
COMMIT;

-- Verify
SELECT * FROM Transaction_Test;


START TRANSACTION;

UPDATE Transaction_Test
SET amount = 3000
WHERE test_id = 2;

-- Check before rollback
SELECT * FROM Transaction_Test;

-- Undo the update
ROLLBACK;

-- Verify original amount
SELECT * FROM Transaction_Test;

