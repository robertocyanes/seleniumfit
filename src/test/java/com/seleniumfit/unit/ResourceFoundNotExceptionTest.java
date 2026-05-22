package com.seleniumfit.unit;

import com.seleniumfit.exception.ResourceNotFoundException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResourceNotFoundExceptionTest {

    @Test
    void deveCriarMensagemErro() {

        ResourceNotFoundException erro =

                new ResourceNotFoundException(
                        "Aluno não encontrado"
                );

        assertEquals(

                "Aluno não encontrado",

                erro.getMessage()

        );

    }

}