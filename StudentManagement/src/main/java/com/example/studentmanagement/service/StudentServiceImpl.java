package com.example.studentmanagement.service;

import com.example.studentmanagement.dao.StudentDAO;
import com.example.studentmanagement.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentDAO studentDAO;

    @Override
    public List<Student> findAll(String q, String sort, String dir, int page, int size) {
        return studentDAO.findAll(q, sort, dir, page, size);
    }

    @Override
    public int getTotalPages(String q, int size) {
        return (int) Math.ceil((double) studentDAO.getTotalRecords(q) / size);
    }

    @Override
    public Student findById(String id) {
        return studentDAO.findById(id);
    }

    @Override
    public void create(Student student, Map<String, String> errors) {
        validateStudent(student, errors);
        if (errors.isEmpty()) {
            if (studentDAO.existsById(student.getId())) {
                errors.put("id", "ID đã tồn tại");
            } else {
                studentDAO.save(student);
            }
        }
    }

    @Override
    public void update(Student student, Map<String, String> errors) {
        validateStudent(student, errors);
        if (errors.isEmpty()) {
            studentDAO.update(student);
        }
    }

    @Override
    public void delete(String id) {
        studentDAO.delete(id);
    }

    @Override
    public boolean existsById(String id) {
        return studentDAO.existsById(id);
    }

    private void validateStudent(Student student, Map<String, String> errors) {
        if (student.getId() == null || student.getId().isEmpty()) {
            errors.put("id", "ID không được rỗng");
        } else if (student.getId().length() < 3 || student.getId().length() > 20) {
            errors.put("id", "ID phải từ 3-20 ký tự");
        }

        if (student.getName() == null || student.getName().isEmpty()) {
            errors.put("name", "Tên không được rỗng");
        }

        if (student.getGpa() < 0 || student.getGpa() > 10) {
            errors.put("gpa", "GPA phải từ 0 đến 10");
        }
    }
}