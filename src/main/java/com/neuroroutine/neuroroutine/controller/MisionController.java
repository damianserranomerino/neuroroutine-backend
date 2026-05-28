package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.Mision;
import com.neuroroutine.neuroroutine.service.MisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/misiones")
public class MisionController {

    @Autowired
    private MisionService misionService;

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Mision mision) {
        return ResponseEntity.status(HttpStatus.CREATED).body(misionService.crear(mision));
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(misionService.listarActivas());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Mision mision) {
        try {
            return ResponseEntity.ok(misionService.actualizar(id, mision));
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}
