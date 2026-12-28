package com.example.studentgrade.api;

import com.example.studentgrade.model.StudentGrade;
import com.example.studentgrade.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/{id}/grade")
    public StudentGrade getGrade(@PathVariable Long id, @RequestParam int marks) {
        return service.calculateGrade(id, marks);
    }
}
