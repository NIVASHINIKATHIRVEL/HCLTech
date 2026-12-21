package com.example.booksapi.dto;

import com.example.booksapi.entity.Role;

public record RegisterResponse(String username, Role role) {
}
