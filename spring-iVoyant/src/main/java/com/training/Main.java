package com.training;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);

        StudentDao dao = applicationContext.getBean(StudentDao.class);

        //dao.insert(new Student(2, "Rahul", "Davanagere"));

//        System.out.println("Student inserted successfully");
//
//        // Fetch all students
//        List<Student> students = dao.getAllStudents();
//        for (Student s : students) {
//            System.out.println(s);
//        }
//
//        //update name by id
//        dao.updateNameById(1, "Dhanush S M");
//        for (Student s : students) {
//            System.out.println(s);
//        }

        //delete student by id
        dao.deleteById(2);
        List<Student> students = dao.getAllStudents();
        for (Student s : students) {
            System.out.println(s);
        }
    }
}