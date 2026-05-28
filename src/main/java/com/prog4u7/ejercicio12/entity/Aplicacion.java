package com.prog4u7.ejercicio12.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "aplicacion")
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
public class Aplicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String descripcion;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String apiKey;

    @PrePersist
    public void generarApiKey() {
        if (this.apiKey == null) {
            this.apiKey = UUID.randomUUID().toString();
        }
    }
}
