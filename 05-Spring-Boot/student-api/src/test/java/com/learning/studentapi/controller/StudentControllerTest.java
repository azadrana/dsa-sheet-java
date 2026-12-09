package com.learning.studentapi.controller;

import com.learning.studentapi.dto.StudentRequest;
import com.learning.studentapi.dto.StudentResponse;
import com.learning.studentapi.exception.ResourceNotFoundException;
import com.learning.studentapi.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * WEB SLICE test: loads only the MVC layer (controller + exception handler + JSON),
 * with the service mocked. Checks URLs, status codes, validation and JSON.
 */
@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;                       // sends fake HTTP requests, no real server

    @MockitoBean
    private StudentService service;                // replaces the real service bean with a mock

    @Test
    void getByIdReturnsStudentJson() throws Exception {
        when(service.getById(1L)).thenReturn(
                new StudentResponse(1L, "Asha", "asha@example.com", 21, "Java", LocalDateTime.now()));

        mockMvc.perform(get("/api/v1/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Asha"))
                .andExpect(jsonPath("$.course").value("Java"));
    }

    @Test
    void getByIdReturns404WhenMissing() throws Exception {
        when(service.getById(9L)).thenThrow(new ResourceNotFoundException("Student not found with id 9"));

        mockMvc.perform(get("/api/v1/students/9"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Student not found with id 9"))
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void createReturns201WithLocationHeader() throws Exception {
        when(service.create(any(StudentRequest.class))).thenReturn(
                new StudentResponse(5L, "Ravi", "ravi@example.com", 23, "Spring", LocalDateTime.now()));

        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Ravi", "email": "ravi@example.com", "age": 23, "course": "Spring"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/api/v1/students/5"))
                .andExpect(jsonPath("$.id").value(5));
    }

    @Test
    void createReturns400WithFieldErrorsForInvalidBody() throws Exception {
        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "", "email": "not-an-email", "age": 10, "course": "Java"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.name").value("name is required"))
                .andExpect(jsonPath("$.fieldErrors.email").value("email must be valid"))
                .andExpect(jsonPath("$.fieldErrors.age").value("age must be at least 16"));
    }
}
