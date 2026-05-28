package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.Padre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PadreRepository extends JpaRepository<Padre, Long> {
    Optional<Padre> findByUsuarioId(Long usuarioId);
}
