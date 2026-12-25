package com.misionsinfronteras.service.impl;

import com.misionsinfronteras.model.UsuarioLogin;
import com.misionsinfronteras.model.UsuarioLoginDetailsImpl;
import com.misionsinfronteras.repository.UsuarioLoginRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioLoginDetailsServiceImpl implements UserDetailsService {

    private final UsuarioLoginRepository usuarioLoginRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UsuarioLogin usuario = usuarioLoginRepository.findByUserName(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
        return new UsuarioLoginDetailsImpl(usuario);
    }


}