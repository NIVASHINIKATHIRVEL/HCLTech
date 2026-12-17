package com.example.books_api.exception;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Validation error associated with one request field")
public record FieldErrorDetail(
    @Schema(example = "isbn") String field,
    @Schema(example = "ISBN must be a valid ISBN-10 or ISBN-13") String message
) {
}
