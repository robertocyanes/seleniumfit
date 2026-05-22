package com.seleniumfit.unit;

import com.seleniumfit.entity.Treino;
import com.seleniumfit.exception.ResourceNotFoundException;
import com.seleniumfit.repository.TreinoRepository;
import com.seleniumfit.service.TreinoServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TreinoServiceTest {

    @Mock
    private TreinoRepository repository;

    @InjectMocks
    private TreinoServiceImpl service;

    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

    }

    @Test
    void deveSalvarTreino() {

        Treino treino =
                new Treino(
                        1L,
                        "Hipertrofia",
                        "Avançado"
                );

        when(
                repository.save(treino)
        ).thenReturn(treino);

        Treino salvo =
                service.salvar(treino);

        assertEquals(
                "Hipertrofia",
                salvo.getNome()
        );

    }

    @Test
    void deveLancarErroQuandoTreinoNaoExiste() {

        when(
                repository.findById(99L)
        )

                .thenReturn(
                        Optional.empty()
                );

        assertThrows(

                ResourceNotFoundException.class,

                () -> service.buscarPorId(99L)

        );

    }
}