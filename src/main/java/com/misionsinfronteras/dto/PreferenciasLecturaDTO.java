package com.misionsinfronteras.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PreferenciasLecturaDTO {

    @Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "El color de resaltado debe tener el formato #RRGGBB")
    private String colorResaltado;

    @Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "El color de las palabras de Jesús debe tener el formato #RRGGBB")
    private String colorPalabrasJesus;

    private Boolean palabrasJesusActivadas;

    @Min(value = 12, message = "El tamaño de letra mínimo es 12")
    @Max(value = 40, message = "El tamaño de letra máximo es 40")
    private Integer tamanoLetra;

    @DecimalMin(value = "1.0", message = "El interlineado mínimo es 1.0")
    @DecimalMax(value = "2.5", message = "El interlineado máximo es 2.5")
    private BigDecimal interlineado;

    private Long versionPredeterminadaId;

    private Boolean notasPiePagina;

    private Boolean barraAudio;
}
