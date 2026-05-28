package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.RecompensaCanjeada;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecompensaCanjeadaRepository extends JpaRepository<RecompensaCanjeada, Long> {
    List<RecompensaCanjeada> findByHijoIdOrderByFechaCanjeDesc(Long hijoId);
    void deleteByHijoId(Long hijoId);
}
