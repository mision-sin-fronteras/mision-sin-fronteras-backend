package com.misionsinfronteras.service.impl;


import com.misionsinfronteras.dto.TipoRecursoDTO;
import com.misionsinfronteras.model.TipoRecurso;
import com.misionsinfronteras.repository.TipoRecursoRepository;
import com.misionsinfronteras.service.TipoRecursoService;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TipoRecursoServiceImpl implements TipoRecursoService {

    @Autowired
    private TipoRecursoRepository tipoRecursoRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    @Transactional
    public List<TipoRecursoDTO> findAll(){
        List<TipoRecurso> listaTipoRecurso = tipoRecursoRepository.findAll();
        return listaTipoRecurso.stream()
                .map(lista-> modelMapper.map(lista, TipoRecursoDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public TipoRecursoDTO findById (Long tipoRecursoId) {
        TipoRecurso tipoRecurso = tipoRecursoRepository.findById(tipoRecursoId)
                .orElseThrow(()-> new NotFoundException("No se encontro el tipo de recurso"));
        return modelMapper.map(tipoRecurso, TipoRecursoDTO.class);
    }

    @Override
    @Transactional
    public TipoRecursoDTO saveTipo (TipoRecursoDTO tipoRecursoDTO){
        TipoRecurso tipoRecurso = modelMapper.map(tipoRecursoDTO, TipoRecurso.class);
        TipoRecurso saveTipoRecurso = tipoRecursoRepository.save(tipoRecurso);
        return modelMapper.map(saveTipoRecurso, TipoRecursoDTO.class);
    }

    @Override
    @Transactional
    public TipoRecursoDTO updateTipo (TipoRecursoDTO tipoRecursoDTO){
        TipoRecurso tipoExistente = tipoRecursoRepository.findById(tipoRecursoDTO.getTipoRecursoId())
                .orElseThrow(()-> new NotFoundException("No se encontro el tipo de recurso"));
        modelMapper.map(tipoRecursoDTO, tipoExistente);
        TipoRecurso save = tipoRecursoRepository.save(tipoExistente);
        return modelMapper.map(save, TipoRecursoDTO.class);
    }

    @Override
    @Transactional
    public void deleteTipo(Long tipoRecursoId){
        TipoRecurso tipoRecurso = tipoRecursoRepository.findById(tipoRecursoId)
                .orElseThrow(()-> new NotFoundException("No se encontro el tipo de recurso"));
        tipoRecurso.setTipoActivo(false);
        tipoRecursoRepository.save(tipoRecurso);
    }

}
