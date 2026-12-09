package com.learning.jpa.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * Book * ── 1 Author  (this side OWNS the foreign key author_id)
 * Book * ── * Tag     (join table book_tags)
 */
@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private BigDecimal price;

    @Enumerated(EnumType.STRING)              // store "FICTION", not 0 (safe if the enum order changes)
    private Genre genre;

    // @ManyToOne is EAGER by default in JPA. Always make it LAZY explicitly.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Author author;

    @ManyToMany
    @JoinTable(name = "book_tags",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id"))
    private Set<Tag> tags = new HashSet<>();  // Set, not List, for many-to-many

    @Version                                  // optimistic locking: incremented on every update
    private int version;

    protected Book() { }

    public Book(String title, BigDecimal price, Genre genre) {
        this.title = title;
        this.price = price;
        this.genre = genre;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Genre getGenre() { return genre; }
    public Author getAuthor() { return author; }
    void setAuthor(Author author) { this.author = author; }     // package-private: use Author.addBook
    public Set<Tag> getTags() { return tags; }
    public int getVersion() { return version; }
}
