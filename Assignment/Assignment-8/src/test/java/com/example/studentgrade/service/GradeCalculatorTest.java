package com.example.studentgrade.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest
    @CsvSource({"0,F", "49,F", "50,C", "74,C", "75,B", "100,A"})
    void assignsGradeAtMarkBoundaries(int marks, String expectedGrade) {
        assertEquals(expectedGrade, calculator.calculate(marks));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 101})
    void rejectsMarksOutsideTheValidRange(int marks) {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(marks));
    }
}
