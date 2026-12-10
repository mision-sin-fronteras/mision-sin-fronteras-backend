package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.TraduccionBiblicaDTO;
import com.misionsinfronteras.service.TraduccionBiblicaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/traducciones-biblicas")
public class TraduccionBiblicaController {

    @Autowired
    private TraduccionBiblicaService traduccionService;


    @GetMapping
    public ResponseEntity<List<TraduccionBiblicaDTO>> findAll() {
        return ResponseEntity.ok(traduccionService.findAll());
    }


    @GetMapping("/{traduccionBiblicaId}")
    public ResponseEntity<TraduccionBiblicaDTO> findById(
            @PathVariable Long traduccionBiblicaId) {

        return ResponseEntity.ok(
                traduccionService.findById(traduccionBiblicaId));
    }


    @GetMapping("/idioma/{idiomaId}")
    public ResponseEntity<List<TraduccionBiblicaDTO>> findByIdioma(
            @PathVariable Long idiomaId) {

        return ResponseEntity.ok(
                traduccionService.findByIdioma(idiomaId));
    }


    @PostMapping
    public ResponseEntity<TraduccionBiblicaDTO> save(
            @RequestBody TraduccionBiblicaDTO traduccionDTO) {

        return ResponseEntity.ok(traduccionService.save(traduccionDTO));
    }


    @PutMapping
    public ResponseEntity<TraduccionBiblicaDTO> update(
            @RequestBody TraduccionBiblicaDTO traduccionDTO) {

        return ResponseEntity.ok(traduccionService.update(traduccionDTO));
    }


    @PatchMapping("/{traduccionBiblicaId}/desactivar")
    public ResponseEntity<Void> desactivar(
            @PathVariable Long traduccionBiblicaId) {

        traduccionService.desactivar(traduccionBiblicaId);

        return ResponseEntity.noContent().build();
    }
}