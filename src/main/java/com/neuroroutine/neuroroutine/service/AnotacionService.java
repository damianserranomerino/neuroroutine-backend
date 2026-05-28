package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.Anotacion;
import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.repository.AnotacionRepository;
import com.neuroroutine.neuroroutine.repository.HijoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AnotacionService {

    @Autowired
    private AnotacionRepository anotacionRepository;

    @Autowired
    private HijoRepository hijoRepository;

    public List<Anotacion> obtenerPorHijoId(Long hijoId) {
        return anotacionRepository.findByHijoIdOrderByFechaDesc(hijoId);
    }

    public Anotacion crear(Long hijoId, String texto) {
        Optional<Hijo> optHijo = hijoRepository.findById(hijoId);
        if (!optHijo.isPresent()) {
            throw new RuntimeException("Hijo no encontrado");
        }
        Anotacion anotacion = new Anotacion();
        anotacion.setHijo(optHijo.get());
        anotacion.setTexto(texto);
        anotacion.setFecha(LocalDate.now());
        return anotacionRepository.save(anotacion);
    }

    public Anotacion actualizar(Long id, String contenido) {
        Optional<Anotacion> optAnotacion = anotacionRepository.findById(id);
        if (!optAnotacion.isPresent()) {
            throw new RuntimeException("Anotación no encontrada");
        }
        Anotacion anotacion = optAnotacion.get();
        anotacion.setTexto(contenido);
        return anotacionRepository.save(anotacion);
    }

    public void eliminar(Long id) {
        anotacionRepository.deleteById(id);
    }
}
