package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.PaisIdiomaDTO;
import com.misionsinfronteras.service.PaisIdiomaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paises-idiomas")
public class PaisIdiomaController {

    @Autowired
    private PaisIdiomaService paisIdiomaService;

    @GetMapping
    public ResponseEntity<List<PaisIdiomaDTO>> findAll() {
        return ResponseEntity.ok(paisIdiomaService.findAll());
    }

    @GetMapping("/pais/{paisId}")
    public ResponseEntity<List<PaisIdiomaDTO>> findByPais(
            @PathVariable Long paisId) {
        return ResponseEntity.ok(paisIdiomaService.findByPais(paisId));
    }

    @PostMapping
    public ResponseEntity<PaisIdiomaDTO> save(
            @RequestBody PaisIdiomaDTO paisIdiomaDTO) {
        return ResponseEntity.ok(paisIdiomaService.save(paisIdiomaDTO));
    }

    @PutMapping
    public ResponseEntity<PaisIdiomaDTO> update(
            @RequestBody PaisIdiomaDTO paisIdiomaDTO) {
        return ResponseEntity.ok(paisIdiomaService.update(paisIdiomaDTO));
    }

    @DeleteMapping("/{paisIdiomaId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long paisIdiomaId) {
        paisIdiomaService.delete(paisIdiomaId);
        return ResponseEntity.noContent().build();
    }
}