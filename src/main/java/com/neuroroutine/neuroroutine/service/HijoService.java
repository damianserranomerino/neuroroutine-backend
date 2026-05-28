package com.neuroroutine.neuroroutine.service;

import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.model.Usuario;
import com.neuroroutine.neuroroutine.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class HijoService {

    @Autowired
    private HijoRepository hijoRepository;

    @Autowired
    private RelacionRepository relacionRepository;

    @Autowired
    private HorarioMisionRepository horarioMisionRepository;

    @Autowired
    private AnotacionRepository anotacionRepository;

    @Autowired
    private ProgresoMisionRepository progresoMisionRepository;

    @Autowired
    private RecompensaCanjeadaRepository recompensaCanjeadaRepository;

    @Autowired
    private RecompensaRepository recompensaRepository;

    @Autowired
    private EstadoEmocionalRepository estadoEmocionalRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Hijo guardar(Hijo hijo) {
        return hijoRepository.save(hijo);
    }

    public Hijo buscarPorId(Long id) {
        Optional<Hijo> optHijo = hijoRepository.findById(id);
        if (!optHijo.isPresent()) {
            throw new RuntimeException("Hijo no encontrado");
        }
        return optHijo.get();
    }

    public Hijo buscarPorNombreAvatar(String nombreAvatar) {
        return hijoRepository.findByNombreAvatar(nombreAvatar).orElse(null);
    }

    public Hijo buscarPorUsuarioId(Long usuarioId) {
        Optional<Hijo> optHijo = hijoRepository.findByUsuarioId(usuarioId);
        if (!optHijo.isPresent()) {
            throw new RuntimeException("Hijo no encontrado para este usuario");
        }
        return optHijo.get();
    }

    @Transactional
    public void eliminar(Long hijoId) {
        Hijo hijo = buscarPorId(hijoId);
        Usuario usuario = hijo.getUsuario();

        recompensaCanjeadaRepository.deleteByHijoId(hijoId);
        progresoMisionRepository.deleteByHijoId(hijoId);
        horarioMisionRepository.deleteByHijoId(hijoId);
        estadoEmocionalRepository.deleteByHijoId(hijoId);
        recompensaRepository.deleteByHijoId(hijoId);
        anotacionRepository.deleteByHijoId(hijoId);
        relacionRepository.deleteByHijoId(hijoId);
        hijoRepository.deleteById(hijoId);
        usuarioRepository.deleteById(usuario.getId());
    }

    public void sumarXp(Long hijoId, int xp) {
        Hijo hijo = buscarPorId(hijoId);
        int nuevoXp = Math.max(0, hijo.getXpActual() + xp);
        hijo.setXpActual(nuevoXp);

        while (hijo.getXpActual() >= hijo.getXpSiguienteNivel()) {
            hijo.setXpActual(hijo.getXpActual() - hijo.getXpSiguienteNivel());
            hijo.setNivel(hijo.getNivel() + 1);
            hijo.setXpSiguienteNivel(hijo.getXpSiguienteNivel() + 50);
        }

        hijoRepository.save(hijo);
    }
}
