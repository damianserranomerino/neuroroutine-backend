package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.service.InformeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hijos/{hijoId}/informe")
public class InformeController {

    @Autowired
    private InformeService informeService;

    @GetMapping
    public ResponseEntity<byte[]> descargar(@PathVariable Long hijoId) {
        try {
            byte[] pdf = informeService.generarInforme(hijoId);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=informe_" + hijoId + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
