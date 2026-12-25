package com.misionsinfronteras.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TraduccionBiblicaDTO {

    private Long traduccionId;

    private IdiomaDTO idioma;

    private String nombre;

    private String abreviatura;

    private String descripcion;

    private String proveedor;

    private String codigoExterno;

    private String urlFuente;

    private String licencia;

    private Boolean activo ;
}
