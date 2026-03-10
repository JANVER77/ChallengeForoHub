package com.alura.ChallengeForoHub.dto.curso;

import com.alura.ChallengeForoHub.models.Curso;

public record CursoRpDTO(
        Long id,
        String nombre,
        String categoria
) {
    public static CursoRpDTO fromEntity(Curso curso) {
        return new CursoRpDTO(
                curso.getId(),
                curso.getNombre(),
                curso.getCategoria()
        );
    }
}
