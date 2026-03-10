package com.alura.ChallengeForoHub.dto.curso;

import jakarta.validation.constraints.NotBlank;

public record CursoRqDTO (
        @NotBlank(message = "El nombre del curso es obligatorio")
        String nombre,

        @NotBlank(message = "La categoría es obligatoria")
        String categoria
) {

}
