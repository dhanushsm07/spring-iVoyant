package com.training.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public String handleStudentException(Model model) {
        model.addAttribute("error", "Student not found!");
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Model model) {
        model.addAttribute("error", "Something went wrong");
        return "error";
    }
}
