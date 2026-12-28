package com.example.studentgrade.service;

import com.example.studentgrade.model.Student;
import com.example.studentgrade.model.StudentGrade;
import com.example.studentgrade.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final GradeCalculator calculator;

    public StudentService(StudentRepository repository, GradeCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;
    }

    public StudentGrade calculateGrade(Long studentId, int marks) {
        String grade = calculator.calculate(marks);
        Student student =
                repository
                        .findById(studentId)
                        .orElseThrow(() -> new StudentNotFoundException(studentId));
        return new StudentGrade(student.id(), student.name(), grade);
    }
}
