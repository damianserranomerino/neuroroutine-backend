package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.Padre;
import com.neuroroutine.neuroroutine.model.Relacion;
import com.neuroroutine.neuroroutine.repository.PadreRepository;
import com.neuroroutine.neuroroutine.repository.RelacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/padres")
public class PadreController {

    @Autowired
    private PadreRepository padreRepository;

    @Autowired
    private RelacionRepository relacionRepository;

    @PostMapping("/validar-pin")
    public ResponseEntity<?> validarPin(@RequestBody Map<String, Object> body) {
        try {
            Long hijoId = Long.valueOf(body.get("hijoId").toString());
            String pin = (String) body.get("codigoPin");

            Optional<Relacion> optRelacion = relacionRepository.findByHijoId(hijoId);
            if (!optRelacion.isPresent()) {
                throw new RuntimeException("No hay tutor asignado a este niño");
            }
            Relacion relacion = optRelacion.get();

            Padre padre = relacion.getPadre();
            if (padre == null) {
                Map<String, Object> errorResponse = new HashMap<>();
                errorResponse.put("error", "No hay tutor asignado a este niño");
                return ResponseEntity.badRequest().body(errorResponse);
            }

            if (padre.getCodigoPin() == null || !padre.getCodigoPin().equals(pin)) {
                Map<String, Object> pinError = new HashMap<>();
                pinError.put("error", "PIN incorrecto");
                return ResponseEntity.badRequest().body(pinError);
            }

            Map<String, Object> pinResult = new HashMap<>();
            pinResult.put("valido", true);
            pinResult.put("padreId", padre.getId());
            return ResponseEntity.ok(pinResult);
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}
