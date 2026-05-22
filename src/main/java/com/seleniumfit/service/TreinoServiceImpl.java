package com.seleniumfit.service;

import com.seleniumfit.entity.Treino;

import com.seleniumfit.exception.ResourceNotFoundException;

import com.seleniumfit.repository.TreinoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TreinoServiceImpl
        implements TreinoService {

    private final TreinoRepository repository;

    public TreinoServiceImpl(
            TreinoRepository repository
    ) {

        this.repository = repository;

    }

    @Override
    public Treino salvar(
            Treino treino
    ) {

        return repository.save(treino);

    }

    @Override
    public List<Treino> listar() {

        return repository.findAll();

    }

    @Override
    public Treino buscarPorId(
            Long id
    ) {

        return repository.findById(id)

                .orElseThrow(

                        () ->
                                new ResourceNotFoundException(

                                        "Treino não encontrado: "
                                                + id

                                )

                );

    }

    @Override
    public void deletar(
            Long id
    ) {

        buscarPorId(id);

        repository.deleteById(id);

    }

}

