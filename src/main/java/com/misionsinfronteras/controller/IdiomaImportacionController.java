package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.ImportacionIdiomasDTO;
import com.misionsinfronteras.service.IdiomaImportacionService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/idiomas")
public class IdiomaImportacionController {

    private final IdiomaImportacionService idiomaImportacionService;

    public IdiomaImportacionController(
            IdiomaImportacionService idiomaImportacionService
    ) {
        this.idiomaImportacionService = idiomaImportacionService;
    }

    @PostMapping("/importar")
    public ImportacionIdiomasDTO importarIdiomas() {
        return idiomaImportacionService.importarIdiomas();
    }
}