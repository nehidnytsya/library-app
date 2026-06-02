package com.example.library_app.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
public class Book {
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private boolean available;
    private LocalDateTime createdAt;

    public Book() {
        this.createdAt = LocalDateTime.now();
        this.available = true;
    }

    public Book(Long id, String title, String author, String isbn, int publicationYear) {
        this();
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", publicationYear=" + publicationYear +
                ", available=" + available +
                ", createdAt=" + createdAt +
                '}';
    }
}
