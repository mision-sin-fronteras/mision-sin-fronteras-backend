
package com.misionsinfronteras.dto;

import jakarta.validation.constraints.NotBlank;

public record RestablecerPasswordDTO(

        @NotBlank(message = "El token es obligatorio")
        String token,

        @NotBlank(message = "La nueva contraseña es obligatoria")
        String nuevaPassword

) {}
