package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.Anotacion;
import com.neuroroutine.neuroroutine.service.AnotacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/hijos/{hijoId}/anotaciones")
public class AnotacionController {

    @Autowired
    private AnotacionService service;

    @GetMapping
    public ResponseEntity<?> listar(@PathVariable Long hijoId) {
        return ResponseEntity.ok(service.obtenerPorHijoId(hijoId));
    }

    @PostMapping
    public ResponseEntity<?> crear(@PathVariable Long hijoId, @RequestBody Map<String, String> body) {
        try {
            Anotacion anotacion = service.crear(hijoId, body.get("texto"));
            return ResponseEntity.status(HttpStatus.CREATED).body(anotacion);
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long hijoId, @PathVariable Long id,
                                        @RequestBody Map<String, String> body) {
        try {
            return ResponseEntity.ok(service.actualizar(id, body.get("texto")));
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long hijoId, @PathVariable Long id) {
        try {
            service.eliminar(id);
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Anotación eliminada");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
