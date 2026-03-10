package com.alura.ChallengeForoHub.dto.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoRqDTO(
        @NotBlank(message = "Titulo es requerido")
        String titulo,
        @NotBlank(message = "Debes escribir un mensaje")
        String mensaje,
        @NotNull(message = "Debes estar en un curso")
        Long cursoId
) {
}
