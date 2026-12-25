package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.RecursoDTO;
import com.misionsinfronteras.service.RecursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recursos")
public class RecursoController {

    @Autowired
    private RecursoService recursoService;

    @GetMapping
    public ResponseEntity<List<RecursoDTO>> findAll() {
        return ResponseEntity.ok(recursoService.findAll());
    }

    @GetMapping("/{recursoId}")
    public ResponseEntity<RecursoDTO> findById(
            @PathVariable Long recursoId) {
        return ResponseEntity.ok(recursoService.findById(recursoId));
    }

    @GetMapping("/idioma/{idiomaId}")
    public ResponseEntity<List<RecursoDTO>> findByIdioma(
            @PathVariable Long idiomaId) {
        return ResponseEntity.ok(recursoService.findByIdioma(idiomaId));
    }

    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<RecursoDTO>> findByCategoria(
            @PathVariable Long categoriaId) {
        return ResponseEntity.ok(recursoService.findByCategoria(categoriaId));
    }

    @GetMapping("/tipo/{tipoRecursoId}")
    public ResponseEntity<List<RecursoDTO>> findByTipo(
            @PathVariable Long tipoRecursoId) {
        return ResponseEntity.ok(recursoService.findByTipo(tipoRecursoId));
    }

    @GetMapping("/filtros")
    public ResponseEntity<Page<RecursoDTO>> filtros(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long idiomaId,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Long tipoRecursoId) {

        return ResponseEntity.ok(
                recursoService.filtros(page, size, idiomaId, categoriaId, tipoRecursoId)
        );
    }

    @PostMapping
    public ResponseEntity<RecursoDTO> save(
            @RequestBody RecursoDTO recursoDTO) {
        return ResponseEntity.ok(recursoService.saveRecurso(recursoDTO));
    }

    @PutMapping
    public ResponseEntity<RecursoDTO> update(
            @RequestBody RecursoDTO recursoDTO) {
        return ResponseEntity.ok(recursoService.updateRecurso(recursoDTO));
    }

    @PatchMapping("/{recursoId}/publicar")
    public ResponseEntity<Void> publicar(
            @PathVariable Long recursoId) {
        recursoService.publicarRecurso(recursoId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{recursoId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long recursoId) {
        recursoService.deleteRecurso(recursoId);
        return ResponseEntity.noContent().build();
    }
}