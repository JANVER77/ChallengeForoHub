package com.alura.ChallengeForoHub.repositories;

import com.alura.ChallengeForoHub.models.Respuesta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {
    List<Respuesta> findByTopicoId(Long topicoId);

    long countByTopicoId(Long id);
}
