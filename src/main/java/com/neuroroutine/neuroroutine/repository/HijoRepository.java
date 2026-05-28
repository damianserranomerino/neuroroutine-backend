package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.Hijo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface HijoRepository extends JpaRepository<Hijo, Long> {
    Optional<Hijo> findByUsuarioId(Long usuarioId);
    Optional<Hijo> findByNombreAvatar(String nombreAvatar);
}
