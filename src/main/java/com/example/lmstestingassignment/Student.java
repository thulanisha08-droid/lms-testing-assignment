package com.example.lmstestingassignment;

import java.util.List;

public class Student {

    private String id;
    private String name;
    private List<String> enrolledCourses;

    // This is the Constructor (how we create a new student)
    public Student(String id, String name, List<String> enrolledCourses) {
        this.id = id;
        this.name = name;
        this.enrolledCourses = enrolledCourses;
    }

    // These are Getters (how we read the student's data later)
    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getEnrolledCourses() { return enrolledCourses; }
}
