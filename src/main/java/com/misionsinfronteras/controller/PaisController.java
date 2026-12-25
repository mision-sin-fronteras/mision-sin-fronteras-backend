package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.PaisDTO;
import com.misionsinfronteras.service.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paises")
public class PaisController {

    @Autowired
    private PaisService paisService;

    @GetMapping
    public ResponseEntity<List<PaisDTO>> findAll() {
        return ResponseEntity.ok(paisService.findAll());
    }

    @GetMapping("/{paisId}")
    public ResponseEntity<PaisDTO> findById(
            @PathVariable Long paisId) {
        return ResponseEntity.ok(paisService.findById(paisId));
    }

    @PostMapping
    public ResponseEntity<PaisDTO> save(
            @RequestBody PaisDTO paisDTO) {
        return ResponseEntity.ok(paisService.savePais(paisDTO));
    }

    @PutMapping
    public ResponseEntity<PaisDTO> update(
            @RequestBody PaisDTO paisDTO) {
        return ResponseEntity.ok(paisService.update(paisDTO));
    }

    @PatchMapping("/{paisId}/desactivar")
    public ResponseEntity<Void> desactivar(
            @PathVariable Long paisId) {
        paisService.desactivarPais(paisId);
        return ResponseEntity.noContent().build();
    }
}