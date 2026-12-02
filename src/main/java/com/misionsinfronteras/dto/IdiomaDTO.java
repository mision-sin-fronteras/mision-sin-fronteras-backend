package com.misionsinfronteras.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IdiomaDTO {

    private Long idiomaId;

    private String nombre;

    private String codigoIso;

    private String codigoBcp47;

    private String nombreNativo;

    private Boolean activo ;
}
