package com.prog4u7.ejercicio12.dto;

import lombok.Builder;
import lombok.Data;

@Data @Builder
public class AplicacionResponseDTO {
    public Long id;
    public String nombre;
    public String descripcion;
    public String email;
    public String apiKey;
}
