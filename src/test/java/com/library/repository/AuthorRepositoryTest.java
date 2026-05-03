package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

/**
 * Unit / integration tests for AuthorRepository.
 * Uses @DataJpaTest which loads only JPA components (H2 in-memory DB).
 */
@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        savedAuthor = authorRepository.save(
                new Author("Jane", "Austen", "British", "Famous for Pride and Prejudice."));
    }

    // ── CRUD basic ────────────────────────────────────────────────

    @Test
    @DisplayName("Should save and retrieve author by ID")
    void shouldSaveAndFindById() {
        Optional<Author> found = authorRepository.findById(savedAuthor.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getFirstName()).isEqualTo("Jane");
        assertThat(found.get().getLastName()).isEqualTo("Austen");
    }

    @Test
    @DisplayName("Should return all authors")
    void shouldFindAllAuthors() {
        authorRepository.save(new Author("Leo", "Tolstoy", "Russian", "War and Peace author."));
        List<Author> authors = authorRepository.findAll();
        assertThat(authors).hasSize(2);
    }

    @Test
    @DisplayName("Should update author fields")
    void shouldUpdateAuthor() {
        savedAuthor.setNationality("English");
        Author updated = authorRepository.save(savedAuthor);
        assertThat(updated.getNationality()).isEqualTo("English");
    }

    @Test
    @DisplayName("Should delete author by ID")
    void shouldDeleteAuthor() {
        authorRepository.deleteById(savedAuthor.getId());
        assertThat(authorRepository.findById(savedAuthor.getId())).isEmpty();
    }

    // ── Custom queries ────────────────────────────────────────────

    @Test
    @DisplayName("Custom query: findByFullName should return correct author")
    void shouldFindByFullName() {
        Optional<Author> found = authorRepository.findByFullName("Jane", "Austen");
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(savedAuthor.getId());
    }

    @Test
    @DisplayName("Custom query: findByFullName should be case-insensitive")
    void shouldFindByFullNameCaseInsensitive() {
        Optional<Author> found = authorRepository.findByFullName("JANE", "austen");
        assertThat(found).isPresent();
    }

    @Test
    @DisplayName("Custom query: findByLastNameContainingIgnoreCase should work")
    void shouldSearchByLastName() {
        authorRepository.save(new Author("Charlotte", "Brontë", "British", "Jane Eyre author."));
        List<Author> results = authorRepository.findByLastNameContainingIgnoreCase("aust");
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getLastName()).isEqualTo("Austen");
    }

    @Test
    @DisplayName("Custom query: findAuthorsWithBooks should use INNER JOIN")
    void shouldFindAuthorsWithBooks() {
        // Save an author WITH a book
        Book b = new Book("Pride and Prejudice", "978-0-14-143951-8",
                "Classic Romance", 1813, 9.99, savedAuthor);
        bookRepository.save(b);

        // Save an author WITHOUT a book
        authorRepository.save(new Author("Unknown", "Author", "Unknown", "No books."));

        List<Author> authorsWithBooks = authorRepository.findAuthorsWithBooks();
        assertThat(authorsWithBooks).hasSize(1);
        assertThat(authorsWithBooks.get(0).getLastName()).isEqualTo("Austen");
    }

    @Test
    @DisplayName("findByNationalityIgnoreCase should filter by nationality")
    void shouldFindByNationality() {
        authorRepository.save(new Author("Leo", "Tolstoy", "Russian", "Bio."));
        List<Author> british = authorRepository.findByNationalityIgnoreCase("british");
        assertThat(british).hasSize(1);
        assertThat(british.get(0).getLastName()).isEqualTo("Austen");
    }
}
