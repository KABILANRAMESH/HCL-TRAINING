# JWT Authentication Sequence Diagram

## Login and API Authentication Flow

```mermaid
sequenceDiagram
    actor User
    participant Client
    participant AuthController
    participant AuthService
    participant AuthenticationManager
    participant JwtService
    participant JwtAuthenticationFilter
    participant SpringSecurity
    participant API

    User->>Client: Enter email and password
    Client->>AuthController: POST /api/v1/auth/login
    AuthController->>AuthService: login(request)
    AuthService->>AuthenticationManager: Authenticate credentials
    AuthenticationManager-->>AuthService: Authentication successful
    AuthService->>JwtService: generateToken(user)
    JwtService-->>AuthService: Signed JWT
    AuthService-->>Client: Return JWT

    Client->>JwtAuthenticationFilter: Send API request with Bearer token
    JwtAuthenticationFilter->>JwtService: Validate JWT
    JwtService-->>JwtAuthenticationFilter: Token validation result
    JwtAuthenticationFilter->>SpringSecurity: Set authentication
    SpringSecurity->>API: Authorize request
    API-->>Client: Return API response
```

## Explanation

1. The user submits login credentials.
2. AuthController forwards the request to AuthService.
3. AuthService authenticates the user.
4. JwtService generates a signed JWT.
5. The client receives the token.
6. The client sends the token in the Authorization header.
7. JwtAuthenticationFilter validates the token.
8. Spring Security checks the user's authorization.
9. The API returns the requested response.

## Authorization Header

```http
Authorization: Bearer <JWT_TOKEN>
```

## Important

If the token is invalid, tampered with, or expired, authentication fails and protected API access is denied.