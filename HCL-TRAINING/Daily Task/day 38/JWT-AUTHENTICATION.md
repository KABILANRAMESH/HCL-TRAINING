# JWT Authentication – Hospital OPD System

## 1. What is JWT?

JWT (JSON Web Token) is a compact token used to securely transmit information between a client and server.

After successful login, the server generates a JWT and sends it to the client. The client sends this token with subsequent API requests.

## 2. JWT Structure

A JWT contains three parts:

1. **Header** – Contains the token type and signing algorithm.
2. **Payload** – Contains claims such as username and expiration.
3. **Signature** – Verifies that the token has not been modified.

**Format:**

`Header.Payload.Signature`

## 3. Login Process

1. The user enters email and password.
2. The AuthController receives the login request.
3. AuthService authenticates the credentials.
4. JwtService generates a signed JWT.
5. The token is returned to the user.

## 4. JWT Validation

The `JwtAuthenticationFilter` extends `OncePerRequestFilter`.

For every incoming request:

1. It checks the Authorization header.
2. It extracts the Bearer token.
3. It extracts the username from the token.
4. It loads the user details.
5. It validates the token.
6. It sets the authentication in the Spring Security context.

## 5. Stateless Authentication

The application uses stateless session management.

The server does not maintain an HTTP session for authentication. Each protected API request must carry a valid JWT.

## 6. Token Expiration

The existing access token expiration is configured as **24 hours (86,400,000 milliseconds)**.

Expired tokens are rejected during validation.

## 7. Invalid and Tampered Tokens

JWT signature verification ensures that modified tokens are rejected.

Invalid, tampered and expired tokens cannot authenticate users.

## 8. Refresh Tokens

A refresh token can be used to obtain a new access token after the access token expires.

Refresh token functionality is not currently implemented in the Hospital OPD project.

## 9. Logout and Token Revocation

In a stateless JWT system, logout requires additional handling to revoke or invalidate a token before its natural expiry.

A token revocation list or refresh-token storage can be used.

This functionality is not currently implemented.

## 10. IDOR Prevention

IDOR (Insecure Direct Object Reference) occurs when a user accesses another user's data by changing an identifier.

Ownership validation should ensure that patients can access only their own appointments, prescriptions, bills and medical records.

## Conclusion

JWT provides secure, stateless authentication for the Hospital OPD REST API using Spring Security and token validation.