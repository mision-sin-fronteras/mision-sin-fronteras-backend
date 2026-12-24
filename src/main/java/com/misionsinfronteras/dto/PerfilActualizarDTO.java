package com.misionsinfronteras.dto;

import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PerfilActualizarDTO {

    @Size(max = 150, message = "El nombre público no puede superar los 150 caracteres")
    private String nombrePublico;

    @Size(max = 1000, message = "La biografía no puede superar los 1000 caracteres")
    private String biografia;

    @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
    private LocalDate fechaNacimiento;
}
