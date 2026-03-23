package com.example.lmstestingassignment;

public class Instructor {
    private String id;
    private String name;
    private int enrolledStudents;

    // Constructor
    public Instructor(String id, String name, int enrolledStudents) {
        this.id = id;
        this.name = name;
        this.enrolledStudents = enrolledStudents;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public int getEnrolledStudents() { return enrolledStudents; }
}
