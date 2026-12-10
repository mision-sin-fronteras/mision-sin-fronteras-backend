package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.BibliaApiDTO;

import java.util.List;

public interface BibliaApiService {

    List<BibliaApiDTO> obtenerBibliasDisponibles();
}