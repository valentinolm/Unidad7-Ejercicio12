package com.prog4u7.ejercicio12.controller;

import com.prog4u7.ejercicio12.dto.LogRequestDTO;
import com.prog4u7.ejercicio12.dto.LogResponseDTO;
import com.prog4u7.ejercicio12.service.LogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
@Tag(name = "Logs", description = "Registro y consulta de logs")
public class LogController {

    private final LogService logService;

    @PostMapping
    @Operation(summary = "Registrar log", description = "Requiere cabecera X-API-KEY válida")
    @ApiResponse(responseCode = "201", description = "Log registrado")
    @ApiResponse(responseCode = "401", description = "API Key inválida")
    @ApiResponse(responseCode = "404", description = "Aplicación no encontrada")
    public ResponseEntity<LogResponseDTO> registerLog(
            @Valid @RequestBody LogRequestDTO dto,
            @RequestHeader("X-API-KEY") String apiKey) {
        return ResponseEntity.status(HttpStatus.CREATED).body(logService.registrarLog(dto, apiKey));
    }

    @GetMapping
    @Operation(summary = "Consultar logs", description = "Filtrar por appId y/o rango de fechas")
    @ApiResponse(responseCode = "200", description = "Lista de logs")
    public ResponseEntity<List<LogResponseDTO>> getLogs(
            @RequestParam(required = false) Long appId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return ResponseEntity.ok(logService.getLogs(appId, from, to));
    }
}
