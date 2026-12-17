package com.example.books_api.controller;

import com.example.books_api.dto.BookPatchRequest;
import com.example.books_api.dto.BookRequest;
import com.example.books_api.dto.BookResponse;
import com.example.books_api.exception.ApiProblem;
import com.example.books_api.mapper.BookMapper;
import com.example.books_api.model.Book;
import com.example.books_api.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/books")
@Tag(name = "Books", description = "Create, search, update, and delete books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Create a book", description = "Creates a book linked to an existing author.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Book created",
            content = @Content(schema = @Schema(implementation = BookResponse.class))),
        @ApiResponse(responseCode = "400", description = "Invalid request or ISBN",
            content = @Content(schema = @Schema(implementation = ApiProblem.class),
                examples = @ExampleObject(value = """
                    {"type":"about:blank","title":"Request validation failed","status":400,
                    "detail":"One or more fields contain invalid values.",
                    "instance":"http://localhost:8080/books",
                    "fieldErrors":[{"field":"isbn","message":"ISBN must be a valid ISBN-10 or ISBN-13"}]}
                    """))),
        @ApiResponse(responseCode = "404", description = "Author not found",
            content = @Content(schema = @Schema(implementation = ApiProblem.class))),
        @ApiResponse(responseCode = "409", description = "ISBN already exists",
            content = @Content(schema = @Schema(implementation = ApiProblem.class)))
    })
    public ResponseEntity<BookResponse> create(
            @Valid @RequestBody BookRequest request,
            @Parameter(description = "Existing author identifier", example = "1")
            @RequestParam Long authorId) {

        Book saved = service.create(request, authorId);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(saved.id())
            .toUri();
        return ResponseEntity.created(location).body(BookMapper.toResponse(saved));
    }

    @GetMapping
    @Operation(summary = "List books", description = "Optionally filter books by title or author name.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Books returned"),
        @ApiResponse(responseCode = "400", description = "Malformed query parameters",
            content = @Content(schema = @Schema(implementation = ApiProblem.class)))
    })
    public List<BookResponse> getAll(
            @Parameter(description = "Case-insensitive title filter", example = "hobbit")
            @RequestParam(required = false) String title,
            @Parameter(description = "Case-insensitive author filter", example = "Tolkien")
            @RequestParam(required = false) String author) {
        return service.search(title, author).stream()
            .map(BookMapper::toResponse)
            .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a book by ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Book returned"),
        @ApiResponse(responseCode = "404", description = "Book not found",
            content = @Content(schema = @Schema(implementation = ApiProblem.class)))
    })
    public BookResponse getById(@PathVariable Long id) {
        Book book = service.findById(id);
        if (book == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }
        return BookMapper.toResponse(book);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Replace a book")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Book updated"),
        @ApiResponse(responseCode = "400", description = "Invalid request",
            content = @Content(schema = @Schema(implementation = ApiProblem.class))),
        @ApiResponse(responseCode = "404", description = "Book not found",
            content = @Content(schema = @Schema(implementation = ApiProblem.class))),
        @ApiResponse(responseCode = "409", description = "ISBN already exists",
            content = @Content(schema = @Schema(implementation = ApiProblem.class)))
    })
    public BookResponse update(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {
        Book updated = service.update(id, request);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }
        return BookMapper.toResponse(updated);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Partially update a book")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Book updated"),
        @ApiResponse(responseCode = "400", description = "Invalid or empty update",
            content = @Content(schema = @Schema(implementation = ApiProblem.class))),
        @ApiResponse(responseCode = "404", description = "Book not found",
            content = @Content(schema = @Schema(implementation = ApiProblem.class)))
    })
    public BookResponse patch(
            @PathVariable Long id,
            @Valid @RequestBody BookPatchRequest request) {
        if (request.title() == null
                && request.author() == null
                && request.isbn() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "At least one field must be provided");
        }

        Book updated = service.patch(id, request);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }
        return BookMapper.toResponse(updated);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a book")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Book deleted"),
        @ApiResponse(responseCode = "404", description = "Book not found",
            content = @Content(schema = @Schema(implementation = ApiProblem.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!service.delete(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }
        return ResponseEntity.noContent().build();
    }
}
