package com.example.booksapi.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.booksapi.model.Book;
import com.example.booksapi.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class BookControllerTest {

  private BookController controller;

  @BeforeEach
  void setUp() {
    controller = new BookController(new BookService());
  }

  @Test
  void createsAndListsBooks() {
    ResponseEntity<Book> response = controller.create(new Book(null, "Dune", "Frank Herbert"));

    assertEquals(HttpStatus.CREATED, response.getStatusCode());
    assertEquals("Dune", response.getBody().title());
    assertEquals(1, controller.getAll().size());
  }

  @Test
  void rejectsMissingOrInvalidBookFields() {
    assertEquals(HttpStatus.BAD_REQUEST, controller.create(null).getStatusCode());
    assertEquals(
        HttpStatus.BAD_REQUEST, controller.create(new Book(null, null, "Author")).getStatusCode());
    assertEquals(
        HttpStatus.BAD_REQUEST, controller.create(new Book(null, " ", "Author")).getStatusCode());
    assertEquals(
        HttpStatus.BAD_REQUEST, controller.create(new Book(null, "Title", null)).getStatusCode());
    assertEquals(
        HttpStatus.BAD_REQUEST, controller.create(new Book(null, "Title", " ")).getStatusCode());
  }

  @Test
  void looksUpExistingAndMissingBooks() {
    Book saved = controller.create(new Book(null, "Dune", "Frank Herbert")).getBody();

    assertEquals(HttpStatus.OK, controller.getById(saved.id()).getStatusCode());
    assertEquals(HttpStatus.NOT_FOUND, controller.getById(99L).getStatusCode());
  }

  @Test
  void updatesExistingBookAndRejectsInvalidOrMissingBook() {
    Book saved = controller.create(new Book(null, "Dune", "Frank Herbert")).getBody();

    ResponseEntity<Book> updated =
        controller.update(saved.id(), new Book(null, "Dune Messiah", "Frank Herbert"));

    assertEquals(HttpStatus.OK, updated.getStatusCode());
    assertEquals("Dune Messiah", updated.getBody().title());
    assertEquals(
        HttpStatus.BAD_REQUEST,
        controller.update(saved.id(), new Book(null, "", "Frank Herbert")).getStatusCode());
    assertEquals(
        HttpStatus.NOT_FOUND,
        controller.update(99L, new Book(null, "Title", "Author")).getStatusCode());
  }

  @Test
  void deletesExistingBookAndReportsMissingBook() {
    Book saved = controller.create(new Book(null, "Dune", "Frank Herbert")).getBody();

    assertEquals(HttpStatus.NO_CONTENT, controller.delete(saved.id()).getStatusCode());
    assertEquals(HttpStatus.NOT_FOUND, controller.delete(saved.id()).getStatusCode());
  }
}
