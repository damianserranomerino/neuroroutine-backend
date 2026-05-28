package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.service.JuegoDesbloqueadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/juegos")
public class JuegoDesbloqueadoController {

    @Autowired
    private JuegoDesbloqueadoService juegoDesbloqueadoService;

    @GetMapping("/estado/{hijoId}")
    public ResponseEntity<?> obtenerEstadoJuegos(@PathVariable Long hijoId) {
        try {
            return ResponseEntity.ok(juegoDesbloqueadoService.obtenerEstadoJuegos(hijoId));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error al obtener estado de juegos: " + e.getMessage());
        }
    }

    @PostMapping("/desbloquear/{psicologoId}/{hijoId}/{tipoJuego}")
    public ResponseEntity<?> desbloquearJuego(
            @PathVariable Long psicologoId,
            @PathVariable Long hijoId,
            @PathVariable String tipoJuego) {
        try {
            juegoDesbloqueadoService.desbloquearJuego(psicologoId, hijoId, tipoJuego);

            Map<String, String> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Juego desbloqueado correctamente");

            return ResponseEntity.ok(respuesta);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body("Error de validación: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error al desbloquear juego: " + e.getMessage());
        }
    }

    @DeleteMapping("/bloquear/{psicologoId}/{hijoId}/{tipoJuego}")
    public ResponseEntity<?> bloquearJuego(
            @PathVariable Long psicologoId,
            @PathVariable Long hijoId,
            @PathVariable String tipoJuego) {
        try {
            juegoDesbloqueadoService.bloquearJuego(psicologoId, hijoId, tipoJuego);
            Map<String, String> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Juego bloqueado correctamente");
            return ResponseEntity.ok(respuesta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body("Error de validación: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error al bloquear juego: " + e.getMessage());
        }
    }
}
