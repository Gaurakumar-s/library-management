package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Author entity.
 * Extends JpaRepository to get standard CRUD operations.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Find authors by nationality (case-insensitive).
     */
    List<Author> findByNationalityIgnoreCase(String nationality);

    /**
     * Find author by full name using custom JPQL query.
     */
    @Query("SELECT a FROM Author a WHERE LOWER(a.firstName) = LOWER(:firstName) " +
           "AND LOWER(a.lastName) = LOWER(:lastName)")
    Optional<Author> findByFullName(@Param("firstName") String firstName,
                                    @Param("lastName") String lastName);

    /**
     * Search authors by last name containing the given string (case-insensitive).
     */
    List<Author> findByLastNameContainingIgnoreCase(String keyword);

    /**
     * Find all authors who have at least one book — uses INNER JOIN.
     */
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b")
    List<Author> findAuthorsWithBooks();

    /**
     * Load all authors with their books eagerly using JOIN FETCH.
     * Prevents LazyInitializationException when JSP accesses author.books.size().
     */
    @Query("SELECT DISTINCT a FROM Author a LEFT JOIN FETCH a.books")
    List<Author> findAllWithBooks();
}
