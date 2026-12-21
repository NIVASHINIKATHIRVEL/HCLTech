# Day 30 - JWT Authentication

This is the secured Books API with JWT login, refresh, and logout. Access
tokens expire after five minutes. Refresh tokens last seven days, rotate on
refresh, and are stored in the database so logout can revoke them.

## Run

Create the `books_api` MySQL database and set its credentials, then set a
random JWT signing secret of at least 32 bytes:

```powershell
$bytes = New-Object byte[] 32
[Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
$env:DB_USERNAME = "your-mysql-user"
$env:DB_PASSWORD = "your-mysql-password"
mvn test
mvn spring-boot:run
```

Flyway creates the user and refresh-token tables.

## Authentication

Register a USER with `POST /api/auth/register`, then log in:

```http
POST /api/auth/login
Content-Type: application/json

{"username":"reader","password":"reader-password"}
```

The response contains `accessToken`, `refreshToken`, and `expiresIn` (300
seconds). Use `Authorization: Bearer <accessToken>` for Books API requests.

Get new tokens before the access token expires:

```http
POST /api/auth/refresh
Content-Type: application/json

{"refreshToken":"<refreshToken>"}
```

Refresh tokens rotate; the previous token cannot be reused. Log out by
revoking the current refresh token:

```http
POST /api/auth/logout
Content-Type: application/json

{"refreshToken":"<refreshToken>"}
```

Logout revokes refresh access. Any already-issued access token remains usable
until its five-minute expiry. USERs can read and borrow books; ADMINs can also
create, update, and delete books and authors.
