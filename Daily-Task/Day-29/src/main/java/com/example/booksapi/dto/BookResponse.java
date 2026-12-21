package com.example.booksapi.dto;

public record BookResponse(
    Long id,
    String title,
    String isbn,
    Long authorId,
    String authorName,
    int totalCopies,
    int availableCopies,
    Long version
) {
}
