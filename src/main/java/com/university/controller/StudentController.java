package com.university.controller;

import com.university.exception.InvalidInputException;
import com.university.exception.StudentNotFoundException;
import com.university.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    // Sample in-memory student data
    private List<Student> students = Arrays.asList(
        new Student(1, "Alice",   "Computer Science", 92.5),
        new Student(2, "Bob",     "Mechanical",       78.0),
        new Student(3, "Charlie", "Electronics",      85.3),
        new Student(4, "Diana",   "Civil",            88.7),
        new Student(5, "Eve",     "Computer Science", 95.0)
    );

    // GET /student/{id} - fetch student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        if (id <= 0) {
            throw new InvalidInputException("Student ID must be a positive number. You entered: " + id);
        }
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException("Student with ID " + id + " not found."));
    }

    // GET /student/all - fetch all students
    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return students;
    }
}
