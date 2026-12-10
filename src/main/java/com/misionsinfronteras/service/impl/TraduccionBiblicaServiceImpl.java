package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.TraduccionBiblicaDTO;
import com.misionsinfronteras.model.Idioma;
import com.misionsinfronteras.model.TraduccionBiblica;
import com.misionsinfronteras.repository.IdiomaRepository;
import com.misionsinfronteras.repository.TraduccionBiblicaRepository;
import com.misionsinfronteras.service.TraduccionBiblicaService;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TraduccionBiblicaServiceImpl implements TraduccionBiblicaService {

    @Autowired
    private TraduccionBiblicaRepository traduccionRepository;

    @Autowired
    private IdiomaRepository idiomaRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    @Transactional
    public List<TraduccionBiblicaDTO> findAll() {
        return traduccionRepository.findByActivoTrue()
                .stream()
                .map(traduccion -> modelMapper.map(traduccion, TraduccionBiblicaDTO.class))
                .toList();
    }


    @Override
    @Transactional
    public TraduccionBiblicaDTO findById(Long traduccionBiblicaId) {
        TraduccionBiblica traduccion = traduccionRepository.findById(traduccionBiblicaId)
                .orElseThrow(() -> new NotFoundException(
                        "No se encontró la traducción bíblica"));
        return modelMapper.map(traduccion, TraduccionBiblicaDTO.class);
    }

    @Override
    @Transactional
    public List<TraduccionBiblicaDTO> findByIdioma(Long idiomaId) {
        if (!idiomaRepository.existsById(idiomaId)) {
            throw new NotFoundException("El idioma ingresado no existe");
        }
        return traduccionRepository.findByIdioma_IdiomaId(idiomaId)
                .stream()
                .filter(TraduccionBiblica::getActivo)
                .map(traduccion -> modelMapper.map(traduccion, TraduccionBiblicaDTO.class))
                .toList();
    }


    @Override
    @Transactional
    public TraduccionBiblicaDTO save(TraduccionBiblicaDTO traduccionDTO) {
        Idioma idioma = idiomaRepository.findById(traduccionDTO.getIdioma().getIdiomaId())
                .orElseThrow(() -> new NotFoundException(
                        "El idioma ingresado no existe"));

        TraduccionBiblica traduccion = modelMapper.map(
                traduccionDTO, TraduccionBiblica.class);

        traduccion.setIdioma(idioma);
        traduccion.setActivo(true);

        TraduccionBiblica guardada = traduccionRepository.save(traduccion);
        return modelMapper.map(guardada, TraduccionBiblicaDTO.class);
    }

    @Override
    @Transactional
    public TraduccionBiblicaDTO update(TraduccionBiblicaDTO traduccionDTO) {
        TraduccionBiblica traduccion = traduccionRepository.findById(
                        traduccionDTO.getTraduccionId())
                .orElseThrow(() -> new NotFoundException(
                        "La traducción ingresada no existe"));

        Idioma idioma = idiomaRepository.findById(traduccionDTO.getIdioma().getIdiomaId())
                .orElseThrow(() -> new NotFoundException(
                        "El idioma ingresado no existe"));

        modelMapper.map(traduccionDTO, traduccion);
        traduccion.setIdioma(idioma);
        TraduccionBiblica actualizada = traduccionRepository.save(traduccion);
        return modelMapper.map(actualizada, TraduccionBiblicaDTO.class);
    }


    @Override
    @Transactional
    public void desactivar(Long traduccionBiblicaId) {
        TraduccionBiblica traduccion = traduccionRepository.findById(traduccionBiblicaId)
                .orElseThrow(() -> new NotFoundException(
                        "La traducción ingresada no existe"));

        traduccion.setActivo(false);
        traduccionRepository.save(traduccion);
    }
}