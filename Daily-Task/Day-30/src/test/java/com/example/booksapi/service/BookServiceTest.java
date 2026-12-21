package com.example.booksapi.service;

import com.example.booksapi.dto.BookUpdateRequest;
import com.example.booksapi.entity.Book;
import com.example.booksapi.repository.AuthorRepository;
import com.example.booksapi.repository.BookRepository;
import jakarta.persistence.Version;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class BookServiceTest {

    @Test
    void bookUsesJpaOptimisticVersioning() throws Exception {
        assertNotNull(Book.class.getDeclaredField("version").getAnnotation(Version.class));
    }

    @Test
    void rejectsUpdateWithStaleClientVersion() {
        BookRepository books = mock(BookRepository.class);
        AuthorRepository authors = mock(AuthorRepository.class);
        Book book = mock(Book.class);
        when(book.getVersion()).thenReturn(2L);
        when(books.findById(1L)).thenReturn(Optional.of(book));

        BookService service = new BookService(books, authors);
        BookUpdateRequest staleRequest = new BookUpdateRequest(
            "The Hobbit",
            "9780306406157",
            1L,
            2,
            1L);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> service.update(1L, staleRequest));

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
    }
}
