package com.seleniumfit.unit;

import com.seleniumfit.dto.AlunoDTO;
import com.seleniumfit.entity.Aluno;
import com.seleniumfit.exception.ResourceNotFoundException;
import com.seleniumfit.mapper.AlunoMapper;
import com.seleniumfit.repository.AlunoRepository;
import com.seleniumfit.service.AlunoServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlunoServiceTest {

    @Mock
    private AlunoRepository repository;

    @Mock
    private AlunoMapper mapper;

    @InjectMocks
    private AlunoServiceImpl service;

    @Test
    void deveBuscarAlunoPorId() {

        Long id = 1L;

        Aluno aluno =
                new Aluno(
                        id,
                        "Roberto",
                        25,
                        "Premium"
                );

        AlunoDTO dto =
                new AlunoDTO(
                        id,
                        "Roberto",
                        25,
                        "Premium"
                );

        when(repository.findById(id))
                .thenReturn(Optional.of(aluno));

        when(mapper.toDTO(aluno))
                .thenReturn(dto);

        AlunoDTO resultado = service.buscarPorId(id);

        assertNotNull(resultado);
        assertEquals("Roberto", resultado.getNome());

        verify(repository).findById(id);
        verify(mapper).toDTO(aluno);
    }

    @Test
    void deveLancarExcecaoQuandoAlunoNaoExiste() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.buscarPorId(99L)
        );
    }

    @Test
    void deveListarAlunos() {

        Aluno aluno =
                new Aluno(
                        1L,
                        "Roberto",
                        25,
                        "Premium"
                );

        AlunoDTO dto =
                new AlunoDTO(
                        1L,
                        "Roberto",
                        25,
                        "Premium"
                );

        when(repository.findAll())
                .thenReturn(List.of(aluno));

        when(mapper.toDTO(aluno))
                .thenReturn(dto);

        List<AlunoDTO> lista = service.listar();

        assertEquals(1, lista.size());
        assertEquals("Roberto", lista.get(0).getNome());

        verify(repository).findAll();
    }

    @Test
    void deveSalvarAluno() {

        AlunoDTO dto =
                new AlunoDTO(
                        null,
                        "Roberto",
                        25,
                        "Premium"
                );

        Aluno entidade =
                new Aluno(
                        null,
                        "Roberto",
                        25,
                        "Premium"
                );

        Aluno salvo =
                new Aluno(
                        1L,
                        "Roberto",
                        25,
                        "Premium"
                );

        AlunoDTO retorno =
                new AlunoDTO(
                        1L,
                        "Roberto",
                        25,
                        "Premium"
                );

        when(mapper.toEntity(dto))
                .thenReturn(entidade);

        when(repository.save(entidade))
                .thenReturn(salvo);

        when(mapper.toDTO(salvo))
                .thenReturn(retorno);

        AlunoDTO resultado = service.salvar(dto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());

        verify(repository).save(entidade);
    }

    @Test
    void deveDeletarAluno() {

        Long id = 1L;

        Aluno aluno =
                new Aluno(
                        id,
                        "Roberto",
                        25,
                        "Premium"
                );

        AlunoDTO dto =
                new AlunoDTO(
                        id,
                        "Roberto",
                        25,
                        "Premium"
                );

        when(repository.findById(id))
                .thenReturn(Optional.of(aluno));

        when(mapper.toDTO(aluno))
                .thenReturn(dto);

        doNothing()
                .when(repository)
                .deleteById(id);

        service.deletar(id);

        verify(repository).deleteById(id);
    }

    @Test
    void deveLancarExcecaoAoDeletarAlunoInexistente() {

        when(repository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> service.deletar(999L)
        );
    }
}