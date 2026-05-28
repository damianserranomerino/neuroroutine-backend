package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.Relacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RelacionRepository extends JpaRepository<Relacion, Long> {

    List<Relacion> findByPsicologoId(Long psicologoId);

    Optional<Relacion> findByHijoId(Long hijoId);
    void deleteByHijoId(Long hijoId);
}
