
CREATE DATABASE college_db;
USE college_db;

-- 1. Students Table
CREATE TABLE Students (
    student_id VARCHAR(10) PRIMARY KEY,
    student_name VARCHAR(50)
);

-- 2. Faculty Table
CREATE TABLE Faculty (
    faculty_id VARCHAR(10) PRIMARY KEY,
    faculty_name VARCHAR(50)
);

-- 3. Courses Table
CREATE TABLE Courses (
    course_id VARCHAR(10) PRIMARY KEY,
    course_name VARCHAR(50),
    faculty_id VARCHAR(10),
    fees DECIMAL(10,2),
    FOREIGN KEY (faculty_id)
        REFERENCES Faculty(faculty_id)
);

-- 4. Registrations Table
CREATE TABLE Registrations (
    student_id VARCHAR(10),
    course_id VARCHAR(10),
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id)
        REFERENCES Students(student_id),
    FOREIGN KEY (course_id)
        REFERENCES Courses(course_id)
);

-- Insert Students
INSERT INTO Students VALUES
('S101', 'Arun'),
('S102', 'Priya'),
('S103', 'Kavin');

-- Insert Faculty
INSERT INTO Faculty VALUES
('F01', 'Kumar'),
('F02', 'Ravi'),
('F03', 'Meena');

-- Insert Courses
INSERT INTO Courses VALUES
('C01', 'Java', 'F01', 5000),
('C02', 'Python', 'F02', 4000),
('C03', 'SQL', 'F03', 3000);

-- Insert Registrations
INSERT INTO Registrations VALUES
('S101', 'C01'),
('S101', 'C02'),
('S102', 'C01'),
('S103', 'C03'),
('S102', 'C02');

-- Display final registration details
SELECT
    s.student_id,
    s.student_name,
    c.course_name,
    f.faculty_name,
    c.fees
FROM Registrations r
JOIN Students s ON r.student_id = s.student_id
JOIN Courses c ON r.course_id = c.course_id
JOIN Faculty f ON c.faculty_id = f.faculty_id;
