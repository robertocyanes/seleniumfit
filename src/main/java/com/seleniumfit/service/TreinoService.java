package com.seleniumfit.service;

import com.seleniumfit.entity.Treino;

import java.util.List;

public interface TreinoService {

    Treino salvar(Treino treino);

    List<Treino> listar();

    Treino buscarPorId(Long id);

    void deletar(Long id);

}