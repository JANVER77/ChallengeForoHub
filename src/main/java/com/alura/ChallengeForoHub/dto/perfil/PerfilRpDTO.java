package com.alura.ChallengeForoHub.dto.perfil;

import com.alura.ChallengeForoHub.models.Perfil;

public record PerfilRpDTO(
        Long id,
        String nombre
) {
    public static PerfilRpDTO fromEntity(Perfil perfil) {
        return new PerfilRpDTO(
                perfil.getId(),
                perfil.getPerfil()
        );
    }
}
