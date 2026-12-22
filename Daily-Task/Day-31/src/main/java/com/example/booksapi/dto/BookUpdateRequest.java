package com.example.booksapi.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record BookUpdateRequest(
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must be at most 200 characters")
    String title,

    @NotBlank(message = "ISBN is required")
    @Pattern(
        regexp = "^(?:[0-9]{9}[0-9Xx]|[0-9]{13})$",
        message = "ISBN must contain 10 or 13 characters")
    @Size(max = 17)
    String isbn,

    @NotNull(message = "Author ID is required")
    @Positive(message = "Author ID must be positive")
    Long authorId,

    @Min(value = 1, message = "At least one copy is required")
    @Max(value = 10000, message = "Copy count is too large")
    int totalCopies,

    @NotNull(message = "Version is required")
    @PositiveOrZero(message = "Version must be zero or greater")
    Long version
) {
}
