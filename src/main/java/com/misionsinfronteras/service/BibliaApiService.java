package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.BibliaApiDTO;
import com.misionsinfronteras.dto.CapituloBiblicoDTO;
import com.misionsinfronteras.dto.CapituloResumenDTO;
import com.misionsinfronteras.dto.LibroBiblicoDTO;

import java.util.List;

public interface BibliaApiService {

    List<BibliaApiDTO> obtenerBibliasDisponibles();
    List<LibroBiblicoDTO> obtenerLibros(String bibliaId);

    List<CapituloResumenDTO> obtenerCapitulos(String bibliaId, String libroId);

    CapituloBiblicoDTO obtenerCapitulo(String bibliaId, String capituloId);
}