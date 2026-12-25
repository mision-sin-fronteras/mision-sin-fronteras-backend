package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.IdiomaDTO;

import java.util.List;

public interface IdiomaService {

    List<IdiomaDTO> findAll();

    IdiomaDTO findById(Long idiomaId);

    List<IdiomaDTO> findByPaisId(Long paisId);

    IdiomaDTO saveIdioma(IdiomaDTO idiomaDTO);

    IdiomaDTO update(IdiomaDTO idiomaDTO);

    void desactivarIdioma(Long idiomaId);
}
