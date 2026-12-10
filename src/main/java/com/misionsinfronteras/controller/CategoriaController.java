package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.CategoriaDTO;
import com.misionsinfronteras.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> findAll() {
        return ResponseEntity.ok(categoriaService.findAll());
    }

    @GetMapping("/{categoriaId}")
    public ResponseEntity<CategoriaDTO> findById(
            @PathVariable Long categoriaId) {
        return ResponseEntity.ok(categoriaService.findById(categoriaId));
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> save(
            @RequestBody CategoriaDTO categoriaDTO) {
        return ResponseEntity.ok(categoriaService.saveCategoria(categoriaDTO));
    }

    @PutMapping
    public ResponseEntity<CategoriaDTO> update(
            @RequestBody CategoriaDTO categoriaDTO) {
        return ResponseEntity.ok(categoriaService.update(categoriaDTO));
    }

    @PatchMapping("/{categoriaId}/desactivar")
    public ResponseEntity<Void> desactivar(
            @PathVariable Long categoriaId) {
        categoriaService.desactivarCategoria(categoriaId);
        return ResponseEntity.noContent().build();
    }
}