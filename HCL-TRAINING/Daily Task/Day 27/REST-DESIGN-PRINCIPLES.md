# DAY 27 – REST DESIGN PRINCIPLES

## Project: Hospital OPD & Appointment Management System

### 1. Introduction

REST stands for Representational State Transfer. It is an architectural style used to design web APIs.

In my Hospital OPD project, I use REST APIs to connect the React frontend with the Spring Boot backend.

### 2. HTTP Methods

| Method | Project API | Purpose |
|---|---|---|
| GET | /api/v1/patients | Retrieve patients |
| GET | /api/v1/doctors | Retrieve doctors |
| GET | /api/v1/appointments | Retrieve appointments |
| POST | /api/v1/auth/login | User login |
| POST | /api/v1/auth/register | User registration |
| POST | /api/v1/appointments | Book appointment |
| PUT | Patient and Doctor update endpoints | Update records |
| PATCH | /api/v1/appointments/{id}/cancel | Cancel appointment |
| DELETE | Patient and Doctor delete endpoints | Delete records |

### 3. Resource Naming

My project uses resource-based URLs with plural nouns.

Examples:
- /api/v1/patients
- /api/v1/doctors
- /api/v1/appointments
- /api/v1/departments
- /api/v1/prescriptions

### 4. API Versioning

My project uses API versioning through the URL prefix:

/api/v1/

Example:

GET /api/v1/doctors

This identifies the first version of the API.

### 5. HTTP Status Codes

| Status Code | Meaning | Project Usage |
|---|---|---|
| 200 | OK | Successful data retrieval |
| 201 | Created | Successful resource creation |
| 204 | No Content | Successful operation without response body |
| 400 | Bad Request | Invalid request |
| 401 | Unauthorized | Invalid login or missing authentication |
| 403 | Forbidden | Insufficient permissions |
| 404 | Not Found | Resource not found |
| 409 | Conflict | Appointment slot conflict |
| 422 | Unprocessable Entity | Validation failure, if configured |
| 500 | Internal Server Error | Unexpected server error |

These are standard status-code meanings; individual endpoint responses should be checked in the implementation.

### 6. Idempotency

Idempotency means repeating the same request produces the same intended result.

Examples:
- GET requests do not modify data.
- PUT requests should produce the same final resource state when repeated.
- DELETE requests should leave a resource deleted after the first successful deletion.

### 7. Statelessness

My project uses JWT-based authentication.

The React frontend sends the JWT token with protected API requests using the Authorization header.

Example:

Authorization: Bearer <JWT_TOKEN>

The backend uses this token to authenticate requests.

### 8. HATEOAS

HATEOAS means providing links to related resources and possible actions in API responses.

Example (conceptual):

{
"appointmentId": 1,
"status": "BOOKED",
"links": {
"self": "/api/v1/appointments/1"
}
}

HATEOAS is included here as a REST concept. Its implementation in my project has not been verified.

### 9. Conclusion

My Hospital OPD project uses REST API principles with Spring Boot and React. It uses HTTP methods, resource-based URLs, API versioning and JWT authentication to manage patients, doctors and appointments.