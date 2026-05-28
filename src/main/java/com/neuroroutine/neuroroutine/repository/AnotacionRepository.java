package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.Anotacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AnotacionRepository extends JpaRepository<Anotacion, Long> {
    List<Anotacion> findByHijoIdOrderByFechaDesc(Long hijoId);
    void deleteByHijoId(Long hijoId);
}
