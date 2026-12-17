package com.example.books_api.model;

public record Book(
    Long id,
    String title,
    String author,
    String isbn,
    Long authorId
) {}