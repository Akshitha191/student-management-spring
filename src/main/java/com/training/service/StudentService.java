package com.training.service;

import java.util.List;
import java.util.Optional;

import com.training.model.Student;
import com.training.repository.StudentRepository;

public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Register a new student
    public void registerStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (student.getId() <= 0) {
            throw new IllegalArgumentException("Student ID must be positive");
        }

        if (student.getFullName() == null ||
                student.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name is required");
        }

        if (student.getEmail() == null ||
                !student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Enter a valid email");
        }

        if (student.getCourse() == null ||
                student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course is required");
        }

        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }

        if (studentRepository.findById(student.getId()).isPresent()) {
            throw new IllegalArgumentException("Student ID already exists");
        }

        studentRepository.save(student);
        System.out.println("Student registered successfully!");
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Find student by ID
    public Optional<Student> getStudentById(int id) {
        return studentRepository.findById(id);
    }

    // Update student details
    public boolean updateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (student.getFullName() == null ||
                student.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name is required");
        }

        if (student.getEmail() == null ||
                !student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Enter a valid email");
        }

        if (student.getCourse() == null ||
                student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course is required");
        }

        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }

        return studentRepository.update(student);
    }

    // Delete student by ID
    public boolean deleteStudent(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be positive");
        }

        return studentRepository.deleteById(id);
    }
}