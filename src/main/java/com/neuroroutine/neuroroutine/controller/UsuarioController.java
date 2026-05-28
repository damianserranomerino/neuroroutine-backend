package com.neuroroutine.neuroroutine.controller;

import com.neuroroutine.neuroroutine.model.Usuario;
import com.neuroroutine.neuroroutine.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        try {
            String usuarioInput = credenciales.getOrDefault("usuario", credenciales.get("email"));
            Usuario usuario = usuarioService.login(usuarioInput, credenciales.get("password"));
            return ResponseEntity.ok(usuario);
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        }
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Map<String, Object> body) {
        try {
            String numeroColegiado = (String) body.get("numeroColegiado");
            String apellidos = (String) body.get("apellidos");
            String especialidad = (String) body.get("especialidad");
            String telefono = (String) body.get("telefono");

            Usuario usuario = new Usuario();
            usuario.setNombre((String) body.get("nombre"));
            if (apellidos != null) usuario.setApellidos(apellidos);
            usuario.setEmail((String) body.get("email"));
            usuario.setPassword((String) body.get("password"));
            usuario.setRol(Usuario.Rol.valueOf(((String) body.get("rol")).toUpperCase()));

            Usuario nuevo = usuarioService.crearUsuario(usuario, numeroColegiado, especialidad, telefono);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }
}
