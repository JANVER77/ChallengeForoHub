package com.alura.ChallengeForoHub.repositories;

import com.alura.ChallengeForoHub.models.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PerfilRepository extends JpaRepository<Perfil, Long> {
    Optional<Perfil> findByNombre(String nombre);

}
