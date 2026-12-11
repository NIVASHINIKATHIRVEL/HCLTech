
CREATE DATABASE IF NOT EXISTS ai_student_db;
USE ai_student_db;

DROP TABLE IF EXISTS Students;

CREATE TABLE Students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50) NOT NULL,
    department VARCHAR(20) NOT NULL,
    marks INT NOT NULL,
    age INT NOT NULL
);

INSERT INTO Students VALUES
(1, 'Arun', 'IT', 85, 21),
(2, 'Priya', 'CSE', 92, 20),
(3, 'Kavin', 'IT', 76, 22),
(4, 'Divya', 'ECE', 88, 21),
(5, 'Anitha', 'CSE', 67, 20),
(6, 'Ravi', 'IT', 95, 23),
(7, 'Meena', 'ECE', 73, 22),
(8, 'Ajay', 'CSE', 81, 21),
(9, 'Nithya', 'IT', 90, 20),
(10, 'Suresh', 'ECE', 58, 24);

-- Verify the test dataset
SELECT * FROM Students;

SELECT COUNT(*) AS total_students
FROM Students;
