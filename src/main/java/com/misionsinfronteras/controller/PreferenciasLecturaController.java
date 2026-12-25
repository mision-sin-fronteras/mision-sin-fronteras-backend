package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.PreferenciasLecturaDTO;

import com.misionsinfronteras.service.PreferenciasLecturaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mi/preferencias-lectura")
public class PreferenciasLecturaController {

    private final PreferenciasLecturaService service;

    public PreferenciasLecturaController(PreferenciasLecturaService service) {
        this.service = service;
    }

    @GetMapping
    public PreferenciasLecturaDTO obtener() {
        return service.obtener();
    }

    @PutMapping
    public PreferenciasLecturaDTO actualizar(@Valid @RequestBody PreferenciasLecturaDTO dto) {
        return service.actualizar(dto);
    }
}
