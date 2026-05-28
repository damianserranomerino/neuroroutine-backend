package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.EstadoAnimo;
import com.neuroroutine.neuroroutine.model.EstadoEmocional;
import com.neuroroutine.neuroroutine.service.EstadoEmocionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/hijos/{hijoId}/estados")
public class EstadoEmocionalController {

    @Autowired
    private EstadoEmocionalService service;

    @GetMapping
    public ResponseEntity<?> listar(@PathVariable Long hijoId) {
        return ResponseEntity.ok(service.obtenerPorHijoId(hijoId));
    }

    @GetMapping("/ultimo")
    public ResponseEntity<?> ultimo(@PathVariable Long hijoId) {
        Optional<EstadoEmocional> opt = service.obtenerUltimo(hijoId);
        if (opt.isPresent()) {
            return ResponseEntity.ok(opt.get());
        }
        return ResponseEntity.ok(new HashMap<>());
    }

    @PostMapping
    public ResponseEntity<?> crear(@PathVariable Long hijoId, @RequestBody Map<String, String> body) {
        try {
            String estadoStr = body.get("estado");
            if (estadoStr == null || estadoStr.isEmpty()) {
                Map<String, Object> err = new HashMap<>();
                err.put("error", "El estado es obligatorio");
                return ResponseEntity.badRequest().body(err);
            }
            EstadoAnimo estado;
            try {
                estado = EstadoAnimo.valueOf(estadoStr.toUpperCase());
            } catch (IllegalArgumentException e) {
                Map<String, Object> err = new HashMap<>();
                err.put("error", "Estado inválido. Valores: TRISTE, NORMAL, FELIZ");
                return ResponseEntity.badRequest().body(err);
            }
            EstadoEmocional ee = service.crear(hijoId, estado);
            return ResponseEntity.status(HttpStatus.CREATED).body(ee);
        } catch (RuntimeException e) {
            Map<String, Object> err = new HashMap<>();
            err.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(err);
        }
    }
}
