package com.training.model;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class Student {

    @NotBlank(message = "Name is required")
    private String name;

    @Size(min = 3, message = "Course must be at least 3 characters")
    private String course;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
