package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.HorarioMision;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface HorarioMisionRepository extends JpaRepository<HorarioMision, Long> {
    List<HorarioMision> findByHijoIdOrderByFechaAscOrdenAsc(Long hijoId);
    List<HorarioMision> findByHijoIdAndFechaBetweenOrderByFechaAscOrdenAsc(Long hijoId, LocalDate inicio, LocalDate fin);
    void deleteByHijoId(Long hijoId);
}
