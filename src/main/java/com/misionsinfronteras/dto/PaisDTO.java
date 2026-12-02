package com.misionsinfronteras.dto;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaisDTO {

    private Long paisId;

    private String nombre;

    private String codigoIso;

    private String codigoIso3;

    private String codigoTelefono;

    private Boolean activo;
}
