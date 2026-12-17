package com.example.contact_api;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class ContactApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;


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
                                    "name": "Mateus",
                                    "email": "mateus@email.com",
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

    @Test
    void shouldRejectInvalidContact() throws Exception {
        mockMvc.perform(
                post("/api/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(
                                """
                                        {
                                            "name": "",
                                            "email": "email-invalido",
                                            "phone": "912345678"
                                        }
                                """
                        )

        )
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldRejectDuplicateEmail() throws Exception{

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
        )
                .andExpect(status().isCreated());

        // Second test with the same email but with UPPER CASE
        mockMvc.perform(
                        post("/api/contacts")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                {
                                    "name": "Paulo Gustavo",
                                    "email": "PAULO@email.com",
                                    "phone": "933993121"
                                }
                                """)
                )
                .andExpect(status().isConflict()); // Should return conflict

    }


    @Test
    void shouldUpdateContact() throws Exception {
        MvcResult result = mockMvc.perform(
                post("/api/contacts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Paulo Gustavo",
                                    "email": "paulo@email.com",
                                    "phone": "933993121"
                                }
                                """)

        )
                .andExpect(status().isCreated())
                .andReturn();

                String response = result.getResponse().getContentAsString();


                long id = objectMapper.readTree(response)
                .get("id")
                .asLong();

        mockMvc.perform(
                put("/api/contacts/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Paulo Gustavo Silva",
                                    "email": "paulo007@email.com",
                                    "phone": "922993121"
                                }
                                """)


        )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Paulo Gustavo Silva"));

    }

    @Test
    void shouldDeleteContact() throws Exception {

        // Create
        MvcResult result = mockMvc.perform(
                        post("/api/contacts")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                                {
                                    "name": "José Fernando",
                                    "email": "jose@email.com",
                                    "phone": "915993121"
                                }
                                """)

                )
                .andExpect(status().isCreated())
                .andReturn();

                String response = result.getResponse().getContentAsString();

                long id = objectMapper.readTree(response)
                        .get("id")
                        .asLong();

        // delete
        mockMvc.perform(
                delete("/api/contacts/" + id)
                .contentType(MediaType.APPLICATION_JSON)

        )
                .andExpect(status().isNoContent());


        // get
        mockMvc.perform(
                get("/api/contacts/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
        )
                .andExpect(status().isNotFound());
    }


}

