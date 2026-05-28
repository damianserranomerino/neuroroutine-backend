package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.HorarioMision;
import com.neuroroutine.neuroroutine.model.ProgresoMision;
import com.neuroroutine.neuroroutine.repository.HorarioMisionRepository;
import com.neuroroutine.neuroroutine.repository.ProgresoMisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProgresoMisionService {

    @Autowired
    private ProgresoMisionRepository progresoMisionRepository;

    @Autowired
    private HorarioMisionRepository horarioMisionRepository;

    @Autowired
    private HijoService hijoService;

    public ProgresoMision completarMision(ProgresoMision progreso) {
        progreso.setFecha(LocalDateTime.now());
        progreso.setCompletado(false);
        progreso.setPendienteValidacion(true);
        progreso.setXpGanado(calcularXp(progreso));
        return progresoMisionRepository.save(progreso);
    }

    private int calcularXp(ProgresoMision progreso) {
        if (progreso.getHorario() != null && progreso.getHorario().getId() != null) {
            HorarioMision horario = horarioMisionRepository.findById(progreso.getHorario().getId()).orElse(null);
            if (horario != null && horario.getPuntos() != null && horario.getPuntos() > 0) {
                return horario.getPuntos();
            }
        }
        if (progreso.getXpGanado() != null && progreso.getXpGanado() > 0) {
            return progreso.getXpGanado();
        }
        return 0;
    }

    @Transactional
    public ProgresoMision validarMision(Long progresoId) {
        Optional<ProgresoMision> optP = progresoMisionRepository.findById(progresoId);
        if (!optP.isPresent()) {
            throw new RuntimeException("Progreso no encontrado");
        }
        ProgresoMision p = optP.get();
        p.setPendienteValidacion(false);
        p.setCompletado(true);
        ProgresoMision saved = progresoMisionRepository.save(p);
        hijoService.sumarXp(p.getHijo().getId(), p.getXpGanado());
        return saved;
    }

    public ProgresoMision rechazarMision(Long progresoId) {
        Optional<ProgresoMision> optP = progresoMisionRepository.findById(progresoId);
        if (!optP.isPresent()) {
            throw new RuntimeException("Progreso no encontrado");
        }
        ProgresoMision p = optP.get();
        p.setPendienteValidacion(false);
        p.setCompletado(false);
        return progresoMisionRepository.save(p);
    }

    public List<ProgresoMision> pendientesPorHijo(Long hijoId) {
        return progresoMisionRepository.findByHijoIdAndPendienteValidacionTrueOrderByFechaDesc(hijoId);
    }

    public List<ProgresoMision> historialPorHijo(Long hijoId) {
        return progresoMisionRepository.findByHijoIdOrderByFechaDesc(hijoId);
    }

    public List<ProgresoMision> completadasPorHijo(Long hijoId) {
        return progresoMisionRepository.findByHijoIdAndCompletadoTrue(hijoId);
    }
}
