package com.example.books_api.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.net.URI;
import java.util.List;

@Schema(description = "Problem Details response with optional request field errors")
public record ApiProblem(
    @Schema(example = "about:blank") URI type,
    @Schema(example = "Request validation failed") String title,
    @Schema(example = "400") Integer status,
    @Schema(example = "One or more fields contain invalid values.") String detail,
    @Schema(example = "http://localhost:8080/books") URI instance,
    List<FieldErrorDetail> fieldErrors
) {
}
