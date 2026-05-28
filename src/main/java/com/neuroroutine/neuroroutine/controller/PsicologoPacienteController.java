package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.service.PsicologoPacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/psicologos")
public class PsicologoPacienteController {

    @Autowired
    private PsicologoPacienteService service;

    @GetMapping("/{usuarioId}")
    public ResponseEntity<?> obtenerPsicologo(@PathVariable Long usuarioId) {
        try {
            return ResponseEntity.ok(service.obtenerPsicologo(usuarioId));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{usuarioId}")
    public ResponseEntity<?> actualizarPsicologo(@PathVariable Long usuarioId, @RequestBody Map<String, Object> body) {
        try {
            return ResponseEntity.ok(service.actualizarPsicologo(usuarioId, body));
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping("/{usuarioId}/pacientes/hijos")
    public ResponseEntity<?> obtenerHijos(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(service.obtenerHijos(usuarioId));
    }
}
