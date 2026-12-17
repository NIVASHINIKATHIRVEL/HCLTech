package com.example.booksapi.controller;

import com.example.booksapi.model.Book;
import com.example.booksapi.service.BookService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book book) {
        if (invalid(book)) {
            return ResponseEntity.badRequest().build();
        }

        Book saved = service.create(book);

        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(saved.id())
            .toUri();

        return ResponseEntity.created(location).body(saved);
    }

    @GetMapping
    public List<Book> getAll(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author) {
        return service.search(title, author);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        Book book = service.findById(id);

        if (book == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(
            @PathVariable Long id, @RequestBody Book book) {

        if (invalid(book)) {
            return ResponseEntity.badRequest().build();
        }

        Book updated = service.update(id, book);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!service.delete(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    private boolean invalid(Book book) {
        return book == null ||
            book.title() == null || book.title().isBlank() ||
            book.author() == null || book.author().isBlank();
    }
}