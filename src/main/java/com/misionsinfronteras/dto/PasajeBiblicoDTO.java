package com.misionsinfronteras.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class PasajeBiblicoDTO {

    private String id;
    private String bibleId;
    private String bookId;
    private String reference;
    private String content;
    private Integer verseCount;
    private String copyright;
    private String fumsToken;
}
