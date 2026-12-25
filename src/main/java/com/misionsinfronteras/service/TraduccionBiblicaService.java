package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.TraduccionBiblicaDTO;

import java.util.List;

public interface TraduccionBiblicaService {

    List<TraduccionBiblicaDTO> findAll();

    TraduccionBiblicaDTO findById(Long traduccionBiblicaId);

    List<TraduccionBiblicaDTO> findByIdioma(Long idiomaId);

    TraduccionBiblicaDTO save(TraduccionBiblicaDTO traduccionDTO);

    TraduccionBiblicaDTO update(TraduccionBiblicaDTO traduccionDTO);

    void desactivar(Long traduccionBiblicaId);
}
