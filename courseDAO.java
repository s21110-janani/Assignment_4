package com.university.dao;

import com.university.model.Course;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;

public class CourseDAO {

    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Course> getAllCourses() {
        String sql = "SELECT * FROM courses";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Course c = new Course();
            c.setCourseId(rs.getInt("course_id"));
            c.setName(rs.getString("name"));
            c.setInstructor(rs.getString("instructor"));
            c.setCredits(rs.getInt("credits"));
            return c;
        }
    );
}

    public boolean registerCourse(int studentId, int courseId) {
        try {
            String sql = "INSERT INTO registrations(student_id, course_id, date) VALUES (?, ?, CURDATE())";
            jdbcTemplate.update(sql, studentId, courseId);
            return true;

        } catch (Exception e) {
            return false;
        }
    }
}