package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.*;
import com.neuroroutine.neuroroutine.repository.HijoRepository;
import com.neuroroutine.neuroroutine.repository.JuegoDesbloqueadoRepository;
import com.neuroroutine.neuroroutine.repository.PsicologoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class JuegoDesbloqueadoService {

    @Autowired
    private JuegoDesbloqueadoRepository juegoDesbloqueadoRepository;

    @Autowired
    private HijoRepository hijoRepository;

    @Autowired
    private PsicologoRepository psicologoRepository;

    public void desbloquearJuego(Long psicologoId, Long hijoId, String tipoJuegoStr) {
        Optional<Hijo> optHijo = hijoRepository.findById(hijoId);
        if (optHijo.isEmpty()) {
            throw new RuntimeException("Hijo no encontrado");
        }
        Hijo hijo = optHijo.get();

        TipoJuego tipoJuego = TipoJuego.valueOf(tipoJuegoStr);

        Optional<Psicologo> optPsicologo = psicologoRepository.findById(psicologoId);
        if (optPsicologo.isEmpty()) {
            throw new RuntimeException("Psicólogo no encontrado");
        }

        if (juegoDesbloqueadoRepository.existsByHijoIdAndTipoJuego(hijoId, tipoJuego)) {
            return;
        }

        JuegoDesbloqueado juegoDesbloqueado = new JuegoDesbloqueado();
        juegoDesbloqueado.setHijo(hijo);
        juegoDesbloqueado.setTipoJuego(tipoJuego);
        juegoDesbloqueado.setFechaDesbloqueo(LocalDateTime.now());
        juegoDesbloqueado.setPsicologoId(psicologoId);

        juegoDesbloqueadoRepository.save(juegoDesbloqueado);
    }

    @Transactional
    public void bloquearJuego(Long psicologoId, Long hijoId, String tipoJuegoStr) {
        TipoJuego tipoJuego = TipoJuego.valueOf(tipoJuegoStr);

        Optional<Psicologo> optPsicologo = psicologoRepository.findById(psicologoId);
        if (optPsicologo.isEmpty()) {
            throw new RuntimeException("Psicólogo no encontrado");
        }

        juegoDesbloqueadoRepository.deleteByHijoIdAndTipoJuego(hijoId, tipoJuego);
    }

    public List<Map<String, Object>> obtenerEstadoJuegos(Long hijoId) {

        List<JuegoDesbloqueado> juegosDesbloqueados = juegoDesbloqueadoRepository.findByHijoId(hijoId);

        Set<String> idsDesbloqueados = new HashSet<>();
        for (JuegoDesbloqueado jd : juegosDesbloqueados) {
            idsDesbloqueados.add(jd.getTipoJuego().name());
        }

        List<Map<String, Object>> resultado = new ArrayList<>();

        for (TipoJuego juego : TipoJuego.values()) {
            Map<String, Object> juegoMap = new HashMap<>();

            juegoMap.put("id", juego.name());
            juegoMap.put("titulo", juego.getTitulo());
            juegoMap.put("descripcion", juego.getDescripcion());

            boolean estaDesbloqueado = idsDesbloqueados.contains(juego.name());
            juegoMap.put("desbloqueado", estaDesbloqueado);

            resultado.add(juegoMap);
        }
        return resultado;
    }
}
