package com.example.tokensecurity.security;

public record SecurityErrorResponse(int status, String error, String message) {
}
