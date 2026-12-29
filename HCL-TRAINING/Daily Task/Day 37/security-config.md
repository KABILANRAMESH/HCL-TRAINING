# Security Configuration

## 1. Authentication

Authentication verifies the identity of a user using email and password.

The Hospital OPD application uses Spring Security and JWT authentication.

## 2. Authorization

Authorization determines which resources a logged-in user can access.

The application uses four roles:

- ADMIN
- DOCTOR
- RECEPTIONIST
- PATIENT

## 3. Password Encoding

BCryptPasswordEncoder is used to securely hash user passwords before saving them in the database.

## 4. UserDetailsService

CustomUserDetailsService retrieves user information from the database using the user's email.

## 5. SecurityFilterChain

SecurityConfig defines:
- Public registration and login endpoints.
- Protected API endpoints.
- Role-based access restrictions.
- JWT authentication filter.
- Stateless session management.

## 6. JWT Authentication

After successful login, the application generates a JWT token.

The client sends the token in the Authorization header using Bearer authentication.

## 7. CORS Configuration

CorsConfig allows requests from the frontend running at:

`http://localhost:5173`

It allows GET, POST, PUT, PATCH, DELETE and OPTIONS methods.

## 8. CSRF Configuration

CSRF protection is disabled because the backend uses stateless JWT authentication.

## 9. Method Security

`@EnableMethodSecurity` enables method-level authorization support in Spring Security.

## Conclusion

The existing Hospital OPD backend implements authentication and role-based authorization using Spring Security and JWT.