package com.misionsinfronteras.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioLoginDTO {
    private String userName;
    private String password;
    private String email;
}
