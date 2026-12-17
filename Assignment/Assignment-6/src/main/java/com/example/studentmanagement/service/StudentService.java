package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.CreateStudentRequest;
import com.example.studentmanagement.dto.PatchStudentRequest;
import com.example.studentmanagement.dto.StudentResponse;
import com.example.studentmanagement.dto.UpdateStudentRequest;

import java.util.List;

public interface StudentService {

    List<StudentResponse> getAllStudents();

    StudentResponse getStudentById(Long id);

    StudentResponse createStudent(CreateStudentRequest request);

    StudentResponse updateStudent(Long id, UpdateStudentRequest request);

    StudentResponse patchStudent(Long id, PatchStudentRequest request);

    void deleteStudent(Long id);
}
