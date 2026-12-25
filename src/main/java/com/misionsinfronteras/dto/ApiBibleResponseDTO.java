package com.misionsinfronteras.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

// Envoltorio de las respuestas de API.Bible: { "data": ..., "meta": { "fumsToken": ... } }
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiBibleResponseDTO<T> {

    private T data;
    private Meta meta;

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Meta {
        private String fumsToken;
    }
}