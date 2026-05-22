package com.seleniumfit.service;

import com.seleniumfit.dto.AlunoDTO;
import com.seleniumfit.entity.Aluno;
import com.seleniumfit.exception.ResourceNotFoundException;
import com.seleniumfit.mapper.AlunoMapper;
import com.seleniumfit.repository.AlunoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoServiceImpl
        implements AlunoService {

    private final AlunoRepository repository;
    private final AlunoMapper mapper;

    public AlunoServiceImpl(
            AlunoRepository repository,
            AlunoMapper mapper
    ){

        this.repository=repository;
        this.mapper=mapper;

    }

    @Override
    public AlunoDTO salvar(AlunoDTO dto){

        Aluno aluno =
                mapper.toEntity(dto);

        aluno =
                repository.save(aluno);

        return mapper.toDTO(aluno);

    }

    @Override
    public AlunoDTO buscarPorId(Long id){

        Aluno aluno =
                repository.findById(id)

                        .orElseThrow(

                                () ->
                                        new ResourceNotFoundException(
                                                "Aluno não encontrado"
                                        )

                        );

        return mapper.toDTO(aluno);

    }

    @Override
    public List<AlunoDTO> listar(){

        return repository.findAll()

                .stream()

                .map(mapper::toDTO)

                .toList();

    }

    @Override
    public void deletar(Long id){

        buscarPorId(id);

        repository.deleteById(id);

    }

}