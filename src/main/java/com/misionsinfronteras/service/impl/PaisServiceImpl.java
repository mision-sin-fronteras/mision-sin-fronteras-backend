package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.PaisDTO;
import com.misionsinfronteras.model.Pais;
import com.misionsinfronteras.repository.PaisRepository;
import com.misionsinfronteras.service.PaisService;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisServiceImpl implements PaisService {

    @Autowired
    private PaisRepository paisRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    @Transactional
    public List<PaisDTO> findAll(){
        List<Pais> listaPaises = paisRepository.findAll();
        return listaPaises.stream()
                .map(lista-> modelMapper.map(lista, PaisDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public PaisDTO findById(Long paisId){
        Pais listaPaisesId = paisRepository.findById(paisId)
                .orElseThrow(()-> new NotFoundException("No se encontro la id del pais"));
        return modelMapper.map(listaPaisesId, PaisDTO.class);

    }

    @Override
    @Transactional
    public PaisDTO savePais(PaisDTO paisDTO){
        Pais pais = modelMapper.map(paisDTO, Pais.class);
        Pais savePais = paisRepository.save(pais);
        return modelMapper.map(savePais, PaisDTO.class);
    }

    @Override
    @Transactional
    public PaisDTO update(PaisDTO paisDTO){
        Pais paisExistente = paisRepository.findById(paisDTO.getPaisId())
                .orElseThrow(()-> new NotFoundException("El pais ingresado no existe"));
        modelMapper.map(paisDTO, paisExistente);
        Pais pais = paisRepository.save(paisExistente);
        return modelMapper.map(pais, PaisDTO.class);
    }

    @Override
    @Transactional
    public void desactivarPais(Long paisId) {
        Pais pais = paisRepository.findById(paisId)
                .orElseThrow(() -> new NotFoundException("El país ingresado no existe"));
        pais.setActivo(false);
        paisRepository.save(pais);
    }


}
