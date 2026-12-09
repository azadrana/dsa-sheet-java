package com.learning.studentapi.service;

import com.learning.studentapi.dto.StudentRequest;
import com.learning.studentapi.dto.StudentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/** Business operations. The controller depends on this interface (Dependency Inversion). */
public interface StudentService {

    StudentResponse create(StudentRequest request);

    StudentResponse getById(Long id);

    Page<StudentResponse> getAll(String course, Pageable pageable);

    List<StudentResponse> getByAgeRange(int minAge, int maxAge);

    StudentResponse update(Long id, StudentRequest request);

    void delete(Long id);
}
