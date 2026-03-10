package com.alura.ChallengeForoHub.dto.respuesta;

import com.alura.ChallengeForoHub.models.Respuesta;

import java.time.LocalDateTime;

public record RespuestaRpDTO(
        Long id,
        String mensaje,
        LocalDateTime fechaCreacion,
        String autorNombre,
        Boolean estado
) {
    public static RespuestaRpDTO fromEntity(Respuesta respuesta) {
        return new RespuestaRpDTO(
                respuesta.getId(),
                respuesta.getMensaje(),
                respuesta.getFechaCreacion(),
                respuesta.getAutor() != null ? respuesta.getAutor().getNombre() : "Usuario desconocido",
                respuesta.getEstado() != null ? respuesta.getEstado() : false
        );
    }
}
