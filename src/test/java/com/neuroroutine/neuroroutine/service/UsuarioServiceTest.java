package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.model.Usuario;
import com.neuroroutine.neuroroutine.repository.HijoRepository;
import com.neuroroutine.neuroroutine.repository.PsicologoRepository;
import com.neuroroutine.neuroroutine.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock private UsuarioRepository usuarioRepository;
    @Mock private HijoRepository hijoRepository;
    @Mock private PsicologoRepository psicologoRepository;
    @InjectMocks private UsuarioService usuarioService;

    @Test
    void login_conEmailValido_retornaUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("test@test.com");
        usuario.setPassword("1234");
        when(usuarioRepository.findByEmail("test@test.com")).thenReturn(Optional.of(usuario));

        Usuario resultado = usuarioService.login("test@test.com", "1234");

        assertNotNull(resultado);
        assertEquals("test@test.com", resultado.getEmail());
    }

    @Test
    void login_conNombreAvatar_retornaUsuario() {
        Usuario usuario = new Usuario();
        usuario.setPassword("1234");
        Hijo hijo = new Hijo();
        hijo.setUsuario(usuario);
        when(usuarioRepository.findByEmail("avatar1")).thenReturn(Optional.empty());
        when(hijoRepository.findByNombreAvatar("avatar1")).thenReturn(Optional.of(hijo));

        Usuario resultado = usuarioService.login("avatar1", "1234");

        assertNotNull(resultado);
    }

    @Test
    void login_contrasenaIncorrecta_lanzaExcepcion() {
        Usuario usuario = new Usuario();
        usuario.setEmail("test@test.com");
        usuario.setPassword("correcta");
        when(usuarioRepository.findByEmail("test@test.com")).thenReturn(Optional.of(usuario));

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> usuarioService.login("test@test.com", "incorrecta"));

        assertEquals("Usuario o contraseña incorrectos", ex.getMessage());
    }

    @Test
    void login_usuarioNoExiste_lanzaExcepcion() {
        when(usuarioRepository.findByEmail("noexiste@test.com")).thenReturn(Optional.empty());
        when(hijoRepository.findByNombreAvatar("noexiste@test.com")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> usuarioService.login("noexiste@test.com", "1234"));
    }
}
