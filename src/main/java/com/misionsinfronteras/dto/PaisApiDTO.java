
package com.misionsinfronteras.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PaisApiDTO {

    private String name;
    private String alpha2Code;
    private String alpha3Code;
    private List<String> callingCodes;
}
