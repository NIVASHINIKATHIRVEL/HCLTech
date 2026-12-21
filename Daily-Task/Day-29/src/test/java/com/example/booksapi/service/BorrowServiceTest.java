package com.example.booksapi.service;

import com.example.booksapi.dto.BorrowRequest;
import com.example.booksapi.entity.Author;
import com.example.booksapi.entity.Book;
import com.example.booksapi.entity.BorrowRecord;
import com.example.booksapi.repository.BookRepository;
import com.example.booksapi.repository.BorrowRecordRepository;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BorrowServiceTest {

    @Test
    void borrowDecrementsAvailableCopiesAndWritesBorrowRecord() {
        BookRepository books = mock(BookRepository.class);
        BorrowRecordRepository borrows = mock(BorrowRecordRepository.class);
        Book book = new Book("The Hobbit", "9780306406157", new Author("Tolkien"), 2);
        BorrowRecord record = new BorrowRecord(book, "Asha");

        when(books.findById(1L)).thenReturn(Optional.of(book));
        when(books.saveAndFlush(book)).thenReturn(book);
        when(borrows.saveAndFlush(any(BorrowRecord.class))).thenReturn(record);

        BorrowService service = new BorrowService(books, borrows);
        service.borrow(1L, new BorrowRequest("Asha"));

        assertEquals(1, book.getAvailableCopies());
        verify(books).saveAndFlush(book);
        verify(borrows).saveAndFlush(any(BorrowRecord.class));
    }

    @Test
    void borrowFailurePropagatesSoTransactionCanRollBack() {
        BookRepository books = mock(BookRepository.class);
        BorrowRecordRepository borrows = mock(BorrowRecordRepository.class);
        Book book = new Book("The Hobbit", "9780306406157", new Author("Tolkien"), 1);

        when(books.findById(1L)).thenReturn(Optional.of(book));
        when(books.saveAndFlush(book)).thenReturn(book);
        when(borrows.saveAndFlush(any(BorrowRecord.class)))
            .thenThrow(new DataIntegrityViolationException("simulated insert failure"));

        BorrowService service = new BorrowService(books, borrows);

        assertThrows(
            DataIntegrityViolationException.class,
            () -> service.borrow(1L, new BorrowRequest("Asha")));
        verify(books).saveAndFlush(book);
    }

    @Test
    void rejectsBorrowWhenNoCopiesRemain() {
        BookRepository books = mock(BookRepository.class);
        BorrowRecordRepository borrows = mock(BorrowRecordRepository.class);
        Book book = new Book("The Hobbit", "9780306406157", new Author("Tolkien"), 1);
        book.borrowCopy();
        when(books.findById(1L)).thenReturn(Optional.of(book));

        BorrowService service = new BorrowService(books, borrows);

        assertThrows(
            IllegalStateException.class,
            () -> service.borrow(1L, new BorrowRequest("Asha")));
        verify(books, never()).saveAndFlush(any(Book.class));
        verify(borrows, never()).saveAndFlush(any(BorrowRecord.class));
    }

    @Test
    void borrowMethodIsTransactional() throws Exception {
        assertTrue(
            BorrowService.class
                .getMethod("borrow", Long.class, BorrowRequest.class)
                .isAnnotationPresent(Transactional.class));
    }
}
