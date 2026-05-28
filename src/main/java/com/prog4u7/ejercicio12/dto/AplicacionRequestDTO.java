package com.prog4u7.ejercicio12.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AplicacionRequestDTO {

    @NotBlank(message = "Debes ingresar un nombre")
    private String nombre;

    private String descripcion;

    @NotBlank(message = "Debes ingresar un email")
    @Email(message = "Debes ingresar un email valido")
    private String email;
}
