package com.example.studentgrade.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class StudentApiIntegrationTest {

    @Autowired private MockMvc mockMvc;

    @Test
    void returnsStudentGradeForValidRequest() throws Exception {
        mockMvc.perform(get("/students/1/grade").param("marks", "75"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value(1))
                .andExpect(jsonPath("$.studentName").value("Asha"))
                .andExpect(jsonPath("$.grade").value("B"));
    }

    @Test
    void mapsMissingStudentAndInvalidMarksToClientErrors() throws Exception {
        mockMvc.perform(get("/students/99/grade").param("marks", "50"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Student not found: 99"));

        mockMvc.perform(get("/students/1/grade").param("marks", "101"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Marks must be between 0 and 100"));
    }
}
