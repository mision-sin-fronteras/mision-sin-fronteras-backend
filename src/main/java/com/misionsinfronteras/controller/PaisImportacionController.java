
package com.misionsinfronteras.controller;

import com.misionsinfronteras.dto.ImportacionPaisesDTO;
import com.misionsinfronteras.service.PaisImportacionService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/paises")
public class PaisImportacionController {

    private final PaisImportacionService paisImportacionService;

    public PaisImportacionController(
            PaisImportacionService paisImportacionService) {
        this.paisImportacionService = paisImportacionService;
    }

    @PostMapping("/importar")
    public ResponseEntity<ImportacionPaisesDTO> importarPaises() {

        ImportacionPaisesDTO resultado =
                paisImportacionService.importarPaises();

        return ResponseEntity.ok(resultado);
    }
}
