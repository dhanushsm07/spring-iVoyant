package com.training;

import com.training.Student;
import java.util.List;

public interface StudentDao {
    void insert(Student student);
    List<Student> getAllStudents();
    void updateNameById(int id, String name);
    void deleteById(int id);
}