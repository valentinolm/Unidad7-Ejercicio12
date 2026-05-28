package com.prog4u7.ejercicio12.repository;

import com.prog4u7.ejercicio12.entity.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface LogRepository extends JpaRepository<Log, Long> {

    List<Log> findByAplicacionId(Long appId);
    @Query("SELECT l FROM Log l WHERE " +
            "(:appId IS NULL OR l.aplicacion.id = :appId) AND " +
            "(:from IS NULL OR l.fecha >= :from) AND " +
            "(:to IS NULL OR l.fecha <= :to)")
    List<Log> findWithFilters(
            @Param("appId") Long appId,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );
}
