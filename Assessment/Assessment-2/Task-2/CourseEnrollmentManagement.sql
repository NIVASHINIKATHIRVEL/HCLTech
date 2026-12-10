CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL
);

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,

    CHECK (course_fee >= 0)
);

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,

    FOREIGN KEY (student_id)
        REFERENCES Student(student_id),

    FOREIGN KEY (course_id)
        REFERENCES Course(course_id),

    CHECK (status IN ('Enrolled', 'Completed', 'Cancelled')),

    UNIQUE (student_id, course_id)
);

CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE,
    payment_status VARCHAR(20) NOT NULL,

    FOREIGN KEY (enrollment_id)
        REFERENCES Enrollment(enrollment_id),

    CHECK (amount >= 0),

    CHECK (payment_status IN ('Paid', 'Pending', 'Failed'))
);

INSERT INTO Student VALUES
(1, 'Arun', 'IT', 'arun@gmail.com', '2024-06-10'),
(2, 'Priya', 'CSE', 'priya@gmail.com', '2024-06-11'),
(3, 'Kumar', 'ECE', 'kumar@gmail.com', '2024-06-12'),
(4, 'Divya', 'IT', 'divya@gmail.com', '2024-06-13'),
(5, 'Rahul', 'CSE', 'rahul@gmail.com', '2024-06-14'),
(6, 'Sneha', 'ECE', 'sneha@gmail.com', '2024-06-15'),
(7, 'Vijay', 'IT', 'vijay@gmail.com', '2024-06-16'),
(8, 'Anu', 'CSE', 'anu@gmail.com', '2024-06-17'),
(9, 'Karthik', 'ECE', 'karthik@gmail.com', '2024-06-18'),
(10, 'Meena', 'IT', 'meena@gmail.com', '2024-06-19');

INSERT INTO Course VALUES
(101, 'Java Programming', 'Programming', 15000),
(102, 'SQL and Database', 'Database', 8000),
(103, 'Python Programming', 'Programming', 12000),
(104, 'Web Development', 'Development', 18000),
(105, 'Excel Basics', 'Office Tools', 4500);

INSERT INTO Enrollment VALUES
(1, 1, 101, '2025-01-01', 'Enrolled'),
(2, 2, 101, '2025-01-02', 'Completed'),
(3, 3, 101, '2025-01-03', 'Enrolled'),
(4, 4, 101, '2025-01-04', 'Completed'),

(5, 1, 102, '2025-01-05', 'Enrolled'),
(6, 5, 102, '2025-01-06', 'Enrolled'),
(7, 6, 102, '2025-01-07', 'Completed'),
(8, 7, 102, '2025-01-08', 'Enrolled'),

(9, 2, 103, '2025-01-09', 'Completed'),
(10, 3, 103, '2025-01-10', 'Enrolled'),
(11, 8, 103, '2025-01-11', 'Completed'),

(12, 4, 104, '2025-01-12', 'Enrolled'),
(13, 5, 104, '2025-01-13', 'Completed'),

(14, 6, 105, '2025-01-14', 'Enrolled'),
(15, 9, 105, '2025-01-15', 'Completed');



INSERT INTO Payment VALUES
(1, 1, 15000, '2025-01-02', 'Paid'),
(2, 2, 15000, '2025-01-03', 'Paid'),
(3, 3, 0, NULL, 'Pending'),
(4, 4, 15000, '2025-01-05', 'Paid'),

(5, 5, 4000, '2025-01-06', 'Pending'),
(6, 6, 8000, '2025-01-07', 'Paid'),
(7, 7, 8000, '2025-01-08', 'Paid'),
(8, 8, 0, NULL, 'Pending'),

(9, 9, 12000, '2025-01-10', 'Paid'),
(10, 10, 0, NULL, 'Pending'),
(11, 11, 12000, '2025-01-12', 'Paid'),

(12, 12, 5000, '2025-01-13', 'Pending'),
(13, 13, 18000, '2025-01-14', 'Paid'),

(14, 14, 0, NULL, 'Pending'),
(15, 15, 4500, '2025-01-16', 'Paid');


SELECT * FROM Student;
SELECT * FROM Course;
SELECT * FROM Enrollment;
SELECT * FROM Payment;

SELECT *
FROM Student
WHERE department = 'IT';

SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;

-- Query 3: Retrieve students enrolled in multiple courses using INNER JOIN
SELECT
    s.student_id,
    s.student_name,
    COUNT(e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1;

--Query 4: Display all students, including those who have not enrolled in any course, using LEFT JOIN
SELECT
    s.student_id,
    s.student_name,
    e.course_id,
    e.enrollment_date
FROM Student s
LEFT JOIN Enrollment e
    ON s.student_id = e.student_id;

-- Query 5: Generate a course-wise enrollment report using GROUP BY and COUNT()
SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;

-- Query 6: Display courses having more than three enrollments using HAVING
SELECT
    c.course_name,
    COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
INNER JOIN Enrollment e
    ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

-- Query 7: Calculate total revenue collected from successful payments using SUM()
SELECT
    SUM(amount) AS total_revenue
FROM Payment
WHERE payment_status = 'Paid';

-- Query 8: Create a VIEW displaying student name, course name, enrollment date and payment status
CREATE VIEW StudentCoursePaymentView AS
SELECT
    s.student_name,
    c.course_name,
    e.enrollment_date,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id;

SELECT * FROM StudentCoursePaymentView;


-- Query 9: Create an INDEX to improve student enrollment search performance
CREATE INDEX idx_student_id
ON Enrollment(student_id);

SELECT *
FROM Enrollment
WHERE student_id = 1;


-- Query 10: Demonstrate a transaction using COMMIT
START TRANSACTION;

INSERT INTO Student VALUES
(11, 'Naveen', 'IT', 'naveen@gmail.com', '2025-01-20');

COMMIT;

SELECT * FROM Student
WHERE student_id = 11;

-- Query 11: Demonstrate ROLLBACK
START TRANSACTION;

INSERT INTO Student VALUES
(12, 'Test Student', 'CSE',
 'test@gmail.com', '2025-01-21');

ROLLBACK;

SELECT * FROM Student
WHERE student_id = 12;

-- Query 12: Identify students who enrolled but have not completed payment
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    e.enrollment_id,
    p.payment_status
FROM Student s
INNER JOIN Enrollment e
    ON s.student_id = e.student_id
INNER JOIN Course c
    ON e.course_id = c.course_id
LEFT JOIN Payment p
    ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IS NULL
   OR p.payment_status <> 'Paid';

-- Query 13: Verify all four tables and their structures
SHOW TABLES;

DESCRIBE Student;
DESCRIBE Course;
DESCRIBE Enrollment;
DESCRIBE Payment;