package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.HorarioMision;
import com.neuroroutine.neuroroutine.service.HorarioMisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/horarios")
public class HorarioMisionController {

    @Autowired
    private HorarioMisionService horarioMisionService;

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody HorarioMision horario) {
        return ResponseEntity.status(HttpStatus.CREATED).body(horarioMisionService.crear(horario));
    }

    @GetMapping("/hijo/{hijoId}")
    public ResponseEntity<?> obtenerPorHijo(@PathVariable Long hijoId) {
        return ResponseEntity.ok(horarioMisionService.obtenerPorHijo(hijoId));
    }

    @GetMapping("/hijo/{hijoId}/hoy")
    public ResponseEntity<?> obtenerHoy(@PathVariable Long hijoId) {
        return ResponseEntity.ok(horarioMisionService.obtenerMisionesHoy(hijoId));
    }

    @GetMapping("/hijo/{hijoId}/todas")
    public ResponseEntity<?> obtenerTodas(@PathVariable Long hijoId) {
        return ResponseEntity.ok(horarioMisionService.obtenerTodasMisiones(hijoId));
    }

    @GetMapping("/hijo/{hijoId}/semana")
    public ResponseEntity<?> obtenerPorSemana(@PathVariable Long hijoId,
                                              @RequestParam("inicio") String inicio,
                                              @RequestParam("fin") String fin) {
        try {
            LocalDate desde = LocalDate.parse(inicio);
            LocalDate hasta = LocalDate.parse(fin);
            return ResponseEntity.ok(horarioMisionService.obtenerPorHijoEntreFechas(hijoId, desde, hasta));
        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Fechas inválidas: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody HorarioMision horario) {
        try {
            return ResponseEntity.ok(horarioMisionService.actualizar(id, horario));
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            horarioMisionService.eliminar(id);
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Horario eliminado");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
