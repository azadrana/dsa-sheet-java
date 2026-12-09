package com.learning.jpa.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Author 1 ── * Book       (bidirectional one-to-many)
 * Author 1 ── 1 AuthorProfile (one-to-one, Author owns the foreign key)
 */
@Entity
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // mappedBy = "author": the Book.author field OWNS the relationship (books table has author_id).
    // cascade ALL: persisting/removing an author does the same to its books.
    // orphanRemoval: a book removed from this list is DELETED from the database.
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Book> books = new ArrayList<>();

    // One-to-one: authors table gets a profile_id column. LAZY to avoid loading it every time.
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id")
    private AuthorProfile profile;

    protected Author() { }

    public Author(String name) { this.name = name; }

    // Helper methods keep BOTH sides of a bidirectional relationship in sync
    public void addBook(Book book) {
        books.add(book);
        book.setAuthor(this);
    }

    public void removeBook(Book book) {
        books.remove(book);
        book.setAuthor(null);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Book> getBooks() { return books; }
    public AuthorProfile getProfile() { return profile; }
    public void setProfile(AuthorProfile profile) { this.profile = profile; }
}
