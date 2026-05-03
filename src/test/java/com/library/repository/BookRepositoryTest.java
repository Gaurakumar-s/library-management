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
 * Unit tests for BookRepository.
 */
@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();

        author = authorRepository.save(
                new Author("George", "Orwell", "British", "Dystopian novelist."));
        book = bookRepository.save(
                new Book("1984", "978-0-451-52493-5", "Dystopian Fiction", 1949, 12.99, author));
    }

    // ── Basic CRUD ────────────────────────────────────────────────

    @Test
    @DisplayName("Should save and retrieve book")
    void shouldSaveAndFindBook() {
        Optional<Book> found = bookRepository.findById(book.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("1984");
        assertThat(found.get().getIsbn()).isEqualTo("978-0-451-52493-5");
    }

    @Test
    @DisplayName("Should update book title and genre")
    void shouldUpdateBook() {
        book.setTitle("Nineteen Eighty-Four");
        book.setGenre("Classic Fiction");
        Book updated = bookRepository.save(book);
        assertThat(updated.getTitle()).isEqualTo("Nineteen Eighty-Four");
        assertThat(updated.getGenre()).isEqualTo("Classic Fiction");
    }

    @Test
    @DisplayName("Should delete book by ID")
    void shouldDeleteBook() {
        bookRepository.deleteById(book.getId());
        assertThat(bookRepository.findById(book.getId())).isEmpty();
    }

    // ── Custom queries ────────────────────────────────────────────

    @Test
    @DisplayName("Custom INNER JOIN query: findAllBooksWithAuthorDetails should combine data")
    void shouldFindAllBooksWithAuthorDetails() {
        List<BookAuthorDTO> results = bookRepository.findAllBooksWithAuthorDetails();

        assertThat(results).hasSize(1);
        BookAuthorDTO dto = results.get(0);
        assertThat(dto.getBookTitle()).isEqualTo("1984");
        assertThat(dto.getAuthorLastName()).isEqualTo("Orwell");
        assertThat(dto.getNationality()).isEqualTo("British");
        assertThat(dto.getGenre()).isEqualTo("Dystopian Fiction");
    }

    @Test
    @DisplayName("INNER JOIN DTO: getAuthorFullName convenience method works")
    void shouldReturnAuthorFullNameInDTO() {
        BookAuthorDTO dto = bookRepository.findAllBooksWithAuthorDetails().get(0);
        assertThat(dto.getAuthorFullName()).isEqualTo("George Orwell");
    }

    @Test
    @DisplayName("findByIsbn: should find book by ISBN")
    void shouldFindByIsbn() {
        Optional<Book> found = bookRepository.findByIsbn("978-0-451-52493-5");
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("findByIsbn: should return empty for unknown ISBN")
    void shouldReturnEmptyForUnknownIsbn() {
        Optional<Book> found = bookRepository.findByIsbn("000-0-000-00000-0");
        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("findByGenreIgnoreCase: should filter by genre")
    void shouldFindByGenre() {
        bookRepository.save(new Book("Animal Farm", "978-0-451-52634-2",
                "Political Satire", 1945, 8.99, author));
        List<Book> dystopian = bookRepository.findByGenreIgnoreCase("DYSTOPIAN FICTION");
        assertThat(dystopian).hasSize(1);
        assertThat(dystopian.get(0).getTitle()).isEqualTo("1984");
    }

    @Test
    @DisplayName("findByAuthorId: should return books for that author")
    void shouldFindByAuthorId() {
        bookRepository.save(new Book("Animal Farm", "978-0-451-52634-2",
                "Political Satire", 1945, 8.99, author));
        List<Book> books = bookRepository.findByAuthorId(author.getId());
        assertThat(books).hasSize(2);
    }

    @Test
    @DisplayName("findByTitleContainingIgnoreCase: partial title search works")
    void shouldSearchByTitle() {
        List<Book> found = bookRepository.findByTitleContainingIgnoreCase("nine");
        assertThat(found).isEmpty(); // "1984" doesn't contain "nine"

        List<Book> found2 = bookRepository.findByTitleContainingIgnoreCase("198");
        assertThat(found2).hasSize(1);
    }

    @Test
    @DisplayName("findBooksWithAuthorByGenre: INNER JOIN filtered by genre")
    void shouldFindBooksWithAuthorByGenre() {
        List<BookAuthorDTO> results =
                bookRepository.findBooksWithAuthorByGenre("Dystopian Fiction");
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getBookTitle()).isEqualTo("1984");
    }
}
