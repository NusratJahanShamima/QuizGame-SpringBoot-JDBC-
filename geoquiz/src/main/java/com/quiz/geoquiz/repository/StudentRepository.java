package com.quiz.geoquiz.repository;

import com.quiz.geoquiz.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public boolean isValidStudent(String studentId) {
        String sql = "SELECT COUNT(*) FROM student WHERE student_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, studentId);
        return count != null && count > 0;
    }

    public void saveResult(String studentId, int score) {
        String sql = "INSERT INTO result (student_id, score) VALUES (?, ?)";
        jdbcTemplate.update(sql, studentId, score);
    }
}
