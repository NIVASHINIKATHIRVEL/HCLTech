package com.example.books_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Book data returned by the API")
public record BookResponse(
    @Schema(example = "1") Long id,
    @Schema(example = "The Hobbit") String title,
    @Schema(example = "J. R. R. Tolkien") String author,
    @Schema(example = "978-0-547-92822-7") String isbn,
    @Schema(example = "1") Long authorId
) {
}
