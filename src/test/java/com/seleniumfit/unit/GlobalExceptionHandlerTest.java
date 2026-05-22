package com.seleniumfit.unit;

import com.seleniumfit.exception.GlobalExceptionHandler;
import com.seleniumfit.exception.ResourceNotFoundException;

import org.junit.jupiter.api.Test;

import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =

            new GlobalExceptionHandler();

    @Test
    void deveTratarResourceNotFound() {

        ResourceNotFoundException ex =

                new ResourceNotFoundException(
                        "Aluno não encontrado"
                );

        ResponseEntity<String> response =

                handler.handleResourceNotFound(
                        ex
                );

        assertEquals(
                404,
                response.getStatusCode().value()
        );

        assertEquals(
                "Aluno não encontrado",
                response.getBody()
        );

    }

}