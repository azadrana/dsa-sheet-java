package com.learning.jpa.entity;

import jakarta.persistence.*;

@Entity
public class AuthorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bio;

    protected AuthorProfile() { }

    public AuthorProfile(String bio) { this.bio = bio; }

    public Long getId() { return id; }
    public String getBio() { return bio; }
}
