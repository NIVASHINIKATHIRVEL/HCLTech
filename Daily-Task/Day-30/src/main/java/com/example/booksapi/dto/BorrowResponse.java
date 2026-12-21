package com.example.booksapi.dto;

import java.time.Instant;

public record BorrowResponse(
    Long id,
    Long bookId,
    String borrowerName,
    Instant borrowedAt
) {
}
