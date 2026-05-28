package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.HorarioMision;
import com.neuroroutine.neuroroutine.model.ProgresoMision;
import com.neuroroutine.neuroroutine.repository.HorarioMisionRepository;
import com.neuroroutine.neuroroutine.repository.ProgresoMisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class HorarioMisionService {

    @Autowired
    private HorarioMisionRepository horarioMisionRepository;

    @Autowired
    private ProgresoMisionRepository progresoMisionRepository;

    public HorarioMision crear(HorarioMision horario) {
        if (horario.getOrden() == null) horario.setOrden(0);
        if (horario.getPuntos() == null) horario.setPuntos(0);
        return horarioMisionRepository.save(horario);
    }

    public List<HorarioMision> obtenerPorHijo(Long hijoId) {
        return horarioMisionRepository.findByHijoIdOrderByFechaAscOrdenAsc(hijoId);
    }

    public List<HorarioMision> obtenerPorHijoEntreFechas(Long hijoId, LocalDate inicio, LocalDate fin) {
        return horarioMisionRepository.findByHijoIdAndFechaBetweenOrderByFechaAscOrdenAsc(hijoId, inicio, fin);
    }

    public List<Map<String, Object>> obtenerMisionesHoy(Long hijoId) {
        LocalDate hoy = LocalDate.now();
        return misionesConProgreso(hijoId, hoy, hoy);
    }

    public List<Map<String, Object>> obtenerTodasMisiones(Long hijoId) {
        return misionesConProgreso(hijoId, null, null);
    }

    private List<Map<String, Object>> misionesConProgreso(Long hijoId, LocalDate desde, LocalDate hasta) {
        List<HorarioMision> horarios;
        if (desde != null && hasta != null) {
            horarios = horarioMisionRepository.findByHijoIdAndFechaBetweenOrderByFechaAscOrdenAsc(hijoId, desde, hasta);
        } else {
            horarios = horarioMisionRepository.findByHijoIdOrderByFechaAscOrdenAsc(hijoId);
        }

        List<ProgresoMision> progresos = progresoMisionRepository.findByHijoIdOrderByFechaDesc(hijoId);

        List<Long> completadasIds = new ArrayList<>();
        for (ProgresoMision p : progresos) {
            if (p.getHorario() != null && Boolean.TRUE.equals(p.getCompletado())) {
                completadasIds.add(p.getHorario().getId());
            }
        }
        List<Long> pendientesIds = new ArrayList<>();
        for (ProgresoMision p : progresos) {
            if (p.getHorario() != null && Boolean.TRUE.equals(p.getPendienteValidacion())) {
                pendientesIds.add(p.getHorario().getId());
            }
        }

        List<Map<String, Object>> resultado = new ArrayList<>();
        for (HorarioMision h : horarios) {
            Map<String, Object> item = new HashMap<>();
            item.put("id", h.getId());
            item.put("mision", h.getMision());
            item.put("horaInicio", h.getHoraInicio());
            item.put("horaFin", h.getHoraFin());
            item.put("puntos", h.getPuntos());
            item.put("fecha", h.getFecha());
            item.put("completado", completadasIds.contains(h.getId()));
            item.put("pendienteValidacion", pendientesIds.contains(h.getId()));
            resultado.add(item);
        }
        return resultado;
    }

    public HorarioMision actualizar(Long id, HorarioMision data) {
        HorarioMision h = buscarPorId(id);
        if (data.getHoraInicio() != null) h.setHoraInicio(data.getHoraInicio());
        if (data.getHoraFin() != null) h.setHoraFin(data.getHoraFin());
        if (data.getOrden() != null) h.setOrden(data.getOrden());
        if (data.getPuntos() != null) h.setPuntos(data.getPuntos());
        return horarioMisionRepository.save(h);
    }

    public void eliminar(Long id) {
        horarioMisionRepository.deleteById(id);
    }

    public HorarioMision buscarPorId(Long id) {
        Optional<HorarioMision> optHorario = horarioMisionRepository.findById(id);
        if (!optHorario.isPresent()) {
            throw new RuntimeException("Horario no encontrado");
        }
        return optHorario.get();
    }
}
