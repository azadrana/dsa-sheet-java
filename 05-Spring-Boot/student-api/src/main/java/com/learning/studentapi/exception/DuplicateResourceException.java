package com.learning.studentapi.exception;

/** Thrown when a unique field (email) is already taken. Mapped to 409 Conflict. */
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
