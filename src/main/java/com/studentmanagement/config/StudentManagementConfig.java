package com.studentmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.repository.StudentRepositoryImpl;
import com.studentmanagement.service.StudentService;

@Configuration
public class StudentManagementConfig {

    @Bean
    public StudentRepository studentRepository() {
        return new StudentRepositoryImpl();
    }

    @Bean
    public StudentService studentService() {
        return new StudentService(studentRepository());
    }
}