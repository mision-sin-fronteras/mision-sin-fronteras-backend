package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.UsuarioLoginDTO;
import com.misionsinfronteras.dto.UsuarioLoginResponseDTO;
import com.misionsinfronteras.dto.UsuarioRegistroDTO;

public interface UsuarioLoginService {
    UsuarioLoginResponseDTO login(UsuarioLoginDTO request);
    UsuarioLoginResponseDTO registro(UsuarioRegistroDTO request);
}

