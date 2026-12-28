package com.example.studentgrade.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.studentgrade.model.Student;
import com.example.studentgrade.model.StudentGrade;
import com.example.studentgrade.repository.StudentRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock private StudentRepository repository;

    private StudentService service;

    @BeforeEach
    void setUp() {
        service = new StudentService(repository, new GradeCalculator());
    }

    @Test
    void calculatesGradeForRepositoryStudent() {
        when(repository.findById(7L)).thenReturn(Optional.of(new Student(7L, "Maya")));

        StudentGrade result = service.calculateGrade(7L, 75);

        assertEquals(new StudentGrade(7L, "Maya", "B"), result);
        verify(repository).findById(7L);
    }

    @Test
    void throwsWhenStudentDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class, () -> service.calculateGrade(99L, 50));
        verify(repository).findById(99L);
    }

    @Test
    void rejectsInvalidMarksBeforeReadingRepository() {
        assertThrows(IllegalArgumentException.class, () -> service.calculateGrade(7L, 101));
    }
}
