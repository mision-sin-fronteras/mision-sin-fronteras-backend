package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.GuardarVersiculoRequestDTO;
import com.misionsinfronteras.dto.ResaltarRequestDTO;
import com.misionsinfronteras.dto.VersiculoMarcadoDTO;

import com.misionsinfronteras.service.VersiculoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mi")
public class VersiculoController {

    private final VersiculoService versiculoService;

    public VersiculoController(VersiculoService versiculoService) {
        this.versiculoService = versiculoService;
    }

    // ---------- guardados ----------
    @GetMapping("/versiculos-guardados")
    public List<VersiculoMarcadoDTO> guardados(
            @RequestParam(name = "libro", required = false) String libro,
            @RequestParam(name = "capitulo", required = false) Integer capitulo) {
        return versiculoService.listarGuardados(libro, capitulo);
    }

    @PostMapping("/versiculos-guardados")
    @ResponseStatus(HttpStatus.CREATED)
    public VersiculoMarcadoDTO guardar(@Valid @RequestBody GuardarVersiculoRequestDTO request) {
        return versiculoService.guardar(request);
    }

    @DeleteMapping("/versiculos-guardados/{id}")
    public ResponseEntity<Void> quitarGuardado(@PathVariable("id") Long id) {
        versiculoService.quitarGuardado(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- resaltados ----------
    @GetMapping("/versiculos-resaltados")
    public List<VersiculoMarcadoDTO> resaltados(
            @RequestParam(name = "libro", required = false) String libro,
            @RequestParam(name = "capitulo", required = false) Integer capitulo) {
        return versiculoService.listarResaltados(libro, capitulo);
    }

    @PutMapping("/versiculos-resaltados")
    public List<VersiculoMarcadoDTO> resaltar(@Valid @RequestBody ResaltarRequestDTO request) {
        return versiculoService.resaltar(request);
    }

    // DELETE /api/mi/versiculos-resaltados?libro=JHN&capitulo=1&versiculos=12,13
    @DeleteMapping("/versiculos-resaltados")
    public ResponseEntity<Void> quitarResaltados(
            @RequestParam(name = "libro") String libro,
            @RequestParam(name = "capitulo") Integer capitulo,
            @RequestParam(name = "versiculos") List<Integer> versiculos) {
        versiculoService.quitarResaltados(libro, capitulo, versiculos);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/versiculos-resaltados/{id}")
    public ResponseEntity<Void> quitarResaltado(@PathVariable("id") Long id) {
        versiculoService.quitarResaltado(id);
        return ResponseEntity.noContent().build();
    }
}
