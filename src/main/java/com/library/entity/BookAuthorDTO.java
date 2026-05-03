package com.library.entity;

/**
 * Data Transfer Object used for the custom INNER JOIN query result.
 * Combines fields from both Book and Author tables.
 */
public class BookAuthorDTO {

    private Long bookId;
    private String bookTitle;
    private String isbn;
    private String genre;
    private Integer publicationYear;
    private Double price;
    private Boolean inStock;
    private Long authorId;
    private String authorFirstName;
    private String authorLastName;
    private String nationality;

    // Constructor matching the JPQL constructor expression
    public BookAuthorDTO(Long bookId, String bookTitle, String isbn, String genre,
                         Integer publicationYear, Double price, Boolean inStock,
                         Long authorId, String authorFirstName, String authorLastName,
                         String nationality) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.isbn = isbn;
        this.genre = genre;
        this.publicationYear = publicationYear;
        this.price = price;
        this.inStock = inStock;
        this.authorId = authorId;
        this.authorFirstName = authorFirstName;
        this.authorLastName = authorLastName;
        this.nationality = nationality;
    }

    // Convenience
    public String getAuthorFullName() { return authorFirstName + " " + authorLastName; }

    // ── Getters & Setters ─────────────────────────────────────────
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public Integer getPublicationYear() { return publicationYear; }
    public void setPublicationYear(Integer publicationYear) { this.publicationYear = publicationYear; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Boolean getInStock() { return inStock; }
    public void setInStock(Boolean inStock) { this.inStock = inStock; }

    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }

    public String getAuthorFirstName() { return authorFirstName; }
    public void setAuthorFirstName(String authorFirstName) { this.authorFirstName = authorFirstName; }

    public String getAuthorLastName() { return authorLastName; }
    public void setAuthorLastName(String authorLastName) { this.authorLastName = authorLastName; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }
}
