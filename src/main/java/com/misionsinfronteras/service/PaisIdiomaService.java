package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.PaisIdiomaDTO;

import java.util.List;


public interface PaisIdiomaService {

    List<PaisIdiomaDTO> findAll();

    List<PaisIdiomaDTO> findByPais(Long paisId);

    PaisIdiomaDTO save(PaisIdiomaDTO paisIdiomaDTO);

    PaisIdiomaDTO update(PaisIdiomaDTO paisIdiomaDTO);

    void delete(Long paisIdiomaId);
}
