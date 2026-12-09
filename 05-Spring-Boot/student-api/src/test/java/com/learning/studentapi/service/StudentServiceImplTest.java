package com.learning.studentapi.service;

import com.learning.studentapi.dto.StudentRequest;
import com.learning.studentapi.dto.StudentResponse;
import com.learning.studentapi.entity.Student;
import com.learning.studentapi.exception.DuplicateResourceException;
import com.learning.studentapi.exception.ResourceNotFoundException;
import com.learning.studentapi.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * UNIT test: no Spring context, no database. The repository is a Mockito mock,
 * so we test only the service's business rules. Very fast.
 */
@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository repository;          // fake dependency

    @InjectMocks
    private StudentServiceImpl service;            // real class, with the mock injected

    private final StudentRequest request = new StudentRequest("Asha", "asha@example.com", 21, "Java");

    @Test
    void createSavesStudentWhenEmailIsNew() {
        // Arrange (given)
        when(repository.existsByEmail("asha@example.com")).thenReturn(false);
        when(repository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act (when)
        StudentResponse response = service.create(request);

        // Assert (then)
        assertThat(response.name()).isEqualTo("Asha");
        assertThat(response.course()).isEqualTo("Java");
        verify(repository).save(any(Student.class));
    }

    @Test
    void createRejectsDuplicateEmail() {
        when(repository.existsByEmail("asha@example.com")).thenReturn(true);

        assertThatThrownBy(() -> service.create(request))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("already exists");
        verify(repository, never()).save(any());   // nothing must be saved
    }

    @Test
    void getByIdThrowsWhenMissing() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Student not found with id 99");
    }

    @Test
    void updateChangesFieldsOfExistingStudent() {
        Student existing = new Student("Old", "old@example.com", 30, "C");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.existsByEmailAndIdNot("asha@example.com", 1L)).thenReturn(false);

        StudentResponse response = service.update(1L, request);

        assertThat(response.name()).isEqualTo("Asha");
        assertThat(existing.getEmail()).isEqualTo("asha@example.com");   // the managed entity was modified
    }

    @Test
    void ageRangeValidatesInput() {
        assertThatThrownBy(() -> service.getByAgeRange(30, 20))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
