package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.CategoriaDTO;

import java.util.List;

public interface CategoriaService {

    List<CategoriaDTO> findAll();

    CategoriaDTO findById(Long categoriaId);

    CategoriaDTO saveCategoria(CategoriaDTO categoriaDTO);

    CategoriaDTO update(CategoriaDTO categoriaDTO);

    void desactivarCategoria(Long categoriaId);
}