package com.misionsinfronteras.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class PerfilDTO {

    private Long usuarioId;
    private String userName;
    private String rol;
    private String nombrePublico;
    private String biografia;
    private LocalDate fechaNacimiento;
    private String fotoPerfil;
}
