package com.misionsinfronteras.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class EnlaceCapituloDTO {

    private String id;
    private String number;
    private String bookId;
}