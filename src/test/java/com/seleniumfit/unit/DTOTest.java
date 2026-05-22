package com.seleniumfit.unit;

import com.seleniumfit.dto.AlunoDTO;
import com.seleniumfit.entity.Aluno;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DTOTest {

    @Test
    void deveConverterAlunoParaDTO() {

        Aluno aluno = new Aluno(
                1L,
                "Roberto",
                30,
                "Premium"
        );

        AlunoDTO dto = new AlunoDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getIdade(),
                aluno.getPlano()
        );

        assertEquals(
                aluno.getId(),
                dto.getId()
        );

        assertEquals(
                aluno.getNome(),
                dto.getNome()
        );

        assertEquals(
                aluno.getPlano(),
                dto.getPlano()
        );

    }

}