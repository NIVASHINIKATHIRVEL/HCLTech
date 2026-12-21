# Day 29 - Secure Books API

Spring Boot Books API with MySQL, Flyway, HTTP Basic authentication, and
database-backed users. Registration is public; every other API request requires
authentication. Passwords are stored with BCrypt.

## Run

Create a MySQL database named `books_api`, set `DB_USERNAME`, `DB_PASSWORD`,
and optionally `DB_URL`, then run:

```powershell
mvn test
mvn spring-boot:run
```

Flyway creates the user table in `V2__create_app_users.sql`.

## Use

Register a USER:

```http
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{"username":"reader","password":"reader-password"}
```

Send the registered username and password using HTTP Basic for API requests.

| Role | Permissions |
|---|---|
| USER | Read books/authors and borrow books |
| ADMIN | All USER permissions; create, update, and delete books/authors |

New accounts always receive the USER role. To grant ADMIN access, update the
account directly in MySQL:

```sql
UPDATE app_users SET user_role = 'ADMIN' WHERE username = 'reader';
```

Unauthenticated and unauthorized requests return JSON with HTTP 401 and 403,
respectively.
