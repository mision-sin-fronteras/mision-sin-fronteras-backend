package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.TipoRecursoDTO;
import com.misionsinfronteras.service.TipoRecursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-recursos")
public class TipoRecursoController {

    @Autowired
    private TipoRecursoService tipoRecursoService;

    @GetMapping
    public ResponseEntity<List<TipoRecursoDTO>> findAll() {
        return ResponseEntity.ok(tipoRecursoService.findAll());
    }

    @GetMapping("/{tipoRecursoId}")
    public ResponseEntity<TipoRecursoDTO> findById(
            @PathVariable Long tipoRecursoId) {
        return ResponseEntity.ok(tipoRecursoService.findById(tipoRecursoId));
    }

    @PostMapping
    public ResponseEntity<TipoRecursoDTO> save(
            @RequestBody TipoRecursoDTO tipoRecursoDTO) {
        return ResponseEntity.ok(tipoRecursoService.saveTipo(tipoRecursoDTO));
    }

    @PutMapping
    public ResponseEntity<TipoRecursoDTO> update(
            @RequestBody TipoRecursoDTO tipoRecursoDTO) {
        return ResponseEntity.ok(tipoRecursoService.updateTipo(tipoRecursoDTO));
    }

    @PatchMapping("/{tipoRecursoId}/desactivar")
    public ResponseEntity<Void> desactivar(
            @PathVariable Long tipoRecursoId) {
        tipoRecursoService.deleteTipo(tipoRecursoId);
        return ResponseEntity.noContent().build();
    }
}