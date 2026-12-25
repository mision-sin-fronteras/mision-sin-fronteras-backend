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

    @GetMapping("/{bibliaId}/pasajes/{pasajeId}")
    public PasajeBiblicoDTO obtenerPasaje(@PathVariable String bibliaId, @PathVariable String pasajeId) {
        return bibliaApiService.obtenerPasaje(bibliaId, pasajeId);
    }



    @GetMapping("/audio/disponibles")
    public List<AudioBibliaDTO> obtenerBibliasAudioDisponibles(
            @RequestParam(required = false, defaultValue = "spa") String idioma) {
        return bibliaApiService.obtenerBibliasAudioDisponibles(idioma);
    }

    @GetMapping("/audio/{audioBibliaId}/libros")
    public List<LibroBiblicoDTO> obtenerLibrosAudio(@PathVariable String audioBibliaId) {
        return bibliaApiService.obtenerLibrosAudio(audioBibliaId);
    }

    @GetMapping("/audio/{audioBibliaId}/libros/{libroId}/capitulos")
    public List<CapituloResumenDTO> obtenerCapitulosAudio(
            @PathVariable String audioBibliaId, @PathVariable String libroId) {
        return bibliaApiService.obtenerCapitulosAudio(audioBibliaId, libroId);
    }

    @GetMapping("/audio/{audioBibliaId}/capitulos/{capituloId}")
    public AudioCapituloDTO obtenerCapituloAudio(
            @PathVariable String audioBibliaId,
            @PathVariable String capituloId,
            @RequestParam(defaultValue = "true") boolean incluirTimecodes) {
        return bibliaApiService.obtenerCapituloAudio(audioBibliaId, capituloId, incluirTimecodes);
    }
}
