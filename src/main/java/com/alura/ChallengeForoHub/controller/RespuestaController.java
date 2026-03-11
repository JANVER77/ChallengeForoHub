package com.alura.ChallengeForoHub.controller;

import com.alura.ChallengeForoHub.dto.respuesta.RespuestaActualizarDTO;
import com.alura.ChallengeForoHub.dto.respuesta.RespuestaRpDTO;
import com.alura.ChallengeForoHub.dto.respuesta.RespuestaRqDTO;
import com.alura.ChallengeForoHub.services.RespuestaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {
    @Autowired
    private RespuestaService respuestaService;

    @PostMapping
    public ResponseEntity<RespuestaRpDTO> crearRespuesta(@RequestBody RespuestaRqDTO respuestaRq, UriComponentsBuilder uriBuilder) {
        Long autorId = 1L;

        var response = respuestaService.crear(respuestaRq, autorId);
        URI url = uriBuilder.path("/respuestas/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(url).body(response);
    }

    @GetMapping("/topico/{topicoId}")
    public ResponseEntity<List<RespuestaRpDTO>> listarRespuestasTopico(@PathVariable Long topicoId){
        List<RespuestaRpDTO> response = respuestaService.listarPorTopico(topicoId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespuestaRpDTO> buscarPorId(@PathVariable Long id){
        var response = respuestaService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RespuestaRpDTO> actualizarRespuesta(@PathVariable Long id, @RequestBody @Valid RespuestaActualizarDTO mensaje){
        var autorId = 1L;
        var response = respuestaService.actualizar(id, mensaje.mensaje(), autorId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RespuestaRpDTO> eliminarRespuesta(@PathVariable Long id){
        var usuarioId = 1L;
        var esAdmin = false;

        respuestaService.eliminar(id, usuarioId, esAdmin);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/estado")
    public ResponseEntity<RespuestaRpDTO> marcarEstado(@PathVariable Long id){
        var usuarioId = 1L;
        var response = respuestaService.marcarSolucionado(id, usuarioId);
        return ResponseEntity.ok(response);
    }
}

