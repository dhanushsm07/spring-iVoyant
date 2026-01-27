package com.training;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class StudentDaoImpl implements StudentDao{

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void insert(Student student) {
        String sql = "INSERT INTO student(id, name, city) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, student.getId(), student.getName(), student.getCity());
    }

    @Override
    public List<Student> getAllStudents() {
        String sql = "SELECT * FROM student";
        return jdbcTemplate.query(sql, new RowMapper<Student>() {
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
                return new Student(rs.getInt("id"), rs.getString("name"), rs.getString("city"));
            }
        });
    }

    @Override
    public void updateNameById(int id, String name) {
        String sql = "UPDATE student SET name = ? WHERE id = ?";
        int rows = jdbcTemplate.update(sql, name, id);

    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM student WHERE id = ?";
        int rows = jdbcTemplate.update(sql, id);
    }
}
