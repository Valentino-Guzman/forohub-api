package com.alura.forohub.domain.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosUsuario(
        @NotNull Long id,
        @NotBlank String nombre,
        @Email String correo
) {
    public DatosUsuario(Usuario autor) {
        this(autor.getId(), autor.getNombre(), autor.getCorreo());
    }
}
