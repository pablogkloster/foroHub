package com.aluracursos.foroHub.domain.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DatosRegistroTopico(

        @NotBlank(message = "TÍTULO es obligatorio")
        String titulo,

        @NotBlank(message = "MENSAJE es obligatorio")
        String mensaje,

        @NotBlank(message = "AUTOR es obligatorio")
        String autor,

        @NotBlank(message = "CURSO es obligatorio")
        String curso
) {
}
