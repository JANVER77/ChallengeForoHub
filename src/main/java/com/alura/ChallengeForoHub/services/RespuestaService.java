package com.alura.ChallengeForoHub.services;

import com.alura.ChallengeForoHub.dto.respuesta.RespuestaRpDTO;
import com.alura.ChallengeForoHub.dto.respuesta.RespuestaRqDTO;
import com.alura.ChallengeForoHub.models.EstadoTopico;
import com.alura.ChallengeForoHub.models.Respuesta;
import com.alura.ChallengeForoHub.repositories.RespuestaRepository;
import com.alura.ChallengeForoHub.repositories.TopicoRepository;
import com.alura.ChallengeForoHub.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RespuestaService {
    @Autowired
    private RespuestaRepository respuestaRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    @Lazy
    private TopicoService topicoService;


    public RespuestaRpDTO crear(RespuestaRqDTO respuestaRq, Long autorId){
        var topico = topicoRepository.findById(respuestaRq.topicoId())
                .orElseThrow(()-> new RuntimeException("Topico no encontrado"));

        var autor = usuarioRepository.findById(autorId)
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));

        var respuesta = new Respuesta();
        respuesta.setMensaje(respuestaRq.mensaje());
        respuesta.setTopico(topico);
        respuesta.setAutor(autor);
        respuesta.setFechaCreacion(LocalDateTime.now());
        respuesta.setEstado(false);

        var guardarRespuesta = respuestaRepository.save(respuesta);

        if(topico.getStatus() == EstadoTopico.SIN_RESPUESTA) {
            topico.setStatus(EstadoTopico.RESPONDIDO);
            topicoRepository.save(topico);
        }
        return RespuestaRpDTO.fromEntity(guardarRespuesta);
    }

    public List<RespuestaRpDTO> listarPorTopico(Long topicoId){
        if(!topicoRepository.findById(topicoId).isPresent()){
            throw new RuntimeException("Topico no encontrado");
        }
        return respuestaRepository.findByTopicoId(topicoId).stream()
                .map(RespuestaRpDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public RespuestaRpDTO buscarPorId(Long id){
        var respuesta = respuestaRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Respuesta no encontrada"));
        return RespuestaRpDTO.fromEntity(respuesta);
    }

    public RespuestaRpDTO actualizar(Long id, String mensaje, Long autorId){
        var respuesta = respuestaRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Respuesta no encontrada"));

        if (!respuesta.getAutor().getId().equals(autorId)) {
            throw new RuntimeException("Usuario no encontrado");
        }

        if (respuesta.getEstado()){
            throw new RuntimeException("No se puede modificar una respuesta solucionada");
        }
        respuesta.setMensaje(mensaje);
        var actualizarRespuesta = respuestaRepository.save(respuesta);
        return RespuestaRpDTO.fromEntity(actualizarRespuesta);
    }

    public void eliminar(Long id, Long usuarioId, boolean esAdministrador){
        var respuesta = respuestaRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Respuesta no encontrada"));

        if (!esAdministrador && !respuesta.getAutor().getId().equals(usuarioId)) {
            throw new RuntimeException("No tiene autorizacion para eliminarla respuesta");
        }

        if (respuesta.getEstado()){
            throw new RuntimeException("No se puede eliminar una respuesta solucionada");
        }

        respuestaRepository.deleteById(id);
    }

    public RespuestaRpDTO marcarSolucionado(Long respuestaId, Long usuarioId){
        var respuesta = respuestaRepository.findById(respuestaId)
                .orElseThrow(()-> new RuntimeException("Respuesta no encontrada"));
        var topico = respuesta.getTopico();

        if (!topico.getAutor().getId().equals(usuarioId)) {
            throw new RuntimeException("Solo el autor del topico puede marcar solucionado");
        }

        if (topico.getRespuestas() != null){
            topico.getRespuestas().stream()
                    .filter(Respuesta::getEstado)
                    .findFirst()
                    .ifPresent(r -> {
                        r.setEstado(false);
                        respuestaRepository.save(r);
                    });
        }

        respuesta.setEstado(true);
        var actualizarRespuesta = respuestaRepository.save(respuesta);

        topicoService.marcarSolucionado(topico.getId());
        return RespuestaRpDTO.fromEntity(actualizarRespuesta);
    }

    public long contarPorTopico(Long id){
        return respuestaRepository.countByTopicoId(id);
    }

}
