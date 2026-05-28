package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.model.Psicologo;
import com.neuroroutine.neuroroutine.model.Usuario;
import com.neuroroutine.neuroroutine.repository.HijoRepository;
import com.neuroroutine.neuroroutine.repository.PsicologoRepository;
import com.neuroroutine.neuroroutine.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PsicologoRepository psicologoRepository;

    @Autowired
    private HijoRepository hijoRepository;

    public Usuario login(String email, String password) {
        Usuario user = usuarioRepository.findByEmail(email).orElse(null);
        if (user == null) {
            Optional<Hijo> optHijo = hijoRepository.findByNombreAvatar(email);
            if (!optHijo.isPresent()) {
                throw new RuntimeException("Usuario o contraseña incorrectos");
            }
            user = optHijo.get().getUsuario();
        }
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Usuario o contraseña incorrectos");
        }
        return user;
    }

    public Usuario crearUsuario(Usuario usuario, String numeroColegiado,
                                 String especialidad, String telefono) {
        if (usuario.getEmail() != null
                && usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            throw new RuntimeException("El email ya está registrado");
        }
        Usuario saved = usuarioRepository.save(usuario);

        if (usuario.getRol() == Usuario.Rol.PSICOLOGO) {
            Psicologo psicologo = new Psicologo();
            psicologo.setUsuario(saved);
            psicologo.setNumeroColegiado(numeroColegiado);
            psicologo.setEspecialidad(especialidad);
            psicologo.setTelefono(telefono);
            psicologoRepository.save(psicologo);
        }

        return saved;
    }
}
