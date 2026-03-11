package com.alura.ChallengeForoHub.controller;

import com.alura.ChallengeForoHub.dto.topico.TopicoRpDTO;
import com.alura.ChallengeForoHub.dto.topico.TopicoRqDTO;
import com.alura.ChallengeForoHub.services.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    public ResponseEntity<TopicoRpDTO> crearTopico(@RequestBody @Valid TopicoRqDTO topicoRq, UriComponentsBuilder uriBuilder){
        Long autor = 1L;

        var response = topicoService.crear(topicoRq, autor);

        URI url = uriBuilder.path("/topicos/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(url).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TopicoRpDTO>> listarTopicos(){
        List<TopicoRpDTO> response = topicoService.listarTodos();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoRpDTO> buscarPorId(@PathVariable Long id){
        TopicoRpDTO response = topicoService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<TopicoRpDTO>> buscarPorCurso(@PathVariable Long cursoId){
        List<TopicoRpDTO> response = topicoService.buscarPorCurso(cursoId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoRpDTO> actualizarTopico(@PathVariable Long id, @RequestBody @Valid TopicoRqDTO topicoRq){

        Long usuario = 1L;
        var response = topicoService.actualizar(id, topicoRq, usuario);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id){
        Long usuario = 1L;
        boolean esAdmin = false;

        topicoService.eliminar(usuario,id, esAdmin);
        return ResponseEntity.noContent().build();
    }
}
