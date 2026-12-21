package com.example.booksapi.service;

import com.example.booksapi.dto.BookRequest;
import com.example.booksapi.dto.BookResponse;
import com.example.booksapi.dto.BookUpdateRequest;
import com.example.booksapi.entity.Author;
import com.example.booksapi.entity.Book;
import com.example.booksapi.mapper.BookMapper;
import com.example.booksapi.repository.AuthorRepository;
import com.example.booksapi.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.NoSuchElementException;
import java.util.Objects;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(
            BookRepository bookRepository,
            AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional
    public BookResponse create(BookRequest request) {
        Author author = findAuthor(request.authorId());
        Book book = new Book(
            request.title(),
            request.isbn(),
            author,
            request.totalCopies());
        author.addBook(book);
        return BookMapper.toResponse(bookRepository.saveAndFlush(book));
    }

    @Transactional(readOnly = true)
    public Page<BookResponse> getAll(Pageable pageable) {
        return bookRepository.findAllWithAuthor(pageable)
            .map(BookMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<BookResponse> findByAuthor(String authorName, Pageable pageable) {
        return bookRepository.findByAuthor_NameContainingIgnoreCase(authorName, pageable)
            .map(BookMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<BookResponse> search(String term, Pageable pageable) {
        return bookRepository.search(term, pageable)
            .map(BookMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public BookResponse findById(Long id) {
        Book book = bookRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Book not found: " + id));
        return BookMapper.toResponse(book);
    }

    @Transactional
    public BookResponse update(Long id, BookUpdateRequest request) {
        Book book = bookRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Book not found: " + id));
        if (!Objects.equals(book.getVersion(), request.version())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Book was changed by another request; reload it and retry");
        }
        Author author = findAuthor(request.authorId());
        book.update(request.title(), request.isbn(), author, request.totalCopies());
        return BookMapper.toResponse(bookRepository.saveAndFlush(book));
    }

    @Transactional
    public void delete(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new NoSuchElementException("Book not found: " + id);
        }
        bookRepository.deleteById(id);
    }

    private Author findAuthor(Long id) {
        return authorRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Author not found: " + id));
    }
}
