
package com.example.assignment7.service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RefreshTokenService {

    private final ConcurrentHashMap<String, TokenData> tokens =
            new ConcurrentHashMap<>();

    private final SecureRandom random = new SecureRandom();

    @Value("${app.jwt.refresh-expiration}")
    private long expiration;

    public String createToken(String username) {

        byte[] bytes = new byte[32];
        random.nextBytes(bytes);

        String token = Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);

        tokens.put(token,
                new TokenData(username, Instant.now().plusMillis(expiration)));

        return token;
    }

    public String validateAndConsume(String token) {

        TokenData data = tokens.remove(token);

        if (data == null || Instant.now().isAfter(data.expiry())) {
            return null;
        }

        return data.username();
    }

    private record TokenData(String username, Instant expiry) {
    }
}
