package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.UsuarioDTO;
import com.misionsinfronteras.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> findAll() {
        return ResponseEntity.ok(usuarioService.findAll());
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<UsuarioDTO> findById(
            @PathVariable Long usuarioId) {
        return ResponseEntity.ok(usuarioService.findById(usuarioId));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UsuarioDTO> findByEmail(
            @PathVariable String email) {
        return ResponseEntity.ok(usuarioService.findByEmail(email));
    }

    @PostMapping
    public ResponseEntity<UsuarioDTO> save(
            @RequestBody UsuarioDTO usuarioDTO) {
        return ResponseEntity.ok(usuarioService.saveUsuario(usuarioDTO));
    }

    @PutMapping
    public ResponseEntity<UsuarioDTO> update(
            @RequestBody UsuarioDTO usuarioDTO) {
        return ResponseEntity.ok(usuarioService.updateUsuario(usuarioDTO));
    }

    @DeleteMapping("/{usuarioId}")
    public ResponseEntity<UsuarioDTO> delete(
            @PathVariable Long usuarioId) {
        return ResponseEntity.ok(usuarioService.deleteUser(usuarioId));
    }
}