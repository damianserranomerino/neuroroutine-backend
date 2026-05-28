package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.*;
import com.neuroroutine.neuroroutine.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RecompensaService {

    @Autowired
    private RecompensaRepository recompensaRepository;

    @Autowired
    private RecompensaCanjeadaRepository recompensaCanjeadaRepository;

    @Autowired
    private HijoService hijoService;

    public Recompensa crear(Recompensa recompensa) {
        if (recompensa.getActivo() == null) {
            recompensa.setActivo(true);
        }
        return recompensaRepository.save(recompensa);
    }

    public List<Recompensa> obtenerPorHijo(Long hijoId) {
        return recompensaRepository.findByHijoIdAndActivoTrue(hijoId);
    }

    public Recompensa actualizar(Long id, Recompensa datos) {
        Optional<Recompensa> optRecompensa = recompensaRepository.findById(id);
        if (!optRecompensa.isPresent()) {
            throw new RuntimeException("Recompensa no encontrada");
        }
        Recompensa recompensa = optRecompensa.get();
        if (datos.getTitulo() != null) recompensa.setTitulo(datos.getTitulo());
        if (datos.getDescripcion() != null) recompensa.setDescripcion(datos.getDescripcion());
        if (datos.getXpRequerido() != null) recompensa.setXpRequerido(datos.getXpRequerido());
        return recompensaRepository.save(recompensa);
    }

    public void eliminar(Long id) {
        Optional<Recompensa> optRecompensa = recompensaRepository.findById(id);
        if (!optRecompensa.isPresent()) {
            throw new RuntimeException("Recompensa no encontrada");
        }
        Recompensa recompensa = optRecompensa.get();
        recompensa.setActivo(false);
        recompensaRepository.save(recompensa);
    }

    @Transactional
    public RecompensaCanjeada canjear(Long recompensaId, Long hijoId) {
        Optional<Recompensa> optRecompensa = recompensaRepository.findById(recompensaId);
        if (!optRecompensa.isPresent()) {
            throw new RuntimeException("Recompensa no encontrada");
        }
        Recompensa recompensa = optRecompensa.get();
        Hijo hijo = hijoService.buscarPorId(hijoId);

        if (hijo.getXpActual() < recompensa.getXpRequerido()) {
            throw new RuntimeException("XP insuficiente para canjear esta recompensa");
        }

        hijoService.sumarXp(hijoId, -recompensa.getXpRequerido());

        RecompensaCanjeada canje = new RecompensaCanjeada();
        canje.setRecompensa(recompensa);
        canje.setHijo(hijo);
        canje.setFechaCanje(LocalDateTime.now());
        return recompensaCanjeadaRepository.save(canje);
    }

    public List<RecompensaCanjeada> historialCanjes(Long hijoId) {
        return recompensaCanjeadaRepository.findByHijoIdOrderByFechaCanjeDesc(hijoId);
    }
}
