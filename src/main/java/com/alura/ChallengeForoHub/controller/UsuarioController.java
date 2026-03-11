package com.alura.ChallengeForoHub.controller;

import com.alura.ChallengeForoHub.dto.usuario.UsuarioRpDTO;
import com.alura.ChallengeForoHub.dto.usuario.UsuarioRqDTO;
import com.alura.ChallengeForoHub.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioRpDTO> registrarUsuario(@RequestBody @Valid UsuarioRqDTO usuarioRq, UriComponentsBuilder uriBuilder) {
        var response = usuarioService.registrar(usuarioRq);

        URI url = uriBuilder.path("/usuarios/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(url).body(response);
    }

    @GetMapping
    public ResponseEntity<List<UsuarioRpDTO>> listarUsuarios() {
        List<UsuarioRpDTO> response = usuarioService.listarTodos();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioRpDTO> buscarPorId(@PathVariable Long id) {
        UsuarioRpDTO response = usuarioService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{usuarioId}/perfiles/{perfilId}")
    public ResponseEntity<UsuarioRpDTO> asignarPerfil(@PathVariable Long usuarioId, @PathVariable Long perfilId) {
        var response = usuarioService.asignarPerfil(usuarioId, perfilId);
        return ResponseEntity.ok(response);
    }


}
