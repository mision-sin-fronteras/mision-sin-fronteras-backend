package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.RecursoDTO;
import org.springframework.data.domain.Page;

import java.util.List;


public interface RecursoService {

    List<RecursoDTO> findAll();

    RecursoDTO findById(Long recursoId);

    List<RecursoDTO> findByIdioma (Long idiomaId);

    List<RecursoDTO> findByCategoria (Long categoriaId);

    List<RecursoDTO> findByTipo (Long tipoRecursoId);

    Page<RecursoDTO> filtros (int page, int size, Long idiomaId, Long categoriaId, Long tipoRecursoId);

    RecursoDTO saveRecurso (RecursoDTO recursoDTO);

    RecursoDTO updateRecurso (RecursoDTO recursoDTO);

    void publicarRecurso(Long recursoId);

    void deleteRecurso (Long recursoId);




}
