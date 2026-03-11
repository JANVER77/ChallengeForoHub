package com.alura.ChallengeForoHub.services;

import com.alura.ChallengeForoHub.dto.usuario.UsuarioRpDTO;
import com.alura.ChallengeForoHub.dto.usuario.UsuarioRqDTO;
import com.alura.ChallengeForoHub.models.Perfil;
import com.alura.ChallengeForoHub.models.Usuario;
import com.alura.ChallengeForoHub.repositories.PerfilRepository;
import com.alura.ChallengeForoHub.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PerfilRepository perfilRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public UsuarioRpDTO registrar(UsuarioRqDTO usuarioRq){
        if (usuarioRepository.findByCorreo(usuarioRq.email()).isPresent()){
            throw new RuntimeException("El email ya existe en el sistema");
        }

        var usuario = new Usuario();
        usuario.setNombre(usuarioRq.nombre());
        usuario.setCorreo(usuarioRq.email());
        usuario.setContrasena(passwordEncoder.encode(usuarioRq.contrasena()));

        var perfilUsuario = perfilRepository.findByPerfil("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        usuario.setPerfiles(Set.of(perfilUsuario));

        var guardarUsuario = usuarioRepository.save(usuario);

        return UsuarioRpDTO.fromEntity(guardarUsuario);
    }

    public Usuario buscarPorEmail(String email){
        return usuarioRepository.findByCorreo(email).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public List<UsuarioRpDTO> buscarTodos(){
        return usuarioRepository.findAll().stream()
                .map(UsuarioRpDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public UsuarioRpDTO buscarPorId(Long id){
        var usuario = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return UsuarioRpDTO.fromEntity(usuario);
    }

    public UsuarioRpDTO asignarPerfil(Long usuarioId, Long perfilId){
        var usuario = usuarioRepository.findById(usuarioId).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        var perfil = perfilRepository.findById(perfilId).orElseThrow(() -> new RuntimeException("Perfil no encontrado"));

        usuario.getPerfiles().add(perfil);
        var actualizarPerfil = usuarioRepository.save(usuario);

        return UsuarioRpDTO.fromEntity(actualizarPerfil);
    }

    public List<UsuarioRpDTO> listarTodos() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioRpDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
