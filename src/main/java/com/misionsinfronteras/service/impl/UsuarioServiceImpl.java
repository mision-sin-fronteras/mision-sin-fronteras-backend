package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.dto.UsuarioDTO;
import com.misionsinfronteras.exception.ResourceNotFoundException;
import com.misionsinfronteras.model.Usuario;
import com.misionsinfronteras.repository.UsuarioRepository;
import com.misionsinfronteras.service.UsuarioService;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    @Transactional
    public List<UsuarioDTO> findAll(){
        List<Usuario> listaUsuarios = usuarioRepository.findAll();
        return listaUsuarios.stream()
                .map(lista -> modelMapper.map(lista, UsuarioDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public UsuarioDTO findById(Long usuarioId){
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(()-> new RuntimeException("No existe la id ingresada del usuario"));
        return modelMapper.map(usuario, UsuarioDTO.class);
    }

    @Override
    @Transactional
    public UsuarioDTO findByEmail(String email){
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException(
                        "No se encontró un usuario con ese email"));
        return modelMapper.map(usuario, UsuarioDTO.class);

    }

    @Override
    @Transactional
    public UsuarioDTO saveUsuario (UsuarioDTO usuarioDTO){
        Usuario usuario = modelMapper.map(usuarioDTO, Usuario.class);
        Usuario saveUsuario = usuarioRepository.save(usuario);
        return modelMapper.map(saveUsuario, UsuarioDTO.class);
    }

    @Override
    @Transactional
    public UsuarioDTO updateUsuario(UsuarioDTO usuarioDTO){
        if(Optional.ofNullable(usuarioDTO.getUsuarioId()).isEmpty())
            throw new RuntimeException("No se ingreso la id para realizar el update");
        usuarioRepository.findById(usuarioDTO.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("No se encontro la id del usuario"));

        Usuario usuario = modelMapper.map(usuarioDTO, Usuario.class);
        Usuario updateUsuario = usuarioRepository.save(usuario);
        return modelMapper.map(updateUsuario, UsuarioDTO.class);
    }

    @Override
    @Transactional
    public UsuarioDTO deleteUser(Long id){
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("no se encontro la id del usuario"));
        usuarioRepository.delete(usuario);
        return modelMapper.map(usuario, UsuarioDTO.class);
    }
}
