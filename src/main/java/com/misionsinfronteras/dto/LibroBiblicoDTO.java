package com.misionsinfronteras.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class LibroBiblicoDTO {

    private String id;
    private String bibleId;
    private String abbreviation;
    private String name;
    private String nameLong;
}