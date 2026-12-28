package com.example.studentgrade.service;

import org.springframework.stereotype.Component;

@Component
public class GradeCalculator {

    public String calculate(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
        if (marks >= 90) {
            return "A";
        }
        if (marks >= 75) {
            return "B";
        }
        if (marks >= 50) {
            return "C";
        }
        return "F";
    }
}
