package com.alura.ChallengeForoHub.dto.usuario;

import com.alura.ChallengeForoHub.models.Perfil;
import com.alura.ChallengeForoHub.models.Usuario;

import java.util.Set;
import java.util.stream.Collectors;

public record UsuarioRpDTO(
    Long id,
    String nombre,
    String email,
    Set<String> pefiles
) {
    public static UsuarioRpDTO fromEntity(Usuario usuario){
        Set<String> perfiles = usuario.getPerfiles().stream()
                .map(Perfil::getPerfil)
                .collect(Collectors.toSet());

        return new UsuarioRpDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                perfiles
        );
    }
}
