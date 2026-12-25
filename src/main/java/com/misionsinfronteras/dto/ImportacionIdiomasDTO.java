package com.misionsinfronteras.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ImportacionIdiomasDTO {

    private int idiomasNuevos;
    private int asociacionesNuevas;
    private int asociacionesExistentes;

    public ImportacionIdiomasDTO(
            int idiomasNuevos,
            int asociacionesNuevas,
            int asociacionesExistentes
    ) {
        this.idiomasNuevos = idiomasNuevos;
        this.asociacionesNuevas = asociacionesNuevas;
        this.asociacionesExistentes = asociacionesExistentes;
    }
}