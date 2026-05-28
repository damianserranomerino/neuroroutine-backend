package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.*;
import com.neuroroutine.neuroroutine.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;



@Service
public class PsicologoPacienteService {

    @Autowired
    private RelacionRepository relacionRepository;

    @Autowired
    private PsicologoRepository psicologoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Hijo> obtenerHijos(Long usuarioId) {
        Psicologo psicologo = psicologoRepository.findByUsuarioId(usuarioId).orElse(null);
        if (psicologo == null) return new ArrayList<>();

        List<Relacion> relaciones = relacionRepository.findByPsicologoId(psicologo.getId());
        List<Hijo> hijos = new ArrayList<>();
        for (Relacion r : relaciones) {
            if (r.getHijo() != null) {
                hijos.add(r.getHijo());
            }
        }
        return hijos;
    }

    public Map<String, Object> obtenerPsicologo(Long usuarioId) {
        Optional<Psicologo> optPsicologo = psicologoRepository.findByUsuarioId(usuarioId);
        if (!optPsicologo.isPresent()) {
            throw new RuntimeException("Psicólogo no encontrado");
        }
        Psicologo psicologo = optPsicologo.get();
        Usuario usuario = psicologo.getUsuario();
        Map<String, Object> result = new HashMap<>();
        result.put("nombre", usuario.getNombre());
        result.put("apellidos", usuario.getApellidos());
        result.put("email", usuario.getEmail());
        result.put("numeroColegiado", psicologo.getNumeroColegiado());
        result.put("especialidad", psicologo.getEspecialidad());
        result.put("telefono", psicologo.getTelefono());
        return result;
    }

    @Transactional
    public Map<String, Object> actualizarPsicologo(Long usuarioId, Map<String, Object> body) {
        Optional<Psicologo> optPsicologo = psicologoRepository.findByUsuarioId(usuarioId);
        if (!optPsicologo.isPresent()) {
            throw new RuntimeException("Psicólogo no encontrado");
        }
        Psicologo psicologo = optPsicologo.get();
        Usuario usuario = psicologo.getUsuario();

        if (body.containsKey("nombre")) usuario.setNombre((String) body.get("nombre"));
        if (body.containsKey("apellidos")) usuario.setApellidos((String) body.get("apellidos"));
        if (body.containsKey("email")) usuario.setEmail((String) body.get("email"));
        if (body.containsKey("password")) usuario.setPassword((String) body.get("password"));
        if (body.containsKey("numeroColegiado")) psicologo.setNumeroColegiado((String) body.get("numeroColegiado"));
        if (body.containsKey("especialidad")) psicologo.setEspecialidad((String) body.get("especialidad"));
        if (body.containsKey("telefono")) psicologo.setTelefono((String) body.get("telefono"));

        usuarioRepository.save(usuario);
        psicologoRepository.save(psicologo);
        return obtenerPsicologo(usuarioId);
    }
}
