package com.student.exception;

// Custom exception: thrown when a student is not found in the database
// Extends RuntimeException so we don't need to declare it everywhere
public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(String message) {
        super(message); // passes message to parent RuntimeException
    }
}
