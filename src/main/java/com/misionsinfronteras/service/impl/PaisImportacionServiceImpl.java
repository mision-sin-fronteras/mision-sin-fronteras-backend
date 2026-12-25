
package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.ImportacionPaisesDTO;
import com.misionsinfronteras.dto.PaisApiDTO;
import com.misionsinfronteras.model.ApiConfiguracion;
import com.misionsinfronteras.model.Pais;
import com.misionsinfronteras.repository.ApiConfiguracionRepository;
import com.misionsinfronteras.repository.PaisRepository;
import com.misionsinfronteras.service.PaisImportacionService;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PaisImportacionServiceImpl implements PaisImportacionService {

    private final ApiConfiguracionRepository apiConfiguracionRepository;
    private final PaisRepository paisRepository;

    public PaisImportacionServiceImpl(
            ApiConfiguracionRepository apiConfiguracionRepository,
            PaisRepository paisRepository) {

        this.apiConfiguracionRepository = apiConfiguracionRepository;
        this.paisRepository = paisRepository;
    }

    @Override
    @Transactional
    public ImportacionPaisesDTO importarPaises() {
        ApiConfiguracion configuracion = apiConfiguracionRepository.findFirstByNombreAndActivaTrueOrderByPrioridadAsc(
                                "API_PAISES")
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        "No existe una API de países activa"
                                )
                        );

        List<PaisApiDTO> paisesApi;

        try {
            RestClient cliente = RestClient.create(configuracion.getBaseUrl());

            paisesApi = cliente.get()
                    .uri(configuracion.getEndpoint())
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});

        } catch (RestClientException e) {
            throw new IllegalStateException(
                    "No se pudo conectar con la API de países", e
            );
        }

        if (paisesApi == null || paisesApi.isEmpty()) {
            throw new IllegalStateException(
                    "La API no devolvió países"
            );
        }
        Set<String> codigosExistentes = paisRepository.findAll()
                .stream()
                .map(Pais::getCodigoIso)
                .collect(Collectors.toSet());

        List<Pais> nuevosPaises = paisesApi.stream()
                .filter(p -> p.getAlpha2Code() != null)
                .filter(p -> !codigosExistentes.contains(p.getAlpha2Code()))
                .map(p -> {
                    Pais pais = new Pais();

                    pais.setNombre(p.getName());
                    pais.setCodigoIso(p.getAlpha2Code());
                    pais.setCodigoIso3(p.getAlpha3Code());

                    String codigoTelefono =
                            p.getCallingCodes() == null
                                    ? null
                                    : p.getCallingCodes().stream()
                                      .filter(c -> c != null && !c.isBlank())
                                      .collect(Collectors.joining(", "));

                    pais.setCodigoTelefono(codigoTelefono);
                    pais.setActivo(true);

                    return pais;
                })
                .toList();

        paisRepository.saveAll(nuevosPaises);

        int importados = nuevosPaises.size();
        int totalRecibidos = paisesApi.size();
        int existentes = totalRecibidos - importados;

        return new ImportacionPaisesDTO(
                importados,
                existentes,
                totalRecibidos
        );
    }
}
