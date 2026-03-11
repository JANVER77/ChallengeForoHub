package com.alura.ChallengeForoHub.controller;

import com.alura.ChallengeForoHub.dto.curso.CursoRpDTO;
import com.alura.ChallengeForoHub.dto.curso.CursoRqDTO;
import com.alura.ChallengeForoHub.services.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {
    @Autowired
    private CursoService cursoService;

    public ResponseEntity<CursoRpDTO> crearCurso(@RequestBody @Valid CursoRqDTO cursoRq, UriComponentsBuilder uriBuilder) {
        var response = cursoService.crear(cursoRq);

        URI url = uriBuilder.path("/cursos/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(url).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CursoRpDTO>> listarCursos(){
        List<CursoRpDTO> response = cursoService.listarTodos();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoRpDTO> buscarPorId(@PathVariable Long id){
        var response = cursoService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<CursoRpDTO>> buscarPorCategoria(@PathVariable String categoria){
        List<CursoRpDTO>  response = cursoService.buscarPorCategoria(categoria);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoRpDTO> actualizarCurso(@PathVariable Long id, @RequestBody @Valid CursoRqDTO cursoRq) {
        var Response = cursoService.actualizar(id,cursoRq);
        return ResponseEntity.ok(Response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CursoRpDTO> eliminarCurso(@PathVariable Long id){
        cursoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
