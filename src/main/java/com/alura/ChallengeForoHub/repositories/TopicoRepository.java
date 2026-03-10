package com.alura.ChallengeForoHub.repositories;

import com.alura.ChallengeForoHub.models.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    List<Topico> findByCursoId(Long cursoId);
    List<Topico> findByAutorId(Long autorId);
    boolean existsByTitulo(String titulo);

    boolean existsByCurso(Long id);
}
