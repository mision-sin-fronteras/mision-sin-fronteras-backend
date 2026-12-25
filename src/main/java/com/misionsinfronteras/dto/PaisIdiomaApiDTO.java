package com.misionsinfronteras.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PaisIdiomaApiDTO {

    private String name;

    @JsonProperty("alpha2Code")
    private String codigoIso;

    private List<IdiomaApiDTO> languages;

    @Getter
    @Setter
    public static class IdiomaApiDTO {

        @JsonProperty("iso639_1")
        private String codigoIso;

        @JsonProperty("iso639_2")
        private String codigoIso2;

        private String name;

        private String nativeName;
    }
}