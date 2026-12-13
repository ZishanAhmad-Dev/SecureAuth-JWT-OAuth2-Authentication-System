# SecureAuth – JWT & OAuth2 Authentication System

A reusable, stateless authentication and authorization backend built with **Spring Boot 4** and **Spring Security**.
It provides email/password login with **JWT access + refresh tokens**, **OAuth2 social login** (Google, GitHub),
role-based access control, and stores users and refresh tokens in **MySQL**. Plug it in front of any frontend
instead of building auth from scratch.

## Features

- **Register & login** with email and password (BCrypt-hashed)
- **JWT access tokens** (short-lived) and **refresh tokens** (long-lived, tracked in the DB by `jti`)
- **Refresh token in an HttpOnly cookie** (also accepted in the request body)
- **Logout** revokes the refresh token and clears the cookie
- **OAuth2 login** with Google and GitHub; users are created/linked automatically and redirected to the frontend
- **Role-based access control** (`ADMIN`, `GUEST`) via URL rules and `@PreAuthorize`
- **Stateless security**: no server sessions, JWT checked on every request by a custom filter
- **CORS** configured for a separate frontend (e.g. React/Vite on `localhost:5173`)
- **Global exception handling** with consistent JSON error responses
- **Swagger / OpenAPI** docs out of the box
- Profile-based configuration (`qa`, `prod`)

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.2, Spring Security, Spring Data JPA |
| Auth | JJWT 0.13, Spring OAuth2 Client |
| Database | MySQL 8 (Hibernate) |
| API docs | springdoc-openapi 2.8 (Swagger UI) |
| Utilities | Lombok, ModelMapper |
| Build | Maven (wrapper included) |

## Project Structure

```
src/main/java/.../SecureAuth
├── auth
│   ├── config        # SecurityConfig, JwtAuthenticationFilter, OAuth2SuccessHandler, AppConstants
│   ├── controllers   # AuthController, UserController
│   ├── entities      # User, Role, RefreshToken, Provider
│   ├── payload       # LoginRequest, TokenResponse, RefreshTokenRequest, UserDto, RoleDto
│   ├── repositories  # UserRepository, RoleRepository, RefreshTokenRepository
│   ├── services      # AuthService, UserService, JwtService, CookieService, CustomUserDetailService
│   └── helpers
├── config            # ProjectConfig, APIDocConfig
├── dtos              # ApiError, ErrorResponse
└── exceptions        # GlobalExceptionHandler, ResourceNotFoundException
```

## API Endpoints

### Auth – `/api/v1/auth` (public)

| Method | Endpoint | Description |
|---|---|---|
| POST | `/register` | Create a new user account |
| POST | `/login` | Log in; returns access + refresh token and sets the refresh cookie |
| POST | `/refresh` | Get a new access token using the refresh token (cookie or body) |
| POST | `/logout` | Revoke the refresh token and clear the cookie |

### Users – `/api/v1/users` (requires `ADMIN` role)

| Method | Endpoint | Description |
|---|---|---|
| POST | `/` | Create a user |
| GET | `/` | List all users |
| GET | `/{userId}` | Get a user by ID |
| GET | `/email/{email}` | Get a user by email |
| PUT | `/{userId}` | Update a user |
| DELETE | `/{userId}` | Delete a user |

### OAuth2

| Provider | Start login at |
|---|---|
| Google | `/oauth2/authorization/google` |
| GitHub | `/oauth2/authorization/github` |

After a successful OAuth2 login, the refresh token is set as a cookie and the user is redirected to
`FRONT_END_SUCCESS_REDIRECT`.

### Example

```bash
# Login
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"secret"}'

# Call a protected endpoint
curl http://localhost:8080/api/v1/users -H "Authorization: Bearer <accessToken>"
```

## Getting Started

### Prerequisites

- JDK 21
- MySQL 8 running locally (or a reachable MySQL server)
- Maven is optional; use the included wrapper (`mvnw` / `mvnw.cmd`)

### 1. Clone

```bash
git clone https://github.com/ZishanAhmad-Dev/SecureAuth-JWT-OAuth2-Authentication-System.git
cd SecureAuth-JWT-OAuth2-Authentication-System
```

### 2. Configure environment variables

| Variable | Description | Example |
|---|---|---|
| `DB_URL` | JDBC URL | `jdbc:mysql://localhost:3306/secureauth?createDatabaseIfNotExist=true` |
| `DB_USERNAME` | DB user | `root` |
| `DB_PASSWORD` | DB password | – |
| `JWT_SECRET` | Signing key (long random string, 64+ chars) | – |
| `JWT_ISSUER` | Token issuer | `secureauth` |
| `JWT_ACCESS_TTL_SECONDS` | Access token lifetime | `600` |
| `JWT_REFRESH_TTL_SECONDS` | Refresh token lifetime | `86400` |
| `GOOGLE_CLIENT_ID` / `GOOGLE_CLIENT_SECRET` | Google OAuth2 app credentials | – |
| `GITHUB_CLIENT_ID` / `GITHUB_CLIENT_SECRET` | GitHub OAuth2 app credentials | – |
| `FRONT_END_URL` | Allowed CORS origin(s), comma-separated | `http://localhost:5173` |
| `FRONT_END_SUCCESS_REDIRECT` | Redirect after OAuth2 success | `http://localhost:5173/oauth/success` |
| `FRONT_END_FAILURE_REDIRECT` | Redirect after OAuth2 failure | `http://localhost:5173/oauth/failure` |

OAuth2 redirect URI to register with Google/GitHub: `{baseUrl}/login/oauth2/code/{google|github}`

### 3. Run

```bash
# Linux / macOS
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod

# Windows (PowerShell)
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=prod"
```

Profiles: `qa` runs on port **8083** with local DB settings; `prod` runs on port **8080** and reads everything from
environment variables.

### 4. Explore the API

Swagger UI: `http://localhost:<port>/swagger-ui.html`

## Security Notes

- Never commit real secrets; supply them through environment variables.
- Always set your own `JWT_SECRET` in production.
- Use HTTPS in production so the `Secure` refresh cookie is sent.

## Author

**Zishan Ahmad**
