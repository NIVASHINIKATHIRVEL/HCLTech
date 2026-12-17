# Assignment 6 - Student Management REST Service

A Spring Boot REST API for managing student records using H2 in-memory storage.

## Technology

- Java 17
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- springdoc OpenAPI

## Run

```powershell
cd "C:\Users\ddhar\OneDrive\Documents\HCLTech-Training\Assignment\Assignment-6"
mvn spring-boot:run
```

The service starts at `http://localhost:8080`.

## API Documentation

- Swagger UI: <http://localhost:8080/swagger-ui.html>
- OpenAPI JSON: <http://localhost:8080/v3/api-docs>
- H2 console: <http://localhost:8080/h2-console>
  - JDBC URL: `jdbc:h2:mem:studentdb`
  - Username: `sa`
  - Password: empty

## Endpoints

| Method | Endpoint | Description | Success status |
|---|---|---|---|
| GET | `/api/students` | List all students | `200 OK` |
| GET | `/api/students/{id}` | Get a student | `200 OK` |
| POST | `/api/students` | Create a student | `201 Created` |
| PUT | `/api/students/{id}` | Replace a student | `200 OK` |
| PATCH | `/api/students/{id}` | Partially update a student | `200 OK` |
| DELETE | `/api/students/{id}` | Delete a student | `204 No Content` |

## Request formats

Create and replace student payloads:

```json
{
  "firstName": "Asha",
  "lastName": "Rao",
  "email": "asha.rao@example.com",
  "age": 21
}
```

Partial update payload (all fields are optional):

```json
{
  "age": 22
}
```

Validation rules:

- `firstName`: required for POST and PUT, maximum 50 characters
- `lastName`: required for POST and PUT, maximum 50 characters
- `email`: required for POST and PUT, valid email, maximum 120 characters, unique
- `age`: required for POST and PUT, integer from 1 through 120

## Response format

Success:

```json
{
  "id": 1,
  "firstName": "Asha",
  "lastName": "Rao",
  "email": "asha.rao@example.com",
  "age": 21
}
```

Not found:

```json
{
  "timestamp": "2026-12-17T07:21:39.330Z",
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with id: 10",
  "path": "/api/students/10",
  "fieldErrors": {}
}
```

Validation failure:

```json
{
  "timestamp": "2026-12-17T07:21:39.330Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Request validation failed",
  "path": "/api/students",
  "fieldErrors": {
    "email": "Email must be valid"
  }
}
```

## Tests

```powershell
mvn test
```