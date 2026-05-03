package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for Author business logic.
 * Sits between the Controller and Repository layers.
 *
 * Note: getAllAuthors() uses a JOIN FETCH query so that the books collection
 * is eagerly loaded within the transaction, preventing LazyInitializationException
 * when JSPs access author.books.size().
 */
@Service
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;

    @Autowired
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // ── CREATE ────────────────────────────────────────────────────

    /**
     * Save a new author. Throws IllegalArgumentException if name already exists.
     */
    public Author saveAuthor(Author author) {
        Optional<Author> existing = authorRepository
                .findByFullName(author.getFirstName(), author.getLastName());
        if (existing.isPresent()) {
            throw new IllegalArgumentException(
                    "An author with the name '" + author.getFirstName() + " "
                    + author.getLastName() + "' already exists.");
        }
        return authorRepository.save(author);
    }

    // ── READ ──────────────────────────────────────────────────────

    /**
     * Returns all authors with their books eagerly loaded (JOIN FETCH).
     * Safe to call from controllers whose JSPs access author.books.size().
     */
    @Transactional(readOnly = true)
    public List<Author> getAllAuthors() {
        return authorRepository.findAllWithBooks();
    }

    @Transactional(readOnly = true)
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Author> searchByLastName(String keyword) {
        return authorRepository.findByLastNameContainingIgnoreCase(keyword);
    }

    @Transactional(readOnly = true)
    public List<Author> getAuthorsWithBooks() {
        return authorRepository.findAuthorsWithBooks();
    }

    // ── UPDATE ────────────────────────────────────────────────────

    /**
     * Update an existing author's details.
     */
    public Author updateAuthor(Long id, Author updatedAuthor) {
        Author existing = getAuthorById(id);
        existing.setFirstName(updatedAuthor.getFirstName());
        existing.setLastName(updatedAuthor.getLastName());
        existing.setNationality(updatedAuthor.getNationality());
        existing.setBio(updatedAuthor.getBio());
        return authorRepository.save(existing);
    }

    // ── DELETE (bonus) ────────────────────────────────────────────

    public void deleteAuthor(Long id) {
        Author author = getAuthorById(id);
        authorRepository.delete(author);
    }

    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        return authorRepository.existsById(id);
    }
}
