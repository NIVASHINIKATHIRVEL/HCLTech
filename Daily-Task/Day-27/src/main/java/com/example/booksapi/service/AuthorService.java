package com.example.booksapi.service;

import com.example.booksapi.dto.AuthorRequest;
import com.example.booksapi.dto.AuthorResponse;
import com.example.booksapi.entity.Author;
import com.example.booksapi.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Transactional
    public AuthorResponse create(AuthorRequest request) {
        Author saved = authorRepository.save(new Author(request.name()));
        return new AuthorResponse(saved.getId(), saved.getName());
    }

    @Transactional(readOnly = true)
    public AuthorResponse findById(Long id) {
        Author author = authorRepository.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Author not found: " + id));
        return new AuthorResponse(author.getId(), author.getName());
    }
}
