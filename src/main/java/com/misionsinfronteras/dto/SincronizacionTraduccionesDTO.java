package com.misionsinfronteras.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class SincronizacionTraduccionesDTO {

    private int traduccionesNuevas;
    private int traduccionesExistentes;
    private int idiomasNoEncontrados;
    private int totalRecibidas;
}