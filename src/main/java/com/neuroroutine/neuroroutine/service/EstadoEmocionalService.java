package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.EstadoAnimo;
import com.neuroroutine.neuroroutine.model.EstadoEmocional;
import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.repository.EstadoEmocionalRepository;
import com.neuroroutine.neuroroutine.repository.HijoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EstadoEmocionalService {

    @Autowired
    private EstadoEmocionalRepository repository;

    @Autowired
    private HijoRepository hijoRepository;

    public List<EstadoEmocional> obtenerPorHijoId(Long hijoId) {
        return repository.findByHijoIdOrderByFechaDesc(hijoId);
    }

    public Optional<EstadoEmocional> obtenerUltimo(Long hijoId) {
        return repository.findTopByHijoIdOrderByFechaDesc(hijoId);
    }

    public EstadoEmocional crear(Long hijoId, EstadoAnimo estado) {
        Optional<Hijo> optHijo = hijoRepository.findById(hijoId);
        if (!optHijo.isPresent()) {
            throw new RuntimeException("Hijo no encontrado");
        }
        EstadoEmocional ee = new EstadoEmocional();
        ee.setHijo(optHijo.get());
        ee.setEstado(estado);
        ee.setFecha(LocalDate.now());
        return repository.save(ee);
    }
}
