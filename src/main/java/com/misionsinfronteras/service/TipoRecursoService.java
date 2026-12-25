package com.misionsinfronteras.service;


import com.misionsinfronteras.dto.TipoRecursoDTO;

import java.util.List;

public interface TipoRecursoService {

    List<TipoRecursoDTO> findAll();

    TipoRecursoDTO findById (Long tipoRecursoId);

    TipoRecursoDTO saveTipo (TipoRecursoDTO tipoRecursoDTO);

    TipoRecursoDTO updateTipo (TipoRecursoDTO tipoRecursoDTO);

    void deleteTipo (Long tipoRecursoId);

}
