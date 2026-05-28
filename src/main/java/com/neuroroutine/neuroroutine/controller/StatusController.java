package com.neuroroutine.neuroroutine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/status")
public class StatusController {

    @Autowired
    private DataSource dataSource;

    @GetMapping
    public ResponseEntity<?> status() {
        Map<String, Object> info = new HashMap<>();
        info.put("servidor", "Conectado");

        try {
            Connection conn = dataSource.getConnection();
            conn.close();
            info.put("baseDatos", "Conectado");
        } catch (Exception e) {
            info.put("baseDatos", "Error");
        }

        return ResponseEntity.ok(info);
    }
}
