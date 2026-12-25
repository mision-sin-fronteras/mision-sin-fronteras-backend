package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.CategoriaDTO;
import com.misionsinfronteras.model.Categoria;
import com.misionsinfronteras.repository.CategoriaRepository;
import com.misionsinfronteras.service.CategoriaService;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    @Transactional
    public List<CategoriaDTO> findAll() {
        List<Categoria> listaCategorias = categoriaRepository.findByCatActivoTrue();
        return listaCategorias.stream()
                .map(categoria -> modelMapper.map(categoria, CategoriaDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public CategoriaDTO findById(Long categoriaId) {
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new NotFoundException(
                        "No se encontró la categoría ingresada"));
        return modelMapper.map(categoria, CategoriaDTO.class);
    }

    @Override
    @Transactional
    public CategoriaDTO saveCategoria(CategoriaDTO categoriaDTO) {
        boolean existe = categoriaRepository.existsByCatNombreIgnoreCase(
                categoriaDTO.getCatNombre());

        if (existe) {
            throw new IllegalArgumentException(
                    "Ya existe una categoría con ese nombre");
        }
        Categoria categoria = modelMapper.map(categoriaDTO, Categoria.class);
        categoria.setCatActivo(true);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);
        return modelMapper.map(categoriaGuardada, CategoriaDTO.class);
    }

    @Override
    @Transactional
    public CategoriaDTO update(CategoriaDTO categoriaDTO) {
        Categoria categoriaExistente = categoriaRepository
                .findById(categoriaDTO.getCategoriaId())
                .orElseThrow(() -> new NotFoundException(
                        "La categoría ingresada no existe"));

        modelMapper.map(categoriaDTO, categoriaExistente);
        Categoria categoriaActualizada = categoriaRepository.save(categoriaExistente);
        return modelMapper.map(categoriaActualizada, CategoriaDTO.class);
    }

    @Override
    @Transactional
    public void desactivarCategoria(Long categoriaId) {
        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new NotFoundException(
                        "La categoría ingresada no existe"));

        categoria.setCatActivo(false);
        categoriaRepository.save(categoria);
    }
}