package com.example.booksapi.repository;

import com.example.booksapi.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Long> {

    @EntityGraph(attributePaths = "author")
    Page<Book> findByAuthor_NameContainingIgnoreCase(String authorName, Pageable pageable);

    @Query(
        value = "select b from Book b join fetch b.author " +
            "where lower(b.title) like lower(concat('%', :term, '%')) " +
            "or lower(b.author.name) like lower(concat('%', :term, '%'))",
        countQuery = "select count(b) from Book b " +
            "where lower(b.title) like lower(concat('%', :term, '%')) " +
            "or lower(b.author.name) like lower(concat('%', :term, '%'))")
    Page<Book> search(@Param("term") String term, Pageable pageable);

    @Query(
        value = "select b from Book b join fetch b.author",
        countQuery = "select count(b) from Book b")
    Page<Book> findAllWithAuthor(Pageable pageable);
}
