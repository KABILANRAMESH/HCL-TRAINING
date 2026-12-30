# Day 39 – Security Flaw Hunt Report

> Practice report for the included sample configurations. Replace or supplement findings after reviewing the trainer's three configurations.

## Configuration 1

| Flaw | Risk | Fix |
|---|---|---|
| `anyRequest().permitAll()` | Every endpoint is public; authentication and authorization are bypassed. | Permit only explicitly public endpoints; require authentication for the rest. |
| CSRF disabled without context | Can expose cookie/session-authenticated browser flows to CSRF. | Decide based on the authentication mechanism. For stateless bearer-token APIs, disabling may be appropriate; otherwise retain/properly configure CSRF. |
| No stateless session policy | Session behavior is not explicitly aligned with JWT API design. | Configure `SessionCreationPolicy.STATELESS` for a stateless bearer-token API. |

## Configuration 2

| Flaw | Risk | Fix |
|---|---|---|
| Hard-coded JWT secret | Secret can leak through source control and builds. | Load a strong secret from environment/secret management. |
| Weak key (`secret123`) | Easier to guess or brute-force; may not meet algorithm key-strength requirements. | Use a cryptographically random key of the required strength. |
| Token has no expiration in the illustrated generation | Stolen token may remain usable indefinitely. | Set and validate an `exp` claim. |
| JWT secret/token logged | Credentials or bearer tokens in logs can be stolen. | Never log secrets, passwords, or complete tokens. |

## Configuration 3

| Flaw | Risk | Fix |
|---|---|---|
| CSRF disabled without checking cookie/session usage | Browser cookie-authenticated requests may be vulnerable to CSRF. | Assess the auth transport; retain CSRF protection where needed. |
| Missing ownership check in appointment lookup | Patient may access another patient's appointment by changing the ID (IDOR/BOLA). | Verify the resource belongs to the authenticated patient in the service layer; deny access otherwise. |

## Hospital OPD – Actual Project Security Review

### Existing Security Protections
- JWT authentication filter configured.
- Stateless session management enabled.
- BCrypt password encoder used.
- Role-based endpoint authorization configured.
- Method security enabled.
- Patient appointments retrieved using the authenticated patient's ID.
- Appointment cancellation checks patient ownership.
- Unauthorized cancellation returns HTTP 403.

### Findings Requiring Attention
1. Doctor-specific GET matchers appear after the broader doctor GET matcher. Move specific matchers before the broad matcher.
2. No `@PreAuthorize` or `@PostAuthorize` annotations were found.
3. CSRF is disabled. This is appropriate for stateless Bearer-token authentication, provided authentication is not cookie-based.

### Conclusion
The Hospital OPD project already implements several important security protections. Patient appointment ownership is checked during cancellation. Doctor matcher ordering requires correction.

## Verification checklist

- [ ] Confirm only intended endpoints are public.
- [ ] Confirm stateless session policy for bearer-token API.
- [ ] Confirm secrets are externalized and strong.
- [ ] Confirm JWT expiration is set and checked.
- [ ] Confirm tokens and credentials are not logged.
- [ ] Confirm ownership checks exist for patient-specific resources.
- [ ] Test unauthorized and cross-patient access.

## Conclusion

The sample configurations demonstrate common security mistakes. Fixes must be reviewed against the application's actual authentication mechanism, route mappings, and service-layer authorization rules before use.
