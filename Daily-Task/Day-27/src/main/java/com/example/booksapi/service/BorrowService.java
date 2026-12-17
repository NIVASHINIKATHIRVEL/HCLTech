package com.example.booksapi.service;

import com.example.booksapi.dto.BorrowRequest;
import com.example.booksapi.dto.BorrowResponse;
import com.example.booksapi.entity.Book;
import com.example.booksapi.entity.BorrowRecord;
import com.example.booksapi.mapper.BorrowMapper;
import com.example.booksapi.repository.BookRepository;
import com.example.booksapi.repository.BorrowRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
public class BorrowService {

    private final BookRepository bookRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public BorrowService(
            BookRepository bookRepository,
            BorrowRecordRepository borrowRecordRepository) {
        this.bookRepository = bookRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    @Transactional
    public BorrowResponse borrow(Long bookId, BorrowRequest request) {
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new NoSuchElementException("Book not found: " + bookId));

        book.borrowCopy();
        Book updatedBook = bookRepository.saveAndFlush(book);

        BorrowRecord saved = borrowRecordRepository.saveAndFlush(
            new BorrowRecord(updatedBook, request.borrowerName()));
        return BorrowMapper.toResponse(saved);
    }
}
