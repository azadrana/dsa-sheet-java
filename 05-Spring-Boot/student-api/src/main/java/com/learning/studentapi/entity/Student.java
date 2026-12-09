package com.learning.studentapi.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * JPA entity: one object = one row in the "students" table.
 * Entities are internal. The API exposes DTOs (StudentRequest / StudentResponse) instead.
 */
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // database auto-increments the id
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true)              // DB-level unique constraint
    private String email;

    private int age;

    @Column(nullable = false)
    private String course;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Student() {
        // JPA needs a no-arg constructor (protected so application code doesn't use it)
    }

    public Student(String name, String email, int age, String course) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    @PrePersist                                           // JPA lifecycle callback before INSERT
    void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    public String getCourse() { return course; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setAge(int age) { this.age = age; }
    public void setCourse(String course) { this.course = course; }
}
