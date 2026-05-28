package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.Mision;
import com.neuroroutine.neuroroutine.repository.MisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MisionService {

    @Autowired
    private MisionRepository misionRepository;

    public Mision crear(Mision mision) {
        if (mision.getActivo() == null) {
            mision.setActivo(true);
        }
        return misionRepository.save(mision);
    }

    public List<Mision> listarActivas() {
        return misionRepository.findByActivoTrue();
    }

    public Mision actualizar(Long id, Mision misionActualizada) {
        Optional<Mision> optMision = misionRepository.findById(id);
        if (!optMision.isPresent()) {
            throw new RuntimeException("Misión no encontrada");
        }
        Mision mision = optMision.get();
        if (misionActualizada.getTitulo() != null) mision.setTitulo(misionActualizada.getTitulo());
        if (misionActualizada.getDescripcion() != null) mision.setDescripcion(misionActualizada.getDescripcion());
        return misionRepository.save(mision);
    }
}
