# Day 38 – JWT Authentication and API Testing

**Project:** Hospital OPD & Appointment Management System  
**Backend:** Spring Boot REST API  
**Base URL:** `http://localhost:8080`

## 1. User Login

**Method:** POST

**Endpoint:** `/api/v1/auth/login`

**Request Body:**

```json
{
  "email": "admin@hospital.com",
  "password": "your_password"
}
```

**Expected Response:** `200 OK`

The response contains the JWT access token and user details.

> Use your actual configured admin credentials. Do not commit real passwords or tokens to GitHub.

## 2. Login with Invalid Credentials

**Method:** POST

**Endpoint:** `/api/v1/auth/login`

**Request Body:**

```json
{
  "email": "admin@hospital.com",
  "password": "wrong_password"
}
```

**Expected Response:** `401 Unauthorized`

## 3. Get All Doctors

**Method:** GET

**Endpoint:** `/api/v1/doctors`

**Authorization:** Bearer Token

**Header:**

```http
Authorization: Bearer <JWT_ACCESS_TOKEN>
```

**Expected Response:** `200 OK`

Returns the available doctor details.

## 4. Get All Departments

**Method:** GET

**Endpoint:** `/api/v1/departments`

**Authorization:** Bearer Token

**Header:**

```http
Authorization: Bearer <JWT_ACCESS_TOKEN>
```

**Expected Response:** `200 OK` for an authenticated user if permitted by the configured security rules.

## 5. Get Patient Appointments

**Method:** GET

**Endpoint:** `/api/v1/patient-portal/appointments`

**Authorization:** Bearer Token

**Role:** PATIENT

**Expected Response:** `200 OK` for an authenticated patient.

Returns the logged-in patient's appointments.

## 6. Access API Without JWT

**Method:** GET

**Endpoint:** `/api/v1/doctors`

**Authorization:** No token

**Expected Response:** `401 Unauthorized`

## 7. Access API With Tampered JWT

**Method:** GET

**Endpoint:** `/api/v1/doctors`

**Header:**

```http
Authorization: Bearer <MODIFIED_JWT_TOKEN>
```

**Expected Response:** `401 Unauthorized`

The modified token should fail signature validation.

## 8. Access API With Expired JWT

**Method:** GET

**Endpoint:** `/api/v1/doctors`

**Header:**

```http
Authorization: Bearer <EXPIRED_JWT_TOKEN>
```

**Expected Response:** `401 Unauthorized`

Expired tokens should not authenticate the user.

## 9. JWT Testing Summary

| Test Case | Expected Result |
|---|---|
| Valid login | 200 OK |
| Invalid login | 401 Unauthorized |
| Get doctors with valid JWT | 200 OK |
| Get departments with valid JWT | 200 OK if role is permitted |
| Patient appointments with PATIENT JWT | 200 OK |
| Get doctors without JWT | 401 Unauthorized |
| Get doctors with tampered JWT | 401 Unauthorized |
| Get doctors with expired JWT | 401 Unauthorized |

## 10. Implementation Notes

- JWT authentication is implemented using Spring Security.
- `JwtAuthenticationFilter` extends `OncePerRequestFilter`.
- `JwtService` generates and validates JWT tokens.
- The application uses stateless session management.
- Existing access token expiry is 24 hours.
- Refresh token and logout revocation functionality are pending.

**Note:** These are sample requests and expected results. Record the actual HTTP status and response after executing each request in Postman.