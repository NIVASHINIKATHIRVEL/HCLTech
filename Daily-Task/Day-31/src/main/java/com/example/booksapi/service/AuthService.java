package com.example.booksapi.service;

import com.example.booksapi.dto.RegisterRequest;
import com.example.booksapi.dto.RegisterResponse;
import com.example.booksapi.dto.AuthTokenResponse;
import com.example.booksapi.entity.AppUser;
import com.example.booksapi.entity.RefreshToken;
import com.example.booksapi.entity.Role;
import com.example.booksapi.repository.AppUserRepository;
import com.example.booksapi.repository.RefreshTokenRepository;
import com.example.booksapi.security.JwtService;
import com.example.booksapi.security.JwtService.IssuedToken;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import java.time.Instant;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final AppUserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            AppUserRepository userRepository,
            RefreshTokenRepository refreshTokenRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already taken");
        }

        AppUser user = userRepository.save(new AppUser(
            request.username(),
            passwordEncoder.encode(request.password()),
            Role.USER));
        return new RegisterResponse(user.getUsername(), user.getRole());
    }

    @Transactional
    public AuthTokenResponse login(String username, String password) {
        try {
            authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(username, password));
        } catch (AuthenticationException exception) {
            throw unauthorized("Invalid username or password");
        }

        AppUser user = userRepository.findByUsername(username)
            .orElseThrow(() -> unauthorized("Invalid username or password"));
        return issueTokens(user);
    }

    @Transactional
    public AuthTokenResponse refresh(String rawRefreshToken) {
        RefreshToken current = findActiveRefreshToken(rawRefreshToken);
        current.revoke();

        AppUser user = userRepository.findByUsername(current.getUsername())
            .orElseThrow(() -> unauthorized("Invalid refresh token"));
        return issueTokens(user);
    }

    @Transactional
    public void logout(String rawRefreshToken) {
        findActiveRefreshToken(rawRefreshToken).revoke();
    }

    private AuthTokenResponse issueTokens(AppUser user) {
        IssuedToken accessToken = jwtService.createAccessToken(
            user.getUsername(), user.getRole().name());
        IssuedToken refreshToken = jwtService.createRefreshToken(user.getUsername());
        refreshTokenRepository.save(new RefreshToken(
            refreshToken.tokenId(),
            user.getUsername(),
            refreshToken.expiresAt()));

        return new AuthTokenResponse(
            accessToken.value(),
            refreshToken.value(),
            "Bearer",
            JwtService.ACCESS_TOKEN_SECONDS);
    }

    private RefreshToken findActiveRefreshToken(String rawToken) {
        Claims claims;
        try {
            claims = jwtService.parse(rawToken);
        } catch (JwtException | IllegalArgumentException exception) {
            throw unauthorized("Invalid or expired refresh token");
        }

        if (!"refresh".equals(claims.get("type", String.class))
                || claims.getId() == null
                || claims.getSubject() == null) {
            throw unauthorized("Invalid refresh token");
        }

        RefreshToken stored = refreshTokenRepository.findByTokenIdForUpdate(claims.getId())
            .orElseThrow(() -> unauthorized("Invalid refresh token"));
        if (stored.isRevoked()
                || !stored.getUsername().equals(claims.getSubject())
                || !stored.getExpiresAt().isAfter(Instant.now())) {
            throw unauthorized("Invalid or expired refresh token");
        }
        return stored;
    }

    private ResponseStatusException unauthorized(String message) {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, message);
    }
}
