package com.example.student;

import com.example.student.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class StudentApiTest {

    @Autowired MockMvc mvc;
    @Autowired StudentRepository repository;

    @BeforeEach
    void clean() {
        repository.deleteAll();
    }

    private static String json(String code, String name, String email) {
        return """
                {"studentCode":"%s","fullName":"%s","dateOfBirth":"2004-01-02",
                 "gender":"MALE","className":"CNTT01","email":"%s","phone":""}
                """.formatted(code, name, email);
    }

    private Long create(String code, String email) throws Exception {
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content(json(code, "Sinh viên", email)))
                .andExpect(status().isCreated());
        return repository.findByStudentCode(code).orElseThrow().getId();
    }

    @Test
    void createUpdateDelete() throws Exception {
        Long id = create("SV1", "a@example.com");

        mvc.perform(put("/api/students/" + id).contentType(MediaType.APPLICATION_JSON)
                        .content(json("SV1", "Tên mới", "a@example.com")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Tên mới"));

        mvc.perform(get("/api/students").param("keyword", "tên"))
                .andExpect(jsonPath("$.length()").value(1));

        mvc.perform(delete("/api/students/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/students/" + id)).andExpect(status().isNotFound());
    }

    @Test
    void rejectsDuplicates() throws Exception {
        create("SV1", "a@example.com");
        Long second = create("SV2", "b@example.com");

        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content(json("SV1", "X", "")))
                .andExpect(status().isConflict());
        mvc.perform(put("/api/students/" + second).contentType(MediaType.APPLICATION_JSON)
                        .content(json("SV2", "X", "a@example.com")))
                .andExpect(status().isConflict());
    }

    @Test
    void allowsManyStudentsWithoutEmail() throws Exception {
        create("SV1", "");
        create("SV2", "");
        assertEquals(2, repository.count());
    }

    @Test
    void rejectsInvalidData() throws Exception {
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON).content(json("", "X", "sai-email")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Email không hợp lệ; Mã sinh viên không được để trống"));
    }

    @Test
    void missingStudentReturns404() throws Exception {
        mvc.perform(delete("/api/students/999999")).andExpect(status().isNotFound());
        mvc.perform(put("/api/students/999999").contentType(MediaType.APPLICATION_JSON).content(json("SV9", "X", "")))
                .andExpect(status().isNotFound());
    }
}
