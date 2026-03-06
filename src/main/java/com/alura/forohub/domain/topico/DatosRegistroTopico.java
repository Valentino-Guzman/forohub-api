package com.alura.forohub.domain.topico;

import com.alura.forohub.domain.respuesta.DatosRespuesta;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DatosRegistroTopico(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @Future @NotNull LocalDateTime fecha,
        @NotNull Long cursoId
) {
    public DatosRegistroTopico(@Valid DatosRegistroTopico datos) {
        this(datos.titulo(), datos.mensaje(), datos.fecha(),datos.cursoId());
    }
}
