package com.alura.forohub.domain.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosActualizaTopico(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotNull EstadoDelTopico estado
) {
}
