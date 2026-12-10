package com.misionsinfronteras.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioLoginResponseDTO {
    private String userName;
    private String mensaje;
    private String rol;
    private String token;
}
