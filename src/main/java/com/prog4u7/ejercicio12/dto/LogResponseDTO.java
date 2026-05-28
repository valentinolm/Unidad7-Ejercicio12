package com.prog4u7.ejercicio12.dto;

import com.prog4u7.ejercicio12.enums.LogLevel;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data @Builder
public class LogResponseDTO {
    private Long id;
    private Long idAplicacion;
    private String nombreAplicacion;
    private String mensaje;
    private LogLevel logLevel;
    private LocalDateTime fecha;
}
