
# Day-18: Relational Database Concepts

## Assignment: Normalisation Workshop

### 1. Problem Statement
Normalise a flat college_registrations spreadsheet
containing student, course, faculty and fee details
up to Third Normal Form (3NF).

### 2. Approach

Started with a single flat table and applied
normalisation step by step.

### 3. First Normal Form (1NF)
Ensured all columns contain atomic values.
Identified Student_ID and Course_ID as a
composite primary key.

### 4. Second Normal Form (2NF)
Removed partial dependencies by separating
the data into Students, Courses and Registrations.

### 5. Third Normal Form (3NF)
Removed transitive dependency by creating
a separate Faculty table.

### 6. Final Database Tables
1. Students
2. Faculty
3. Courses
4. Registrations

### 7. ER Diagram
Created an ER diagram showing the relationships
between Students, Faculty, Courses and Registrations.

### 8. Key Justification
Used individual primary keys for Students,
Faculty and Courses.

Used a composite primary key in Registrations
to prevent duplicate student-course entries.

Foreign keys maintain relationships between tables.

### 9. Learning Reflection
Learned database normalisation, functional
dependencies, primary keys, foreign keys,
composite keys and ER diagram design.

## Result
Successfully normalised the college registration
database up to 3NF and designed the final ER diagram.
