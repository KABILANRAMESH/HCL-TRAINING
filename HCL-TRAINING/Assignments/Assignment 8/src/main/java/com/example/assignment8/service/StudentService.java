package com.example.assignment8.service;

import com.example.assignment8.model.Student;
import com.example.assignment8.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public String calculateGrade(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Invalid marks");
        }
        if (marks >= 75) {
            return "Distinction";
        } else if (marks >= 50) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public Student saveStudent(Student student) {
        calculateGrade(student.getMarks());
        return repository.save(student);
    }
}
