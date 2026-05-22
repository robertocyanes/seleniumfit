package com.seleniumfit.service;

import com.seleniumfit.dto.AlunoDTO;

import java.util.List;

public interface AlunoService {

    AlunoDTO salvar(AlunoDTO dto);

    AlunoDTO buscarPorId(Long id);

    List<AlunoDTO> listar();

    void deletar(Long id);

}