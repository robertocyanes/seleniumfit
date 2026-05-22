package com.seleniumfit.integration;

import com.seleniumfit.entity.Aluno;
import com.seleniumfit.repository.AlunoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AlunoControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository repository;

    private Aluno aluno;

    @BeforeEach
    void setup() {

        repository.deleteAll();

        aluno = repository.save(
                new Aluno(
                        null,
                        "Roberto",
                        25,
                        "Premium"
                )
        );

    }

    @Test
    void deveBuscarAluno() throws Exception {

        mockMvc.perform(
                        get("/alunos/" + aluno.getId())
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Roberto"))
                .andExpect(jsonPath("$.idade").value(25))
                .andExpect(jsonPath("$.plano").value("Premium"));

    }

    @Test
    void deveRetornar404QuandoAlunoNaoExiste() throws Exception {

        mockMvc.perform(
                        get("/alunos/999")
                )
                .andExpect(status().isNotFound());

    }

}