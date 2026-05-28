package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.model.Mision;
import com.neuroroutine.neuroroutine.model.ProgresoMision;
import com.neuroroutine.neuroroutine.repository.HorarioMisionRepository;
import com.neuroroutine.neuroroutine.repository.ProgresoMisionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProgresoMisionServiceTest {

    @Mock private ProgresoMisionRepository progresoMisionRepository;
    @Mock private HorarioMisionRepository horarioMisionRepository;
    @Mock private HijoService hijoService;
    @InjectMocks private ProgresoMisionService progresoMisionService;

    @Test
    void completarMision_setPendienteValidacionTrue() {
        ProgresoMision progreso = new ProgresoMision();
        when(progresoMisionRepository.save(any())).thenReturn(progreso);

        ProgresoMision resultado = progresoMisionService.completarMision(progreso);

        assertTrue(resultado.getPendienteValidacion());
        assertFalse(resultado.getCompletado());
    }

    @Test
    void validarMision_setCompletadoTrue() {
        Hijo hijo = new Hijo();
        hijo.setId(1L);
        Mision mision = new Mision();
        ProgresoMision progreso = new ProgresoMision();
        progreso.setHijo(hijo);
        progreso.setMision(mision);
        progreso.setXpGanado(10);
        progreso.setPendienteValidacion(true);

        when(progresoMisionRepository.findById(1L)).thenReturn(Optional.of(progreso));
        when(progresoMisionRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        ProgresoMision resultado = progresoMisionService.validarMision(1L);

        assertTrue(resultado.getCompletado());
        assertFalse(resultado.getPendienteValidacion());
        verify(hijoService).sumarXp(1L, 10);
    }

    @Test
    void rechazarMision_setCompletadoFalse() {
        ProgresoMision progreso = new ProgresoMision();
        progreso.setPendienteValidacion(true);
        progreso.setCompletado(false);

        when(progresoMisionRepository.findById(1L)).thenReturn(Optional.of(progreso));
        when(progresoMisionRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        ProgresoMision resultado = progresoMisionService.rechazarMision(1L);

        assertFalse(resultado.getCompletado());
        assertFalse(resultado.getPendienteValidacion());
    }

    @Test
    void validarMision_noExiste_lanzaExcepcion() {
        when(progresoMisionRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> progresoMisionService.validarMision(99L));
    }
}
