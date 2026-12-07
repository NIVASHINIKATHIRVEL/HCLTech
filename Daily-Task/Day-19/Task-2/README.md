
# Day 19 - CRUD Operations

## Objective
Create an Employee Management Database using MySQL.
Practise CRUD operations, filtering, sorting, joins, and
safe database updates using transactions.

## Database
Database Name: employee_management

### Tables

1. Departments
   - dept_id (Primary Key)
   - dept_name
   - location

2. Employees
   - emp_id (Primary Key)
   - emp_name
   - email (Unique)
   - job_role
   - salary
   - hire_date
   - dept_id (Foreign Key)

## Records
- Departments: 5
- Employees: 30

## CRUD Operations

- Create: Insert a new employee.
- Read: Retrieve employee details.
- Update: Modify an employee's salary.
- Delete: Remove an employee record.

## Filtering and Sorting

Practised the following SQL concepts:

1. SELECT
2. WHERE
3. Comparison operators
4. BETWEEN
5. LIKE
6. IN
7. ORDER BY
8. LIMIT
9. Date filtering
10. JOIN
11. COUNT()
12. GROUP BY

## Transaction Management

Used:
- START TRANSACTION
- UPDATE
- SELECT
- ROLLBACK
- COMMIT

Tested ROLLBACK to restore an employee's original salary.

## Learning Outcome

Learned how to create related tables, insert records,
perform CRUD operations, filter and sort data, join
tables, and manage database updates safely using
transactions.
