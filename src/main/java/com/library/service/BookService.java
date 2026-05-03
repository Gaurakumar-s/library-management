package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for Book business logic.
 */
@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    @Autowired
    public BookService(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
    }

    // ── CREATE ────────────────────────────────────────────────────

    /**
     * Save a new book. Throws if ISBN already exists (data integrity).
     */
    public Book saveBook(Book book) {
        Optional<Book> existingByIsbn = bookRepository.findByIsbn(book.getIsbn());
        if (existingByIsbn.isPresent()) {
            throw new IllegalArgumentException(
                    "A book with ISBN '" + book.getIsbn() + "' already exists.");
        }
        // Ensure the author actually exists
        Author author = authorService.getAuthorById(book.getAuthor().getId());
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    // ── READ ──────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Book> getBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }

    @Transactional(readOnly = true)
    public List<Book> searchByTitle(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }

    /**
     * Custom INNER JOIN query — returns DTO with combined Book + Author data.
     */
    @Transactional(readOnly = true)
    public List<BookAuthorDTO> getAllBooksWithAuthorDetails() {
        return bookRepository.findAllBooksWithAuthorDetails();
    }

    @Transactional(readOnly = true)
    public List<BookAuthorDTO> getBooksByGenreWithAuthor(String genre) {
        return bookRepository.findBooksWithAuthorByGenre(genre);
    }

    // ── UPDATE ────────────────────────────────────────────────────

    /**
     * Update book details. Checks for ISBN uniqueness on change.
     */
    public Book updateBook(Long id, Book updatedBook) {
        Book existing = getBookById(id);

        // ISBN uniqueness check (only if ISBN changed)
        if (!existing.getIsbn().equals(updatedBook.getIsbn())) {
            bookRepository.findByIsbn(updatedBook.getIsbn()).ifPresent(b -> {
                throw new IllegalArgumentException(
                        "Another book already uses ISBN '" + updatedBook.getIsbn() + "'.");
            });
        }

        existing.setTitle(updatedBook.getTitle());
        existing.setIsbn(updatedBook.getIsbn());
        existing.setGenre(updatedBook.getGenre());
        existing.setPublicationYear(updatedBook.getPublicationYear());
        existing.setPrice(updatedBook.getPrice());
        existing.setInStock(updatedBook.getInStock());

        // Update author if changed
        if (updatedBook.getAuthor() != null && updatedBook.getAuthor().getId() != null) {
            Author author = authorService.getAuthorById(updatedBook.getAuthor().getId());
            existing.setAuthor(author);
        }

        return bookRepository.save(existing);
    }

    // ── DELETE (bonus) ────────────────────────────────────────────

    public void deleteBook(Long id) {
        Book book = getBookById(id);
        bookRepository.delete(book);
    }
}
