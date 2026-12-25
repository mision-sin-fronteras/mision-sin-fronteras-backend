package com.misionsinfronteras.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BibliaApiDTO {

    private String id;
    private String name;
    private String nameLocal;
    private String abbreviation;
    private String abbreviationLocal;
    private String description;
    private String descriptionLocal;
    private String copyright;

    @JsonProperty("language")
    private IdiomaApi idioma;

    @Getter
    @Setter
    public static class IdiomaApi {
        private String id;
        private String name;
        private String nameLocal;
    }
}