# Assignment 7 - Simple Token Security

Spring Boot demo using short-lived signed JWT access tokens, two roles, and
test-only in-memory accounts.

## Login-to-protected-request flow

```mermaid
sequenceDiagram
    participant C as Client
    participant A as Auth endpoint
    participant M as AuthenticationManager
    participant J as JWT service
    participant F as JWT filter
    participant S as Spring Security
    participant E as Protected endpoint

    C->>A: POST /api/auth/login (username, password)
    A->>M: Authenticate credentials
    M-->>A: User verified with BCrypt
    A->>J: Sign access token (5 minute expiry)
    J-->>C: JWT
    C->>F: GET protected endpoint + Bearer JWT
    F->>F: Verify signature and expiration
    F->>S: Set authenticated user and role
    S->>S: Check URL rule and @PreAuthorize
    S->>E: Allow only if role matches
    E-->>C: Protected response
```

The JWT is signed, not encrypted. Its payload can be read, so never put
passwords or sensitive personal information in it.

## Endpoints and roles

| Endpoint | Access |
|---|---|
| `GET /api/public/info` | Public |
| `POST /api/auth/login` | Public |
| `GET /api/admin/reports` | `ADMIN` |
| `GET /api/student/profile` | `STUDENT` |

Both URL rules and `@PreAuthorize` enforce the role-specific routes.

## Run with test credentials

Set a signing key of at least 32 bytes and the demo accounts in PowerShell:

```powershell
$bytes = New-Object byte[] 32
[Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
$env:DEMO_ADMIN_USERNAME = "test-admin"
$env:DEMO_ADMIN_PASSWORD = "TestAdmin123!"
$env:DEMO_STUDENT_USERNAME = "test-student"
$env:DEMO_STUDENT_PASSWORD = "TestStudent123!"
mvn test
mvn spring-boot:run
```

The credentials above are for local testing only. Do not use them in a
deployed environment. The test profile uses the same test-only accounts.

Log in to receive a token:

```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{"username":"test-student","password":"TestStudent123!"}
```

Call a protected endpoint with the returned `accessToken`:

```http
GET http://localhost:8080/api/student/profile
Authorization: Bearer <accessToken>
```

## Expiry, signatures, and refresh-token risks

- Access tokens expire in five minutes (`expiresIn: 300`). Expired tokens
  receive HTTP 401; log in again to get a new token.
- The server verifies the HMAC-SHA256 signature and expiration on every
  protected request. Changing the token payload or signature invalidates it.
- This small demo does not issue refresh tokens. If adding them, use short
  lifetimes, one-time rotation, server-side revocation, and store only a hash.
  A stolen refresh token can outlive an access token; never log or expose it.
- Use HTTPS in deployment and keep `JWT_SECRET` out of source control.

## Endpoint test evidence

Run `mvn test`. `SecurityEndpointTests` checks:

1. The public route works without a token.
2. Protected routes return 401 without a token.
3. ADMIN and STUDENT can access only their own role endpoint.
4. The access token expires after 300 seconds.
5. A tampered token is rejected with HTTP 401.

## Security review checklist

Example flawed configuration to review:

```java
authorize.anyRequest().permitAll();
```

This allows unauthenticated callers to reach every route. Other common
weaknesses or missing controls to check:

- [ ] Public access accidentally covers protected routes (`permitAll` or
  overly broad matchers).
- [ ] Role checks are missing, reversed, or inconsistent between URL rules and
  method annotations.
- [ ] Passwords are stored or compared in plaintext instead of a slow hash
  such as BCrypt.
- [ ] JWT signature or expiration is not checked, or the accepted algorithm
  can be chosen by the token.
- [ ] Signing secrets are weak, hard-coded, committed, or shared across
  environments.
- [ ] Access tokens live too long or are logged and exposed in URLs.
- [ ] Refresh tokens are not rotated/revoked, or are stored in plaintext.
- [ ] Stateful cookie authentication disables CSRF protections, or CORS is
  opened to every origin without need.
