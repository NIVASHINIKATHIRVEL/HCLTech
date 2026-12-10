
# Query Outputs – Assignment 5

## Q1. Students from Chennai
Used WHERE to filter students by city.

## Q2. Students from selected cities
Used IN to filter multiple city values.

## Q3. Students aged between 20 and 22
Used BETWEEN to filter an inclusive range.

## Q4. Students whose names start with A
Used LIKE with the A% pattern.

## Q5. Courses with fees between 4000 and 6000
Used BETWEEN on course_fee.

## Q6. Student-course details
Used INNER JOIN to display matching student and course records.

Expected rows: 15.

## Q7. All students and their courses
Used LEFT JOIN to include students without enrollments.

Expected rows: 16 because students with multiple
enrollments appear more than once.

Suresh has NULL for course_name.

## Q8. Course-wise report
Used GROUP BY, COUNT and AVG.

Expected: 5 course records.

## Q9. Courses with average marks above 85
Used HAVING to filter grouped course results.

Expected:
- SQL and Database
- Data Structures

## Q10. Transaction testing
COMMIT permanently saved Arun's update.
ROLLBACK cancelled Priya's update.

## Conclusion
Successfully practised SQL table design, constraints,
filtering, joins, aggregate functions, normalization,
and transaction management.
