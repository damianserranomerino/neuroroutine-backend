package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.ProgresoMision;
import com.neuroroutine.neuroroutine.service.ProgresoMisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/progreso")
public class ProgresoMisionController {

    @Autowired
    private ProgresoMisionService progresoMisionService;

    @PostMapping("/completar")
    public ResponseEntity<?> completar(@RequestBody ProgresoMision progreso) {
        try {
            return ResponseEntity.ok(progresoMisionService.completarMision(progreso));
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping("/hijo/{hijoId}")
    public ResponseEntity<?> historial(@PathVariable Long hijoId) {
        return ResponseEntity.ok(progresoMisionService.historialPorHijo(hijoId));
    }

    @GetMapping("/hijo/{hijoId}/completadas")
    public ResponseEntity<?> completadas(@PathVariable Long hijoId) {
        return ResponseEntity.ok(progresoMisionService.completadasPorHijo(hijoId));
    }

    @PostMapping("/validar/{id}")
    public ResponseEntity<?> validar(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(progresoMisionService.validarMision(id));
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @PostMapping("/rechazar/{id}")
    public ResponseEntity<?> rechazar(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(progresoMisionService.rechazarMision(id));
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping("/hijo/{hijoId}/pendientes")
    public ResponseEntity<?> pendientes(@PathVariable Long hijoId) {
        return ResponseEntity.ok(progresoMisionService.pendientesPorHijo(hijoId));
    }
}
