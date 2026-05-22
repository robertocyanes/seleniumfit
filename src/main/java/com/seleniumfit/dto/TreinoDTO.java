package com.seleniumfit.dto;

import jakarta.validation.constraints.NotBlank;

public record TreinoDTO(

        @NotBlank
        String nome,

        @NotBlank
        String nivel

) {
}