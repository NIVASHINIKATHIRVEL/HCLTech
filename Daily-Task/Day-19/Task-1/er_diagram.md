
# College Registration Database - ER Diagram

```mermaid
erDiagram
    STUDENTS ||--o{ REGISTRATIONS : registers
    COURSES ||--o{ REGISTRATIONS : contains
    FACULTY ||--o{ COURSES : teaches

    STUDENTS {
        VARCHAR student_id PK
        VARCHAR student_name
    }

    FACULTY {
        VARCHAR faculty_id PK
        VARCHAR faculty_name
    }

    COURSES {
        VARCHAR course_id PK
        VARCHAR course_name
        VARCHAR faculty_id FK
        DECIMAL fees
    }

    REGISTRATIONS {
        VARCHAR student_id PK, FK
        VARCHAR course_id PK, FK
    }
```
