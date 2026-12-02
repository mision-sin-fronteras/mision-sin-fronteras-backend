package com.misionsinfronteras.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaDTO {

    private Long categoriaId;

    private String catNombre;

    private String catDescripcion;

    private Boolean catActivo;
}
