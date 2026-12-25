package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.IdiomaDTO;
import com.misionsinfronteras.service.IdiomaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/idiomas")
public class IdiomaController {

    @Autowired
    private IdiomaService idiomaService;

    @GetMapping
    public ResponseEntity<List<IdiomaDTO>> findAll() {
        return ResponseEntity.ok(idiomaService.findAll());
    }

    @GetMapping("/{idiomaId}")
    public ResponseEntity<IdiomaDTO> findById(
            @PathVariable Long idiomaId) {
        return ResponseEntity.ok(idiomaService.findById(idiomaId));
    }

    @GetMapping("/pais/{paisId}")
    public ResponseEntity<List<IdiomaDTO>> findByPais(
            @PathVariable Long paisId) {
        return ResponseEntity.ok(idiomaService.findByPaisId(paisId));
    }

    @PostMapping
    public ResponseEntity<IdiomaDTO> save(
            @RequestBody IdiomaDTO idiomaDTO) {
        return ResponseEntity.ok(idiomaService.saveIdioma(idiomaDTO));
    }

    @PutMapping
    public ResponseEntity<IdiomaDTO> update(
            @RequestBody IdiomaDTO idiomaDTO) {
        return ResponseEntity.ok(idiomaService.update(idiomaDTO));
    }

    @PatchMapping("/{idiomaId}/desactivar")
    public ResponseEntity<Void> desactivar(
            @PathVariable Long idiomaId) {
        idiomaService.desactivarIdioma(idiomaId);
        return ResponseEntity.noContent().build();
    }
}