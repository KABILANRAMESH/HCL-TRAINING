
package com.hospital.opd.security;

public record AuthResponse(
        String token,
        String email,
        String role
) {
}
