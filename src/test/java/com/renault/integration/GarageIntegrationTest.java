package com.renault.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class GarageIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateGarage() throws Exception {

        String json = """
        {
          "name": "Garage Test",
          "address": "Casablanca",
          "phoneNumber": "0600000000",
          "email": "garage@test.com",
          "openingTimes": {
            "MONDAY": [
              { "startTime": "08:00", "endTime": "12:00" }
            ]
          }
        }
        """;

        mockMvc.perform(post("/api/garages/v1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Garage Test"))
                .andExpect(jsonPath("$.email").value("garage@test.com"));
    }

    @Test
    void shouldReturnBadRequest_whenNameIsEmpty() throws Exception {

        String json = """
    {
      "name": "",
      "address": "Casablanca",
      "phoneNumber": "0600000000",
      "email": "garage@test.com",
      "openingTimes": {
        "MONDAY": [
          { "startTime": "08:00", "endTime": "12:00" }
        ]
      }
    }
    """;

        mockMvc.perform(post("/api/garages/v1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").exists());
    }
}