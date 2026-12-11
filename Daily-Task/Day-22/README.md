
# Day 23 - AI Integration with Modern Java

## Objective
Use GitHub Copilot to generate Java Stream pipelines
and SQL reports from written requirements.

Verify the generated solutions using a known test dataset.

## Tools Used
- Java 17 or later
- VS Code
- GitHub Copilot
- MySQL
- MySQL Workbench

## Java Stream Tasks

1. Count students who passed.
2. Calculate department-wise average marks.
3. Find the top three students.

## SQL Reporting Tasks

1. Count passed students.
2. Generate department-wise reports.
3. Find the top three students.

## Verification

Used a test dataset containing 10 students.

Expected results:
- Passed students: 7
- IT average: 86.50
- CSE average: 80.00
- ECE average: 73.00
- Top students: Ravi, Priya, Nithya

All six reference implementations were checked
against the expected results.

## AI Error Logging

Recorded Copilot-generated errors, corrections,
and retest results in:

ai-verification/AI_VERIFICATION_LOG.md

## Learning Outcomes

- Practised Java Stream API.
- Used filter(), count(), sorted(), limit().
- Used Collectors.groupingBy() and averagingInt().
- Generated SQL reports using GROUP BY, COUNT and AVG.
- Used GitHub Copilot for AI-assisted development.
- Verified AI-generated code with known test data.
- Learned to identify and correct AI-generated mistakes.

## Conclusion

Successfully practised AI-assisted Java and SQL
development with independent testing and verification.
