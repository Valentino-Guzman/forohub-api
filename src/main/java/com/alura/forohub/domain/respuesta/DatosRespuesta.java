package com.alura.forohub.domain.respuesta;

import com.alura.forohub.domain.usuario.DatosUsuario;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DatosRespuesta(
        @NotNull Long id,
        @NotBlank String mensaje,
        @Future LocalDateTime fecha,
        @NotNull @Valid DatosUsuario autor
) {
    public DatosRespuesta(Respuesta respuesta) {
        this(
                respuesta.getId(),
                respuesta.getMensaje(),
                respuesta.getFecha(),
                new DatosUsuario(respuesta.getAutor())
        );
    }
}
