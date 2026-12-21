
# Assignment 7 - JWT Security Flow

## Login and Authentication Flow

1. User sends username and password.
2. Spring Security AuthenticationManager validates credentials.
3. PasswordEncoder checks the BCrypt password.
4. If credentials are valid, JwtService generates a JWT access token.
5. RefreshTokenService generates a refresh token.
6. Both tokens are returned to the user.

## Protected API Request Flow

1. Client sends an API request with a Bearer JWT.
2. Spring Security extracts the JWT.
3. JwtDecoder validates the token signature and expiry.
4. JwtAuthenticationConverter reads the user's roles.
5. SecurityFilterChain checks the required role.
6. If authorized, the API returns the response.
7. Otherwise, access is denied.

## Flow Diagram

```mermaid
flowchart TD
    A[User Login] --> B[AuthenticationManager]
    B --> C{Credentials Valid?}
    C -->|No| D[401 Unauthorized]
    C -->|Yes| E[Generate JWT Access Token]
    E --> F[Generate Refresh Token]
    F --> G[Return Tokens to Client]
    G --> H[Request Protected API]
    H --> I[Validate JWT Signature and Expiry]
    I --> J{Valid Token?}
    J -->|No| K[401 Unauthorized]
    J -->|Yes| L[Check User Role]
    L --> M{Authorized?}
    M -->|No| N[403 Forbidden]
    M -->|Yes| O[Allow API Access]
```
