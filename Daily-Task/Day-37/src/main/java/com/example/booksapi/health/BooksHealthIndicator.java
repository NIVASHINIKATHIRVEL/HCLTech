package com.example.booksapi.health;

import com.example.booksapi.service.BookService;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class BooksHealthIndicator implements HealthIndicator {

    private final BookService bookService;

    public BooksHealthIndicator(BookService bookService) {
        this.bookService = bookService;
    }

    @Override
    public Health health() {
        return Health.up().withDetail("bookCount", bookService.findAll().size()).build();
    }
}
