package com.student.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

// @Entity = This class maps to a table in the database called "students"
@Entity
@Table(name = "students")
@Data               // Lombok: auto-generates getters, setters, toString
@NoArgsConstructor  // Lombok: generates empty constructor
@AllArgsConstructor // Lombok: generates constructor with all fields
public class Student {

    // @Id = Primary Key
    // @GeneratedValue = Auto-increment (1, 2, 3...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @NotBlank = name cannot be empty or null
    @NotBlank(message = "Name is required")
    private String name;

    // @Email = must be a valid email format
    // @Column(unique=true) = no two students can have the same email
    @Email(message = "Enter a valid email")
    @NotBlank(message = "Email is required")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Department is required")
    private String department;

    // @Min / @Max = age must be between 16 and 60
    @Min(value = 16, message = "Age must be at least 16")
    @Max(value = 60, message = "Age must be at most 60")
    private int age;
}
