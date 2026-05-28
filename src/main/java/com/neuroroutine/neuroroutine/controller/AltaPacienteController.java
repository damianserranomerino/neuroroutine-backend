package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.service.AltaPacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/psicologos")
public class AltaPacienteController {

    @Autowired
    private AltaPacienteService service;

    @PostMapping("/{usuarioId}/alta-paciente")
    public ResponseEntity<?> altaPaciente(@PathVariable Long usuarioId,
                                           @RequestBody Map<String, Object> body) {
        try {
            service.altaCompleta(
                    usuarioId,
                    (String) body.get("hijoNombre"),
                    (String) body.get("hijoApellidos"),
                    body.get("hijoFechaNacimiento") != null
                            && !((String) body.get("hijoFechaNacimiento")).isEmpty()
                            ? LocalDate.parse((String) body.get("hijoFechaNacimiento")) : null,
                    (String) body.get("hijoNombreAvatar"),
                    (String) body.get("hijoPassword"),
                    (String) body.get("padreNombre"),
                    (String) body.get("padreApellidos"),
                    (String) body.get("padreEmail"),
                    (String) body.get("padreTelefono"),
                    (String) body.get("padreCodigoPin")
            );
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Paciente dado de alta correctamente");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}
