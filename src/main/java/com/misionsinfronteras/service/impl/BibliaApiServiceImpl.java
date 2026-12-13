package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.*;
import com.misionsinfronteras.service.BibliaApiService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Collections;
import java.util.List;

@Service
public class BibliaApiServiceImpl implements BibliaApiService {

    private final RestClient restClient;

    public BibliaApiServiceImpl(
            @Value("${api.bible.base-url}") String baseUrl,
            @Value("${api.bible.api-key}") String apiKey
    ) {

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("api-key", apiKey)
                .build();
    }

    @Override
    public List<BibliaApiDTO> obtenerBibliasDisponibles() {

        try {

            BibliaApiResponseDTO respuesta = restClient.get()
                    .uri("/bibles")
                    .retrieve()
                    .body(BibliaApiResponseDTO.class);

            if (respuesta == null || respuesta.getData() == null) {
                return Collections.emptyList();
            }

            return respuesta.getData();

        } catch (RestClientException e) {

            throw new IllegalStateException(
                    "No se pudo obtener el catálogo de API.Bible", e
            );
        }
    }
    @Override
    public List<LibroBiblicoDTO> obtenerLibros(String bibliaId) {
        try {
            ApiBibleResponseDTO<List<LibroBiblicoDTO>> respuesta = restClient.get()
                    .uri("/bibles/{bibliaId}/books", bibliaId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});

            if (respuesta == null || respuesta.getData() == null) {
                return Collections.emptyList();
            }
            return respuesta.getData();

        } catch (RestClientException e) {
            throw new IllegalStateException("No se pudieron obtener los libros de la Biblia " + bibliaId, e);
        }
    }

    @Override
    public List<CapituloResumenDTO> obtenerCapitulos(String bibliaId, String libroId) {
        try {
            ApiBibleResponseDTO<List<CapituloResumenDTO>> respuesta = restClient.get()
                    .uri("/bibles/{bibliaId}/books/{libroId}/chapters", bibliaId, libroId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});

            if (respuesta == null || respuesta.getData() == null) {
                return Collections.emptyList();
            }
            return respuesta.getData();

        } catch (RestClientException e) {
            throw new IllegalStateException("No se pudieron obtener los capítulos del libro " + libroId, e);
        }
    }

    @Override
    public CapituloBiblicoDTO obtenerCapitulo(String bibliaId, String capituloId) {
        try {
            ApiBibleResponseDTO<CapituloBiblicoDTO> respuesta = restClient.get()
                    .uri(uri -> uri.path("/bibles/{bibliaId}/chapters/{capituloId}")
                            .queryParam("content-type", "json")
                            .queryParam("include-notes", false)
                            .queryParam("include-titles", true)
                            .queryParam("include-chapter-numbers", false)
                            .queryParam("include-verse-numbers", true)
                            .build(bibliaId, capituloId))
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});

            if (respuesta == null || respuesta.getData() == null) {
                throw new IllegalStateException("La API no devolvió el capítulo " + capituloId);
            }

            CapituloBiblicoDTO capitulo = respuesta.getData();
            if (respuesta.getMeta() != null) {
                capitulo.setFumsToken(respuesta.getMeta().getFumsToken());
            }
            return capitulo;

        } catch (RestClientException e) {
            throw new IllegalStateException("No se pudo obtener el capítulo " + capituloId, e);
        }
    }
}