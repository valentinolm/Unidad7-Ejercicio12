package com.prog4u7.ejercicio12.mapper;

import com.prog4u7.ejercicio12.dto.LogRequestDTO;
import com.prog4u7.ejercicio12.dto.LogResponseDTO;
import com.prog4u7.ejercicio12.entity.Aplicacion;
import com.prog4u7.ejercicio12.entity.Log;
import org.springframework.stereotype.Component;

@Component
public class LogMapper {

    public Log toEntity(LogRequestDTO dto, Aplicacion aplicacion) {
        return Log.builder()
                .mensaje(dto.getMensaje())
                .logLevel(dto.getLogLevel())
                .aplicacion(aplicacion)
                .build();
    }

    public LogResponseDTO toDto(Log log) {
        return LogResponseDTO.builder()
                .id(log.getId())
                .idAplicacion(log.getAplicacion().getId())
                .nombreAplicacion(log.getAplicacion().getNombre())
                .mensaje(log.getMensaje())
                .logLevel(log.getLogLevel())
                .fecha(log.getFecha())
                .build();
    }
}
