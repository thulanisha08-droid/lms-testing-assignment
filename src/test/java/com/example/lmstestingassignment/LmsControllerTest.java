package com.example.lmstestingassignment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LmsController.class)
public class LmsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LmsService lmsService;

    // --- TEST 1: Retrieve Student Enrollments ---
    @Test
    public void testGetStudentEnrollments_F1() throws Exception {
        when(lmsService.getStudentEnrollments("S001"))
                .thenReturn(Arrays.asList("Software Dev Tools", "Machine Learning"));

        mockMvc.perform(get("/api/students/S001/enrollments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value("Software Dev Tools"))
                .andExpect(jsonPath("$[1]").value("Machine Learning"));
    }

    // --- TEST 2: List Active Students ---
    @Test
    public void testGetActiveStudents_F2() throws Exception {
        Student s1 = new Student("S001", "Thuls", Arrays.asList("Software Dev Tools"));
        Student s2 = new Student("S002", "Wesh", Arrays.asList("Machine Learning"));

        when(lmsService.getActiveStudents()).thenReturn(Arrays.asList(s1, s2));

        mockMvc.perform(get("/api/students/active"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(is(2)))
                .andExpect(jsonPath("$[0].name").value("Thuls"))
                .andExpect(jsonPath("$[1].name").value("Wesh"));
    }

    // --- TEST 3: Identify Most Active Instructor ---
    @Test
    public void testGetMostActiveInstructor_F3() throws Exception {
        Instructor winner = new Instructor("I002", "Prof. Jones", 120);

        when(lmsService.getMostActiveInstructor()).thenReturn(winner);

        mockMvc.perform(get("/api/instructors/most-active"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Prof. Jones"))
                .andExpect(jsonPath("$.enrolledStudents").value(is(120)));
    }

    // --- TEST 4: Instructors with No Enrollments ---
    @Test
    public void testGetInstructorsWithNoEnrollments_F4() throws Exception {
        Instructor inactive = new Instructor("I003", "Dr. Brown", 0);

        when(lmsService.getInstructorsWithNoEnrollments()).thenReturn(Arrays.asList(inactive));

        mockMvc.perform(get("/api/instructors/no-enrollments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(is(1)))
                .andExpect(jsonPath("$[0].name").value("Dr. Brown"));
    }
}