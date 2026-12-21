package com.example.booksapi.security;

public record SecurityErrorResponse(int status, String error, String message) {
}
