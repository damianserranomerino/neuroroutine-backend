package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.Padre;
import com.neuroroutine.neuroroutine.model.Relacion;
import com.neuroroutine.neuroroutine.model.Usuario;
import com.neuroroutine.neuroroutine.repository.PadreRepository;
import com.neuroroutine.neuroroutine.repository.RelacionRepository;
import com.neuroroutine.neuroroutine.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    @Autowired
    private RelacionRepository relacionRepository;

    @Autowired
    private PadreRepository padreRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/{hijoId}/padre")
    public ResponseEntity<?> obtenerPadre(@PathVariable Long hijoId) {
        Optional<Relacion> relacion = relacionRepository.findByHijoId(hijoId);
        if (!relacion.isPresent() || relacion.get().getPadre() == null) {
            return ResponseEntity.ok(new HashMap<>());
        }
        Padre padre = relacion.get().getPadre();
        Usuario usuario = padre.getUsuario();
        Map<String, Object> padreData = new HashMap<>();
        padreData.put("id", padre.getId());
        padreData.put("nombre", usuario.getNombre());
        padreData.put("apellidos", usuario.getApellidos());
        padreData.put("email", usuario.getEmail());
        padreData.put("telefono", padre.getTelefono());
        padreData.put("codigoPin", padre.getCodigoPin());
        return ResponseEntity.ok(padreData);
    }

    @PutMapping("/{hijoId}/padre")
    public ResponseEntity<?> actualizarPadre(@PathVariable Long hijoId,
                                              @RequestBody Map<String, Object> body) {
        try {
            Optional<Relacion> optRelacion = relacionRepository.findByHijoId(hijoId);
            if (!optRelacion.isPresent()) {
                throw new RuntimeException("Relación no encontrada");
            }
            Relacion relacion = optRelacion.get();
            if (relacion.getPadre() == null) {
                throw new RuntimeException("El paciente no tiene padre asignado");
            }

            Padre padre = relacion.getPadre();
            Usuario usuario = padre.getUsuario();

            if (body.containsKey("nombre")) usuario.setNombre((String) body.get("nombre"));
            if (body.containsKey("apellidos")) usuario.setApellidos((String) body.get("apellidos"));
            if (body.containsKey("email")) usuario.setEmail((String) body.get("email"));
            if (body.containsKey("telefono")) padre.setTelefono((String) body.get("telefono"));
            if (body.containsKey("codigoPin")) padre.setCodigoPin((String) body.get("codigoPin"));

            usuarioRepository.save(usuario);
            padreRepository.save(padre);
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Padre actualizado correctamente");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}
