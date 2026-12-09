package com.learning.studentapi.config;

import com.learning.studentapi.entity.Student;
import com.learning.studentapi.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Inserts sample rows at startup so the API has data to play with.
 * Runs only when app.seed-data=true (true in application.yml, false in tests).
 */
@Component
@ConditionalOnProperty(name = "app.seed-data", havingValue = "true")
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);
    private final StudentRepository repository;

    public DataSeeder(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return;
        repository.saveAll(List.of(
                new Student("Asha Verma", "asha@example.com", 21, "Java"),
                new Student("Ravi Kumar", "ravi@example.com", 23, "Spring Boot"),
                new Student("Neha Singh", "neha@example.com", 22, "Java"),
                new Student("Aman Gupta", "aman@example.com", 25, "Microservices")));
        log.info("Seeded {} students", repository.count());
    }
}
