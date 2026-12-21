
# Assignment 7 - Security Review Checklist

## Security Weaknesses and Missing Controls

1. **Hardcoded Credentials**
    - Hardcoded usernames and passwords should not be used in production.
    - Use a secure user database.

2. **Weak Secret Management**
    - JWT secrets should not be stored directly in application.properties.
    - Use environment variables or a secret manager.

3. **Missing HTTPS**
    - API communication should use HTTPS to protect tokens and credentials.

4. **No Account Lockout**
    - Repeated failed login attempts should be restricted.
    - Implement login rate limiting.

5. **In-Memory User Storage**
    - User information should be stored securely in a database.

6. **Refresh Token Storage**
    - Refresh tokens should be securely stored and revocable.
    - Implement token rotation and reuse detection.

7. **Missing Input Validation**
    - Validate username and password inputs.
    - Reject invalid or empty request data.

8. **Missing Audit Logging**
    - Record login failures, successful logins and unauthorized access attempts.

## Conclusion

Spring Security and JWT provide authentication and authorization.
Additional security controls are required before using the application in production.
