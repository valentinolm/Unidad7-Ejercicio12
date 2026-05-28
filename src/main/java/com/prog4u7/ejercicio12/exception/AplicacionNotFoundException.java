package com.prog4u7.ejercicio12.exception;

public class AplicacionNotFoundException extends RuntimeException {
    public AplicacionNotFoundException(Long id) {
        super("Aplicacion con ID: " + id + " no encontrada");
    }
}
