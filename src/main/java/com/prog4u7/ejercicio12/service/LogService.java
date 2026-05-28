package com.prog4u7.ejercicio12.service;

import com.prog4u7.ejercicio12.dto.LogRequestDTO;
import com.prog4u7.ejercicio12.dto.LogResponseDTO;
import com.prog4u7.ejercicio12.exception.AplicacionNotFoundException;
import com.prog4u7.ejercicio12.exception.InvalidApiKeyException;
import com.prog4u7.ejercicio12.mapper.LogMapper;
import com.prog4u7.ejercicio12.repository.AplicacionRepository;
import com.prog4u7.ejercicio12.repository.LogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LogService {

    private final LogRepository logRepository;
    private final AplicacionRepository appRepository;
    private final LogMapper mapper;

    public LogResponseDTO registrarLog(LogRequestDTO dto, String apiKey) {
        var app = appRepository.findById(dto.getIdAplicacion())
                .orElseThrow(() -> new AplicacionNotFoundException(dto.getIdAplicacion()));

        if (!app.getApiKey().equals(apiKey)) {
            throw new InvalidApiKeyException();
        }

        return mapper.toDto(logRepository.save(mapper.toEntity(dto, app)));
    }

    public List<LogResponseDTO> getLogs(Long appId, LocalDateTime from, LocalDateTime to) {
        return logRepository.findWithFilters(appId, from, to).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}
