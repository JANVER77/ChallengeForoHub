package com.alura.ChallengeForoHub.dto.topico;

import com.alura.ChallengeForoHub.models.Topico;

import java.time.LocalDateTime;

public record TopicoRpDTO(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        String estado,
        String autor,
        String curso,
        int numRespuestas
) {
    public static TopicoRpDTO desdeTopico(Topico topico) {
       return new TopicoRpDTO(
               topico.getId(),
               topico.getTitulo(),
               topico.getMensaje(),
               topico.getFechaCreacion(),
               topico.getStatus().toString(),
               topico.getAutor().getNombre(),
               topico.getCurso().getNombre(),
               topico.getRespuestas() != null ? topico.getRespuestas().size() : 0
        );
    }
}
