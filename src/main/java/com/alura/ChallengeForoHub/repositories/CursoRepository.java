package com.alura.ChallengeForoHub.repositories;

import com.alura.ChallengeForoHub.models.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByCategoria(String categoria);
    boolean existsByNombre(String nombre);

    long countByCategoria(String categoria);
}
