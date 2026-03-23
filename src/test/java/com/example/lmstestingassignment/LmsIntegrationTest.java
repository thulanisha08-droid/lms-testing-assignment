package com.example.lmstestingassignment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class LmsIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    // --- INTEGRATION TEST 1: Retrieve Student Enrollments (F1) ---
    @Test
    public void integrationTestF1() throws Exception {
        // Checking real data for S001
        mockMvc.perform(get("/api/students/S001/enrollments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(is(2)))
                .andExpect(jsonPath("$[0]").value("Software Dev Tools"))
                .andExpect(jsonPath("$[1]").value("Machine Learning"));
    }

    // --- INTEGRATION TEST 2: List Active Students (F2) ---
    @Test
    public void integrationTestF2() throws Exception {
        // There are 3 active students in your real service (S001, S002, S003)
        mockMvc.perform(get("/api/students/active"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(is(3)))
                .andExpect(jsonPath("$[0].name").value("Thuls"))
                .andExpect(jsonPath("$[1].name").value("Wesh"))
                .andExpect(jsonPath("$[2].name").value("Lim"));
    }

    // --- INTEGRATION TEST 3: Identify Most Active Instructor (F3) ---
    @Test
    public void integrationTestF3() throws Exception {
        // Prof. Jones has the most students (120) in your real service
        mockMvc.perform(get("/api/instructors/most-active"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Prof. Jones"))
                .andExpect(jsonPath("$.enrolledStudents").value(is(120)));
    }

    // --- INTEGRATION TEST 4: Instructors with No Enrollments (F4) ---
    @Test
    public void integrationTestF4() throws Exception {
        // Dr. Brown has 0 students in your real service
        mockMvc.perform(get("/api/instructors/no-enrollments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(is(1)))
                .andExpect(jsonPath("$[0].name").value("Dr. Brown"));
    }
}