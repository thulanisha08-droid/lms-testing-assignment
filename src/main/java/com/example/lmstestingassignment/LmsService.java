package com.example.lmstestingassignment;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service // This tells Spring Boot this class handles our business logic/data
public class LmsService {

    private List<Student> students = new ArrayList<>();
    private List<Instructor> instructors = new ArrayList<>();

    public LmsService() {
        // --- STUDENT DATA ---
        students.add(new Student("S001", "Thuls", Arrays.asList("Software Dev Tools", "Machine Learning")));
        students.add(new Student("S002", "Wesh", Arrays.asList("Software Dev Tools")));
        students.add(new Student("S003", "Lim", Arrays.asList("Database Design", "Machine Learning")));
        students.add(new Student("S004", "David", new ArrayList<>()));

        // --- INSTRUCTOR DATA ---
        instructors.add(new Instructor("I001", "Dr. Smith", 45));
        instructors.add(new Instructor("I002", "Prof. Jones", 120));
        instructors.add(new Instructor("I003", "Dr. Brown", 0));
    }

    public List<String> getStudentEnrollments(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student.getEnrolledCourses();
            }
        }
        return new ArrayList<>();
    }

    public List<Student> getActiveStudents() {
        List<Student> activeStudents = new ArrayList<>();
        for (Student student : students) {
            if (!student.getEnrolledCourses().isEmpty()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }

    public Instructor getMostActiveInstructor() {
        Instructor mostActive = instructors.get(0);
        for (Instructor instructor : instructors) {
            if (instructor.getEnrolledStudents() > mostActive.getEnrolledStudents()) {
                mostActive = instructor;
            }
        }
        return mostActive;
    }

    public List<Instructor> getInstructorsWithNoEnrollments() {
        List<Instructor> inactiveInstructors = new ArrayList<>();
        for (Instructor instructor : instructors) {
            if (instructor.getEnrolledStudents() == 0) {
                inactiveInstructors.add(instructor);
            }
        }
        return inactiveInstructors;
    }
}