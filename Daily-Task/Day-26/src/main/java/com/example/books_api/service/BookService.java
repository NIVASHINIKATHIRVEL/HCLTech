package com.example.books_api.service;

import com.example.books_api.dto.BookPatchRequest;
import com.example.books_api.dto.BookRequest;
import com.example.books_api.model.Author;
import com.example.books_api.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final Map<Long, Author> authors = new ConcurrentHashMap<>();
    private final AtomicLong nextBookId = new AtomicLong(1);
    private final AtomicLong nextAuthorId = new AtomicLong(1);

    public Author createAuthor(String name) {
        long id = nextAuthorId.getAndIncrement();
        Author author = new Author(id, name);
        authors.put(id, author);
        return author;
    }

    public Author findAuthor(Long id) {
        return authors.get(id);
    }

    public Book create(BookRequest request, Long authorId) {
        requireAuthor(authorId);
        ensureIsbnAvailable(request.isbn(), null);

        long id = nextBookId.getAndIncrement();
        Book book = new Book(
            id,
            request.title(),
            request.author(),
            request.isbn(),
            authorId);
        books.put(id, book);
        return book;
    }

    public List<Book> search(String title, String author) {
        return books.values().stream()
            .filter(book -> title == null
                || book.title().toLowerCase().contains(title.toLowerCase()))
            .filter(book -> author == null
                || book.author().toLowerCase().contains(author.toLowerCase()))
            .toList();
    }

    public Book findById(Long id) {
        return books.get(id);
    }

    public Book update(Long id, BookRequest request) {
        Book existing = books.get(id);
        if (existing == null) {
            return null;
        }

        ensureIsbnAvailable(request.isbn(), id);
        Book updated = new Book(
            id,
            request.title(),
            request.author(),
            request.isbn(),
            existing.authorId());
        books.put(id, updated);
        return updated;
    }

    public Book patch(Long id, BookPatchRequest request) {
        Book existing = books.get(id);
        if (existing == null) {
            return null;
        }

        String title = request.title() == null ? existing.title() : request.title();
        String author = request.author() == null ? existing.author() : request.author();
        String isbn = request.isbn() == null ? existing.isbn() : request.isbn();
        ensureIsbnAvailable(isbn, id);

        Book updated = new Book(id, title, author, isbn, existing.authorId());
        books.put(id, updated);
        return updated;
    }

    public List<Book> getBooksByAuthor(Long authorId) {
        requireAuthor(authorId);
        return books.values().stream()
            .filter(book -> book.authorId().equals(authorId))
            .toList();
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }

    private void requireAuthor(Long authorId) {
        if (!authors.containsKey(authorId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found");
        }
    }

    private void ensureIsbnAvailable(String isbn, Long currentBookId) {
        boolean duplicate = books.values().stream()
            .anyMatch(book -> book.isbn().equalsIgnoreCase(isbn)
                && !book.id().equals(currentBookId));
        if (duplicate) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "A book with this ISBN already exists");
        }
    }
}
