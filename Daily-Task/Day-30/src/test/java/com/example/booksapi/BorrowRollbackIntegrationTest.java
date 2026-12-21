package com.example.booksapi;

import com.example.booksapi.dto.BorrowRequest;
import com.example.booksapi.entity.Author;
import com.example.booksapi.entity.Book;
import com.example.booksapi.repository.AuthorRepository;
import com.example.booksapi.repository.BookRepository;
import com.example.booksapi.repository.BorrowRecordRepository;
import com.example.booksapi.service.BorrowService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class BorrowRollbackIntegrationTest {

    @Autowired
    private BorrowService borrowService;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Test
    void failedBorrowRecordInsertRollsBackAvailableCopyUpdate() {
        long unique = Math.abs(System.nanoTime() % 1_000_000_000_000L);
        Author author = authorRepository.saveAndFlush(
            new Author("Rollback test " + unique));
        Book book = bookRepository.saveAndFlush(
            new Book(
                "Rollback test",
                String.format("%013d", unique),
                author,
                1));
        long borrowCount = borrowRecordRepository.count();

        try {
            assertThrows(
                DataIntegrityViolationException.class,
                () -> borrowService.borrow(
                    book.getId(),
                    new BorrowRequest("x".repeat(121))));

            Book unchanged = bookRepository.findById(book.getId()).orElseThrow();
            assertEquals(1, unchanged.getAvailableCopies());
            assertEquals(borrowCount, borrowRecordRepository.count());
        } finally {
            bookRepository.deleteById(book.getId());
            authorRepository.deleteById(author.getId());
        }
    }
}
