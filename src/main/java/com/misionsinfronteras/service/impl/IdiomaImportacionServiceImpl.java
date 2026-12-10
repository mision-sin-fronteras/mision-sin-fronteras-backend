package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.ImportacionIdiomasDTO;
import com.misionsinfronteras.dto.PaisIdiomaApiDTO;
import com.misionsinfronteras.model.Idioma;
import com.misionsinfronteras.model.Pais;
import com.misionsinfronteras.model.PaisIdioma;
import com.misionsinfronteras.repository.IdiomaRepository;
import com.misionsinfronteras.repository.PaisIdiomaRepository;
import com.misionsinfronteras.repository.PaisRepository;
import com.misionsinfronteras.service.IdiomaImportacionService;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@Service
public class IdiomaImportacionServiceImpl implements IdiomaImportacionService {

    private final IdiomaRepository idiomaRepository;
    private final PaisRepository paisRepository;
    private final PaisIdiomaRepository paisIdiomaRepository;

    public IdiomaImportacionServiceImpl(
            IdiomaRepository idiomaRepository,
            PaisRepository paisRepository,
            PaisIdiomaRepository paisIdiomaRepository
    ) {
        this.idiomaRepository = idiomaRepository;
        this.paisRepository = paisRepository;
        this.paisIdiomaRepository = paisIdiomaRepository;
    }

    @Override
    @Transactional
    public ImportacionIdiomasDTO importarIdiomas() {

        String url = "https://countries.dev/countries?fields=name,alpha2Code,languages";

        List<PaisIdiomaApiDTO> paises = RestClient.create()
                .get()
                .uri(url)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        int idiomasNuevos = 0;
        int asociacionesNuevas = 0;
        int asociacionesExistentes = 0;

        if (paises == null) {
            throw new IllegalStateException("La API no devolvió países.");
        }
        for (PaisIdiomaApiDTO paisDTO : paises) {

            Optional<Pais> paisOptional = paisRepository.findByCodigoIsoIgnoreCase(paisDTO.getCodigoIso());

            if (paisOptional.isEmpty() || paisDTO.getLanguages() == null) {
                continue;
            }

            Pais pais = paisOptional.get();

            for (PaisIdiomaApiDTO.IdiomaApiDTO idiomaDTO : paisDTO.getLanguages()) {

                String codigoIso = idiomaDTO.getCodigoIso();

                if (codigoIso == null || codigoIso.isBlank()) {
                    codigoIso = idiomaDTO.getCodigoIso2();
                }

                if (codigoIso == null || codigoIso.isBlank()) {
                    continue;
                }

                codigoIso = codigoIso.trim().toLowerCase();

                Optional<Idioma> idiomaOptional = idiomaRepository.findByCodigoIsoIgnoreCase(codigoIso);
                Idioma idioma;

                if (idiomaOptional.isEmpty()) {

                    idioma = new Idioma();

                    idioma.setNombre(idiomaDTO.getName());
                    idioma.setCodigoIso(codigoIso);

                    String codigoBcp47 = codigoIso + "-" + pais.getCodigoIso();

                    idioma.setCodigoBcp47(codigoBcp47);

                    idioma.setNombreNativo(
                            idiomaDTO.getNativeName() != null
                                    ? idiomaDTO.getNativeName()
                                    : idiomaDTO.getName()
                    );

                    idioma.setActivo(true);

                    idioma = idiomaRepository.save(idioma);

                    idiomasNuevos++;

                } else {
                    idioma = idiomaOptional.get();
                }

                boolean existeRelacion = paisIdiomaRepository.existsByPais_PaisIdAndIdioma_IdiomaId(
                                pais.getPaisId(),
                                idioma.getIdiomaId()
                        );

                if (!existeRelacion) {
                    PaisIdioma paisIdioma = new PaisIdioma();

                    paisIdioma.setPais(pais);
                    paisIdioma.setIdioma(idioma);
                    paisIdioma.setEsOficial(true);

                    // La API no proporciona un indicador confiable
                    // para determinar cuál es el idioma principal.
                    paisIdioma.setEsPrincipal(false);

                    paisIdiomaRepository.save(paisIdioma);

                    asociacionesNuevas++;

                } else {
                    asociacionesExistentes++;
                }
            }
        }

        return new ImportacionIdiomasDTO(
                idiomasNuevos,
                asociacionesNuevas,
                asociacionesExistentes
        );
    }
}