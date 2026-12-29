# Day 37 - Authentication and Authorization

## Project
Hospital OPD Management System

## Technologies
- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- JWT
- BCrypt

## Concepts Covered

1. Authentication and Authorization
2. Spring Security Filter Chain
3. SecurityFilterChain configuration
4. UserDetailsService
5. BCrypt password encoding
6. JWT-based authentication
7. Role-based authorization
8. CORS and CSRF configuration
9. Method-level security using `@EnableMethodSecurity`

## User Roles

| Role | Responsibility |
|---|---|
| ADMIN | Complete system management |
| DOCTOR | Consultation and prescription management |
| RECEPTIONIST | Patient and appointment management |
| PATIENT | Personal profile and appointment access |

## Implementation

The existing Hospital OPD backend uses database-backed user accounts, BCrypt password hashing, JWT authentication and role-based authorization.

Public registration creates PATIENT accounts by default. Staff accounts are managed separately.

## Backend Location

`HCL-PROJECT/Backend`

The backend implementation is maintained in the existing Hospital OPD project.

## Verification

JWT login and token generation have been tested previously.

## Assignment Status

Authentication and authorization implementation completed.