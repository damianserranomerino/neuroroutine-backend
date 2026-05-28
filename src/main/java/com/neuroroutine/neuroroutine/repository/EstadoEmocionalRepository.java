package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.EstadoEmocional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface EstadoEmocionalRepository extends JpaRepository<EstadoEmocional, Long> {
    List<EstadoEmocional> findByHijoIdOrderByFechaDesc(Long hijoId);
    Optional<EstadoEmocional> findTopByHijoIdOrderByFechaDesc(Long hijoId);
    void deleteByHijoId(Long hijoId);
}
