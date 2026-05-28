package com.prog4u7.ejercicio12.service;

import com.prog4u7.ejercicio12.dto.AplicacionRequestDTO;
import com.prog4u7.ejercicio12.dto.AplicacionResponseDTO;
import com.prog4u7.ejercicio12.mapper.AplicacionMapper;
import com.prog4u7.ejercicio12.repository.AplicacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AplicacionService {

    private final AplicacionRepository repository;
    private final AplicacionMapper mapper;

    public AplicacionResponseDTO register(AplicacionRequestDTO dto) {
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    public List<AplicacionResponseDTO> getAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }
}
