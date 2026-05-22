package com.seleniumfit.dto;

import jakarta.validation.constraints.NotNull;

public record MatriculaDTO(

        @NotNull
        Long alunoId,

        @NotNull
        Long treinoId

) {
}