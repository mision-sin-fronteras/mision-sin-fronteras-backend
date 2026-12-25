package com.misionsinfronteras.dto;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiErrorResponse {
    private boolean ok;
    private int status;
    private String error;
    private String mensaje;
    private String path;
    private LocalDateTime timestamp;
}
