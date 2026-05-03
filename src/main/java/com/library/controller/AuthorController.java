package com.library.controller;

import com.library.entity.Author;
import com.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller for Author-related HTTP endpoints.
 */
@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // ── READ: List all authors ────────────────────────────────────

    @GetMapping
    public String listAuthors(Model model) {
        List<Author> authors = authorService.getAllAuthors();
        model.addAttribute("authors", authors);
        model.addAttribute("pageTitle", "All Authors");
        return "authors/list";
    }

    // ── CREATE: Show form ─────────────────────────────────────────

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("pageTitle", "Add New Author");
        return "authors/form";
    }

    // ── CREATE: Handle form submission ────────────────────────────

    @PostMapping("/save")
    public String saveAuthor(@Valid @ModelAttribute("author") Author author,
                              BindingResult result,
                              Model model,
                              RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/form";
        }
        try {
            authorService.saveAuthor(author);
            redirectAttrs.addFlashAttribute("successMessage",
                    "Author '" + author.getFullName() + "' added successfully!");
            return "redirect:/authors";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/form";
        }
    }

    // ── UPDATE: Show edit form ────────────────────────────────────

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttrs) {
        try {
            Author author = authorService.getAuthorById(id);
            model.addAttribute("author", author);
            model.addAttribute("pageTitle", "Edit Author");
            return "authors/form";
        } catch (IllegalArgumentException ex) {
            redirectAttrs.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/authors";
        }
    }

    // ── UPDATE: Handle update submission ──────────────────────────

    @PostMapping("/update/{id}")
    public String updateAuthor(@PathVariable Long id,
                                @Valid @ModelAttribute("author") Author author,
                                BindingResult result,
                                Model model,
                                RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Author");
            return "authors/form";
        }
        try {
            authorService.updateAuthor(id, author);
            redirectAttrs.addFlashAttribute("successMessage",
                    "Author updated successfully!");
            return "redirect:/authors";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("pageTitle", "Edit Author");
            return "authors/form";
        }
    }

    // ── VIEW: Author detail ───────────────────────────────────────

    @GetMapping("/{id}")
    public String viewAuthor(@PathVariable Long id, Model model,
                             RedirectAttributes redirectAttrs) {
        try {
            Author author = authorService.getAuthorById(id);
            model.addAttribute("author", author);
            model.addAttribute("pageTitle", author.getFullName());
            return "authors/detail";
        } catch (IllegalArgumentException ex) {
            redirectAttrs.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/authors";
        }
    }

    // ── DELETE ────────────────────────────────────────────────────

    @PostMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        try {
            authorService.deleteAuthor(id);
            redirectAttrs.addFlashAttribute("successMessage", "Author deleted successfully.");
        } catch (Exception ex) {
            redirectAttrs.addFlashAttribute("errorMessage",
                    "Cannot delete author: they may still have books assigned.");
        }
        return "redirect:/authors";
    }
}
