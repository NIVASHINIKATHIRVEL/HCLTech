package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.CreateStudentRequest;
import com.example.studentmanagement.dto.PatchStudentRequest;
import com.example.studentmanagement.dto.StudentResponse;
import com.example.studentmanagement.dto.UpdateStudentRequest;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.DuplicateResourceException;
import com.example.studentmanagement.exception.ResourceNotFoundException;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {
        return toResponse(findStudent(id));
    }

    @Override
    public StudentResponse createStudent(CreateStudentRequest request) {
        ensureEmailIsAvailable(request.email(), null);
        Student student = new Student(
                request.firstName(),
                request.lastName(),
                request.email(),
                request.age());
        return toResponse(studentRepository.save(student));
    }

    @Override
    public StudentResponse updateStudent(Long id, UpdateStudentRequest request) {
        Student student = findStudent(id);
        ensureEmailIsAvailable(request.email(), id);
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        student.setAge(request.age());
        return toResponse(studentRepository.save(student));
    }

    @Override
    public StudentResponse patchStudent(Long id, PatchStudentRequest request) {
        Student student = findStudent(id);

        if (request.firstName() != null) {
            student.setFirstName(request.firstName());
        }
        if (request.lastName() != null) {
            student.setLastName(request.lastName());
        }
        if (request.email() != null) {
            ensureEmailIsAvailable(request.email(), id);
            student.setEmail(request.email());
        }
        if (request.age() != null) {
            student.setAge(request.age());
        }
        return toResponse(studentRepository.save(student));
    }

    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + id));
    }

    private void ensureEmailIsAvailable(String email, Long currentId) {
        studentRepository.findByEmail(email).ifPresent(existing -> {
            if (currentId == null || !existing.getId().equals(currentId)) {
                throw new DuplicateResourceException(
                        "A student with email '" + email + "' already exists");
            }
        });
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getAge());
    }
}
