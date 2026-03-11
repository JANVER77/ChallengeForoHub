package com.alura.ChallengeForoHub.dto.respuesta;

import jakarta.validation.constraints.NotBlank;

public record RespuestaActualizarDTO(
        @NotBlank(message = "Debe escribir un mensaje")
        String mensaje
) {
}
