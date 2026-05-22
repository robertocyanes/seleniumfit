package com.seleniumfit.service;

import com.seleniumfit.entity.Aluno;
import com.seleniumfit.entity.Matricula;
import com.seleniumfit.entity.Treino;

import com.seleniumfit.exception.ResourceNotFoundException;

import com.seleniumfit.repository.AlunoRepository;
import com.seleniumfit.repository.MatriculaRepository;
import com.seleniumfit.repository.TreinoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaServiceImpl implements MatriculaService {

    private final MatriculaRepository repository;

    private final AlunoRepository alunoRepository;

    private final TreinoRepository treinoRepository;

    public MatriculaServiceImpl(
            MatriculaRepository repository,
            AlunoRepository alunoRepository,
            TreinoRepository treinoRepository
    ) {

        this.repository = repository;
        this.alunoRepository = alunoRepository;
        this.treinoRepository = treinoRepository;

    }

    @Override
    public Matricula salvar(Matricula matricula) {

        if (matricula == null) {

            throw new IllegalArgumentException(
                    "Matrícula não pode ser nula"
            );

        }

        if (matricula.getAluno() == null) {

            throw new ResourceNotFoundException(
                    "Aluno não informado"
            );

        }

        if (matricula.getTreino() == null) {

            throw new ResourceNotFoundException(
                    "Treino não informado"
            );

        }

        Long alunoId =
                matricula
                        .getAluno()
                        .getId();

        Long treinoId =
                matricula
                        .getTreino()
                        .getId();

        Aluno aluno =
                alunoRepository
                        .findById(alunoId)

                        .orElseThrow(

                                () ->
                                        new ResourceNotFoundException(
                                                "Aluno não encontrado"
                                        )

                        );

        Treino treino =
                treinoRepository
                        .findById(treinoId)

                        .orElseThrow(

                                () ->
                                        new ResourceNotFoundException(
                                                "Treino não encontrado"
                                        )

                        );

        matricula.setAluno(aluno);

        matricula.setTreino(treino);

        return repository.save(matricula);

    }

    @Override
    public List<Matricula> listar() {

        return repository.findAll();

    }

    @Override
    public Matricula buscarPorId(Long id) {

        return repository

                .findById(id)

                .orElseThrow(

                        () ->
                                new ResourceNotFoundException(
                                        "Matrícula não encontrada"
                                )

                );

    }

    @Override
    public void deletar(Long id) {

        Matricula matricula =
                buscarPorId(id);

        repository.delete(matricula);

    }

}