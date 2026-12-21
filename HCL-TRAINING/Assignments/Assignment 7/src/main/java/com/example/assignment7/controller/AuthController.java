
package com.example.assignment7.controller;

import com.example.assignment7.service.JwtService;
import com.example.assignment7.service.RefreshTokenService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final UserDetailsService userDetailsService;

    @Value("${app.jwt.expiration}")
    private long expiration;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            RefreshTokenService refreshTokenService,
            UserDetailsService userDetailsService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        String accessToken = jwtService.generateToken(authentication);
        String refreshToken =
                refreshTokenService.createToken(authentication.getName());

        return new AuthResponse(
                accessToken, refreshToken, "Bearer", expiration / 1000
        );
    }

    @PostMapping("/refresh")
    public RefreshResponse refresh(@RequestBody RefreshRequest request) {

        String username = refreshTokenService.validateAndConsume(
                request.getRefreshToken()
        );

        if (username == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid or expired refresh token"
            );
        }

        UserDetails user = userDetailsService.loadUserByUsername(username);

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        user, null, user.getAuthorities()
                );

        String newAccessToken = jwtService.generateToken(authentication);
        String newRefreshToken = refreshTokenService.createToken(username);

        return new RefreshResponse(
                newAccessToken,
                newRefreshToken,
                "Bearer",
                expiration / 1000
        );
    }
}
