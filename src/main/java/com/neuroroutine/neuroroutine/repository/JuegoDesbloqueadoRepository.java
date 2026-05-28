package com.neuroroutine.neuroroutine.repository;

import com.neuroroutine.neuroroutine.model.JuegoDesbloqueado;
import com.neuroroutine.neuroroutine.model.TipoJuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface JuegoDesbloqueadoRepository extends JpaRepository<JuegoDesbloqueado, Long> {

    List<JuegoDesbloqueado> findByHijoId(Long hijoId);

    Optional<JuegoDesbloqueado> findByHijoIdAndTipoJuego(Long hijoId, TipoJuego tipoJuego);

    void deleteByHijoIdAndTipoJuego(Long hijoId, TipoJuego tipoJuego);

    boolean existsByHijoIdAndTipoJuego(Long hijoId, TipoJuego tipoJuego);
}
