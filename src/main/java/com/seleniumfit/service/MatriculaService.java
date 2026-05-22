package com.seleniumfit.service;

import com.seleniumfit.entity.Matricula;

import java.util.List;

public interface MatriculaService {

    Matricula salvar(
            Matricula matricula
    );

    List<Matricula> listar();

    Matricula buscarPorId(
            Long id
    );

    void deletar(
            Long id
    );

}