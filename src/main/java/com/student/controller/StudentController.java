package com.student.controller;

import com.student.model.Student;
import com.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController = This class handles HTTP requests and returns JSON responses
// @RequestMapping = All endpoints in this class start with /api/students
@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ✅ GET /api/students → Get all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students); // 200 OK
    }

    // ✅ GET /api/students/{id} → Get one student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(student); // 200 OK
    }

    // ✅ POST /api/students → Add a new student
    // @Valid = trigger input validation defined in Student model
    // @RequestBody = read JSON from request body and convert to Student object
    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {
        Student saved = studentService.addStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved); // 201 Created
    }

    // ✅ PUT /api/students/{id} → Update an existing student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                  @Valid @RequestBody Student student) {
        Student updated = studentService.updateStudent(id, student);
        return ResponseEntity.ok(updated); // 200 OK
    }

    // ✅ DELETE /api/students/{id} → Delete a student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        String message = studentService.deleteStudent(id);
        return ResponseEntity.ok(message); // 200 OK
    }

    // ✅ GET /api/students/department/{dept} → Get students by department
    @GetMapping("/department/{dept}")
    public ResponseEntity<List<Student>> getByDepartment(@PathVariable String dept) {
        List<Student> students = studentService.getStudentsByDepartment(dept);
        return ResponseEntity.ok(students);
    }

    // ✅ GET /api/students/search?name=John → Search students by name
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchByName(@RequestParam String name) {
        List<Student> students = studentService.searchByName(name);
        return ResponseEntity.ok(students);
    }

    // ✅ GET /api/students/count → Get total number of students
    @GetMapping("/count")
    public ResponseEntity<Long> getTotalStudents() {
        long count = studentService.getTotalStudents();
        return ResponseEntity.ok(count);
    }
}
