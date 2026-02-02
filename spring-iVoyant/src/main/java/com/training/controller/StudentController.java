package com.training.controller;

import javax.validation.Valid;

import com.training.exception.StudentNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.training.model.Student;

@Controller
public class StudentController {

    // Display form (GET request)
    @GetMapping("/student")
    public String showForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-form";
    }

    // Handle form submission (POST request)
    @PostMapping("/submitStudent")
    public String submitForm(
            @Valid @ModelAttribute("student") Student student,
            BindingResult result) {

        if (result.hasErrors()) {
            return "student-form";
        }
        return "student-result";
    }

    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable int id) {
        if (id == 0) {
            throw new StudentNotFoundException("Student not found");
        }
        return "student";
    }
}
