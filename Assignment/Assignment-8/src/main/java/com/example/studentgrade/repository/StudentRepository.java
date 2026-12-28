package com.example.studentgrade.repository;

import com.example.studentgrade.model.Student;
import java.util.Optional;

public interface StudentRepository {

    Optional<Student> findById(Long id);
}
