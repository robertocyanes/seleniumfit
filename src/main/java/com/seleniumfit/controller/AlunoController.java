package com.seleniumfit.controller;

import com.seleniumfit.dto.AlunoDTO;
import com.seleniumfit.service.AlunoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(
            AlunoService service
    ){

        this.service=service;

    }

    @PostMapping
    public AlunoDTO criar(

            @RequestBody
            AlunoDTO dto

    ){

        return service.salvar(dto);

    }

    @GetMapping("/{id}")
    public AlunoDTO buscar(

            @PathVariable
            Long id

    ){

        return service.buscarPorId(id);

    }

    @GetMapping
    public List<AlunoDTO> listar(){

        return service.listar();

    }

    @DeleteMapping("/{id}")
    public void deletar(

            @PathVariable
            Long id

    ){

        service.deletar(id);

    }

}