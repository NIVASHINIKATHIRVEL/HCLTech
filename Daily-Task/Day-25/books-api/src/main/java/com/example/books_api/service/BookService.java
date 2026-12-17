package com.example.booksapi.service;

import com.example.booksapi.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public Book create(Book book) {
        Long id = nextId.getAndIncrement();
        Book newBook = new Book(id, book.title(), book.author());
        books.put(id, newBook);
        return newBook;
    }

    public List<Book> search(String title, String author) {
        List<Book> result = new ArrayList<>();

        for (Book book : books.values()) {
            boolean titleMatches = title == null ||
                book.title().toLowerCase().contains(title.toLowerCase());

            boolean authorMatches = author == null ||
                book.author().toLowerCase().contains(author.toLowerCase());

            if (titleMatches && authorMatches) {
                result.add(book);
            }
        }
        return result;
    }

    public Book findById(Long id) {
        return books.get(id);
    }

    public Book update(Long id, Book book) {
        return books.computeIfPresent(id, (key, oldBook) ->
            new Book(id, book.title(), book.author())
        );
    }

    public boolean delete(Long id) {
        return books.remove(id) != null;
    }
}