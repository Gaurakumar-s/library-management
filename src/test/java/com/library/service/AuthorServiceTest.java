package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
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
 * Pure unit tests for AuthorService using Mockito mocks.
 * No Spring context is loaded — fast and isolated.
 */
@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author sampleAuthor;

    @BeforeEach
    void setUp() {
        sampleAuthor = new Author("Jane", "Austen", "British", "Pride and Prejudice author.");
        sampleAuthor.setId(1L);
    }

    // ── saveAuthor ────────────────────────────────────────────────

    @Test
    @DisplayName("saveAuthor: should save when name is unique")
    void shouldSaveAuthorWhenNameIsUnique() {
        when(authorRepository.findByFullName("Jane", "Austen")).thenReturn(Optional.empty());
        when(authorRepository.save(sampleAuthor)).thenReturn(sampleAuthor);

        Author result = authorService.saveAuthor(sampleAuthor);

        assertThat(result).isNotNull();
        assertThat(result.getFullName()).isEqualTo("Jane Austen");
        verify(authorRepository, times(1)).save(sampleAuthor);
    }

    @Test
    @DisplayName("saveAuthor: should throw when name already exists")
    void shouldThrowWhenDuplicateName() {
        when(authorRepository.findByFullName("Jane", "Austen"))
                .thenReturn(Optional.of(sampleAuthor));

        assertThatThrownBy(() -> authorService.saveAuthor(sampleAuthor))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already exists");

        verify(authorRepository, never()).save(any());
    }

    // ── getAuthorById ─────────────────────────────────────────────

    @Test
    @DisplayName("getAuthorById: should return author when found")
    void shouldReturnAuthorById() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(sampleAuthor));

        Author result = authorService.getAuthorById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getLastName()).isEqualTo("Austen");
    }

    @Test
    @DisplayName("getAuthorById: should throw when not found")
    void shouldThrowWhenAuthorNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.getAuthorById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("not found");
    }

    // ── getAllAuthors ─────────────────────────────────────────────

    @Test
    @DisplayName("getAllAuthors: should return list from repository (via JOIN FETCH query)")
    void shouldReturnAllAuthors() {
        // getAllAuthors() now delegates to findAllWithBooks() for eager loading
        when(authorRepository.findAllWithBooks()).thenReturn(List.of(sampleAuthor));

        List<Author> result = authorService.getAllAuthors();

        assertThat(result).hasSize(1);
        verify(authorRepository).findAllWithBooks();
    }


    // ── updateAuthor ──────────────────────────────────────────────

    @Test
    @DisplayName("updateAuthor: should update fields correctly")
    void shouldUpdateAuthor() {
        Author updatedData = new Author("Jane", "Austen", "English", "Updated bio.");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(sampleAuthor));
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.updateAuthor(1L, updatedData);

        assertThat(result.getNationality()).isEqualTo("English");
        assertThat(result.getBio()).isEqualTo("Updated bio.");
        verify(authorRepository).save(any(Author.class));
    }

    // ── deleteAuthor ──────────────────────────────────────────────

    @Test
    @DisplayName("deleteAuthor: should call repository delete")
    void shouldDeleteAuthor() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(sampleAuthor));
        doNothing().when(authorRepository).delete(sampleAuthor);

        authorService.deleteAuthor(1L);

        verify(authorRepository).delete(sampleAuthor);
    }

    // ── searchByLastName ──────────────────────────────────────────

    @Test
    @DisplayName("searchByLastName: should delegate to repository")
    void shouldSearchByLastName() {
        when(authorRepository.findByLastNameContainingIgnoreCase("aus"))
                .thenReturn(List.of(sampleAuthor));

        List<Author> result = authorService.searchByLastName("aus");

        assertThat(result).hasSize(1);
    }
}
