package com.prog4u7.ejercicio12.dto;

import com.prog4u7.ejercicio12.enums.LogLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LogRequestDTO {

    @NotBlank(message = "El mensaje es obligatorio")
    private String mensaje;

    @NotNull(message = "El nivel del log es obligatorio")
    private LogLevel logLevel;

    @NotNull(message = "El ID de la aplicacion es obligatorio")
    private Long idAplicacion;
}
