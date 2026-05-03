package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pure unit tests for BookService using Mockito mocks.
 */
@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorService authorService;

    @InjectMocks
    private BookService bookService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("George", "Orwell", "British", "Dystopian novelist.");
        author.setId(1L);

        book = new Book("1984", "978-0-451-52493-5", "Dystopian Fiction", 1949, 12.99, author);
        book.setId(10L);
    }

    // ── saveBook ──────────────────────────────────────────────────

    @Test
    @DisplayName("saveBook: should save when ISBN is unique")
    void shouldSaveBookWhenIsbnIsUnique() {
        when(bookRepository.findByIsbn("978-0-451-52493-5")).thenReturn(Optional.empty());
        when(authorService.getAuthorById(1L)).thenReturn(author);
        when(bookRepository.save(book)).thenReturn(book);

        Book result = bookService.saveBook(book);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("1984");
        verify(bookRepository).save(book);
    }

    @Test
    @DisplayName("saveBook: should throw when ISBN already exists")
    void shouldThrowWhenDuplicateIsbn() {
        when(bookRepository.findByIsbn("978-0-451-52493-5")).thenReturn(Optional.of(book));

        assertThatThrownBy(() -> bookService.saveBook(book))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already exists");

        verify(bookRepository, never()).save(any());
    }

    // ── getBookById ───────────────────────────────────────────────

    @Test
    @DisplayName("getBookById: should return book when found")
    void shouldReturnBookById() {
        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));

        Book result = bookService.getBookById(10L);

        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getIsbn()).isEqualTo("978-0-451-52493-5");
    }

    @Test
    @DisplayName("getBookById: should throw when not found")
    void shouldThrowWhenBookNotFound() {
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.getBookById(999L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("not found");
    }

    // ── getAllBooks ───────────────────────────────────────────────

    @Test
    @DisplayName("getAllBooks: should return all books from repository")
    void shouldReturnAllBooks() {
        when(bookRepository.findAll()).thenReturn(List.of(book));

        List<Book> result = bookService.getAllBooks();

        assertThat(result).hasSize(1);
    }

    // ── getAllBooksWithAuthorDetails (INNER JOIN) ──────────────────

    @Test
    @DisplayName("getAllBooksWithAuthorDetails: should return DTO list from INNER JOIN query")
    void shouldReturnBooksWithAuthorDetails() {
        BookAuthorDTO dto = new BookAuthorDTO(10L, "1984", "978-0-451-52493-5",
                "Dystopian Fiction", 1949, 12.99, true,
                1L, "George", "Orwell", "British");
        when(bookRepository.findAllBooksWithAuthorDetails()).thenReturn(List.of(dto));

        List<BookAuthorDTO> result = bookService.getAllBooksWithAuthorDetails();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAuthorFullName()).isEqualTo("George Orwell");
        assertThat(result.get(0).getBookTitle()).isEqualTo("1984");
    }

    // ── updateBook ────────────────────────────────────────────────

    @Test
    @DisplayName("updateBook: should update fields without changing ISBN")
    void shouldUpdateBookFields() {
        Book updatedData = new Book("Nineteen Eighty-Four", "978-0-451-52493-5",
                "Classic Fiction", 1949, 15.99, author);
        updatedData.setInStock(false);

        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        when(authorService.getAuthorById(1L)).thenReturn(author);
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book result = bookService.updateBook(10L, updatedData);

        assertThat(result.getTitle()).isEqualTo("Nineteen Eighty-Four");
        assertThat(result.getGenre()).isEqualTo("Classic Fiction");
        assertThat(result.getPrice()).isEqualTo(15.99);
        assertThat(result.getInStock()).isFalse();
    }

    @Test
    @DisplayName("updateBook: should throw when new ISBN conflicts with existing book")
    void shouldThrowOnIsbnConflictDuringUpdate() {
        Book anotherBook = new Book("Animal Farm", "978-0-451-52634-2",
                "Satire", 1945, 8.99, author);
        anotherBook.setId(20L);

        Book updatedData = new Book("1984 Updated", "978-0-451-52634-2",  // conflicting ISBN
                "Dystopian Fiction", 1949, 12.99, author);

        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        when(bookRepository.findByIsbn("978-0-451-52634-2")).thenReturn(Optional.of(anotherBook));

        assertThatThrownBy(() -> bookService.updateBook(10L, updatedData))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already uses ISBN");
    }

    // ── deleteBook ────────────────────────────────────────────────

    @Test
    @DisplayName("deleteBook: should call repository delete")
    void shouldDeleteBook() {
        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        doNothing().when(bookRepository).delete(book);

        bookService.deleteBook(10L);

        verify(bookRepository).delete(book);
    }
}
