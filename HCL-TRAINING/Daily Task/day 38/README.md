# Day 38 – JWT Authentication

**Date:** 30-12-2026  
**Project:** Hospital OPD & Appointment Management System  
**Technology:** Java, Spring Boot, Spring Security, JWT, PostgreSQL

## Objective

To understand and implement JWT-based authentication and authorization in a Spring Boot REST API.

## Topics Covered

- JWT structure: Header, Payload and Signature
- User login and JWT token generation
- Token validation
- Stateless authentication
- JWT authentication using OncePerRequestFilter
- Access token expiration
- Handling invalid, tampered and expired tokens
- Refresh token concepts
- Logout and token revocation concepts
- Ownership validation to prevent IDOR vulnerabilities

## Implementation

JWT authentication is implemented in the existing Hospital OPD backend.

**Important classes:**

- `JwtService`
- `JwtAuthenticationFilter`
- `AuthController`
- `AuthService`
- `SecurityConfig`

## Token Configuration

The existing access token expiry is 24 hours (86,400,000 milliseconds).

## Implementation Status

- Login and JWT generation: Implemented
- JWT validation: Implemented
- Stateless authentication: Implemented
- Tampered and expired token rejection: Implemented
- Refresh token: Pending
- Logout with token revocation: Pending
- Ownership checks: To be verified

## Conclusion

Implemented JWT-based authentication and authorization in the Hospital OPD Spring Boot application and documented the remaining authentication concepts.