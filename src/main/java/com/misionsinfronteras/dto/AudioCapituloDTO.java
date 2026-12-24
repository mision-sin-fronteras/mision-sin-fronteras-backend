package com.misionsinfronteras.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AudioCapituloDTO {
    private String id;
    private String bibleId;
    private String number;
    private String bookId;
    private String resourceUrl;
    private List<MarcaTiempoDTO> timecodes;
    private SeccionAudioDTO section;
    private Long expiresAt;
    private String reference;
    private NavegacionAudioDTO next;
    private NavegacionAudioDTO previous;
    private String copyright;

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MarcaTiempoDTO {
        private String end;
        private String start;
        private String verseId;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SeccionAudioDTO {
        private String id;
        private String firstVerseId;
        private String lastVerseId;
    }

    @Getter
    @Setter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class NavegacionAudioDTO {
        private String id;
        private String bookId;
        private String number;
    }
}
