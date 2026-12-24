package com.misionsinfronteras.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ResaltarRequestDTO {

    @NotNull(message = "La traducción es obligatoria")
    private Long traduccionId;

    @NotBlank(message = "El libro es obligatorio")
    private String libroCodigo;

    @NotNull(message = "El capítulo es obligatorio")
    @Min(value = 1, message = "El capítulo debe ser 1 o mayor")
    private Integer capitulo;

    @NotEmpty(message = "Elegí al menos un versículo")
    @Size(max = 200, message = "Demasiados versículos")
    private List<Integer> versiculos;

    @NotBlank(message = "El color es obligatorio")
    @Pattern(regexp = "^#[0-9A-Fa-f]{6}$", message = "El color debe tener el formato #RRGGBB")
    private String color;
}
