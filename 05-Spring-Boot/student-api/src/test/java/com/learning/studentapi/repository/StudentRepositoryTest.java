package com.learning.studentapi.repository;

import com.learning.studentapi.entity.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * JPA SLICE test: real H2 database + JPA repositories only. Each test runs in a
 * transaction that is rolled back afterwards, so tests don't affect each other.
 */
@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository repository;

    @BeforeEach
    void setUp() {
        repository.saveAll(List.of(
                new Student("Asha", "asha@example.com", 21, "Java"),
                new Student("Ravi", "ravi@example.com", 30, "Spring"),
                new Student("Neha", "neha@example.com", 25, "java")));
    }

    @Test
    void derivedQueryFindsByCourseIgnoringCase() {
        Page<Student> page = repository.findByCourseIgnoreCase("JAVA", PageRequest.of(0, 10));
        assertThat(page.getTotalElements()).isEqualTo(2);
    }

    @Test
    void jpqlQueryFindsAgeRangeSorted() {
        List<Student> result = repository.findByAgeRange(20, 26);
        assertThat(result).extracting(Student::getName).containsExactly("Asha", "Neha");
    }

    @Test
    void existsByEmailWorks() {
        assertThat(repository.existsByEmail("ravi@example.com")).isTrue();
        assertThat(repository.existsByEmail("nobody@example.com")).isFalse();
    }

    @Test
    void uniqueEmailIsEnforcedByDatabase() {
        assertThatThrownBy(() -> repository.saveAndFlush(new Student("Copy", "asha@example.com", 22, "Java")))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void createdAtIsSetAutomatically() {
        Student saved = repository.saveAndFlush(new Student("New", "new@example.com", 19, "Go"));
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCreatedAt()).isNotNull();
    }
}
