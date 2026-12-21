
# Assignment 7 - Spring Security and JWT Authentication

## Project Description
This project demonstrates authentication and authorization using Spring Security and JSON Web Tokens (JWT).

It implements login authentication, role-based authorization, access-token generation, refresh-token rotation and protected REST APIs.

## Technologies Used
- Java 25
- Spring Boot 4.2.0
- Spring Security
- JWT (HS256)
- Maven
- Postman

## Features
- User authentication with username and password.
- BCrypt password encryption.
- JWT access-token generation.
- JWT signature and expiry validation.
- Stateless session management.
- Role-based authorization (ADMIN and STUDENT).
- Public and protected REST APIs.
- Refresh-token expiry and rotation.

## Test Credentials

| Username | Password | Role |
|---|---|---|
| admin | Admin@123 | ADMIN |
| student | Student@123 | STUDENT |

## API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | /api/auth/login | Public |
| POST | /api/auth/refresh | Refresh Token |
| GET | /api/public/hello | Public |
| GET | /api/student/profile | STUDENT |
| GET | /api/admin/dashboard | ADMIN |

## How to Run

1. Open the project folder.
2. Run:

   ```bash
   mvn spring-boot:run
   ```

3. Application starts at:

   http://localhost:8080

## Documentation
- security-flow.md - Authentication and authorization flow.
- security-review.md - Security weaknesses and recommendations.

## Conclusion
This project demonstrates how Spring Security and JWT can be used to secure REST APIs with authentication, token validation and role-based access control.
