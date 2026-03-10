package com.alura.ChallengeForoHub.repositories;

import com.alura.ChallengeForoHub.models.Usuario;
import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepositoryImplementation<Usuario, Long> {
    Optional<Usuario> findByCorreo(String email);
}
