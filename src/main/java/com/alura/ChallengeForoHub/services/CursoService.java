package com.alura.ChallengeForoHub.services;

import com.alura.ChallengeForoHub.dto.curso.CursoRpDTO;
import com.alura.ChallengeForoHub.dto.curso.CursoRqDTO;
import com.alura.ChallengeForoHub.models.Curso;
import com.alura.ChallengeForoHub.repositories.CursoRepository;
import com.alura.ChallengeForoHub.repositories.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CursoService {
    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    public CursoRpDTO crear(CursoRqDTO cursoRq) {
        if (cursoRepository.existsByNombre(cursoRq.nombre())){
            throw new RuntimeException("Curso ya existe");
        }

        var curso = new Curso();
        curso.setNombre(cursoRq.nombre());
        curso.setCategoria(cursoRq.categoria());

        var guardarCurso = cursoRepository.save(curso);
        return CursoRpDTO.fromEntity(guardarCurso);
    }

    public List<CursoRpDTO> listarTodos(){
        return cursoRepository.findAll().stream()
                .map(CursoRpDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public CursoRpDTO buscarPorId(Long id){
        var curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        return CursoRpDTO.fromEntity(curso);
    }

    public List<CursoRpDTO> buscarPorCategoria(String categoria){
        return cursoRepository.findByCategoria(categoria).stream()
                .map(CursoRpDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public  CursoRpDTO actualizar(Long id, CursoRqDTO cursoRq){
        var curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        if (cursoRq.nombre() != null){
            curso.setNombre(cursoRq.nombre());
        }
        if (cursoRq.categoria() != null){
            curso.setCategoria(cursoRq.categoria());
        }

        var actualizarCurso = cursoRepository.save(curso);
        return CursoRpDTO.fromEntity(actualizarCurso);
    }

    public void eliminar(Long id){
        if (topicoRepository.existsByCurso(id)){
            throw new RuntimeException("No se puede eliminar un curso con topicos");
        }
        cursoRepository.deleteById(id);
    }

    public long contarPorCategoria(String categoria){
        return cursoRepository.countByCategoria(categoria);
    }
}
