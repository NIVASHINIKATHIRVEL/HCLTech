# Day 26 - Books API validation and OpenAPI

Spring Boot 4.2 REST API for books and authors. Book endpoints use separate
request and response DTOs, Bean Validation, and checksum-based ISBN-10/ISBN-13
validation.

## Run and test

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

The API stores data in memory for this exercise.

## Swagger and OpenAPI

- Swagger UI: <http://localhost:8080/swagger-ui.html>
- OpenAPI JSON endpoint: <http://localhost:8080/v3/api-docs>
- Exported specification: `openapi.json` (refreshed by the documentation test)

Validate the exported file from the project directory with Redocly CLI:

```powershell
npx --yes @redocly/cli lint openapi.json
```

## Books endpoints

Create an author first:

```http
POST /authors
Content-Type: application/json

{"name":"J. R. R. Tolkien"}
```

Create a book (use the author ID returned above):

```http
POST /books?authorId=1
Content-Type: application/json

{
  "title": "The Hobbit",
  "author": "J. R. R. Tolkien",
  "isbn": "978-0-547-92822-7"
}
```

Book endpoints: `GET /books`, `GET /books/{id}`, `PUT /books/{id}`,
`PATCH /books/{id}`, and `DELETE /books/{id}`. `GET /books` accepts optional
`title` and `author` filters.

For invalid request data, the API returns `application/problem+json` with
standard ProblemDetail fields and a `fieldErrors` array, for example:

```json
{
  "title": "Request validation failed",
  "status": 400,
  "detail": "One or more fields contain invalid values.",
  "fieldErrors": [
    {
      "field": "isbn",
      "message": "ISBN must be a valid ISBN-10 or ISBN-13"
    }
  ]
}
```