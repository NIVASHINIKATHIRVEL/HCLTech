package com.example.studentgrade.repository;

import com.example.studentgrade.model.Student;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final Map<Long, Student> students =
            Map.of(1L, new Student(1L, "Asha"), 2L, new Student(2L, "Ravi"));

    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(students.get(id));
    }
}
