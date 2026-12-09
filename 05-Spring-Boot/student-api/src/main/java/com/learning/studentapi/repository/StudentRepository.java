package com.learning.studentapi.repository;

import com.learning.studentapi.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Spring Data JPA writes the implementation at runtime.
 * JpaRepository already gives: save, findById, findAll(Pageable), deleteById, count, existsById ...
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Derived query: Spring builds SQL from the method name
    //   SELECT ... FROM students WHERE course = ? (with paging)
    Page<Student> findByCourseIgnoreCase(String course, Pageable pageable);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    // JPQL query (uses entity and field names, not table/column names)
    @Query("SELECT s FROM Student s WHERE s.age BETWEEN :minAge AND :maxAge ORDER BY s.age")
    List<Student> findByAgeRange(@Param("minAge") int minAge, @Param("maxAge") int maxAge);
}
