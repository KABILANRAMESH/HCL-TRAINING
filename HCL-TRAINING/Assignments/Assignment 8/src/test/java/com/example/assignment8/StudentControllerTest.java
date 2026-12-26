package com.example.assignment8;

import com.example.assignment8.controller.StudentController;
import com.example.assignment8.repository.StudentRepository;
import com.example.assignment8.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.mock;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class StudentControllerTest {
    private final MockMvc mockMvc = MockMvcBuilders.standaloneSetup(
            new StudentController(new StudentService(mock(StudentRepository.class))))
            .build();

    @Test
    void testGradeEndpoint() throws Exception {
        mockMvc.perform(get("/students/grade").param("marks", "75"))
                .andExpect(status().isOk())
                .andExpect(content().string("Distinction"));
    }

    @Test
    void testInvalidMarksEndpoint() throws Exception {
        mockMvc.perform(get("/students/grade").param("marks", "101"))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Invalid marks"));
    }
}
