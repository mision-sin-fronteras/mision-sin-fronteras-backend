package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.PaisDTO;

import java.util.List;

public interface PaisService {

    List<PaisDTO> findAll ();
    PaisDTO findById(Long paisId);
    PaisDTO savePais(PaisDTO paisDTO);
    PaisDTO update(PaisDTO paisDTO);
    void desactivarPais(Long paisId);

}
