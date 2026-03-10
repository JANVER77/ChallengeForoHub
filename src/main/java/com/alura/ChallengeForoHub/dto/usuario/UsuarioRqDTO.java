package com.alura.ChallengeForoHub.dto.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRqDTO(
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,
        @NotBlank(message = "Email obligatorio")

        @Email(message = "Formato invalido")

        String email,
        @NotBlank(message = "Contraseña obligatoria")

        @Size(message = "Contraseña minimo 6 caracteres", min = 6)

        String contrasena
) {
}
