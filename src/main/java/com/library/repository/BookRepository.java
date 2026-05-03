package com.library.repository;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Book entity.
 * Includes a custom INNER JOIN query returning BookAuthorDTO.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * INNER JOIN query: fetches book and its author details together.
     * Returns a list of BookAuthorDTO — the custom DTO combining both tables.
     */
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.isbn, b.genre, b.publicationYear, b.price, b.inStock, " +
           "a.id, a.firstName, a.lastName, a.nationality) " +
           "FROM Book b INNER JOIN b.author a " +
           "ORDER BY a.lastName, b.title")
    List<BookAuthorDTO> findAllBooksWithAuthorDetails();

    /**
     * Find books by genre (case-insensitive).
     */
    List<Book> findByGenreIgnoreCase(String genre);

    /**
     * Find books by a specific author ID.
     */
    List<Book> findByAuthorId(Long authorId);

    /**
     * Check if a book with the given ISBN already exists (for integrity checking).
     */
    Optional<Book> findByIsbn(String isbn);

    /**
     * Search books by title containing keyword (case-insensitive).
     */
    List<Book> findByTitleContainingIgnoreCase(String keyword);

    /**
     * INNER JOIN filtered by genre.
     */
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.isbn, b.genre, b.publicationYear, b.price, b.inStock, " +
           "a.id, a.firstName, a.lastName, a.nationality) " +
           "FROM Book b INNER JOIN b.author a " +
           "WHERE LOWER(b.genre) = LOWER(:genre)")
    List<BookAuthorDTO> findBooksWithAuthorByGenre(@Param("genre") String genre);
}
