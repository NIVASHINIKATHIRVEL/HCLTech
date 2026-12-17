package com.example.booksapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BorrowRequest(
    @NotBlank(message = "Borrower name is required")
    @Size(max = 120, message = "Borrower name must be at most 120 characters")
    String borrowerName
) {
}
