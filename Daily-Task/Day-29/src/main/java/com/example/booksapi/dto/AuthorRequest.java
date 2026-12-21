package com.example.booksapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(
    @NotBlank(message = "Author name is required")
    @Size(max = 120, message = "Author name must be at most 120 characters")
    String name
) {
}
