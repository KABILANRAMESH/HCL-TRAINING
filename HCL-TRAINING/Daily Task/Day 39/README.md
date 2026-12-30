# Day 39 – AI Integration (Security)

**Project:** Hospital OPD & Appointment Management System  
**Technology:** Java, Spring Boot, Spring Security, JWT

## Objective
Review AI-generated Spring Security configurations, identify security flaws, verify recommendations, and document the fixes.

## Contents
- `configs/` – Three intentionally vulnerable sample configurations for the flaw-hunt exercise.
- `fixed-configs/` – Corrected illustrative versions.
- `FLAW-HUNT-REPORT.md` – Findings and remediation report.
- `AI-USAGE.md` – AI review and verification log.

## Important
These are practice examples created for this exercise. If your trainer supplied three specific configurations, use those files for the actual assessment and compare their flaws with this exercise. Do not replace your working Hospital OPD `SecurityConfig` with these examples.

## Main checks
1. Broad `permitAll()` rules
2. CSRF disabled without considering the authentication model
3. Hard-coded secrets
4. Weak JWT signing keys
5. Missing token expiration
6. Logging credentials or tokens
7. Missing resource ownership checks
