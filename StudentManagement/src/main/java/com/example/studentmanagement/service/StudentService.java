package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import java.util.List;
import java.util.Map;

public interface StudentService {
    List<Student> findAll(String q, String sort, String dir, int page, int size);
    int getTotalPages(String q, int size);
    Student findById(String id);
    void create(Student student, Map<String, String> errors);
    void update(Student student, Map<String, String> errors);
    void delete(String id);
    boolean existsById(String id);
}