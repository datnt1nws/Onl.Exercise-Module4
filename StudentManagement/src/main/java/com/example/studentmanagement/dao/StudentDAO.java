package com.example.studentmanagement.dao;

import com.example.studentmanagement.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class StudentDAO {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Student> findAll() {
        String sql = "SELECT * FROM students";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Student.class));
    }

    public List<Student> findAll(String q, String sort, String dir, int page, int size) {
        String sql = "SELECT * FROM students WHERE id LIKE ? OR name LIKE ?";
        sql += " ORDER BY " + sort + " " + dir;
        sql += " LIMIT ? OFFSET ?";

        String param = "%" + (q == null ? "" : q) + "%";
        int offset = (page - 1) * size;
        return jdbcTemplate.query(sql, new Object[]{param, param, size, offset}, new BeanPropertyRowMapper<>(Student.class));
    }

    public int getTotalRecords(String q) {
        String sql = "SELECT COUNT(*) FROM students WHERE id LIKE ? OR name LIKE ?";
        String param = "%" + (q == null ? "" : q) + "%";
        Integer count = jdbcTemplate.queryForObject(sql, new Object[]{param, param}, Integer.class);
        return count != null ? count : 0;
    }

    public Student findById(String id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{id}, new BeanPropertyRowMapper<>(Student.class));
        } catch (Exception e) {
            return null;
        }
    }

    public void save(Student student) {
        String sql = "INSERT INTO students (id, name, gpa) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, student.getId(), student.getName(), student.getGpa());
    }

    public void update(Student student) {
        String sql = "UPDATE students SET name = ?, gpa = ? WHERE id = ?";
        jdbcTemplate.update(sql, student.getName(), student.getGpa(), student.getId());
    }

    public void delete(String id) {
        String sql = "DELETE FROM students WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public List<Student> search(String q) {
        String sql = "SELECT * FROM students WHERE id LIKE ? OR name LIKE ?";
        String param = "%" + (q == null ? "" : q) + "%";
        return jdbcTemplate.query(sql, new Object[]{param, param}, new BeanPropertyRowMapper<>(Student.class));
    }

    public boolean existsById(String id) {
        String sql = "SELECT COUNT(*) FROM students WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, new Object[]{id}, Integer.class);
        return count != null && count > 0;
    }
}