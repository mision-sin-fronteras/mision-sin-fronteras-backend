package com.misionsinfronteras.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaisIdiomaDTO {

    private Long paisIdiomaId;

    private PaisDTO pais;

    private IdiomaDTO idioma;

    private Boolean esOficial;

    private Boolean esPrincipal ;
}
