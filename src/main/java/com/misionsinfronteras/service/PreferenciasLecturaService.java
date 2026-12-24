package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.PreferenciasLecturaDTO;

public interface PreferenciasLecturaService {

    PreferenciasLecturaDTO obtener();
    PreferenciasLecturaDTO actualizar(PreferenciasLecturaDTO dto);
}
