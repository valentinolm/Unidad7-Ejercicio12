package com.prog4u7.ejercicio12.controller;

import com.prog4u7.ejercicio12.dto.AplicacionRequestDTO;
import com.prog4u7.ejercicio12.dto.AplicacionResponseDTO;
import com.prog4u7.ejercicio12.service.AplicacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aplicaciones")
@RequiredArgsConstructor
@Tag(name = "Aplicaciones", description = "Gestion de aplicaciones registradas en Loghub")
public class AplicacionController {

    private final AplicacionService appService;

    @PostMapping
    @Operation(summary = "Registrar aplicacion", description = "Registra una nueva app y genera su API Key")
    @ApiResponse(responseCode = "201", description = "Aplicacion creada")
    @ApiResponse(responseCode = "400", description = "Datos invalidos")
    public ResponseEntity<AplicacionResponseDTO> register(@Valid @RequestBody AplicacionRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(appService.register(dto));
    }

    @GetMapping
    @Operation(summary = "Listar aplicaciones")
    @ApiResponse(responseCode = "200", description = "Lista de aplicaciones")
    public ResponseEntity<List<AplicacionResponseDTO>> getAll() {
        return ResponseEntity.ok(appService.getAll());
    }
}
