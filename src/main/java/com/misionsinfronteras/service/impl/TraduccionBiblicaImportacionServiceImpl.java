package com.misionsinfronteras.service.impl;


import com.misionsinfronteras.dto.BibliaApiDTO;
import com.misionsinfronteras.dto.BibliaApiResponseDTO;
import com.misionsinfronteras.dto.SincronizacionTraduccionesDTO;
import com.misionsinfronteras.model.Idioma;
import com.misionsinfronteras.model.TraduccionBiblica;
import com.misionsinfronteras.repository.IdiomaRepository;
import com.misionsinfronteras.repository.TraduccionBiblicaRepository;
import com.misionsinfronteras.service.TraduccionBiblicaImportacionService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Optional;

@Service
public class TraduccionBiblicaImportacionServiceImpl implements TraduccionBiblicaImportacionService {

    @Autowired
    private TraduccionBiblicaRepository traduccionRepository;

    @Autowired
    private IdiomaRepository idiomaRepository;

    @Autowired
    private RestClient restClient;

    public TraduccionBiblicaImportacionServiceImpl(
            TraduccionBiblicaRepository traduccionRepository,
            IdiomaRepository idiomaRepository,
            @Value("${api.bible.base-url}") String baseUrl,
            @Value("${api.bible.api-key}") String apiKey
    ) {

        this.traduccionRepository = traduccionRepository;
        this.idiomaRepository = idiomaRepository;

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("api-key", apiKey)
                .build();
    }

    @Override
    @Transactional
    public SincronizacionTraduccionesDTO sincronizarTraducciones() {

        BibliaApiResponseDTO respuesta;

        try {
            respuesta = restClient.get()
                    .uri("/bibles?include-full-details=true")
                    .retrieve()
                    .body(BibliaApiResponseDTO.class);

        } catch (RestClientException e) {
            throw new IllegalStateException("No se pudo obtener el catálogo de traducciones bíblicas", e
            );
        }
        Optional.ofNullable(respuesta)
                .orElseThrow(()-> new IllegalArgumentException("La API.Bible no devolvio traducciones")
            );
        int nuevas = 0;
        int existentes = 0;
        int idiomasNoEncontrados = 0;

        for (BibliaApiDTO biblia : respuesta.getData()) {

            if (biblia.getId() == null || biblia.getIdioma() == null) {
                idiomasNoEncontrados++;
                continue;
            }
            Optional<TraduccionBiblica> traduccionExistente =
                    traduccionRepository.findByCodigoExterno(biblia.getId());

            if (traduccionExistente.isPresent()) {
                existentes++;
                continue;
            }
            Optional<Idioma> idiomaOptional = idiomaRepository.findByCodigoIsoIgnoreCase(biblia.getIdioma().getId());
            if (idiomaOptional.isEmpty()) {idiomaOptional = idiomaRepository.findFirstByNombreIgnoreCase(
                        biblia.getIdioma().getName()
                );
            }

            if (idiomaOptional.isEmpty()) {idiomaOptional = idiomaRepository.findFirstByNombreIgnoreCase(
                        biblia.getIdioma().getNameLocal()
                );
            }

            if (idiomaOptional.isEmpty()) {
                idiomasNoEncontrados++;
                continue;
            }

            Idioma idioma = idiomaOptional.get();

            TraduccionBiblica traduccion = new TraduccionBiblica();

            traduccion.setIdioma(idioma);

            traduccion.setNombre(
                    obtenerValor(biblia.getNameLocal(), biblia.getName())
            );

            traduccion.setAbreviatura(
                    obtenerValor(biblia.getAbbreviationLocal(), biblia.getAbbreviation()));
            traduccion.setDescripcion(obtenerValor(biblia.getDescriptionLocal(),
                            biblia.getDescription()
                    )
            );

            traduccion.setProveedor("API.Bible");
            traduccion.setCodigoExterno(biblia.getId());
            traduccion.setUrlFuente("https://api.bible");
            traduccion.setLicencia(biblia.getCopyright());
            traduccion.setActivo(true);
            traduccionRepository.save(traduccion);

            nuevas++;
        }

        return new SincronizacionTraduccionesDTO(
                nuevas,
                existentes,
                idiomasNoEncontrados,
                respuesta.getData().size()
        );
    }
    private String obtenerValor(String valorPrincipal, String valorAlternativo) {

        if (valorPrincipal != null && !valorPrincipal.isBlank()) {
            return valorPrincipal;
        }
        return valorAlternativo;
    }


    }

