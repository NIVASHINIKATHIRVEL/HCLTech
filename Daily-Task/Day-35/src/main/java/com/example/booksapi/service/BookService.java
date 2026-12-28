package com.example.booksapi.service;

import com.example.booksapi.model.Book;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Book> findAll() {
        return List.copyOf(books.values());
    }

    public Book findById(Long id) {
        return books.get(id);
    }

    public Book create(Book book) {
        long id = nextId.getAndIncrement();
        Book saved = new Book(id, book.title(), book.author());
        books.put(id, saved);
        return saved;
    }

    public Book update(Long id, Book book) {
        return books.computeIfPresent(
                id, (key, existing) -> new Book(id, book.title(), book.author()));
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }
}
