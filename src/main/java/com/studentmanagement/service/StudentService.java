
package com.studentmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    private int nextId = 1;

    // Constructor injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Add student
    public Student addStudent(Student student) {

        validateStudent(student);

        Student newStudent = new Student(
                nextId++,
                student.getFullName(),
                student.getEmail(),
                student.getCourse(),
                student.getAge()
        );

        studentRepository.save(newStudent);

        return newStudent;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public Student getStudentById(int id) {

        Student student = studentRepository.findById(id);

        if (student == null) {
            throw new IllegalArgumentException(
                    "Student not found with ID: " + id);
        }

        return student;
    }

    // Update student
    public boolean updateStudent(Student student) {

        validateStudent(student);

        if (studentRepository.findById(student.getId()) == null) {
            throw new IllegalArgumentException(
                    "Student not found with ID: " + student.getId());
        }

        return studentRepository.update(student);
    }

    // Delete student
    public boolean deleteStudent(int id) {

        if (studentRepository.findById(id) == null) {
            throw new IllegalArgumentException(
                    "Student not found with ID: " + id);
        }

        return studentRepository.deleteById(id);
    }

    // Validate student details
    private void validateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException(
                    "Student details cannot be null");
        }

        if (student.getFullName() == null ||
                student.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Student name is required");
        }

        if (student.getEmail() == null ||
                !student.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                    "Valid email is required");
        }

        if (student.getCourse() == null ||
                student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Course is required");
        }

        if (student.getAge() <= 0 || student.getAge() > 100) {
            throw new IllegalArgumentException(
                    "Age must be between 1 and 100");
        }
    }
}
