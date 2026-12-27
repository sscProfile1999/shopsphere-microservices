# ShopSphere

Spring Boot microservices e-commerce backend (work in progress).

## Services

| Service | Port | Job |
|---|---|---|
| discovery-service | 8761 | Eureka service registry |
| config-service | 8888 | Central configuration from GitHub |
| api-gateway | 8080 | Single entry point, checks JWT access tokens |
| user-service | 9010 | Signup, login, Google login, sessions, roles and permissions |

## Environment variables

| Variable | Used by |
|---|---|
| `JWT_SECRET_KEY` | api-gateway, user-service (same value in both) |
| `USER_DB_USERNAME`, `USER_DB_PASSWORD` | user-service |
| `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET` | user-service |

Start order: discovery-service, config-service, user-service, api-gateway.

## Security notes

- **CSRF:** another site tricks the browser into sending a request. Protected endpoints need an access token in the
  `Authorization` header, which browsers never add by themselves, so CSRF protection is disabled for this API.
- **XSS:** a malicious script runs in the user's page. The refresh token cookie is `HttpOnly`, so scripts cannot read
  it, and access tokens expire after 10 minutes.
- **SQL injection:** input is executed as SQL. All queries go through Spring Data JPA, which sends values as
  parameters and never joins them into the SQL text.
- **Passwords:** stored only as BCrypt hashes.
- **Secrets:** read from environment variables, never committed.
