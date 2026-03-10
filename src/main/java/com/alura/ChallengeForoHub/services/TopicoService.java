package com.alura.ChallengeForoHub.services;

import com.alura.ChallengeForoHub.dto.topico.TopicoRpDTO;
import com.alura.ChallengeForoHub.dto.topico.TopicoRqDTO;
import com.alura.ChallengeForoHub.models.Curso;
import com.alura.ChallengeForoHub.models.EstadoTopico;
import com.alura.ChallengeForoHub.models.Topico;
import com.alura.ChallengeForoHub.models.Usuario;
import com.alura.ChallengeForoHub.repositories.CursoRepository;
import com.alura.ChallengeForoHub.repositories.TopicoRepository;
import com.alura.ChallengeForoHub.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TopicoService {
    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public TopicoRpDTO crear(TopicoRpDTO request, Long autorId) {

        Curso curso = cursoRepository.findById(request.id())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        Usuario autor = usuarioRepository.findById(autorId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (topicoRepository.existsByTitulo(request.titulo())) {
            throw new RuntimeException("Ya existe un tópico con ese título");
        }

        Topico topico = new Topico();
        topico.setTitulo(request.titulo());
        topico.setMensaje(request.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);
        topico.setFechaCreacion(LocalDateTime.now());
        topico.setStatus(EstadoTopico.SIN_RESPUESTA);

        Topico guardado = topicoRepository.save(topico);

        return TopicoRpDTO.desdeTopico(guardado);
    }

    public List<TopicoRpDTO> listarTodos() {
        return topicoRepository.findAll()
                .stream()
                .map(TopicoRpDTO::desdeTopico)
                .collect(Collectors.toList());
    }

    public TopicoRpDTO buscarPorId(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));
        return TopicoRpDTO.desdeTopico(topico);
    }

    public List<TopicoRpDTO> buscarPorCurso(Long cursoId) {
        return topicoRepository.findByCursoId(cursoId)
                .stream()
                .map(TopicoRpDTO::desdeTopico)
                .collect(Collectors.toList());
    }

    public List<TopicoRpDTO> buscarPorAutor(Long autorId) {
        return topicoRepository.findByAutorId(autorId)
                .stream()
                .map(TopicoRpDTO::desdeTopico)
                .collect(Collectors.toList());
    }

    public TopicoRpDTO actualizar(Long id, TopicoRqDTO request, Long usuarioId) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        if (!topico.getAutor().getId().equals(usuarioId)) {
            throw new RuntimeException("No tienes permiso para modificar este tópico");
        }

        if (request.titulo() != null) {
            topico.setTitulo(request.titulo());
        }
        if (request.mensaje() != null) {
            topico.setMensaje(request.mensaje());
        }
        if (request.cursoId() != null) {
            Curso curso = cursoRepository.findById(request.cursoId())
                    .orElseThrow(() -> new RuntimeException("Curso no encontrado"));
            topico.setCurso(curso);
        }

        Topico actualizado = topicoRepository.save(topico);
        return TopicoRpDTO.desdeTopico(actualizado);
    }

    public void eliminar(Long id, Long usuarioId, boolean esAdmin) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        if (!esAdmin && !topico.getAutor().getId().equals(usuarioId)) {
            throw new RuntimeException("No tienes permiso para eliminar este tópico");
        }

        topicoRepository.deleteById(id);
    }

    public TopicoRpDTO marcarSolucionado(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        topico.setStatus(EstadoTopico.SOLUCIONADO);
        Topico actualizado = topicoRepository.save(topico);

        return TopicoRpDTO.desdeTopico(actualizado);
    }
}
