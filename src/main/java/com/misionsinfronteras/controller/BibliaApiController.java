package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.*;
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

    @GetMapping("/{bibliaId}/libros")
    public List<LibroBiblicoDTO> obtenerLibros(@PathVariable String bibliaId) {
        return bibliaApiService.obtenerLibros(bibliaId);
    }

    @GetMapping("/{bibliaId}/libros/{libroId}/capitulos")
    public List<CapituloResumenDTO> obtenerCapitulos(@PathVariable String bibliaId, @PathVariable String libroId) {
        return bibliaApiService.obtenerCapitulos(bibliaId, libroId);
    }

    @GetMapping("/{bibliaId}/capitulos/{capituloId}")
    public CapituloBiblicoDTO obtenerCapitulo(@PathVariable String bibliaId, @PathVariable String capituloId) {
        return bibliaApiService.obtenerCapitulo(bibliaId, capituloId);
    }
}