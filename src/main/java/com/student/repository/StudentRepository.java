package com.student.repository;

import com.student.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// @Repository = marks this as a data-access layer component
// JpaRepository gives us free CRUD methods: save(), findById(), findAll(), deleteById(), etc.
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Custom query: find students by department (Spring auto-builds the SQL!)
    List<Student> findByDepartment(String department);

    // Custom query: find a student by email
    Optional<Student> findByEmail(String email);

    // Custom query: search by name (case-insensitive, partial match)
    List<Student> findByNameContainingIgnoreCase(String name);
}
