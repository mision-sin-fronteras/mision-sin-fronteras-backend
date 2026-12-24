package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.*;

import java.util.List;

public interface BibliaApiService {

    List<BibliaApiDTO> obtenerBibliasDisponibles();
    List<LibroBiblicoDTO> obtenerLibros(String bibliaId);
    List<CapituloResumenDTO> obtenerCapitulos(String bibliaId, String libroId);
    CapituloBiblicoDTO obtenerCapitulo(String bibliaId, String capituloId);
    PasajeBiblicoDTO obtenerPasaje(String bibliaId, String pasajeId);


    List<AudioBibliaDTO> obtenerBibliasAudioDisponibles(String idioma);
    List<LibroBiblicoDTO> obtenerLibrosAudio(String audioBibliaId);
    List<CapituloResumenDTO> obtenerCapitulosAudio(String audioBibliaId, String libroId);
    AudioCapituloDTO obtenerCapituloAudio(String audioBibliaId, String capituloId, boolean incluirTimecodes);
}
