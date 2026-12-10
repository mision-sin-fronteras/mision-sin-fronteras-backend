package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.IdiomaDTO;
import com.misionsinfronteras.model.Idioma;
import com.misionsinfronteras.repository.IdiomaRepository;
import com.misionsinfronteras.repository.PaisIdiomaRepository;
import com.misionsinfronteras.service.IdiomaService;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class IdiomaServiceImpl implements IdiomaService {


    @Autowired
    private IdiomaRepository idiomaRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PaisIdiomaRepository paisIdiomaRepository;


    @Override
    @Transactional
    public List<IdiomaDTO> findAll(){
        List<Idioma> listaIdiomas = idiomaRepository.findAll();
        return listaIdiomas.stream()
                .map(lista -> modelMapper.map(lista, IdiomaDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public IdiomaDTO findById(Long idiomaId){
        Idioma idiomaPorId = idiomaRepository.findById(idiomaId)
                .orElseThrow(()-> new NotFoundException("No se encontro el idioma"));
        return modelMapper.map(idiomaPorId, IdiomaDTO.class);
    }

    @Override
    @Transactional
    public List<IdiomaDTO> findByPaisId(Long paisId) {
        List<Idioma> idiomas = paisIdiomaRepository.findIdiomasByPaisId(paisId);
        return idiomas.stream()
                .filter(Idioma::getActivo)
                .map(idioma -> modelMapper.map(idioma, IdiomaDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public IdiomaDTO saveIdioma(IdiomaDTO idiomaDTO) {
        Idioma idioma = modelMapper.map(idiomaDTO, Idioma.class);
        Idioma idiomaGuardado = idiomaRepository.save(idioma);
        return modelMapper.map(idiomaGuardado, IdiomaDTO.class);
    }

    @Override
    @Transactional
    public IdiomaDTO update(IdiomaDTO idiomaDTO) {
        Idioma idiomaExistente = idiomaRepository.findById(idiomaDTO.getIdiomaId())
                .orElseThrow(() -> new NotFoundException(
                        "El idioma ingresado no existe"));
        modelMapper.map(idiomaDTO, idiomaExistente);
        Idioma idiomaActualizado = idiomaRepository.save(idiomaExistente);
        return modelMapper.map(idiomaActualizado, IdiomaDTO.class);
    }

    @Override
    @Transactional
    public void desactivarIdioma(Long idiomaId) {
        Idioma idioma = idiomaRepository.findById(idiomaId)
                .orElseThrow(() -> new NotFoundException(
                        "El idioma ingresado no existe"));
        idioma.setActivo(false);
        idiomaRepository.save(idioma);
    }


}
