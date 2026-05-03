package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with 10 authors and 10 books on application startup.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) return; // Already seeded

        // ── 10 Authors ────────────────────────────────────────────
        Author a1 = authorRepository.save(new Author("George", "Orwell", "British",
                "Eric Arthur Blair, known by his pen name George Orwell, was an English novelist."));
        Author a2 = authorRepository.save(new Author("J.K.", "Rowling", "British",
                "Best known for the Harry Potter fantasy series."));
        Author a3 = authorRepository.save(new Author("Gabriel", "García Márquez", "Colombian",
                "Nobel Prize-winning author, father of magical realism."));
        Author a4 = authorRepository.save(new Author("Toni", "Morrison", "American",
                "Nobel Prize-winning author and editor, known for Beloved."));
        Author a5 = authorRepository.save(new Author("Haruki", "Murakami", "Japanese",
                "Internationally acclaimed author of surreal and literary fiction."));
        Author a6 = authorRepository.save(new Author("Chimamanda", "Adichie", "Nigerian",
                "Award-winning novelist and speaker, author of Americanah."));
        Author a7 = authorRepository.save(new Author("Leo", "Tolstoy", "Russian",
                "One of the greatest novelists of all time, known for War and Peace."));
        Author a8 = authorRepository.save(new Author("Jane", "Austen", "British",
                "Known for her wit and social commentary in Regency-era novels."));
        Author a9 = authorRepository.save(new Author("Fyodor", "Dostoevsky", "Russian",
                "Psychological novelist, author of Crime and Punishment."));
        Author a10 = authorRepository.save(new Author("Maya", "Angelou", "American",
                "Poet, memoirist, and civil rights activist."));

        // ── 10 Books ──────────────────────────────────────────────
        bookRepository.save(new Book("1984", "978-0-451-52493-5",
                "Dystopian Fiction", 1949, 12.99, a1));
        bookRepository.save(new Book("Harry Potter and the Philosopher's Stone",
                "978-0-7475-3269-9", "Fantasy", 1997, 14.99, a2));
        bookRepository.save(new Book("One Hundred Years of Solitude",
                "978-0-06-088328-7", "Magical Realism", 1967, 15.99, a3));
        bookRepository.save(new Book("Beloved",
                "978-1-4000-3341-6", "Historical Fiction", 1987, 13.99, a4));
        bookRepository.save(new Book("Norwegian Wood",
                "978-0-375-70402-7", "Literary Fiction", 1987, 13.49, a5));
        bookRepository.save(new Book("Americanah",
                "978-0-307-96212-0", "Contemporary Fiction", 2013, 14.49, a6));
        bookRepository.save(new Book("Anna Karenina",
                "978-0-14-303500-4", "Classic Fiction", 1877, 11.99, a7));
        bookRepository.save(new Book("Pride and Prejudice",
                "978-0-14-143951-8", "Classic Romance", 1813, 9.99, a8));
        bookRepository.save(new Book("Crime and Punishment",
                "978-0-14-310763-6", "Psychological Fiction", 1866, 11.49, a9));
        bookRepository.save(new Book("I Know Why the Caged Bird Sings",
                "978-0-345-51446-1", "Autobiography", 1969, 12.49, a10));

        System.out.println("✅ Database seeded with 10 authors and 10 books.");
    }
}
