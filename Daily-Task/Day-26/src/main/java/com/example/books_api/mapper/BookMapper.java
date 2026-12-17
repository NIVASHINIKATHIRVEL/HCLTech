package com.example.books_api.mapper;

import com.example.books_api.dto.BookResponse;
import com.example.books_api.model.Book;

public final class BookMapper {

    private BookMapper() {
    }

    public static BookResponse toResponse(Book book) {
        return new BookResponse(
            book.id(),
            book.title(),
            book.author(),
            book.isbn(),
            book.authorId());
    }
}
