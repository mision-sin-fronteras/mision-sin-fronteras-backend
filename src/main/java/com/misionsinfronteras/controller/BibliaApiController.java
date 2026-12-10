package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.BibliaApiDTO;
import com.misionsinfronteras.dto.SincronizacionTraduccionesDTO;
import com.misionsinfronteras.service.BibliaApiService;

import com.misionsinfronteras.service.TraduccionBiblicaImportacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/biblias")
public class BibliaApiController {

    private final BibliaApiService bibliaApiService;

    @Autowired
    private TraduccionBiblicaImportacionService traduccionBiblicaImportacionService;

    public BibliaApiController(BibliaApiService bibliaApiService) {
        this.bibliaApiService = bibliaApiService;
    }

    @GetMapping("/disponibles")
    public List<BibliaApiDTO> obtenerBibliasDisponibles() {
        return bibliaApiService.obtenerBibliasDisponibles();
    }
    @PostMapping("/sincronizar")
    public SincronizacionTraduccionesDTO sincronizarTraducciones() {
        return traduccionBiblicaImportacionService.sincronizarTraducciones();
    }
}