package com.example.books_api.dto;

import com.example.books_api.validation.ValidIsbn;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Optional fields to update on an existing book")
public record BookPatchRequest(
    @Size(max = 200, message = "Title must be at most 200 characters")
    @Pattern(regexp = ".*\\S.*", message = "Title must not be blank")
    @Schema(example = "The Hobbit: Illustrated Edition")
    String title,

    @Size(max = 120, message = "Author name must be at most 120 characters")
    @Pattern(regexp = ".*\\S.*", message = "Author name must not be blank")
    @Schema(example = "J. R. R. Tolkien")
    String author,

    @Pattern(regexp = ".*\\S.*", message = "ISBN must not be blank")
    @ValidIsbn
    @Schema(example = "978-0-547-92822-7")
    String isbn
) {}
