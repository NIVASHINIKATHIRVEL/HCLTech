package com.example.books_api.dto;

import com.example.books_api.validation.ValidIsbn;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Book information supplied when creating or replacing a book")
public record BookRequest(
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must be at most 200 characters")
    @Schema(description = "Book title", example = "The Hobbit")
    String title,

    @NotBlank(message = "Author name is required")
    @Size(max = 120, message = "Author name must be at most 120 characters")
    @Schema(description = "Author name", example = "J. R. R. Tolkien")
    String author,

    @NotBlank(message = "ISBN is required")
    @ValidIsbn
    @Schema(description = "Valid ISBN-10 or ISBN-13", example = "978-0-547-92822-7")
    String isbn
) {
}
