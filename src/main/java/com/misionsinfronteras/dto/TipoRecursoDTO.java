package com.misionsinfronteras.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoRecursoDTO {

    private Long tipoRecursoId;

    private String tipoNombre;

    private String tipoDescripcion;

    private Boolean tipoActivo;
}
