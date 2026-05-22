package com.seleniumfit.controller;

import com.seleniumfit.entity.Treino;
import com.seleniumfit.service.TreinoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/treinos")
public class TreinoController {

    private final TreinoService service;

    public TreinoController(
            TreinoService service
    ) {

        this.service = service;

    }

    @PostMapping
    public Treino criar(
            @RequestBody Treino treino
    ) {

        return service.salvar(treino);

    }

    @GetMapping
    public List<Treino> listar() {

        return service.listar();

    }

}