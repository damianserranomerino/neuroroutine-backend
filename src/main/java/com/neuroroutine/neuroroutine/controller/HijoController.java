package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.Hijo;
import com.neuroroutine.neuroroutine.model.Usuario;
import com.neuroroutine.neuroroutine.service.HijoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/hijos")
public class HijoController {

    @Autowired
    private HijoService hijoService;

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(hijoService.buscarPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> buscarPorUsuario(@PathVariable Long usuarioId) {
        try {
            return ResponseEntity.ok(hijoService.buscarPorUsuarioId(usuarioId));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        try {
            Hijo hijo = hijoService.buscarPorId(id);
            Usuario usuario = hijo.getUsuario();

            if (body.containsKey("nombre")) usuario.setNombre((String) body.get("nombre"));
            if (body.containsKey("apellidos")) usuario.setApellidos((String) body.get("apellidos"));
            if (body.containsKey("password")) usuario.setPassword((String) body.get("password"));
            if (body.containsKey("nombreAvatar")) {
                String nuevoAvatar = (String) body.get("nombreAvatar");
                if (nuevoAvatar != null && !nuevoAvatar.isEmpty()) {
                    Hijo existente = hijoService.buscarPorNombreAvatar(nuevoAvatar);
                    if (existente != null && !existente.getId().equals(id)) {
                        Map<String, Object> errorResponse = new HashMap<>();
                        errorResponse.put("error", "El nombre de avatar '" + nuevoAvatar + "' ya está en uso");
                        return ResponseEntity.badRequest().body(errorResponse);
                    }
                }
                hijo.setNombreAvatar(nuevoAvatar);
            }
            if (body.containsKey("fechaNacimiento") && body.get("fechaNacimiento") != null
                    && !((String) body.get("fechaNacimiento")).isEmpty()) {
                hijo.setFechaNacimiento(LocalDate.parse((String) body.get("fechaNacimiento")));
            }

            hijoService.guardar(hijo);
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Paciente actualizado correctamente");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            hijoService.eliminar(id);
            Map<String, Object> deleteResponse = new HashMap<>();
            deleteResponse.put("mensaje", "Paciente eliminado");
            return ResponseEntity.ok(deleteResponse);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/xp")
    public ResponseEntity<?> obtenerXp(@PathVariable Long id) {
        try {
            Hijo hijo = hijoService.buscarPorId(id);
            Map<String, Object> xpData = new HashMap<>();
            xpData.put("nivel", hijo.getNivel());
            xpData.put("xpActual", hijo.getXpActual());
            xpData.put("xpSiguienteNivel", hijo.getXpSiguienteNivel());
            return ResponseEntity.ok(xpData);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
