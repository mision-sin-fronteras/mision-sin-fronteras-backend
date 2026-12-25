package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.PerfilActualizarDTO;
import com.misionsinfronteras.dto.PerfilDTO;

import com.misionsinfronteras.service.impl.PerfilServiceImpl;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.Duration;

@RestController
@RequestMapping("/api")
public class PerfilController {

    private final PerfilServiceImpl perfilService;

    public PerfilController(PerfilServiceImpl perfilService) {
        this.perfilService = perfilService;
    }

    @GetMapping("/mi/perfil")
    public PerfilDTO obtener() {
        return perfilService.findAll();
    }

    @PutMapping("/mi/perfil")
    public PerfilDTO actualizar(@Valid @RequestBody PerfilActualizarDTO dto) {
        return perfilService.update(dto);
    }

    @PostMapping(value = "/mi/perfil/foto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public PerfilDTO subirFoto(@RequestParam("archivo") MultipartFile archivo) {
        return perfilService.savePhoto(archivo);
    }

    // Público: el nombre del archivo lleva un UUID, no se puede adivinar
    @GetMapping("/perfiles/foto/{nombre}")
    public ResponseEntity<Resource> foto(@PathVariable("nombre") String nombre) {
        Resource recurso = perfilService.foto(nombre);

        MediaType tipo = nombre.endsWith(".png") ? MediaType.IMAGE_PNG
                : nombre.endsWith(".webp") ? MediaType.parseMediaType("image/webp")
                : MediaType.IMAGE_JPEG;

        return ResponseEntity.ok()
                .contentType(tipo)
                .header("X-Content-Type-Options", "nosniff")
                .cacheControl(CacheControl.maxAge(Duration.ofDays(30)).cachePublic())
                .body(recurso);
    }
}
