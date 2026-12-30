# AI Usage – Day 39 Security Review

## Purpose
AI assistance was used to help review example Spring Security configurations and identify possible security weaknesses.

## Review approach
1. Read each configuration and identify its access rules.
2. Ask AI to explain potential security risks.
3. Independently verify each suggestion against Spring Security behavior and the application's JWT design.
4. Apply only relevant fixes.
5. Review the resulting configuration and test protected endpoints.

## Findings reviewed

| Area | AI suggestion / review point | Verification |
|---|---|---|
| `permitAll()` | Avoid permitting every endpoint. | Inspect request matchers; only authentication/health endpoints should be public where appropriate. |
| CSRF | Do not disable CSRF without considering how credentials are sent. | Check whether the API uses bearer tokens in the Authorization header or cookies/session authentication. |
| Secrets | Do not hard-code JWT keys. | Check source code and configuration; use environment/secret management. |
| JWT key strength | Use a cryptographically strong key. | Verify key length and the signing algorithm requirements. |
| Expiration | Set and validate token expiration. | Inspect JWT generation and parsing/validation logic. |
| Logging | Never log credentials or full tokens. | Inspect application logging statements. |
| Ownership | Enforce access to the authenticated user's own records. | Inspect service/controller authorization and test cross-user access. |

## Human verification
AI output is treated as a suggestion, not as authoritative security approval. Every recommendation must be checked against the actual project code and tested. The sample fixed configurations are illustrative and are not a drop-in replacement for the Hospital OPD security configuration.

## Project note
The Hospital OPD backend already uses Spring Security and JWT. Existing working configuration should not be replaced by sample code without reviewing the complete project requirements.

## Actual Project Verification

Reviewed Hospital OPD SecurityConfig.java and PatientPortalService.java.

Verified:
- Stateless JWT security.
- BCrypt password encoding.
- Role-based authorization.
- Patient-specific appointment retrieval.
- Appointment ownership validation before cancellation.
- HTTP 403 response for unauthorized cancellation.

AI review finding:
- Doctor-specific GET matchers should precede the broad doctor GET matcher.

Human verification:
- Compared AI findings with actual source code.
- Did not blindly apply AI-generated security configurations.
- Did not replace the working Hospital OPD SecurityConfig.java.