package com.studentmanagement;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.studentmanagement.config.StudentManagementConfig;
import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;

public class StudentManagementApplication {

    public static void main(String[] args) {

        // Start Spring Container
        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(
                        StudentManagementConfig.class)) {

            // Get StudentService bean
            StudentService service =
                    context.getBean(StudentService.class);

            // 1. ADD STUDENTS
            System.out.println("===== ADD STUDENTS =====");

            Student s1 = service.addStudent(
                    new Student(0, "Rahul Sharma",
                            "rahul@gmail.com", "Java", 22));

            Student s2 = service.addStudent(
                    new Student(0, "Priya Reddy",
                            "priya@gmail.com", "Python", 23));

            // 2. VIEW ALL STUDENTS
            System.out.println("\n===== ALL STUDENTS =====");
            service.getAllStudents().forEach(System.out::println);

            // 3. SEARCH STUDENT
            System.out.println("\n===== SEARCH STUDENT =====");
            System.out.println(service.getStudentById(s1.getId()));

            // 4. UPDATE STUDENT
            System.out.println("\n===== UPDATE STUDENT =====");
            s1.setCourse("Spring Framework");
            service.updateStudent(s1);

            service.getAllStudents().forEach(System.out::println);

            // 5. DELETE STUDENT
            System.out.println("\n===== DELETE STUDENT =====");
            service.deleteStudent(s2.getId());

            service.getAllStudents().forEach(System.out::println);

            // 6. TEST INVALID STUDENT ID
            System.out.println("\n===== TEST INVALID ID =====");

            try {
                service.getStudentById(99);
            } catch (IllegalArgumentException e) {
                System.out.println("Expected error: " + e.getMessage());
            }
        }
    }
}