package com.alura.forohub.domain.topico;

import com.alura.forohub.domain.curso.DatosCurso;
import com.alura.forohub.domain.respuesta.DatosRespuesta;
import com.alura.forohub.domain.usuario.DatosUsuario;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public record DatosObtenerTopico(
        @NotNull Long id,
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @Future LocalDateTime fecha,
        @NotNull EstadoDelTopico estado,
        @NotNull @Valid DatosUsuario autor,
        @NotNull DatosCurso curso,
        @NotNull List<DatosRespuesta> respuestas
) {
    public DatosObtenerTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFecha(),
                topico.getEstado(),
                new DatosUsuario(topico.getAutor()),
                new DatosCurso(topico.getCurso()),
                topico.getRespuestas()
                        .stream()
                        .map(DatosRespuesta::new)
                        .toList()
        );
    }
}
