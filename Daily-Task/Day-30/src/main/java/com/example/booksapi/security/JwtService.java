package com.example.booksapi.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    public static final long ACCESS_TOKEN_SECONDS = 300;
    private static final Duration ACCESS_TOKEN_LIFETIME = Duration.ofMinutes(5);
    private static final Duration REFRESH_TOKEN_LIFETIME = Duration.ofDays(7);
    private final SecretKey signingKey;

    public JwtService(@Value("${app.jwt.secret}") String secret) {
        byte[] key = secret.getBytes(StandardCharsets.UTF_8);
        if (key.length < 32) {
            throw new IllegalArgumentException("JWT_SECRET must be at least 32 bytes");
        }
        signingKey = Keys.hmacShaKeyFor(key);
    }

    public IssuedToken createAccessToken(String username, String role) {
        return createToken(username, role, "access", ACCESS_TOKEN_LIFETIME);
    }

    public IssuedToken createRefreshToken(String username) {
        return createToken(username, null, "refresh", REFRESH_TOKEN_LIFETIME);
    }

    public Claims parse(String token) {
        return Jwts.parser()
            .verifyWith(signingKey)
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    private IssuedToken createToken(
            String username,
            String role,
            String type,
            Duration lifetime) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(lifetime);
        String tokenId = UUID.randomUUID().toString();

        var builder = Jwts.builder()
            .subject(username)
            .id(tokenId)
            .issuedAt(Date.from(now))
            .expiration(Date.from(expiresAt))
            .claim("type", type);
        if (role != null) {
            builder.claim("role", role);
        }

        String token = builder
            .signWith(signingKey, Jwts.SIG.HS256)
            .compact();
        return new IssuedToken(token, tokenId, expiresAt);
    }

    public record IssuedToken(String value, String tokenId, Instant expiresAt) {
    }
}
