package com.university.dao;

import com.university.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;

public class StudentDAO {

    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Student validateLogin(String email, String password) {
        String sql = "SELECT * FROM students WHERE email=? AND password=?";

        List<Student> students = jdbcTemplate.query(sql, new Object[]{email, password}, (rs, rowNum) -> {
            Student s = new Student();
            s.setStudentId(rs.getInt("student_id"));
            s.setName(rs.getString("name"));
            s.setEmail(rs.getString("email"));
            return s;
        });

        return students.isEmpty() ? null : students.get(0);
    }
}