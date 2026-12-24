package com.misionsinfronteras.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GuardarVersiculoRequestDTO {

    @NotNull(message = "La traducción es obligatoria")
    private Long traduccionId;

    @NotBlank(message = "El libro es obligatorio")
    private String libroCodigo;

    @NotNull(message = "El capítulo es obligatorio")
    @Min(value = 1, message = "El capítulo debe ser 1 o mayor")
    private Integer capitulo;

    @NotNull(message = "El versículo inicial es obligatorio")
    @Min(value = 1, message = "El versículo debe ser 1 o mayor")
    private Integer versiculoInicio;

    // Si viene vacío, es un solo versículo
    private Integer versiculoFin;
}
