package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.BibliaApiDTO;
import com.misionsinfronteras.dto.BibliaApiResponseDTO;
import com.misionsinfronteras.service.BibliaApiService;

import org.springframework.beans.factory.annotation.Value;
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
}