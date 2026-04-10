package com.student.service;

import com.student.exception.StudentNotFoundException;
import com.student.model.Student;
import com.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service = marks this as the business logic layer
@Service
public class StudentService {

    // @Autowired = Spring automatically injects the repository here (no need to create it manually)
    @Autowired
    private StudentRepository studentRepository;

    // ✅ Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // ✅ Get one student by ID
    public Student getStudentById(Long id) {
        // If not found, throw our custom exception
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
    }

    // ✅ Add a new student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // ✅ Update an existing student
    public Student updateStudent(Long id, Student updatedStudent) {
        // First check if the student exists
        Student existing = getStudentById(id);

        // Update the fields
        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setDepartment(updatedStudent.getDepartment());
        existing.setAge(updatedStudent.getAge());

        // Save and return updated student
        return studentRepository.save(existing);
    }

    // ✅ Delete a student
    public String deleteStudent(Long id) {
        // Check if student exists before deleting
        getStudentById(id);
        studentRepository.deleteById(id);
        return "Student with id " + id + " deleted successfully.";
    }

    // ✅ Get students by department
    public List<Student> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department);
    }

    // ✅ Search students by name
    public List<Student> searchByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    // ✅ Get total count of students
    public long getTotalStudents() {
        return studentRepository.count();
    }
}
