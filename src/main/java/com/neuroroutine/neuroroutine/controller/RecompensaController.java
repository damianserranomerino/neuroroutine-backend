package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.Recompensa;
import com.neuroroutine.neuroroutine.service.RecompensaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/recompensas")
public class RecompensaController {

    @Autowired
    private RecompensaService recompensaService;

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Recompensa recompensa) {
        return ResponseEntity.status(HttpStatus.CREATED).body(recompensaService.crear(recompensa));
    }

    @GetMapping("/hijo/{hijoId}")
    public ResponseEntity<?> obtenerPorHijo(@PathVariable Long hijoId) {
        return ResponseEntity.ok(recompensaService.obtenerPorHijo(hijoId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Recompensa recompensa) {
        return ResponseEntity.ok(recompensaService.actualizar(id, recompensa));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        recompensaService.eliminar(id);
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", "Recompensa eliminada");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/canjear/{recompensaId}/hijo/{hijoId}")
    public ResponseEntity<?> canjear(@PathVariable Long recompensaId, @PathVariable Long hijoId) {
        try {
            return ResponseEntity.ok(recompensaService.canjear(recompensaId, hijoId));
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping("/canjes/hijo/{hijoId}")
    public ResponseEntity<?> historialCanjes(@PathVariable Long hijoId) {
        return ResponseEntity.ok(recompensaService.historialCanjes(hijoId));
    }
}
