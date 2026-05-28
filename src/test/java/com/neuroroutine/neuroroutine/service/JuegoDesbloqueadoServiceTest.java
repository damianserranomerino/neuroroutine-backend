package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.model.Psicologo;
import com.neuroroutine.neuroroutine.model.TipoJuego;
import com.neuroroutine.neuroroutine.repository.HijoRepository;
import com.neuroroutine.neuroroutine.repository.JuegoDesbloqueadoRepository;
import com.neuroroutine.neuroroutine.repository.PsicologoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JuegoDesbloqueadoServiceTest {

    @Mock private JuegoDesbloqueadoRepository juegoDesbloqueadoRepository;
    @Mock private HijoRepository hijoRepository;
    @Mock private PsicologoRepository psicologoRepository;
    @InjectMocks private JuegoDesbloqueadoService juegoDesbloqueadoService;

    @Test
    void desbloquearJuego_noExistia_guarda() {
        when(hijoRepository.findById(1L)).thenReturn(Optional.of(new Hijo()));
        when(psicologoRepository.findById(1L)).thenReturn(Optional.of(new Psicologo()));
        when(juegoDesbloqueadoRepository.existsByHijoIdAndTipoJuego(1L, TipoJuego.JUEGO_1))
                .thenReturn(false);

        juegoDesbloqueadoService.desbloquearJuego(1L, 1L, "JUEGO_1");

        verify(juegoDesbloqueadoRepository).save(any());
    }

    @Test
    void desbloquearJuego_yaExistia_noGuardaDeNuevo() {
        when(hijoRepository.findById(1L)).thenReturn(Optional.of(new Hijo()));
        when(psicologoRepository.findById(1L)).thenReturn(Optional.of(new Psicologo()));
        when(juegoDesbloqueadoRepository.existsByHijoIdAndTipoJuego(1L, TipoJuego.JUEGO_1))
                .thenReturn(true);

        juegoDesbloqueadoService.desbloquearJuego(1L, 1L, "JUEGO_1");

        verify(juegoDesbloqueadoRepository, never()).save(any());
    }

    @Test
    void bloquearJuego_llamaDeleteBy() {
        when(psicologoRepository.findById(1L)).thenReturn(Optional.of(new Psicologo()));

        juegoDesbloqueadoService.bloquearJuego(1L, 1L, "JUEGO_1");

        verify(juegoDesbloqueadoRepository).deleteByHijoIdAndTipoJuego(1L, TipoJuego.JUEGO_1);
    }
}
