package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.PreferenciasLecturaDTO;
import com.misionsinfronteras.model.PreferenciasLectura;
import com.misionsinfronteras.repository.PreferenciasLecturaRepository;
import com.misionsinfronteras.service.PreferenciasLecturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PreferenciasLecturaServiceImpl implements PreferenciasLecturaService {

    @Autowired
    private  PreferenciasLecturaRepository repository;

    @Autowired
    private  UsuarioActualServiceImpl usuarioActual;



    @Override
    @Transactional
    public PreferenciasLecturaDTO obtener() {
        return aDto(obtenerOCrear(usuarioActual.idActual()));
    }

    @Override
    @Transactional
    public PreferenciasLecturaDTO actualizar(PreferenciasLecturaDTO dto) {
        PreferenciasLectura p = obtenerOCrear(usuarioActual.idActual());

        if (dto.getColorResaltado() != null) p.setColorResaltado(dto.getColorResaltado().toUpperCase());
        if (dto.getColorPalabrasJesus() != null) p.setColorPalabrasJesus(dto.getColorPalabrasJesus().toUpperCase());
        if (dto.getPalabrasJesusActivadas() != null) p.setPalabrasJesusActivadas(dto.getPalabrasJesusActivadas());
        if (dto.getTamanoLetra() != null) p.setTamanoLetra(dto.getTamanoLetra());
        if (dto.getInterlineado() != null) p.setInterlineado(dto.getInterlineado());
        if (dto.getNotasPiePagina() != null) p.setNotasPiePagina(dto.getNotasPiePagina());
        if (dto.getBarraAudio() != null) p.setBarraAudio(dto.getBarraAudio());

        p.setVersionPredeterminadaId(dto.getVersionPredeterminadaId());

        return aDto(repository.save(p));
    }

    private PreferenciasLectura obtenerOCrear(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId).orElseGet(() -> {
            PreferenciasLectura nueva = new PreferenciasLectura();
            nueva.setUsuarioId(usuarioId);
            return repository.save(nueva);
        });
    }

    private PreferenciasLecturaDTO aDto(PreferenciasLectura p) {
        PreferenciasLecturaDTO dto = new PreferenciasLecturaDTO();
        dto.setColorResaltado(p.getColorResaltado());
        dto.setColorPalabrasJesus(p.getColorPalabrasJesus());
        dto.setPalabrasJesusActivadas(p.getPalabrasJesusActivadas());
        dto.setTamanoLetra(p.getTamanoLetra());
        dto.setInterlineado(p.getInterlineado());
        dto.setVersionPredeterminadaId(p.getVersionPredeterminadaId());
        dto.setNotasPiePagina(p.getNotasPiePagina());
        dto.setBarraAudio(p.getBarraAudio());
        return dto;
    }
}
