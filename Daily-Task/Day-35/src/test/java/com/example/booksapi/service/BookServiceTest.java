package com.example.booksapi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.booksapi.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookServiceTest {

    private BookService service;

    @BeforeEach
    void setUp() {
        service = new BookService();
    }

    @Test
    void createsBookWithAnIdAndReturnsItInList() {
        Book created = service.create(new Book(null, "Dune", "Frank Herbert"));

        assertEquals(1L, created.id());
        assertEquals("Dune", service.findById(created.id()).title());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void findsNoBookWhenIdDoesNotExist() {
        assertNull(service.findById(99L));
    }

    @Test
    void updatesExistingBookAndLeavesMissingBookAbsent() {
        Book created = service.create(new Book(null, "Dune", "Frank Herbert"));
        Book updated = service.update(created.id(), new Book(null, "Dune Messiah", "Frank Herbert"));

        assertEquals("Dune Messiah", updated.title());
        assertNull(service.update(99L, new Book(null, "Missing", "Author")));
        assertEquals(1, service.findAll().size());
    }

    @Test
    void deletesExistingBookAndReturnsFalseForMissingBook() {
        Book created = service.create(new Book(null, "Dune", "Frank Herbert"));

        assertTrue(service.delete(created.id()));
        assertFalse(service.delete(created.id()));
        assertTrue(service.findAll().isEmpty());
    }
}
