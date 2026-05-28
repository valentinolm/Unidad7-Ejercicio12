package com.prog4u7.ejercicio12.repository;

import com.prog4u7.ejercicio12.entity.Aplicacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AplicacionRepository extends JpaRepository<Aplicacion, Long> {
    Optional<Aplicacion> findByApiKey(String apikey);
}
