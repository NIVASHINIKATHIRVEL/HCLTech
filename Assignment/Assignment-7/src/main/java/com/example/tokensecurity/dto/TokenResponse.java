package com.example.tokensecurity.dto;

public record TokenResponse(String accessToken, String tokenType, long expiresIn) {
}
