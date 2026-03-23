package com.example.lmstestingassignment;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping; // New Import
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LmsController {

    private final LmsService lmsService;

    public LmsController(LmsService lmsService) {
        this.lmsService = lmsService;
    }

    //link is: /api/students/{id}/enrollments
    @GetMapping("/students/{id}/enrollments")
    public List<String> getStudentEnrollments(@PathVariable String id) {
        return lmsService.getStudentEnrollments(id);
    }

    //link is: /api/students/active
    @GetMapping("/students/active")
    public List<Student> getActiveStudents() {
        return lmsService.getActiveStudents();
    }

    //link is: /api/instructors/most-active
    @GetMapping("/instructors/most-active")
    public Instructor getMostActiveInstructor() {
        return lmsService.getMostActiveInstructor();
    }
    // link is: /api/instructors/no-enrollments
    @GetMapping("/instructors/no-enrollments")
    public List<Instructor> getInstructorsWithNoEnrollments() {
        return lmsService.getInstructorsWithNoEnrollments();
    }
}