package com.misionsinfronteras.service.impl;


import com.misionsinfronteras.dto.PaisIdiomaDTO;
import com.misionsinfronteras.model.Idioma;
import com.misionsinfronteras.model.Pais;
import com.misionsinfronteras.model.PaisIdioma;
import com.misionsinfronteras.repository.IdiomaRepository;
import com.misionsinfronteras.repository.PaisIdiomaRepository;
import com.misionsinfronteras.repository.PaisRepository;
import com.misionsinfronteras.service.PaisIdiomaService;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisIdiomaServiceImpl implements PaisIdiomaService {

    @Autowired
    private PaisIdiomaRepository paisIdiomaRepository;

    @Autowired
    private PaisRepository paisRepository;

    @Autowired
    private IdiomaRepository idiomaRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    @Transactional
    public List<PaisIdiomaDTO> findAll(){
        List<PaisIdioma> listaAsociacion = paisIdiomaRepository.findAll();
        return listaAsociacion.stream()
                .map(lista -> modelMapper.map(lista, PaisIdiomaDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public List<PaisIdiomaDTO> findByPais(Long paisId) {
        if(!paisRepository.existsById(paisId)){
            throw new RuntimeException("El id de pais ingresado no corresponde a un pais registrado");
        }
        List<PaisIdioma> lista = paisIdiomaRepository.findByPais_PaisId(paisId);
        return lista.stream()
                .map(list -> modelMapper.map(list, PaisIdiomaDTO.class))
                .toList();

    }

    @Override
    @Transactional
    public PaisIdiomaDTO save(PaisIdiomaDTO paisIdiomaDTO) {

        Pais pais = paisRepository.findById(paisIdiomaDTO.getPais().getPaisId())
                .orElseThrow(() -> new NotFoundException(
                        "No existe el país"));

        Idioma idioma = idiomaRepository.findById(paisIdiomaDTO.getIdioma().getIdiomaId())
                .orElseThrow(() -> new NotFoundException(
                        "No existe el idioma"));

        boolean existe = paisIdiomaRepository
                .existsByPais_PaisIdAndIdioma_IdiomaId(
                        pais.getPaisId(),
                        idioma.getIdiomaId()
                );

        if (existe) {
            throw new IllegalArgumentException(
                    "El idioma ya está asociado al país");
        }

        PaisIdioma paisIdioma = new PaisIdioma();

        paisIdioma.setPais(pais);
        paisIdioma.setIdioma(idioma);
        paisIdioma.setEsOficial(paisIdiomaDTO.getEsOficial());
        paisIdioma.setEsPrincipal(paisIdiomaDTO.getEsPrincipal());

        PaisIdioma guardado = paisIdiomaRepository.save(paisIdioma);

        return modelMapper.map(guardado, PaisIdiomaDTO.class);
    }

    @Override
    @Transactional
    public PaisIdiomaDTO update(PaisIdiomaDTO paisIdiomaDTO) {

        PaisIdioma paisIdioma = paisIdiomaRepository
                .findById(paisIdiomaDTO.getPaisIdiomaId())
                .orElseThrow(() -> new NotFoundException(
                        "No se encontró la asociación"));

        Pais pais = paisRepository.findById(paisIdiomaDTO.getPais().getPaisId())
                .orElseThrow(() -> new NotFoundException(
                        "No existe el país"));

        Idioma idioma = idiomaRepository.findById(paisIdiomaDTO.getIdioma().getIdiomaId())
                .orElseThrow(() -> new NotFoundException(
                        "No existe el idioma"));

        paisIdioma.setPais(pais);
        paisIdioma.setIdioma(idioma);
        paisIdioma.setEsOficial(paisIdiomaDTO.getEsOficial());
        paisIdioma.setEsPrincipal(paisIdiomaDTO.getEsPrincipal());

        PaisIdioma actualizado = paisIdiomaRepository.save(paisIdioma);

        return modelMapper.map(actualizado, PaisIdiomaDTO.class);
    }

    @Override
    @Transactional
    public void delete(Long paisIdiomaId) {

        PaisIdioma paisIdioma = paisIdiomaRepository.findById(paisIdiomaId)
                .orElseThrow(() -> new NotFoundException(
                        "No se encontró la asociación"));

        paisIdiomaRepository.delete(paisIdioma);
    }
}
