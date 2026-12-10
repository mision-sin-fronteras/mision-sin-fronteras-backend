package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.UsuarioDTO;

import java.util.List;

public interface UsuarioService {

    List<UsuarioDTO> findAll();

    UsuarioDTO findById(Long usuarioId);

    UsuarioDTO findByEmail(String email);

    UsuarioDTO saveUsuario (UsuarioDTO usuarioDTO);

    UsuarioDTO updateUsuario (UsuarioDTO usuarioDTO);

    UsuarioDTO deleteUser(Long id);

}
