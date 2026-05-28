package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.model.Recompensa;
import com.neuroroutine.neuroroutine.model.RecompensaCanjeada;
import com.neuroroutine.neuroroutine.repository.RecompensaCanjeadaRepository;
import com.neuroroutine.neuroroutine.repository.RecompensaRepository;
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
class RecompensaServiceTest {

    @Mock private RecompensaRepository recompensaRepository;
    @Mock private RecompensaCanjeadaRepository recompensaCanjeadaRepository;
    @Mock private HijoService hijoService;
    @InjectMocks private RecompensaService recompensaService;

    @Test
    void canjear_xpInsuficiente_lanzaExcepcion() {
        Recompensa recompensa = new Recompensa();
        recompensa.setXpRequerido(100);
        Hijo hijo = new Hijo();
        hijo.setXpActual(50);

        when(recompensaRepository.findById(1L)).thenReturn(Optional.of(recompensa));
        when(hijoService.buscarPorId(1L)).thenReturn(hijo);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> recompensaService.canjear(1L, 1L));

        assertEquals("XP insuficiente para canjear esta recompensa", ex.getMessage());
    }

    @Test
    void canjear_xpSuficiente_creaRecompensaCanjeada() {
        Recompensa recompensa = new Recompensa();
        recompensa.setXpRequerido(50);
        Hijo hijo = new Hijo();
        hijo.setId(1L);
        hijo.setXpActual(100);

        when(recompensaRepository.findById(1L)).thenReturn(Optional.of(recompensa));
        when(hijoService.buscarPorId(1L)).thenReturn(hijo);
        when(recompensaCanjeadaRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        RecompensaCanjeada resultado = recompensaService.canjear(1L, 1L);

        assertNotNull(resultado);
        verify(hijoService).sumarXp(1L, -50);
        verify(recompensaCanjeadaRepository).save(any());
    }

    @Test
    void eliminar_setActivoFalse() {
        Recompensa recompensa = new Recompensa();
        recompensa.setActivo(true);
        when(recompensaRepository.findById(1L)).thenReturn(Optional.of(recompensa));
        when(recompensaRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        recompensaService.eliminar(1L);

        assertFalse(recompensa.getActivo());
        verify(recompensaRepository).save(recompensa);
    }
}
