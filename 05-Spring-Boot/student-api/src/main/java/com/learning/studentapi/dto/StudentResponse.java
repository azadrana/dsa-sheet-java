package com.learning.studentapi.dto;

import com.learning.studentapi.entity.Student;

import java.time.LocalDateTime;

/** What the API RETURNS. Never return entities directly (lazy loading issues, leaking internal fields). */
public record StudentResponse(Long id, String name, String email, int age, String course, LocalDateTime createdAt) {

    public static StudentResponse from(Student s) {               // simple manual mapper
        return new StudentResponse(s.getId(), s.getName(), s.getEmail(), s.getAge(), s.getCourse(), s.getCreatedAt());
    }
}
