package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.model.Usuario;
import com.neuroroutine.neuroroutine.repository.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HijoServiceTest {

    @Mock private HijoRepository hijoRepository;
    @Mock private RelacionRepository relacionRepository;
    @Mock private HorarioMisionRepository horarioMisionRepository;
    @Mock private AnotacionRepository anotacionRepository;
    @Mock private ProgresoMisionRepository progresoMisionRepository;
    @Mock private RecompensaCanjeadaRepository recompensaCanjeadaRepository;
    @Mock private RecompensaRepository recompensaRepository;
    @Mock private EstadoEmocionalRepository estadoEmocionalRepository;
    @Mock private UsuarioRepository usuarioRepository;
    @InjectMocks private HijoService hijoService;

    @Test
    void eliminar_llamaATodosLosRepositorios() {
        Usuario usuario = new Usuario();
        usuario.setId(10L);
        Hijo hijo = new Hijo();
        hijo.setUsuario(usuario);
        when(hijoRepository.findById(1L)).thenReturn(Optional.of(hijo));

        hijoService.eliminar(1L);

        verify(recompensaCanjeadaRepository).deleteByHijoId(1L);
        verify(progresoMisionRepository).deleteByHijoId(1L);
        verify(horarioMisionRepository).deleteByHijoId(1L);
        verify(estadoEmocionalRepository).deleteByHijoId(1L);
        verify(recompensaRepository).deleteByHijoId(1L);
        verify(anotacionRepository).deleteByHijoId(1L);
        verify(relacionRepository).deleteByHijoId(1L);
        verify(hijoRepository).deleteById(1L);
        verify(usuarioRepository).deleteById(10L);
    }

    @Test
    void buscarPorId_noExiste_lanzaExcepcion() {
        when(hijoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> hijoService.buscarPorId(99L));
    }

    @Test
    void buscarPorId_existe_retornaHijo() {
        Hijo hijo = new Hijo();
        hijo.setId(1L);
        when(hijoRepository.findById(1L)).thenReturn(Optional.of(hijo));

        Hijo resultado = hijoService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }
}
