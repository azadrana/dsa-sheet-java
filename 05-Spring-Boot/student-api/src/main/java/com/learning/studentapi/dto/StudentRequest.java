package com.learning.studentapi.dto;

import jakarta.validation.constraints.*;

/**
 * What the client SENDS (create / update). Validation annotations are checked by {@code @Valid}
 * in the controller. A failure becomes a 400 Bad Request via GlobalExceptionHandler.
 */
public record StudentRequest(
        @NotBlank(message = "name is required")
        @Size(max = 100, message = "name must be at most 100 characters")
        String name,

        @NotBlank(message = "email is required")
        @Email(message = "email must be valid")
        String email,

        @Min(value = 16, message = "age must be at least 16")
        @Max(value = 100, message = "age must be at most 100")
        int age,

        @NotBlank(message = "course is required")
        String course
) { }
