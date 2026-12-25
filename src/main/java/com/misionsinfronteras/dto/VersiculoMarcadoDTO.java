package com.misionsinfronteras.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
public class VersiculoMarcadoDTO {

    private Long id;
    private Long traduccionId;
    private String bibleId;
    private String abreviatura;
    private String libroCodigo;
    private String libroNombre;
    private Integer libroOrden;
    private Integer capitulo;
    private Integer versiculoInicio;
    private Integer versiculoFin;
    private String color;
    private LocalDateTime fecha;
    private String pasajeId;
    private String capituloId;
}
