package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.*;
import com.neuroroutine.neuroroutine.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.Optional;

@Service
public class AltaPacienteService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private HijoRepository hijoRepository;

    @Autowired
    private PadreRepository padreRepository;

    @Autowired
    private PsicologoRepository psicologoRepository;

    @Autowired
    private RelacionRepository relacionRepository;

    @Transactional
    public void altaCompleta(Long psicologoUsuarioId,
                              String hijoNombre, String hijoApellidos,
                              LocalDate hijoFechaNacimiento,
                              String hijoNombreAvatar, String hijoPassword,
                              String padreNombre, String padreApellidos,
                              String padreEmail, String padreTelefono,
                              String padreCodigoPin) {

        Usuario usuarioHijo = new Usuario();
        usuarioHijo.setNombre(hijoNombre);
        usuarioHijo.setApellidos(hijoApellidos);
        usuarioHijo.setPassword(hijoPassword);
        usuarioHijo.setRol(Usuario.Rol.HIJO);
        Usuario hijoGuardado = usuarioRepository.save(usuarioHijo);

        if (hijoNombreAvatar != null && !hijoNombreAvatar.isEmpty()
                && hijoRepository.findByNombreAvatar(hijoNombreAvatar).isPresent()) {
            throw new RuntimeException("El nombre de avatar '" + hijoNombreAvatar + "' ya está en uso");
        }

        Hijo hijo = new Hijo();
        hijo.setUsuario(hijoGuardado);
        hijo.setNombreAvatar(hijoNombreAvatar);
        hijo.setFechaNacimiento(hijoFechaNacimiento);
        hijo.setNivel(1);
        hijo.setXpActual(0);
        hijo.setXpSiguienteNivel(100);
        Hijo hijoGuardadoHijo = hijoRepository.save(hijo);

        Usuario usuarioPadre = new Usuario();
        usuarioPadre.setNombre(padreNombre);
        usuarioPadre.setApellidos(padreApellidos);
        usuarioPadre.setEmail(padreEmail);
        usuarioPadre.setPassword("password123");
        usuarioPadre.setRol(Usuario.Rol.PADRE);
        Usuario padreGuardado = usuarioRepository.save(usuarioPadre);

        Padre padre = new Padre();
        padre.setUsuario(padreGuardado);
        padre.setTelefono(padreTelefono);
        padre.setCodigoPin(padreCodigoPin);
        padreRepository.save(padre);

        Optional<Psicologo> optPsicologo = psicologoRepository.findByUsuarioId(psicologoUsuarioId);
        if (!optPsicologo.isPresent()) {
            throw new RuntimeException("Psicólogo no encontrado");
        }

        Relacion relacion = new Relacion();
        relacion.setPsicologo(optPsicologo.get());
        relacion.setHijo(hijoGuardadoHijo);
        relacion.setPadre(padre);
        relacionRepository.save(relacion);
    }
}
