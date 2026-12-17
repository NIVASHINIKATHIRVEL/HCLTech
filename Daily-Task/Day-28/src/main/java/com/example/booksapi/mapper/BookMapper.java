package com.example.booksapi.mapper;

import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.entity.Book;

public final class BookMapper {

    private BookMapper() {
    }

    public static BookResponse toResponse(Book book) {
        return new BookResponse(
            book.getId(),
            book.getTitle(),
            book.getIsbn(),
            book.getAuthor().getId(),
            book.getAuthor().getName(),
            book.getTotalCopies(),
            book.getAvailableCopies(),
            book.getVersion());
    }
}
