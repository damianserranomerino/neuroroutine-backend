package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.Recompensa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecompensaRepository extends JpaRepository<Recompensa, Long> {
    List<Recompensa> findByHijoIdAndActivoTrue(Long hijoId);
    void deleteByHijoId(Long hijoId);
}
