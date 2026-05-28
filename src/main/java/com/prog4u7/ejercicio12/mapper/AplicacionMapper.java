package com.prog4u7.ejercicio12.mapper;

import com.prog4u7.ejercicio12.dto.AplicacionRequestDTO;
import com.prog4u7.ejercicio12.dto.AplicacionResponseDTO;
import com.prog4u7.ejercicio12.entity.Aplicacion;
import org.springframework.stereotype.Component;

@Component
public class AplicacionMapper {

    public Aplicacion toEntity(AplicacionRequestDTO dto) {
        return Aplicacion.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .email(dto.getEmail())
                .build();
    }

    public AplicacionResponseDTO toDto(Aplicacion aplicacion) {
        return AplicacionResponseDTO.builder()
                .id(aplicacion.getId())
                .nombre(aplicacion.getNombre())
                .descripcion(aplicacion.getDescripcion())
                .email(aplicacion.getEmail())
                .apiKey(aplicacion.getApiKey())
                .build();
    }
}
