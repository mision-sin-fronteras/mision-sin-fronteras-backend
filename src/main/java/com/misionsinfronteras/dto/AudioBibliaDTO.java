package com.misionsinfronteras.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AudioBibliaDTO {
    private String id;
    private String name;
    private String nameLocal;
    private String abbreviation;
    private String abbreviationLocal;
    private String description;
    private String descriptionLocal;
    private String copyright;
    private IdiomaAudio idioma;
    private CaracteristicasAudio features;

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class IdiomaAudio {
        private String id;
        private String name;
        private String nameLocal;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CaracteristicasAudio {
        private Boolean timecodes;
        private Boolean sections;
        private String recordingStyle;
    }
}
