package com.library.controller;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.service.AuthorService;
import com.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller for Book-related HTTP endpoints.
 */
@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    @Autowired
    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    // ── READ: List all books (with INNER JOIN data) ───────────────

    @GetMapping
    public String listBooks(Model model) {
        List<BookAuthorDTO> books = bookService.getAllBooksWithAuthorDetails();
        model.addAttribute("books", books);
        model.addAttribute("pageTitle", "All Books");
        return "books/list";
    }

    // ── CREATE: Show form ─────────────────────────────────────────

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        model.addAttribute("pageTitle", "Add New Book");
        return "books/form";
    }

    // ── CREATE: Handle submission ─────────────────────────────────

    @PostMapping("/save")
    public String saveBook(@Valid @ModelAttribute("book") Book book,
                            BindingResult result,
                            Model model,
                            RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Add New Book");
            return "books/form";
        }
        try {
            bookService.saveBook(book);
            redirectAttrs.addFlashAttribute("successMessage",
                    "Book '" + book.getTitle() + "' added successfully!");
            return "redirect:/books";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Add New Book");
            return "books/form";
        }
    }

    // ── UPDATE: Show edit form ────────────────────────────────────

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttrs) {
        try {
            Book book = bookService.getBookById(id);
            model.addAttribute("book", book);
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            return "books/form";
        } catch (IllegalArgumentException ex) {
            redirectAttrs.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/books";
        }
    }

    // ── UPDATE: Handle update submission ──────────────────────────

    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id,
                              @Valid @ModelAttribute("book") Book book,
                              BindingResult result,
                              Model model,
                              RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            return "books/form";
        }
        try {
            bookService.updateBook(id, book);
            redirectAttrs.addFlashAttribute("successMessage",
                    "Book updated successfully!");
            return "redirect:/books";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("pageTitle", "Edit Book");
            return "books/form";
        }
    }

    // ── DELETE ────────────────────────────────────────────────────

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        try {
            bookService.deleteBook(id);
            redirectAttrs.addFlashAttribute("successMessage", "Book deleted successfully.");
        } catch (Exception ex) {
            redirectAttrs.addFlashAttribute("errorMessage", "Error deleting book: " + ex.getMessage());
        }
        return "redirect:/books";
    }
}
