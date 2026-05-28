package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.Psicologo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PsicologoRepository extends JpaRepository<Psicologo, Long> {
    Optional<Psicologo> findByUsuarioId(Long usuarioId);
}
