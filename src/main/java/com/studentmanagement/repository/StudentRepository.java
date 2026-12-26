
package com.studentmanagement.repository;

import java.util.List;
import com.studentmanagement.model.Student;

public interface StudentRepository {

    // Add a student
    void save(Student student);

    // Get all students
    List<Student> findAll();

    // Find student by ID
    Student findById(int id);

    // Update student
    boolean update(Student student);

    // Delete student
    boolean deleteById(int id);
}
