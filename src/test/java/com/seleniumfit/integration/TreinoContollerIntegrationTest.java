package com.seleniumfit.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.seleniumfit.entity.Treino;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TreinoControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Deve criar treino")
    void deveCriarTreino() throws Exception {

        Treino treino =
                new Treino(null,
                        "Hipertrofia",
                        "Intermediario");

        mockMvc.perform(post("/treinos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(treino)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome")
                        .value("Hipertrofia"));
    }

    @Test
    @DisplayName("Deve listar treinos")
    void deveListarTreinos() throws Exception {

        mockMvc.perform(get("/treinos"))
                .andExpect(status().isOk());
    }

}