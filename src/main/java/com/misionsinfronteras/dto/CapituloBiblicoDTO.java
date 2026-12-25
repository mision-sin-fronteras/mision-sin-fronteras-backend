package com.misionsinfronteras.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class CapituloBiblicoDTO {

    private String id;
    private String bibleId;
    private String number;
    private String bookId;
    private String reference;
    private Integer verseCount;
    private String copyright;

    // Con content-type=json es una lista de bloques; se reenvía tal cual al front
    private Object content;

    private EnlaceCapituloDTO next;
    private EnlaceCapituloDTO previous;

    // Lo copia el servicio desde "meta": el front lo reporta a FUMS
    private String fumsToken;
}