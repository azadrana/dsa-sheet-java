package com.learning.studentapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * INTEGRATION test: the full application (controller -> service -> repository -> H2)
 * is started, and one test walks through the whole CRUD lifecycle.
 */
@SpringBootTest(properties = "app.seed-data=false")
@AutoConfigureMockMvc
class StudentApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void fullCrudFlow() throws Exception {
        String body = """
                {"name": "Zoya", "email": "zoya@example.com", "age": 24, "course": "Microservices"}
                """;

        // CREATE
        MvcResult created = mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andReturn();
        String location = created.getResponse().getHeader("Location");

        // READ
        mockMvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("zoya@example.com"));

        // DUPLICATE -> 409
        mockMvc.perform(post("/api/v1/students").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isConflict());

        // LIST with pagination + filter
        mockMvc.perform(get("/api/v1/students").param("course", "microservices").param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Zoya"))
                .andExpect(jsonPath("$.page.totalElements").value(1));

        // UPDATE
        mockMvc.perform(put(location).contentType(MediaType.APPLICATION_JSON).content("""
                        {"name": "Zoya Khan", "email": "zoya@example.com", "age": 25, "course": "Microservices"}
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Zoya Khan"));

        // DELETE, then GET -> 404
        mockMvc.perform(delete(location)).andExpect(status().isNoContent());
        mockMvc.perform(get(location)).andExpect(status().isNotFound());
    }

    @Test
    void healthEndpointIsUp() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}
