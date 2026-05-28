package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.ProgresoMision;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgresoMisionRepository extends JpaRepository<ProgresoMision, Long> {
    List<ProgresoMision> findByHijoIdOrderByFechaDesc(Long hijoId);
    List<ProgresoMision> findByHijoIdAndCompletadoTrue(Long hijoId);
    List<ProgresoMision> findByHijoIdAndPendienteValidacionTrueOrderByFechaDesc(Long hijoId);
    void deleteByHijoId(Long hijoId);
}
