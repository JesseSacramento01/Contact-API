package com.example.contact_api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ContactApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateContact() throws Exception {
        mockMvc.perform(
                        post("/api/contacts")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                        {
                                            "name": "João Silva",
                                            "email": "joao@email.com",
                                            "phone": "912345678"
                                        }
                                        """)
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("João Silva"));
    }

    @Test
    void shouldReturnAllContacts() throws Exception {
        mockMvc.perform(
                post("/api/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Paulo Manuel",
                                    "email": "paulo@email.com",
                                    "phone": "912345678"
                                }
                                """)
        );

        mockMvc.perform(
                        get("/api/contacts")
                                .contentType(MediaType.APPLICATION_JSON)

                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1));

    }

    @Test
    void shouldReturnNotFoundForUnknownContact() throws Exception {
        mockMvc.perform(
                        get("/api/contacts/11112222211")
                                .contentType(MediaType.APPLICATION_JSON)

                )
                .andExpect(status().isNotFound());
    }
}
