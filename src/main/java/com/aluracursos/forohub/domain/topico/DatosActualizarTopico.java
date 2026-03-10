package com.aluracursos.forohub.domain.topico;

import jakarta.validation.constraints.NotNull;

public record DatosActualizarTopico(
        @NotNull Long id,
        String titulo,
        String mensaje,
        StatusTopico status // Permitimos cambiar el estado (ej: a SOLUCIONADO)
) {
}