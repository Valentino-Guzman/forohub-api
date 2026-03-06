package com.alura.forohub.domain.curso;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosCurso(
        @NotBlank String nombre,
        @NotNull Categoria categoria
) {
    public DatosCurso(Curso curso) {
        this(curso.getNombre(), curso.getCategoria());
    }
}
