package com.misionsinfronteras.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDTO {

    private Long usuarioId;

    private String nombre;

    private String email;

    private String rol;

    private Boolean activo ;

    private LocalDateTime fechaCreacion;
}
