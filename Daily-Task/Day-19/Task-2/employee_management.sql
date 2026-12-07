
-- DAY 19: CRUD OPERATIONS
-- Employee Management Database

-- 1. Create database
CREATE DATABASE employee_management;
USE employee_management;

-- 2. Create Departments table
CREATE TABLE Departments (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50) NOT NULL,
    location VARCHAR(50)
);

-- 3. Create Employees table
CREATE TABLE Employees (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    job_role VARCHAR(50),
    salary DECIMAL(10,2),
    hire_date DATE,
    dept_id INT,
    FOREIGN KEY (dept_id) REFERENCES Departments(dept_id)
);

-- 4. Insert department records
INSERT INTO Departments VALUES
(1, 'IT', 'Chennai'),
(2, 'HR', 'Coimbatore'),
(3, 'Finance', 'Bengaluru'),
(4, 'Marketing', 'Chennai'),
(5, 'Sales', 'Hyderabad');

-- 5. Insert 30 employee records
INSERT INTO Employees VALUES
(101, 'Arun', 'arun@gmail.com', 'Developer', 45000, '2022-01-10', 1),
(102, 'Anitha', 'anitha@gmail.com', 'Tester', 38000, '2021-03-15', 1),
(103, 'Bala', 'bala@gmail.com', 'HR Executive', 32000, '2023-02-20', 2),
(104, 'Divya', 'divya@gmail.com', 'Accountant', 42000, '2020-07-11', 3),
(105, 'Kavin', 'kavin@gmail.com', 'Developer', 55000, '2019-05-25', 1),
(106, 'Priya', 'priya@gmail.com', 'Marketing Executive', 35000, '2022-08-01', 4),
(107, 'Ajay', 'ajay@gmail.com', 'Sales Executive', 30000, '2023-04-12', 5),
(108, 'Meena', 'meena@gmail.com', 'HR Manager', 60000, '2018-09-17', 2),
(109, 'Ravi', 'ravi@gmail.com', 'Financial Analyst', 52000, '2020-11-05', 3),
(110, 'Anand', 'anand@gmail.com', 'Developer', 48000, '2021-06-22', 1),
(111, 'Suresh', 'suresh@gmail.com', 'Sales Manager', 65000, '2017-02-14', 5),
(112, 'Aarthi', 'aarthi@gmail.com', 'Tester', 40000, '2022-12-01', 1),
(113, 'Vijay', 'vijay@gmail.com', 'Accountant', 39000, '2023-01-18', 3),
(114, 'Nithya', 'nithya@gmail.com', 'Marketing Manager', 58000, '2019-10-10', 4),
(115, 'Karthik', 'karthik@gmail.com', 'Developer', 70000, '2016-04-05', 1),
(116, 'Akash', 'akash@gmail.com', 'Sales Executive', 33000, '2022-05-19', 5),
(117, 'Deepa', 'deepa@gmail.com', 'HR Executive', 34000, '2021-09-23', 2),
(118, 'Manoj', 'manoj@gmail.com', 'Financial Analyst', 50000, '2020-03-30', 3),
(119, 'Anu', 'anu@gmail.com', 'Developer', 62000, '2018-12-12', 1),
(120, 'Gokul', 'gokul@gmail.com', 'Marketing Executive', 36000, '2023-06-08', 4),
(121, 'Harish', 'harish@gmail.com', 'Tester', 41000, '2021-07-16', 1),
(122, 'Abinaya', 'abinaya@gmail.com', 'HR Executive', 37000, '2022-02-28', 2),
(123, 'Prakash', 'prakash@gmail.com', 'Accountant', 46000, '2019-08-21', 3),
(124, 'Swetha', 'swetha@gmail.com', 'Sales Executive', 31000, '2023-03-09', 5),
(125, 'Aravind', 'aravind@gmail.com', 'Developer', 75000, '2015-11-11', 1),
(126, 'Lakshmi', 'lakshmi@gmail.com', 'Marketing Executive', 39000, '2020-06-14', 4),
(127, 'Mohan', 'mohan@gmail.com', 'Sales Manager', 68000, '2017-07-07', 5),
(128, 'Akhila', 'akhila@gmail.com', 'Tester', 43000, '2020-01-25', 1),
(129, 'Dinesh', 'dinesh@gmail.com', 'Financial Analyst', 54000, '2018-05-13', 3),
(130, 'Ramya', 'ramya@gmail.com', 'HR Executive', 35000, '2023-09-04', 2);

-- 6. Verify inserted records
SELECT COUNT(*) AS total_employees FROM Employees;
SELECT * FROM Departments;
SELECT * FROM Employees;
