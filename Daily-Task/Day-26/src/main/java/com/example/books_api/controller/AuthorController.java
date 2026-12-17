package com.example.books_api.controller;

import com.example.books_api.model.Author;
import com.example.books_api.dto.BookResponse;
import com.example.books_api.mapper.BookMapper;
import com.example.books_api.service.BookService;
import com.example.books_api.exception.ApiProblem;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final BookService service;

    public AuthorController(BookService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create an author", description = "Creates an author record for use when adding books.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Author created"),
        @ApiResponse(responseCode = "400", description = "Author name is required",
            content = @Content(schema = @Schema(implementation = ApiProblem.class)))
    })
    public Author createAuthor(@RequestBody Author author) {

        if (author.name() == null || author.name().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Author name is required"
            );
        }

        return service.createAuthor(author.name());
    }

    @GetMapping("/{id}/books")
    @Operation(summary = "List books by author", description = "Returns book response DTOs for the specified author.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Books returned"),
        @ApiResponse(responseCode = "404", description = "Author not found",
            content = @Content(schema = @Schema(implementation = ApiProblem.class)))
    })
    public List<BookResponse> getBooksByAuthor(@PathVariable Long id) {

        Author author = service.findAuthor(id);

        if (author == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Author not found"
            );
        }

        return service.getBooksByAuthor(id).stream()
            .map(BookMapper::toResponse)
            .toList();
    }
}