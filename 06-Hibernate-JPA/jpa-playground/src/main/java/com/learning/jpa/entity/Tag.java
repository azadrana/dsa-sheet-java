package com.learning.jpa.entity;

import jakarta.persistence.*;

@Entity
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    protected Tag() { }

    public Tag(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
}
