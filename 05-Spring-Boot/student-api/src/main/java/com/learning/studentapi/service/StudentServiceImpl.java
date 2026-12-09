package com.learning.studentapi.service;

import com.learning.studentapi.dto.StudentRequest;
import com.learning.studentapi.dto.StudentResponse;
import com.learning.studentapi.entity.Student;
import com.learning.studentapi.exception.DuplicateResourceException;
import com.learning.studentapi.exception.ResourceNotFoundException;
import com.learning.studentapi.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service                                           // a Spring bean holding business logic
@Transactional(readOnly = true)                    // default for all methods: read-only transaction
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    // Constructor injection: the recommended way (final field, easy to test, no @Autowired needed)
    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional                                 // write operation -> read-write transaction
    public StudentResponse create(StudentRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Student with email " + request.email() + " already exists");
        }
        Student student = new Student(request.name(), request.email(), request.age(), request.course());
        return StudentResponse.from(repository.save(student));
    }

    @Override
    public StudentResponse getById(Long id) {
        return StudentResponse.from(findOrThrow(id));
    }

    @Override
    public Page<StudentResponse> getAll(String course, Pageable pageable) {
        Page<Student> page = (course == null || course.isBlank())
                ? repository.findAll(pageable)
                : repository.findByCourseIgnoreCase(course, pageable);
        return page.map(StudentResponse::from);    // convert each entity to a DTO
    }

    @Override
    public List<StudentResponse> getByAgeRange(int minAge, int maxAge) {
        if (minAge > maxAge) throw new IllegalArgumentException("minAge must be <= maxAge");
        return repository.findByAgeRange(minAge, maxAge).stream().map(StudentResponse::from).toList();
    }

    @Override
    @Transactional
    public StudentResponse update(Long id, StudentRequest request) {
        Student student = findOrThrow(id);
        if (repository.existsByEmailAndIdNot(request.email(), id)) {
            throw new DuplicateResourceException("Email " + request.email() + " is used by another student");
        }
        student.setName(request.name());
        student.setEmail(request.email());
        student.setAge(request.age());
        student.setCourse(request.course());
        // No save() needed: the entity is "managed" inside the transaction, so Hibernate
        // detects the changes (dirty checking) and runs UPDATE at commit.
        return StudentResponse.from(student);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.delete(findOrThrow(id));
    }

    private Student findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }
}
