package com.alura.ChallengeForoHub.controller;

import com.alura.ChallengeForoHub.dto.usuario.UsuarioRpDTO;
import com.alura.ChallengeForoHub.dto.usuario.UsuarioRqDTO;
import com.alura.ChallengeForoHub.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;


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
}
